package X;

import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.annie.monitor.common.performance.Perf;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0obc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1483770obc implements InterfaceC1483780obd {
    public static final C1483770obc LIZIZ = new C1483770obc();
    public final /* synthetic */ InterfaceC1483780obd LIZ;

    @Override // X.InterfaceC1483780obd
    public final void LIZ(String str, String str2, String str3) {
        this.LIZ.LIZ(str, str2, str3);
    }

    @Override // X.InterfaceC1483780obd
    public final void LIZIZ() {
        this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC1483780obd
    public final void LIZJ(AnnieCard view, String url, String str, String str2) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ.LIZJ(view, url, str, str2);
    }

    @Override // X.InterfaceC1483780obd
    public final void LIZLLL(String str, String str2, String str3) {
        this.LIZ.LIZLLL(str, str2, str3);
    }

    @Override // X.InterfaceC1483780obd
    public final void LJ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ.LJ(url);
    }

    public C1483770obc() {
        InterfaceC1483780obd interfaceC1483780obd;
        if (AnnieConfigSettingKeys.PERFORMANCE_CONFIG.LIZ().LIZIZ()) {
            interfaceC1483780obd = Perf.LIZ;
        } else {
            interfaceC1483780obd = new InterfaceC1483780obd() { // from class: X.0obe
                @Override // X.InterfaceC1483780obd
                public final void LIZ(String str, String str2, String str3) {
                }

                @Override // X.InterfaceC1483780obd
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1483780obd
                public final void LIZJ(AnnieCard view, String url, String str, String str2) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(view, "view");
                }

                @Override // X.InterfaceC1483780obd
                public final void LIZLLL(String str, String str2, String str3) {
                }

                @Override // X.InterfaceC1483780obd
                public final void LJ(String url) {
                    Intrinsics.checkNotNullParameter(url, "url");
                }
            };
        }
        this.LIZ = interfaceC1483780obd;
    }
}
