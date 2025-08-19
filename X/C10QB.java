package X;

import android.content.Context;
import android.widget.TextView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.flavor.DefaultProfileFlavorService;
import com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10QB, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10QB implements IProfileFlavorService {
    public static final C10QB LIZIZ = new C10QB();
    public final /* synthetic */ IProfileFlavorService LIZ = DefaultProfileFlavorService.LIZ();

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final void adaptProfileActionBtnStyle(Context context, TextView textView) {
        this.LIZ.adaptProfileActionBtnStyle(context, textView);
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final int getAvatarPermissionDialogDescResId() {
        return this.LIZ.getAvatarPermissionDialogDescResId();
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final String getEnterAwemeText() {
        return this.LIZ.getEnterAwemeText();
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final int getFollowFrom() {
        return this.LIZ.getFollowFrom();
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final int getFollowPreFrom(C19348710g6 userProfileData) {
        Intrinsics.checkNotNullParameter(userProfileData, "userProfileData");
        return this.LIZ.getFollowPreFrom(userProfileData);
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final boolean isCurrentAppCallOnAdapted() {
        return this.LIZ.isCurrentAppCallOnAdapted();
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final boolean isEditPageOfficialCertificationEnable() {
        return this.LIZ.isEditPageOfficialCertificationEnable();
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final boolean isEnterpriseVerified(User user) {
        return this.LIZ.isEnterpriseVerified(user);
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final void setBirthdayPageTitle(TextView textView) {
        this.LIZ.setBirthdayPageTitle(textView);
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final void setConfirmTextColor(Context context, TextView textView) {
        this.LIZ.setConfirmTextColor(context, textView);
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final void setNewUserEditPageTitle(TextView textView) {
        this.LIZ.setNewUserEditPageTitle(textView);
    }

    @Override // com.ss.android.ugc.aweme.service.flavor.IProfileFlavorService
    public final void updateProfileActionBtnStyle(TextView textView, boolean z) {
        this.LIZ.updateProfileActionBtnStyle(textView, z);
    }
}
