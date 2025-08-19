package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.diagnosis.IDiagnosisCallback;
import com.bytedance.ttnet.diagnosis.IDiagnosisRequest;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* renamed from: X.1Hqo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374671Hqo implements IDiagnosisRequest {
    public IDiagnosisCallback LIZ;
    public final int LIZIZ;
    public final List<String> LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public String LJIIIIZZ;
    public InterfaceC2374691Hqq LJIIJ;
    public final C2374681Hqp LJIIIZ = new InterfaceC2374701Hqr() { // from class: X.1Hqp
        @Override // X.InterfaceC2374701Hqr
        public final void LIZ(String str) {
            IDiagnosisCallback iDiagnosisCallback = this.LIZ.LIZ;
            if (iDiagnosisCallback != null) {
                iDiagnosisCallback.onDiagnosisComplete(str);
            }
        }
    };
    public boolean LJI = false;
    public boolean LJII = false;

    @Override // com.bytedance.ttnet.diagnosis.IDiagnosisRequest
    public final void cancel() {
        synchronized (this) {
            if (this.LJI && !this.LJII) {
                this.LJIIJ.cancel();
                this.LJII = true;
            }
        }
    }

    @Override // com.bytedance.ttnet.diagnosis.IDiagnosisRequest
    public final void setUserExtraInfo(String str) {
        synchronized (this) {
            this.LJIIIIZZ = str;
            doExtraCommand("extra_info", str);
        }
    }

    @Override // com.bytedance.ttnet.diagnosis.IDiagnosisRequest
    public final void start(IDiagnosisCallback iDiagnosisCallback) {
        synchronized (this) {
            if (this.LJI) {
                return;
            }
            this.LIZ = iDiagnosisCallback;
            this.LJIIJ.start();
            this.LJI = true;
            String str = this.LJIIIIZZ;
            if (str != null && !str.isEmpty()) {
                doExtraCommand("extra_info", this.LJIIIIZZ);
            }
        }
    }

    @Override // com.bytedance.ttnet.diagnosis.IDiagnosisRequest
    public final void doExtraCommand(String str, String str2) {
        synchronized (this) {
            if (!this.LJI) {
                return;
            }
            this.LJIIJ.doExtraCommand(str, str2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1Hqp] */
    public C2374671Hqo(int i, int i2, int i3, int i4, List list) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        this.LIZIZ = i;
        this.LIZJ = list;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
        if (this.LJIIJ == null) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("org.chromium.diagnosis.CronetDiagnosisRequestImpl");
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                    Class<?> cls = Integer.TYPE;
                    Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructor(InterfaceC2374701Hqr.class, cls, List.class, cls, cls, cls).newInstance(this.LJIIIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF));
                    if (objNewInstance instanceof InterfaceC2374691Hqq) {
                        this.LJIIJ = (InterfaceC2374691Hqq) objNewInstance;
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ttn.diagnosis.TTNetDiagnosisRequest", "checkClass", "java/lang/Throwable", ProfileManager.VERSION);
            }
            throw new ClassNotFoundException("org.chromium.diagnosis.CronetDiagnosisRequestImpl class not found");
        }
    }
}
