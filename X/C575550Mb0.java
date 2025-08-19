package X;

import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StrikethroughSpan;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Mb0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C575550Mb0 {
    public static final String LIZJ(String str) {
        float fFloatValue;
        try {
            Object[] objArr = new Object[1];
            Float floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str);
            if (floatOrNull != null) {
                fFloatValue = floatOrNull.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            objArr[0] = Float.valueOf(fFloatValue / 100);
            String str2 = String.format("%.2f", Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            if (StringsKt__StringsKt.indexOf$default((CharSequence) str2, ".", 0, false, 6, (Object) null) > 0) {
                return new Regex("[.]$").replace(new Regex("0+?$").replace(str2, ""), "");
            }
            return str2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.web.sha78", "gpri1str2", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.i(e.toString());
            return "0";
        }
    }

    public static final void LIZIZ(ShareWebContent shareWebContent, DmtTextView dmtTextView) {
        String str;
        ShareWebContent.ImExtra imExtra;
        ShareWebContent.ImExtra imExtra2;
        if (dmtTextView != null) {
            String str2 = null;
            if (shareWebContent != null && (imExtra2 = shareWebContent.getImExtra()) != null) {
                str = imExtra2.groupBuyGoodsName;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                str2 = "商品分享";
            } else if (shareWebContent != null && (imExtra = shareWebContent.getImExtra()) != null) {
                str2 = imExtra.groupBuyGoodsName;
            }
            dmtTextView.setText(str2);
        }
    }

    public static final void LIZ(ShareWebContent shareWebContent, DmtTextView dmtTextView) {
        String str;
        boolean z;
        String strLIZJ;
        String str2;
        String strLIZJ2;
        String str3;
        if (shareWebContent != null) {
            boolean z2 = false;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            ShareWebContent.ImExtra imExtra = shareWebContent.getImExtra();
            String str4 = null;
            if (imExtra != null) {
                str = imExtra.groupBuyType;
            } else {
                str = null;
            }
            boolean z3 = true;
            String strRelease = "";
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                ShareWebContent.ImExtra imExtra2 = shareWebContent.getImExtra();
                if (imExtra2 != null) {
                    str4 = imExtra2.groupBuyType;
                }
                sb.append(str4);
                strRelease = StringBuilderCache.release(sb);
                z = true;
            } else {
                z = false;
            }
            ShareWebContent.ImExtra imExtra3 = shareWebContent.getImExtra();
            String str5 = "0";
            if (imExtra3 == null || (str3 = imExtra3.groupBuyPrice) == null || (strLIZJ = LIZJ(str3)) == null) {
                strLIZJ = "0";
            }
            ShareWebContent.ImExtra imExtra4 = shareWebContent.getImExtra();
            if (imExtra4 != null && (str2 = imExtra4.groupBuyDiscountPrice) != null && (strLIZJ2 = LIZJ(str2)) != null) {
                str5 = strLIZJ2;
            }
            try {
                if (Float.parseFloat(str5) > 0.0f && Float.parseFloat(strLIZJ) > Float.parseFloat(str5)) {
                    if (z) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append(" · ¥");
                        sb2.append(str5);
                        strRelease = StringBuilderCache.release(sb2);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strRelease);
                        sb3.append((char) 165);
                        sb3.append(str5);
                        strRelease = StringBuilderCache.release(sb3);
                    }
                    z2 = true;
                } else {
                    z3 = z;
                }
                if (z2) {
                    if (Float.parseFloat(strLIZJ) > 0.0f) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strRelease);
                        sb4.append(" ¥");
                        sb4.append(strLIZJ);
                        strRelease = StringBuilderCache.release(sb4);
                    }
                    SpannableString spannableString = new SpannableString(strRelease);
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableString, strLIZJ, 0, false, 6, (Object) null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StrikethroughSpan(), iIndexOf$default, strLIZJ.length() + iIndexOf$default, 33);
                    if (dmtTextView != null) {
                        dmtTextView.setText(spannableString);
                        return;
                    }
                    return;
                }
                if (z3) {
                    if (Float.parseFloat(strLIZJ) > 0.0f) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(strRelease);
                        sb5.append(" ¥");
                        sb5.append(strLIZJ);
                        strRelease = StringBuilderCache.release(sb5);
                    }
                } else if (Float.parseFloat(strLIZJ) > 0.0f) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(strRelease);
                    sb6.append(" ¥");
                    sb6.append(strLIZJ);
                    strRelease = StringBuilderCache.release(sb6);
                }
                if (dmtTextView != null) {
                    dmtTextView.setText(strRelease);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.web.sha78", "bides1nesty", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.i(e.toString());
            }
        }
    }
}
