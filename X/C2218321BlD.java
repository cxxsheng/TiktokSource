package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1BlD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2218321BlD {
    public static final C2218321BlD LIZ = new C2218321BlD();
    public static final StringBuilder LIZIZ = new StringBuilder();

    public static void LIZLLL(C2218281Bl9 params) throws JSONException, UnsupportedEncodingException {
        StringBuilder sb = LIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            String strEncode = URLEncoder.encode(sb.toString(), "utf-8");
            if (strEncode != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cur_url", params.LJ);
                jSONObject.put("cur_host", params.LIZLLL);
                jSONObject.put("src_url", params.LIZLLL());
                jSONObject.put("src_host", params.LIZJ);
                jSONObject.put("page_type", params.LIZIZ.LIZ.getStr());
                jSONObject.put("log", strEncode);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_novel_transcode_log", jSONObject, "com.ss.android.ugc.aweme.bullet.transcode.TranscodeLog", "com.ss.android.ugc.aweme.bullet.transcode.TranscodeLog$Novel", "upload", "(Lcom/ss/android/ugc/aweme/bullet/transcode/TranscodeParams;)V", "0");
                StringsKt.clear(sb);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.TranscodeLog$Novel", "gl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZ(String msg, String str) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (str == null || str.length() == 0) {
            str = "0";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("webViewType=");
        sb.append(str);
        sb.append(' ');
        sb.append(msg);
        ALog.i("search_transcode_novel", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("webViewType=");
        sb2.append(str);
        sb2.append(' ');
        sb2.append(msg);
        String strRelease = StringBuilderCache.release(sb2);
        if (TranscodeLog.LIZ()) {
            StringBuilder sb3 = LIZIZ;
            sb3.append(strRelease);
            sb3.append('\n');
        }
    }

    public static void LIZJ(C2218321BlD c2218321BlD, String msg) {
        c2218321BlD.getClass();
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("webViewType=");
        sb.append("0");
        sb.append(' ');
        sb.append(msg);
        ALog.e("search_transcode_novel", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("webViewType=");
        sb2.append("0");
        sb2.append(' ');
        sb2.append(msg);
        String strRelease = StringBuilderCache.release(sb2);
        if (TranscodeLog.LIZ()) {
            StringBuilder sb3 = LIZIZ;
            sb3.append(strRelease);
            sb3.append('\n');
        }
    }
}
