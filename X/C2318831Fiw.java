package X;

import Y.AObjectS140S0000000_50;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.editor.ASVEEditor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Fiw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318831Fiw {
    public static final String LJIIIZ;
    public boolean LIZ;
    public boolean LIZIZ;
    public final Context LIZJ = C2317371Fga.LIZ.getApplicationContext();
    public String LIZLLL;
    public String LJ;
    public C536020KtR LJFF;
    public long LJI;
    public C2318841Fix LJII;
    public InterfaceC1395990mK2 LJIIIIZZ;

    public C2318831Fiw() {
        FileUtils.LJII(LJIIIZ, false);
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1FEY.LIZ);
        sb.append("share/");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("pic/");
        LJIIIZ = StringBuilderCache.release(sb2);
    }

    public final void LIZ() {
        this.LIZ = true;
        this.LIZIZ = true;
        this.LIZLLL = null;
        this.LJ = null;
        InterfaceC1395990mK2 interfaceC1395990mK2 = this.LJIIIIZZ;
        if (interfaceC1395990mK2 != null) {
            interfaceC1395990mK2.reset();
        }
        C2318841Fix c2318841Fix = this.LJII;
        if (c2318841Fix != null && c2318841Fix.LIZIZ) {
            C2318861Fiz c2318861Fiz = c2318841Fix.LIZJ;
            if (c2318861Fiz != null) {
                C2318841Fix.LIZJ(c2318861Fiz);
            }
            ASVEEditor aSVEEditor = c2318841Fix.LIZLLL;
            if (aSVEEditor != null) {
                aSVEEditor.destroy();
            }
            c2318841Fix.LIZLLL = null;
            c2318841Fix.LIZIZ = false;
        }
        this.LJFF = null;
    }

    public final void LIZIZ(final int i, final int i2, final String str) {
        InterfaceC20731315xc interfaceC20731315xc;
        this.LIZLLL = null;
        this.LJ = null;
        InterfaceC1395990mK2 interfaceC1395990mK2 = this.LJIIIIZZ;
        if (interfaceC1395990mK2 != null) {
            interfaceC1395990mK2.reset();
        }
        C536020KtR c536020KtR = this.LJFF;
        if (c536020KtR != null && (interfaceC20731315xc = c536020KtR.LJI) != null) {
            interfaceC20731315xc.onError(i2);
        }
        if (!this.LIZ) {
            this.LIZ = true;
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            C1G59.LIZLLL(c530450KkS, "mTmpPath", this.LJFF.LIZ);
            C1G59.LIZLLL(c530450KkS, "mOutPath", this.LJFF.LIZIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WaterMarkComposer ret: ");
            sb.append(i);
            C1G59.LJIIIZ(c530450KkS, new Exception(StringBuilderCache.release(sb)));
            if (NetworkUtils.isNetworkAvailable(C2317371Fga.LIZ)) {
                CreativeMonitorExperiment.LJIIIIZZ(1, "aweme_download_synthesis_error_rate", new AObjectS140S0000000_50(50));
            }
            try {
                CreativeMonitorExperiment.LJIIJ("aweme_movie_synthesis_log", new Function1() { // from class: X.14CA
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) throws JSONException {
                        int i3 = i;
                        int i4 = i2;
                        String str2 = str;
                        JSONObject jSONObject = (JSONObject) obj;
                        try {
                            C2178221A6n c2178221A6n = C14CC.LIZ;
                            jSONObject.put("netWorkQuality", c2178221A6n.LIZIZ().toString());
                            jSONObject.put("netWorkSpeed", (int) c2178221A6n.LIZJ());
                            jSONObject.put("ret", i3);
                            jSONObject.put("ext", i4);
                            jSONObject.put("msg", str2);
                            return null;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat.wat2", "lam4wat1com9erfovesdk$", "java/lang/Exception", ProfileManager.VERSION);
                            return null;
                        }
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat.wat2", "rwat1com9erfovesdk", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LIZJ(final int i, final int i2, final String str, boolean z) {
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        final long jCurrentTimeMillis = System.currentTimeMillis() - this.LJI;
        File file = new File(this.LJFF.LIZ);
        final long length = file.length();
        final boolean zEquals = TextUtils.equals(com.ss.android.ugc.aweme.utils.FileUtils.LJIIIIZZ(file.getPath()), "20");
        if (z) {
            CreativeMonitorExperiment.LJIIIIZZ(0, "save_video_success_rate", new Function1() { // from class: X.15xT
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) throws JSONException {
                    C2318831Fiw c2318831Fiw = this.a;
                    long j = jCurrentTimeMillis;
                    long j2 = length;
                    boolean z2 = zEquals;
                    JSONObject jSONObject = (JSONObject) obj;
                    c2318831Fiw.getClass();
                    try {
                        jSONObject.put("watermark_duration", j);
                        jSONObject.put("download_rate", c2318831Fiw.LJFF.LJIIIZ);
                        jSONObject.put("download_duration", c2318831Fiw.LJFF.LJIIJ);
                        c2318831Fiw.LJFF.getClass();
                        jSONObject.put("isInstagram", false);
                        jSONObject.put("file_size", j2);
                        jSONObject.put("url", c2318831Fiw.LJFF.LJIIIIZZ);
                        jSONObject.put("needWaterMark", true);
                        jSONObject.put("ret", "null");
                        jSONObject.put("ext", "null");
                        jSONObject.put("msg", "null");
                        jSONObject.put("isMp4", z2);
                        return null;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat.wat2", "lam5wat1marsta31", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
            });
        } else {
            CreativeMonitorExperiment.LJIIIIZZ(2, "save_video_success_rate", new Function1() { // from class: X.15xS
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) throws JSONException {
                    C2318831Fiw c2318831Fiw = this.a;
                    long j = jCurrentTimeMillis;
                    long j2 = length;
                    int i3 = i;
                    int i4 = i2;
                    String str2 = str;
                    boolean z2 = zEquals;
                    JSONObject jSONObject = (JSONObject) obj;
                    c2318831Fiw.getClass();
                    try {
                        jSONObject.put("watermark_duration", j);
                        jSONObject.put("download_rate", c2318831Fiw.LJFF.LJIIIZ);
                        jSONObject.put("download_duration", c2318831Fiw.LJFF.LJIIJ);
                        c2318831Fiw.LJFF.getClass();
                        jSONObject.put("isInstagram", false);
                        jSONObject.put("file_size", j2);
                        jSONObject.put("url", c2318831Fiw.LJFF.LJIIIIZZ);
                        jSONObject.put("needWaterMark", true);
                        jSONObject.put("ret", i3);
                        jSONObject.put("ext", i4);
                        jSONObject.put("msg", str2);
                        jSONObject.put("isMp4", z2);
                        return null;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat.wat2", "lam5wat1marsta30", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
            });
        }
    }
}
