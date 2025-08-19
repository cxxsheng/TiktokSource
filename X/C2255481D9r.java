package X;

import com.ss.android.ugc.aweme.privacy.service.PermissionUsageScene;
import com.ss.android.ugc.aweme.spi.PrivacyPermissionServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D9r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255481D9r implements InterfaceC2255471D9q {
    public static final C2255481D9r LIZIZ = new C2255481D9r();
    public final /* synthetic */ InterfaceC2255471D9q LIZ = PrivacyPermissionServiceImpl.LJJLIIIJJIZ().LJIILJJIL();

    @Override // X.InterfaceC2255471D9q
    public final C1389520m9b getBarrageConfig(int i) {
        return this.LIZ.getBarrageConfig(i);
    }

    @Override // X.InterfaceC2255471D9q
    public final String getBarrageMutualFriendsText() {
        return this.LIZ.getBarrageMutualFriendsText();
    }

    @Override // X.InterfaceC2255471D9q
    public final String getMobText(int i) {
        return this.LIZ.getMobText(i);
    }

    @Override // X.InterfaceC2255471D9q
    public final String getPermissionDialogItemText() {
        return this.LIZ.getPermissionDialogItemText();
    }

    @Override // X.InterfaceC2255471D9q
    public final C1389520m9b getPrivacyButtonConfig(int i) {
        return this.LIZ.getPrivacyButtonConfig(i);
    }

    @Override // X.InterfaceC2255471D9q
    public final String getSetSuccessMutualFriendsText(Integer num) {
        return this.LIZ.getSetSuccessMutualFriendsText(num);
    }

    @Override // X.InterfaceC2255471D9q
    public final String getSharePanelFriendsText(boolean z) {
        return this.LIZ.getSharePanelFriendsText(z);
    }

    @Override // X.InterfaceC2255471D9q
    public final String getSharePanelMateText(boolean z) {
        return this.LIZ.getSharePanelMateText(z);
    }

    @Override // X.InterfaceC2255471D9q
    public final String getTextForScene(PermissionUsageScene scene, C777270UUg permissionSource, AbstractC2255141D8j abstractC2255141D8j) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(permissionSource, "permissionSource");
        return this.LIZ.getTextForScene(scene, permissionSource, abstractC2255141D8j);
    }

    @Override // X.InterfaceC2255471D9q
    public final boolean needChangeMutualFollowText() {
        return this.LIZ.needChangeMutualFollowText();
    }

    @Override // X.InterfaceC2255471D9q
    public final boolean needHideSharePanelSubTitle(boolean z, Integer num) {
        return this.LIZ.needHideSharePanelSubTitle(z, num);
    }
}
