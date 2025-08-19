package X;

import com.ss.android.ugc.aweme.privacy.service.PermissionUsageScene;

/* renamed from: X.1D9q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public interface InterfaceC2255471D9q {
    C1389520m9b getBarrageConfig(int i);

    String getBarrageMutualFriendsText();

    String getMobText(int i);

    String getPermissionDialogItemText();

    C1389520m9b getPrivacyButtonConfig(int i);

    String getSetSuccessMutualFriendsText(Integer num);

    String getSharePanelFriendsText(boolean z);

    String getSharePanelMateText(boolean z);

    String getTextForScene(PermissionUsageScene permissionUsageScene, C777270UUg c777270UUg, AbstractC2255141D8j abstractC2255141D8j);

    boolean needChangeMutualFollowText();

    boolean needHideSharePanelSubTitle(boolean z, Integer num);
}
