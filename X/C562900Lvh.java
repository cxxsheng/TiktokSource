package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Lvh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C562900Lvh {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(Boolean bool, String str) {
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_name", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        if (bool != null) {
            if (bool.booleanValue()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_red_dot", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_personal_collection_tab", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.adapter.CollectionCategoryMobHelper", "com.ss.android.ugc.aweme.profile.adapter.CollectionCategoryMobHelper", "mobShowTab", "(Ljava/lang/String;Ljava/lang/Boolean;)V", ProfileManager.VERSION);
    }
}
