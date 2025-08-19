package X;

import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.CommonVisiblePermissionItemPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DAf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255621DAf implements InterfaceC2255701DAn {
    @Override // X.InterfaceC2255701DAn
    public final InterfaceC2255711DAo LIZ(final C1DAR permissionItemParams, final PermissionPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
        return new CommonVisiblePermissionItemPresenter(permissionItemParams, params) { // from class: X.1DAa
            public final C1DAC LJII;

            @Override // X.C1DAW
            public final C1DAJ LJIIIIZZ() {
                return this.LJII;
            }

            @Override // X.C1DAW
            public final void LJIIJJI() {
                super.LJIIJJI();
                C1300700jqL c1300700jqLLJI = LJI();
                if (c1300700jqLLJI != null) {
                    c1300700jqLLJI.Yk1(this.LIZIZ.LIZIZ.getValue());
                }
                LIZLLL();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(permissionItemParams, params);
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
                this.LJII = new C1DAC(permissionItemParams, params);
            }
        };
    }
}
