package X;

import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vam, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752330vam {
    public static void LIZ(String str, JSONObject jSONObject) throws JSONException {
        if (str == null) {
            return;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
        jSONObject.put("poster_size_w", options.outWidth);
        jSONObject.put("poster_size_h", options.outHeight);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.bytedance.im.core.model.Message r7, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r8) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1752330vam.LIZJ(com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent):void");
    }

    public static void LIZIZ(String str, String str2, JSONObject jSONObject) throws IOException {
        Object obj;
        if (str == null) {
            return;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                if (StringsKt__StringsJVMKt.startsWith$default(str, "content://", false, 2, null)) {
                    mediaMetadataRetriever.setDataSource(C1740710vI2.LIZIZ(), Uri.parse(str));
                } else {
                    mediaMetadataRetriever.setDataSource(str);
                }
                Object objCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 25);
                String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 20);
                String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 18);
                String str3 = "";
                if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 == null) {
                    strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = "";
                }
                String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 19);
                if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 != null) {
                    str3 = strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3;
                }
                String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 9);
                String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 32);
                if (objCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata == null && strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5 != null) {
                    float f = Float.parseFloat(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata5);
                    Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4);
                    objCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = String.valueOf(f / (Float.parseFloat(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4) / 1000));
                }
                Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata);
                float f2 = 1000;
                Object objValueOf = String.valueOf(Float.parseFloat(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata) / f2);
                Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4);
                Object objValueOf2 = String.valueOf(Float.parseFloat(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata4) / f2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append("data_size");
                jSONObject.put(StringBuilderCache.release(sb), C1900090zR6.LJIIJJI(str));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str2);
                sb2.append("resolution_w");
                String strRelease = StringBuilderCache.release(sb2);
                if (str3.compareTo(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2) > 0) {
                    obj = strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2;
                } else {
                    obj = str3;
                }
                jSONObject.put(strRelease, obj);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str2);
                sb3.append("resolution_h");
                String strRelease2 = StringBuilderCache.release(sb3);
                if (str3.compareTo(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2) > 0) {
                    strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = str3;
                }
                jSONObject.put(strRelease2, strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(str2);
                sb4.append("frame_rate");
                jSONObject.put(StringBuilderCache.release(sb4), objCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(str2);
                sb5.append("data_rate");
                jSONObject.put(StringBuilderCache.release(sb5), objValueOf);
                jSONObject.put("video_duration", objValueOf2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.rep1.sen20", "gvip", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("getVideoParams e= ");
                sb6.append(e.getMessage());
                IMLog.LIZJ(StringBuilderCache.release(sb6));
            }
        } finally {
            mediaMetadataRetriever.release();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x01c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.bytedance.im.core.model.Message r16, org.json.JSONObject r17, com.bytedance.im.core.model.SendMsgMetrics r18, X.C1724660us9 r19) {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1752330vam.LIZLLL(com.bytedance.im.core.model.Message, org.json.JSONObject, com.bytedance.im.core.model.SendMsgMetrics, X.0us9):void");
    }
}
