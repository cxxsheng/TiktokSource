package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0XJG, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XJG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C10CJ c10cj, C10CJ c10cj2, String str, EventMapBuilder eventMapBuilder, String str2, int i) {
        if ((i & 32) != 0) {
            str2 = null;
        }
        eventMapBuilder.appendParam("enter_from", C10CL.LIZ(c10cj, c10cj2));
        if (str2 != null) {
            eventMapBuilder.appendParam("sub_tab_type", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.child.mob.PadChildrenDataMobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.child.mob.PadChildrenDataMobHelper", "mobKidChannelEvent", "(Lcom/ss/android/ugc/aweme/pad_impl/channel/common/config/PadChannelPageKey;Lcom/ss/android/ugc/aweme/pad_impl/channel/common/config/PadChannelPageKey;Ljava/lang/String;Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
