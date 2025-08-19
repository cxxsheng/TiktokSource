package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* renamed from: X.0qAm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1544010qAm implements InterfaceC1544020qAn {
    public static final InterfaceC1544020qAn LIZ;
    public static final C1544010qAm LIZIZ = new C1544010qAm();

    static {
        Object objCreateFailure;
        Object obj = null;
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.rifle.dcore.RdgManagerImpl").newInstance();
            if (!(objNewInstance instanceof InterfaceC1544020qAn)) {
                objNewInstance = null;
            }
            objCreateFailure = (InterfaceC1544020qAn) objNewInstance;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.rif.dapi.RdgManager", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        LIZ = (InterfaceC1544020qAn) obj;
    }

    @Override // X.InterfaceC1544020qAn
    public final void LIZIZ(SSWebView sSWebView, String str, String str2, boolean z) {
        InterfaceC1544020qAn interfaceC1544020qAn = LIZ;
        if (interfaceC1544020qAn != null) {
            interfaceC1544020qAn.LIZIZ(sSWebView, str, str2, z);
        }
    }

    @Override // X.InterfaceC1544020qAn
    public final void LIZ(SSWebView sSWebView, long j, String str, String str2, int i, JSONObject jSONObject) {
        InterfaceC1544020qAn interfaceC1544020qAn = LIZ;
        if (interfaceC1544020qAn != null) {
            interfaceC1544020qAn.LIZ(sSWebView, j, str, str2, i, jSONObject);
        }
    }
}
