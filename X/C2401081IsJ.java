package X;

import androidx.fragment.app.Fragment;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.awemepaas_adapt.douyin.SettingsUiFlavorServiceImpl;
import com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IsJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2401081IsJ implements ISettingsUiFlavorService {
    public static final C2401081IsJ LIZIZ = new C2401081IsJ();
    public final /* synthetic */ ISettingsUiFlavorService LIZ = SettingsUiFlavorServiceImpl.LIZ();

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final void cachePushSettings(PushSettings pushSettings) {
        this.LIZ.cachePushSettings(pushSettings);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final void changeSettingProtocolNotificationSectionTitle(DmtTextView titleView) {
        Intrinsics.checkNotNullParameter(titleView, "titleView");
        this.LIZ.changeSettingProtocolNotificationSectionTitle(titleView);
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final boolean defaultNotificationRelatedRegistryShouldRegister() {
        return this.LIZ.defaultNotificationRelatedRegistryShouldRegister();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final boolean duoshanNotificationRelatedRegistryShouldRegister() {
        return this.LIZ.duoshanNotificationRelatedRegistryShouldRegister();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final Fragment generateNoticeSettingManagerFragment() {
        return this.LIZ.generateNoticeSettingManagerFragment();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final String getChatSectionTitle() {
        return this.LIZ.getChatSectionTitle();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final String getCloseFriendsMomentTitle() {
        return this.LIZ.getCloseFriendsMomentTitle();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final String getMuteOpenDouyinTitle() {
        return this.LIZ.getMuteOpenDouyinTitle();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final C1679050tga getPlayUiResource() {
        return this.LIZ.getPlayUiResource();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final int getVersionContentResId() {
        return this.LIZ.getVersionContentResId();
    }

    @Override // com.ss.android.ugc.aweme.awemepaas_adapt.service.ISettingsUiFlavorService
    public final void setCloseFriendsMomentUiStatus(CommonItemView itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ.setCloseFriendsMomentUiStatus(itemView);
    }
}
