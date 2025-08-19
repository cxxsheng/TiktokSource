package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sec.captcha.SecCaptcha;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0WMI, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WMI {
    public final Context LIZ;
    public final C825750WKs LIZIZ;
    public final SecCaptcha LIZJ;
    public volatile boolean LIZLLL;
    public final JSONObject LJ;

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x009b: IF  (r5 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:23:0x00a0 (LINE:50725019), block:B:21:0x009b */
    public C0WMI(Context context, C825750WKs params, SecCaptcha secCaptcha) throws IOException {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(secCaptcha, "secCaptcha");
        this.LIZ = context;
        this.LIZIZ = params;
        this.LIZJ = secCaptcha;
        this.LJ = new JSONObject();
        try {
            try {
                StringBuilder sb = new StringBuilder();
                bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open("sec_theme.json"), "UTF-8"), 1024);
                try {
                    TextStreamsKt.forEachLine(bufferedReader, new ALambdaS904S0100000_20(sb, 292));
                    JSONObject jSONObject = new JSONObject(sb.toString());
                    bufferedReader.close();
                    this.LIZJ.LIZIZ().setTheme(jSONObject.optJSONObject("bdturing_sms_theme"), 1);
                    this.LIZJ.LIZIZ().setTheme(jSONObject.optJSONObject("bdturing_qa_theme"), 3);
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("account_seal_theme");
                    this.LJ = jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sec2.acc10.sec27", "gsecthe", "java/lang/Exception", ProfileManager.VERSION);
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                }
            } catch (Throwable th) {
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            bufferedReader = null;
        }
    }
}
