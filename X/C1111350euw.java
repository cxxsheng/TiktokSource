package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.share.PublishSuccessPopViewTrigger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0euw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1111350euw extends AbstractC1110790eu2 {
    public final String LJII;

    @Override // X.AbstractC1110330etI
    public final InterfaceC1110450etU LIZ() {
        return new InterfaceC1110450etU() { // from class: X.0evH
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

            @Override // X.InterfaceC1110450etU
            public final boolean LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig, C1110340etJ desktopInstallConfig) {
                String strCurrentShowTab;
                Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
                Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
                Intrinsics.checkNotNullParameter(desktopInstallConfig, "desktopInstallConfig");
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    strCurrentShowTab = bottomTabAbility.currentShowTab();
                } else {
                    strCurrentShowTab = null;
                }
                boolean zLLILL = FamiliarTabService.INSTANCE.baseService().LLILL();
                boolean z = !MomentService.INSTANCE.LJJIFFI();
                boolean zIsEmpty = PopViewManager.LJI(PublishSuccessPopViewTrigger.LIZ).isEmpty();
                String str = this.LIZ.LJII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("currentShowTab: ");
                sb.append(strCurrentShowTab);
                sb.append(", onFamiliarPage: ");
                sb.append(zLLILL);
                sb.append(", popViewNoNeedShow: ");
                sb.append(zIsEmpty);
                sb.append(", notInCloseFriend: ");
                sb.append(z);
                CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
                if ((Intrinsics.areEqual(strCurrentShowTab, "homepage_familiar") || zLLILL) && z && zIsEmpty) {
                    return true;
                }
                return false;
            }
        };
    }

    public C1111350euw() {
        super("homepage_familiar");
        this.LJII = "FamiliarSceneStrategyCo";
    }
}
