package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0etR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110420etR extends AbstractC1110330etI {
    public C1110420etR() {
        super("empty");
    }

    @Override // X.AbstractC1110330etI
    public final InterfaceC1110450etU LIZ() {
        return new InterfaceC1110450etU() { // from class: X.0eto
            @Override // X.InterfaceC1110450etU
            public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                return false;
            }

            @Override // X.InterfaceC1110450etU
            public final void LJ(DesktopRequestData desktopRequestData) {
                Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
            }

            @Override // X.InterfaceC1110450etU
            public final boolean LJFF(DesktopRequestData desktopRequestData, C1110340etJ desktopInstallConfig) {
                Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                return false;
            }

            @Override // X.InterfaceC1110450etU
            public final void LIZIZ(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                C1110660etp.LIZ(c1110350etK, c1110520etb, c1110340etJ);
            }

            @Override // X.InterfaceC1110450etU
            public final View LIZJ(Context context, C1110350etK c1110350etK, C1110610etk c1110610etk) {
                C1110660etp.LIZJ(context, c1110350etK);
                return null;
            }

            @Override // X.InterfaceC1110450etU
            public final boolean LIZLLL(C1110350etK c1110350etK, C1110520etb c1110520etb, C1110340etJ c1110340etJ) {
                C1110660etp.LIZIZ(c1110350etK, c1110520etb, c1110340etJ);
                return false;
            }
        };
    }

    @Override // X.AbstractC1110330etI
    public final Object LIZIZ(DesktopRequestData desktopRequestData, Continuation<? super SceneStrategyData> continuation) {
        return new SceneStrategyData();
    }
}
