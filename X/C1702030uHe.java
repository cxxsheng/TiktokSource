package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uHe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1702030uHe {
    public static final C1702030uHe LIZ = new C1702030uHe();
    public static final Set<String> LIZIZ = new LinkedHashSet();

    public final void LIZ(C2Model c2Model, int i, List<? extends C2Model> list) {
        int iNextIndex;
        Intrinsics.checkNotNullParameter(list, "list");
        if (i >= 0 && list.size() >= i && c2Model != null) {
            if (i != 0) {
                List<? extends C2Model> listSubList = list.subList(0, i);
                ListIterator<? extends C2Model> listIterator = listSubList.listIterator(listSubList.size());
                while (listIterator.hasPrevious()) {
                    C2Model c2ModelPrevious = listIterator.previous();
                    if ((c2ModelPrevious instanceof MLChannelPlayableCardModel) || (c2ModelPrevious instanceof C1687080ttX)) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                iNextIndex = -1;
            } else {
                iNextIndex = -1;
            }
            int i2 = (i - iNextIndex) - 1;
            int iLIZ = PageLayoutSetting.LIZLLL().LIZ();
            if (iLIZ == -1) {
                if (i == 0) {
                    return;
                }
                if (i2 % 2 != 0) {
                    LIZIZ(this, 2, c2Model, i, i2);
                    return;
                } else {
                    if (i2 < PageLayoutSetting.LIZLLL().LJ()) {
                        LIZIZ(this, 3, c2Model, i, i2);
                        return;
                    }
                    return;
                }
            }
            if (iLIZ != 1 && iLIZ != 4) {
                if ((iLIZ == 0 || iLIZ == 3) && (c2Model instanceof MLChannelPlayableCardModel)) {
                    LIZIZ(this, 0, c2Model, i, i2);
                    return;
                }
                return;
            }
            if (i != 0) {
                LIZIZ(this, 1, c2Model, i, i2);
            }
        }
    }

    public static void LIZIZ(C1702030uHe c1702030uHe, int i, C2Model c2Model, int i2, int i3) {
        Aweme aweme;
        String str;
        c1702030uHe.getClass();
        String str2 = null;
        if (c2Model instanceof C1687080ttX) {
            aweme = ((C1687080ttX) c2Model).a;
        } else if (!(c2Model instanceof MLChannelPlayableCardModel)) {
            return;
        } else {
            aweme = ((MLChannelPlayableCardModel) c2Model).a;
        }
        if (aweme != null) {
            Set<String> set = LIZIZ;
            if (!CollectionsKt___CollectionsKt.contains(set, aweme.getAid())) {
                String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                set.add(aid);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, i);
                eventMapBuilderNewBuilder.appendParam("aid", aweme.getAid());
                eventMapBuilderNewBuilder.appendParam("position", i2);
                eventMapBuilderNewBuilder.appendParam("log_id", aweme.getRequestId());
                ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
                if (chanFeedVideoStruct == null || (str = chanFeedVideoStruct.type) == null) {
                    str = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                eventMapBuilderNewBuilder.appendParam("origin_card_type", str);
                eventMapBuilderNewBuilder.appendParam("trans_card_type", ProfileManager.VERSION);
                ChanFeedVideoStruct chanFeedVideoStruct2 = aweme.chanFeedVideo;
                if (chanFeedVideoStruct2 != null) {
                    str2 = chanFeedVideoStruct2.source;
                }
                eventMapBuilderNewBuilder.appendParam("video_source", str2);
                eventMapBuilderNewBuilder.appendParam("layout_strategy", PageLayoutSetting.LIZLLL().LIZ());
                eventMapBuilderNewBuilder.appendParam("small_card_cnt", i3);
                eventMapBuilderNewBuilder.appendParam("is_fixed", (Object) false);
                eventMapBuilderNewBuilder.appendParam("is_new_arch", Boolean.FALSE);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_layout_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.OldArchLayoutMonitor", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.OldArchLayoutMonitor", "sendEvent", "(ILcom/ss/android/ugc/aweme/o/c2feed/core/model/C2Model;IIZ)V", "0");
            }
        }
    }
}
