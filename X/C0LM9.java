package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditActivity;

/* renamed from: X.0LM9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LM9 {
    public Context LIZ;

    public static void LIZ(Activity activity) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_add_pro");
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_profile", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.identityTags.SocialIdentityTagComponent", "com.ss.android.ugc.aweme.profile.panda.identityTags.SocialIdentityTagComponent", "editProfile", "(Landroid/app/Activity;)V", "0");
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("enter_from", "personal_homepage");
        c0vss.LIZ.putString("enter_method", "profile_edit_tag");
        c0vss.LIZ.putString("profile_edit_enter_method", "profile_edit_tag");
        c0vss.LIZ.putString("show_edit_flow", ProfileManager.VERSION);
        c0vss.LIZ.putBoolean("need_right_to_left_enter_anim", true);
        ProfileEditActivity.X3(activity, c0vss.LIZ);
        SharePrefCache.inst().getIsProfileBubbleShown().LIZLLL(Boolean.FALSE, false);
    }
}
