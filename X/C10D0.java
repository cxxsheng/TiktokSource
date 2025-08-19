package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.10D0, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10D0 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_pad_kids");
        if (z) {
            str = "auto";
        } else {
            str = "click";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("kid_age_chosen_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.mob.PadMobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.mob.PadMobHelper", "mobKidAgeChosenPopupShow", "(Z)V", "0");
    }

    public static void LIZIZ(boolean z) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_pad_kids");
        if (z) {
            str = "auto_show";
        } else {
            str = "manual_click";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("skylight_open", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.mob.PadMobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.child.skylight.mob.PadMobHelper", "mobSkylightOpen", "(Z)V", "0");
    }
}
