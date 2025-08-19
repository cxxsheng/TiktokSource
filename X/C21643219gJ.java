package X;

import com.ss.android.ugc.aweme.specact.activityButton.IActivityButtonResourceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19gJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21643219gJ implements IActivityButtonResourceManager {
    public final IActivityButtonResourceManager LIZ;

    @Override // com.ss.android.ugc.aweme.specact.activityButton.IActivityButtonResourceManager
    public final C21643319gK getCurActivityButtonSettings(String activityTag, String activityType) {
        Intrinsics.checkNotNullParameter(activityTag, "activityTag");
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        return this.LIZ.getCurActivityButtonSettings(activityTag, activityType);
    }

    @Override // com.ss.android.ugc.aweme.specact.activityButton.IActivityButtonResourceManager
    public final C1067860dmn getShouldShowButtonData(String activityTag, String activityType) {
        Intrinsics.checkNotNullParameter(activityTag, "activityTag");
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        return this.LIZ.getShouldShowButtonData(activityTag, activityType);
    }

    @Override // com.ss.android.ugc.aweme.specact.activityButton.IActivityButtonResourceManager
    public final void onSettingsCallback(C21643319gK[] c21643319gKArr) {
        this.LIZ.onSettingsCallback(c21643319gKArr);
    }

    @Override // com.ss.android.ugc.aweme.specact.activityButton.IActivityButtonResourceManager
    public final boolean shouldShowActivityButton(String activityTag, String activityType) {
        Intrinsics.checkNotNullParameter(activityTag, "activityTag");
        Intrinsics.checkNotNullParameter(activityType, "activityType");
        return this.LIZ.shouldShowActivityButton(activityTag, activityType);
    }

    @Override // com.ss.android.ugc.aweme.specact.activityButton.IActivityButtonResourceManager
    public final void storeClickedState(String activityId) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        this.LIZ.storeClickedState(activityId);
    }

    public C21643219gJ(IActivityButtonResourceManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LIZ = manager;
    }
}
