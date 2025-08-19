package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.ui.ProfileSetSchoolFragment;

/* renamed from: X.0kYm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1328250kYm implements InterfaceC1328270kYo {
    public final /* synthetic */ ProfileSetSchoolFragment LIZ;

    public C1328250kYm(ProfileSetSchoolFragment profileSetSchoolFragment) {
        this.LIZ = profileSetSchoolFragment;
    }

    public final void LIZ(int i) {
        ProfileSetSchoolFragment profileSetSchoolFragment = this.LIZ;
        profileSetSchoolFragment.mNewShowRange = i;
        profileSetSchoolFragment.setText(profileSetSchoolFragment.mShowRangeText, profileSetSchoolFragment.getShowRangeString(i));
        this.LIZ.updateSaveState();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("to_status", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_university_show_range", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.statistics.ProfileStatistics", "com.ss.android.ugc.aweme.profile.statistics.ProfileStatistics", "mobClickSchoolVisibilityButton", "(I)V", ProfileManager.VERSION);
    }
}
