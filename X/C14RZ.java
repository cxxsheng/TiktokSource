package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.TimeUnit;

/* renamed from: X.14RZ, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14RZ implements InterfaceC20306714Ra {
    public static final InterfaceC20306714Ra a;

    static {
        Object c14rz = new C14RZ();
        try {
            c14rz = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ecg_engine.api.incubator.trace.ExtendedDefaultTracerProvider").getDeclaredMethod("getNoop", new Class[0]), null, new Object[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ecg_engine.api.in.IncubatingUtil", "incubatingApiIfAvailable", "java/lang/Exception", ProfileManager.VERSION);
        }
        a = (InterfaceC20306714Ra) c14rz;
    }

    @Override // X.InterfaceC20306714Ra
    public final InterfaceC20309814Sf get(String str) {
        return new InterfaceC20309814Sf() { // from class: X.14Rb
            @Override // X.InterfaceC20309814Sf
            public final C1G5A LIZ(String str2) {
                return new C1G5A() { // from class: X.1G5j
                    public C1G5D LIZ;

                    @Override // X.C1G5A
                    public final C1G5A LIZ(long j, TimeUnit timeUnit) {
                        return this;
                    }

                    @Override // X.C1G5A
                    public final C1G5A LIZJ() {
                        this.LIZ = AbstractC2330871G5q.LIZ;
                        return this;
                    }

                    @Override // X.C1G5A
                    public final C1G5C LIZIZ() {
                        if (this.LIZ == null) {
                            C1A44 c1a44 = C1A45.LIZIZ;
                            C1G62 c1g62Current = c1a44.current();
                            if (c1g62Current == null) {
                                c1g62Current = c1a44.root();
                            }
                            C1G5C c1g5c = (C1G5C) c1g62Current.get();
                            if (c1g5c == null) {
                                c1g5c = C2330791G5i.LIZIZ;
                            }
                            this.LIZ = c1g5c.LIZ();
                        }
                        C1G5D c1g5d = this.LIZ;
                        if (c1g5d == null) {
                            C21741019w5.LIZ();
                            return C2330791G5i.LIZIZ;
                        }
                        return new C2330791G5i(c1g5d);
                    }

                    @Override // X.C1G5A
                    public final C1G5A LIZLLL(C1G62 c1g62) {
                        if (c1g62 == null) {
                            C21741019w5.LIZ();
                            return this;
                        }
                        this.LIZ = C2330891G5s.LIZ(c1g62).LIZ();
                        return this;
                    }
                };
            }
        };
    }
}
