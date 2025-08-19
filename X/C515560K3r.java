package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.abtest.ImMediaJumpCheckExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0K3r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C515560K3r {
    public static Pair<String, String> LIZ;

    public static void LIZIZ(Message msg, UrlModel urlModel) {
        String first;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!((Boolean) ImMediaJumpCheckExp.LIZ.getValue()).booleanValue()) {
            IMLog.i("MediaJumpValidChecker, clickRecord not support");
            return;
        }
        LIZ = LIZJ(urlModel, "clickRecord", msg);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaJumpValidChecker, clickRecord ");
        Pair<String, String> pair = LIZ;
        String second = null;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        sb.append(first);
        sb.append(' ');
        Pair<String, String> pair2 = LIZ;
        if (pair2 != null) {
            second = pair2.getSecond();
        }
        sb.append(second);
        IMLog.i(StringBuilderCache.release(sb));
    }

    public static void LIZ(Message message, UrlModel urlModel) {
        String first;
        String second;
        String first2;
        String second2;
        String second3;
        String str;
        if (!((Boolean) ImMediaJumpCheckExp.LIZ.getValue()).booleanValue()) {
            IMLog.i("MediaJumpValidChecker, checkRecord not support");
            return;
        }
        if (message == null) {
            IMLog.i("MediaJumpValidChecker, checkRecord msg null");
            return;
        }
        Pair pairLIZJ = LIZJ(urlModel, "checkRecord", message);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaJumpValidChecker, checkRecord ");
        sb.append((String) pairLIZJ.getFirst());
        sb.append(' ');
        sb.append((String) pairLIZJ.getSecond());
        sb.append(",  current ");
        Pair<String, String> pair = LIZ;
        String second4 = null;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        sb.append(first);
        sb.append(' ');
        Pair<String, String> pair2 = LIZ;
        if (pair2 != null) {
            second = pair2.getSecond();
        } else {
            second = null;
        }
        sb.append(second);
        IMLog.i(StringBuilderCache.release(sb));
        Object first3 = pairLIZJ.getFirst();
        Pair<String, String> pair3 = LIZ;
        if (pair3 != null) {
            first2 = pair3.getFirst();
        } else {
            first2 = null;
        }
        if (Intrinsics.areEqual(first3, first2)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MediaJumpValidChecker, isValid = ");
            Object second5 = pairLIZJ.getSecond();
            Pair<String, String> pair4 = LIZ;
            if (pair4 != null) {
                second2 = pair4.getSecond();
            } else {
                second2 = null;
            }
            sb2.append(Intrinsics.areEqual(second5, second2));
            IMLog.i(StringBuilderCache.release(sb2));
            Pair[] pairArr = new Pair[3];
            Object second6 = pairLIZJ.getSecond();
            Pair<String, String> pair5 = LIZ;
            if (pair5 != null) {
                second3 = pair5.getSecond();
            } else {
                second3 = null;
            }
            if (Intrinsics.areEqual(second6, second3)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[0] = TuplesKt.to("is_valid", str);
            Pair<String, String> pair6 = LIZ;
            if (pair6 != null) {
                second4 = pair6.getSecond();
            }
            pairArr[1] = TuplesKt.to("click_uri", second4);
            pairArr[2] = TuplesKt.to("check_uri", pairLIZJ.getSecond());
            C1866710yZG.LJFF("media_jump_valid_checker", MapsKt__MapsKt.mapOf(pairArr));
            return;
        }
        IMLog.i("MediaJumpValidChecker, ignore");
    }

    public static Pair LIZJ(UrlModel urlModel, String str, Message message) {
        String str2;
        if (urlModel != null) {
            try {
                List<String> urlList = urlModel.getUrlList();
                if (urlList != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                    if (StringsKt__StringsJVMKt.startsWith$default(str2, "file://", false, 2, null)) {
                        return new Pair(message.getUuid(), str2);
                    }
                    if (StringsKt__StringsJVMKt.startsWith$default(str2, "https://", false, 2, null)) {
                        String str3 = (String) CollectionsKt___CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.WAVE_SEPARATOR}, false, 0, 6, (Object) null));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MediaJumpValidChecker, from = ");
                        sb.append(str);
                        sb.append(", parseData mainString = ");
                        sb.append(str3);
                        IMLog.i(StringBuilderCache.release(sb));
                        if (str3 != null) {
                            String strSubstring = str3.substring(StringsKt__StringsKt.indexOf$default((CharSequence) str3, "tos", 0, false, 6, (Object) null));
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("MediaJumpValidChecker, from = ");
                            sb2.append(str);
                            sb2.append(" parseData oid = ");
                            sb2.append(strSubstring);
                            IMLog.i(StringBuilderCache.release(sb2));
                            return new Pair(message.getUuid(), strSubstring);
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.sto2.MediaJumpValidChecker", "pad", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("MediaJumpValidChecker, from = ");
                sb3.append(str);
                sb3.append(" parseData error");
                IMLog.e(StringBuilderCache.release(sb3), e);
                return new Pair("", "");
            }
        }
        return new Pair("", "");
    }
}
