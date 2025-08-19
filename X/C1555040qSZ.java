package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hybrid.monitor.H5ApiHolder;
import com.ss.android.ugc.aweme.hybrid.monitor.ReactNativeApiHolder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qSZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555040qSZ extends AbstractC1551070qMA implements InterfaceC20308614Rt, C1GYO {
    public static final Map<KClass<? extends InterfaceC1546450qEi>, C1555050qSa<? extends InterfaceC1546450qEi>> LJI;
    public final InterfaceC1555070qSc LIZLLL;
    public final InterfaceC1555060qSb LJ;
    public C1GZI LJFF;

    @Override // X.C1GYO
    public final String LIZJ() {
        return this.LJ.LIZJ();
    }

    @Override // X.C1GYO
    public final boolean LIZLLL() {
        return this.LJ.LIZLLL();
    }

    @Override // X.C1GYO
    public final List<String> LJ() {
        return this.LJ.LJ();
    }

    @Override // X.C1GYO
    public final boolean LJI() {
        return this.LJ.LJI();
    }

    @Override // X.C1GYO
    public final boolean LJII() {
        return this.LJ.LJII();
    }

    @Override // X.C1GYO
    public final boolean LJIIIIZZ() {
        return this.LJ.LJIIIIZZ();
    }

    @Override // X.C1GYO
    public final boolean LJIIIZ() {
        return this.LJ.LJIIIZ();
    }

    @Override // X.AbstractC1551070qMA, X.InterfaceC1555080qSd
    public final void end() {
        this.LIZJ = false;
        LJJ(null);
    }

    @Override // X.C1GYO
    public final String getWebViewType() {
        return this.LJ.getWebViewType();
    }

    @Override // X.C1GYO
    public final boolean isTTWebView() {
        return this.LJ.isTTWebView();
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJI = linkedHashMap;
        C1555050qSa<InterfaceC1546400qEd> c1555050qSa = H5ApiHolder.LIZ;
        linkedHashMap.put(c1555050qSa.LIZ, c1555050qSa);
        C1555050qSa<InterfaceC1409250mfQ> c1555050qSa2 = ReactNativeApiHolder.LIZ;
        linkedHashMap.put(c1555050qSa2.LIZ, c1555050qSa2);
    }

    @Override // X.InterfaceC20308614Rt
    public final void LIZIZ(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            this.LIZLLL.LIZIZ(data);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hy.mon.hyb7", "rcoml", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final <T extends InterfaceC1546450qEi> T LJIL(Class<T> iApi) {
        Intrinsics.checkNotNullParameter(iApi, "iApi");
        C1GZI c1gzi = this.LJFF;
        if (c1gzi == null || !iApi.isAssignableFrom(c1gzi.getClass())) {
            return null;
        }
        return (T) c1gzi;
    }

    public final void LJJ(C1GZI c1gzi) {
        C1GZI c1gzi2 = this.LJFF;
        if (c1gzi2 != null) {
            c1gzi2.end();
        }
        if (c1gzi != null) {
            c1gzi.LJIIJJI(LJIJJLI(), this.LIZIZ);
        }
        this.LJFF = c1gzi;
    }

    public C1555040qSZ(C1293540jen reportor, C1551080qMB settings) {
        Intrinsics.checkNotNullParameter(reportor, "reportor");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.LIZLLL = reportor;
        this.LJ = settings;
    }

    @Override // X.InterfaceC20308614Rt
    public final void LJFF(Exception e, String message, Map<String, String> data) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            this.LIZLLL.LJFF(e, message, data);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.hy.mon.hyb7", "rexc", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    @Override // X.InterfaceC20308614Rt
    public final void LJIILL(String str, Integer num, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            this.LIZLLL.LIZ(str, num, jSONObject, jSONObject2, false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hy.mon.hyb7", "mostaanddu", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
