package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10C3, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10C3 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final String LIZ;

    public C10C3(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = enterFrom;
    }

    public final void LIZIZ(C941850aVY c941850aVY) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("banner_title", c941850aVY.c);
        eventMapBuilderNewBuilder.appendParam("banner_id", c941850aVY.e);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ);
        eventMapBuilderNewBuilder.appendParam("section_index", Integer.valueOf(c941850aVY.f));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("banner_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.common.mob.BannerMobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.common.mob.BannerMobHelper", "mobBannerShow", "(Lcom/ss/android/ugc/aweme/pad_impl/channel/common/data/bean/card/PadBannerData;Lcom/ss/android/ugc/aweme/pad_impl/channel/common/config/PadChannelPageKey;Lcom/ss/android/ugc/aweme/pad_impl/channel/common/config/PadChannelPageKey;)V", "0");
    }

    public final void LIZ(C941850aVY c941850aVY) {
        String str;
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZ);
        Integer numValueOf = null;
        if (c941850aVY != null) {
            str = c941850aVY.e;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("banner_id", str);
        if (c941850aVY != null) {
            str2 = c941850aVY.c;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("banner_title", str2);
        if (c941850aVY != null) {
            numValueOf = Integer.valueOf(c941850aVY.f);
        }
        eventMapBuilderNewBuilder.appendParam("section_index", numValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("banner_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.common.mob.BannerMobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.common.mob.BannerMobHelper", "mobBannerClick", "(Lcom/ss/android/ugc/aweme/pad_impl/channel/common/data/bean/card/PadBannerData;Lcom/ss/android/ugc/aweme/pad_impl/channel/common/config/PadChannelPageKey;Lcom/ss/android/ugc/aweme/pad_impl/channel/common/config/PadChannelPageKey;)V", "0");
    }
}
