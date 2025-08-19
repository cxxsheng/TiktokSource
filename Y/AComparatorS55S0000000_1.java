package Y;

import X.C030L;
import X.C1820150xMA;
import X.InterfaceC886103Ro;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.horizon.presenter.playcontrol.IBizPlayControllerRegistry;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.ies.ugc.aweme.photos.service.IPhotosDetailInterceptor;
import com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory;
import com.bytedance.locallife.aweme.groupon.container.impl.components.INearbyC2ComponentFactory;
import com.ss.android.ugc.aweme.bizmodule.c2feed.multitab.component.root.IGrouponFeedComponentFactory;
import com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask;
import com.ss.android.ugc.aweme.detail.arch.DetailBackExtension;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.familiar.friends_story.list.IStoryHolderFactory;
import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig;
import com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory;
import com.ss.android.ugc.aweme.feed.extend.FeedDecoupleService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.pause_mode.framework.service.IFeedPauseModeBizModule;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceConfig;
import com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.FeaturePanelBreathAnimationConf;
import com.ss.android.ugc.aweme.mate.guide.ISocialTipBannerProvider;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base.PadElementPacker;
import com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.privacy.permissionpanel.items.interceptor.IItemClickInterceptor;
import com.ss.android.ugc.aweme.tetris.IBaseComponentFactory;
import com.ss.android.ugc.aweme.xtab.newtab.component.factory.ILiveTabFeedChannelComponentFactory;
import java.util.Comparator;
import java.util.Map;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* loaded from: classes12.dex */
public class AComparatorS55S0000000_1 implements Comparator {
    public final int $t;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return compare$0(this, obj, obj2);
            case 1:
                return compare$1(this, obj, obj2);
            case 2:
                return compare$2(this, obj, obj2);
            case 3:
                return compare$3(this, obj, obj2);
            case 4:
                return compare$4(this, obj, obj2);
            case 5:
                return compare$5(this, obj, obj2);
            case 6:
                return compare$6(this, obj, obj2);
            case 7:
                return compare$7(this, obj, obj2);
            case 8:
                return compare$8(this, obj, obj2);
            case 9:
                return compare$9(this, obj, obj2);
            case 10:
                return compare$10(this, obj, obj2);
            case 11:
                return compare$11(this, obj, obj2);
            case 12:
                return compare$12(this, obj, obj2);
            case 13:
                return compare$13(this, obj, obj2);
            case 14:
                return compare$14(this, obj, obj2);
            case 15:
                return compare$15(this, obj, obj2);
            case 16:
                return compare$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return compare$17(this, obj, obj2);
            case 18:
                return compare$18(this, obj, obj2);
            case 19:
                return compare$19(this, obj, obj2);
            case 20:
                return compare$20(this, obj, obj2);
            case 21:
                return compare$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return compare$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return compare$23(this, obj, obj2);
            case 24:
                return compare$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return compare$25(this, obj, obj2);
            case 26:
                return compare$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return compare$27(this, obj, obj2);
            case 28:
                return compare$28(this, obj, obj2);
            case 29:
                return compare$29(this, obj, obj2);
            case 30:
                return compare$30(this, obj, obj2);
            case 31:
                return compare$31(this, obj, obj2);
            case 32:
                return compare$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return compare$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return compare$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return compare$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return compare$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return compare$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return compare$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return compare$39(this, obj, obj2);
            case 40:
                return compare$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return compare$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return compare$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return compare$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return compare$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return compare$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return compare$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return compare$47(this, obj, obj2);
            case 48:
                return compare$48(this, obj, obj2);
            default:
                return 0;
        }
    }

    public AComparatorS55S0000000_1(int i) {
        this.$t = i;
    }

    public static final int compare$1(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((IStoryHolderFactory) obj2).getPriority()), Integer.valueOf(((IStoryHolderFactory) obj).getPriority()));
    }

    public static final int compare$10(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((IC2LaunchPreloadTask) obj).priority()), Integer.valueOf(((IC2LaunchPreloadTask) obj2).priority()));
    }

    public static final int compare$12(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((TextExtraStruct) obj).getStart()), Integer.valueOf(((TextExtraStruct) obj2).getStart()));
    }

    public static final int compare$13(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((DetailBackExtension) obj).getId(), ((DetailBackExtension) obj2).getId());
    }

    public static final int compare$14(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((IDetailComponentFactory) obj).getId(), ((IDetailComponentFactory) obj2).getId());
    }

    public static final int compare$16(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((FeedTypeConfig) obj).LIZ), Integer.valueOf(((FeedTypeConfig) obj2).LIZ));
    }

    public static final int compare$18(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((FeedDecoupleService) obj2).priority()), Integer.valueOf(((FeedDecoupleService) obj).priority()));
    }

    public static final int compare$19(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((FeedDecoupleService) obj2).priority()), Integer.valueOf(((FeedDecoupleService) obj).priority()));
    }

    public static final int compare$2(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(-((IBizPlayControllerRegistry) obj).getPriority()), Integer.valueOf(-((IBizPlayControllerRegistry) obj2).getPriority()));
    }

    public static final int compare$20(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((IFeedPauseModeBizModule) obj).position(), ((IFeedPauseModeBizModule) obj2).position());
    }

    public static final int compare$21(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((SequenceConfig) obj2).getPackOrder()), Integer.valueOf(((SequenceConfig) obj).getPackOrder()));
    }

    public static final int compare$22(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((IFeedExt) obj).getId(), ((IFeedExt) obj2).getId());
    }

    public static final int compare$23(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((IFeedExt) obj).getId(), ((IFeedExt) obj2).getId());
    }

    public static final int compare$24(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((IFeedExt) obj).getId(), ((IFeedExt) obj2).getId());
    }

    public static final int compare$27(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((PadElementPacker) obj).getPriority()), Integer.valueOf(((PadElementPacker) obj2).getPriority()));
    }

    public static final int compare$28(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ElementPacker) obj).getPriority()), Integer.valueOf(((ElementPacker) obj2).getPriority()));
    }

    public static final int compare$29(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((Aweme) obj).getSeriesCurrentEpisode()), Long.valueOf(((Aweme) obj2).getSeriesCurrentEpisode()));
    }

    public static final int compare$30(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((IItemClickInterceptor) obj).getPriority()), Integer.valueOf(((IItemClickInterceptor) obj2).getPriority()));
    }

    public static final int compare$31(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((TextExtraStruct) obj).getStart()), Integer.valueOf(((TextExtraStruct) obj2).getStart()));
    }

    public static final int compare$32(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((TextExtraStruct) obj).getStart()), Integer.valueOf(((TextExtraStruct) obj2).getStart()));
    }

    public static final int compare$33(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((TextExtraStruct) obj).getStart()), Integer.valueOf(((TextExtraStruct) obj2).getStart()));
    }

    public static final int compare$34(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((TextExtraStruct) obj).getStart()), Integer.valueOf(((TextExtraStruct) obj2).getStart()));
    }

    public static final int compare$35(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((TextExtraStruct) obj).getStart()), Integer.valueOf(((TextExtraStruct) obj2).getStart()));
    }

    public static final int compare$36(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((TextExtraStruct) obj).getStart()), Integer.valueOf(((TextExtraStruct) obj2).getStart()));
    }

    public static final int compare$37(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((TextExtraStruct) obj).getStart()), Integer.valueOf(((TextExtraStruct) obj2).getStart()));
    }

    public static final int compare$38(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((TextExtraStruct) obj).getStart()), Integer.valueOf(((TextExtraStruct) obj2).getStart()));
    }

    public static final int compare$39(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((IBaseComponentFactory) obj).order()), Integer.valueOf(((IBaseComponentFactory) obj2).order()));
    }

    public static final int compare$4(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(-((IEPVideoResolution) obj).ordinal()), Integer.valueOf(-((IEPVideoResolution) obj2).ordinal()));
    }

    public static final int compare$40(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((TextExtraStruct) obj).getStart()), Integer.valueOf(((TextExtraStruct) obj2).getStart()));
    }

    public static final int compare$41(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ILiveTabFeedChannelComponentFactory) obj).priority()), Integer.valueOf(((ILiveTabFeedChannelComponentFactory) obj2).priority()));
    }

    public static final int compare$42(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((IGrouponFeedComponentFactory) obj).getId(), ((IGrouponFeedComponentFactory) obj2).getId());
    }

    public static final int compare$43(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((IGrouponFeedComponentFactory) obj).priority()), Integer.valueOf(((IGrouponFeedComponentFactory) obj2).priority()));
    }

    public static final int compare$44(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Float.valueOf(((PointF) obj).y), Float.valueOf(((PointF) obj2).y));
    }

    public static final int compare$45(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((InterfaceC886103Ro) obj).getModifyTime()), Long.valueOf(((InterfaceC886103Ro) obj2).getModifyTime()));
    }

    public static final int compare$46(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((InterfaceC886103Ro) obj).getModifyTime()), Long.valueOf(((InterfaceC886103Ro) obj2).getModifyTime()));
    }

    public static final int compare$47(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((IGuessLikeFeedComponentFactory) obj).getId(), ((IGuessLikeFeedComponentFactory) obj2).getId());
    }

    public static final int compare$48(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((IGuessLikeFeedComponentFactory) obj).priority()), Integer.valueOf(((IGuessLikeFeedComponentFactory) obj2).priority()));
    }

    public static final int compare$5(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(-((IEPVideoResolution) obj).ordinal()), Integer.valueOf(-((IEPVideoResolution) obj2).ordinal()));
    }

    public static final int compare$7(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(((INearbyC2ComponentFactory) obj).getId(), ((INearbyC2ComponentFactory) obj2).getId());
    }

    public static final int compare$8(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((INearbyC2ComponentFactory) obj).priority()), Integer.valueOf(((INearbyC2ComponentFactory) obj2).priority()));
    }

    public static final int compare$0(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        Pair pair = (Pair) obj;
        Pair pair2 = (Pair) obj2;
        return (((Number) pair.getSecond()).intValue() - ((Number) pair.getFirst()).intValue()) - (((Number) pair2.getSecond()).intValue() - ((Number) pair2.getFirst()).intValue());
    }

    public static final int compare$11(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        Integer num = (Integer) ((Aweme) obj2).getOtherParam("has_read_content");
        Integer num2 = 0;
        if (num == null) {
            num = num2;
        }
        Integer num3 = (Integer) ((Aweme) obj).getOtherParam("has_read_content");
        if (num3 != null) {
            num2 = num3;
        }
        return ComparisonsKt__ComparisonsKt.compareValues(num, num2);
    }

    public static final int compare$15(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        RectF rectF = (RectF) obj;
        RectF rectF2 = (RectF) obj2;
        return ComparisonsKt__ComparisonsKt.compareValues(Float.valueOf(rectF.width() * rectF.height()), Float.valueOf(rectF2.width() * rectF2.height()));
    }

    public static final int compare$17(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((IFeedAvatarEntranceFactory) obj2).LJFF().getPriority()), Integer.valueOf(((IFeedAvatarEntranceFactory) obj).LJFF().getPriority()));
    }

    public static final int compare$25(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        float fFloatValue;
        Float fLIZIZ = ((FeaturePanelBreathAnimationConf) obj).LIZIZ();
        float fFloatValue2 = Float.MAX_VALUE;
        if (fLIZIZ != null) {
            fFloatValue = fLIZIZ.floatValue();
        } else {
            fFloatValue = Float.MAX_VALUE;
        }
        Float fValueOf = Float.valueOf(fFloatValue);
        Float fLIZIZ2 = ((FeaturePanelBreathAnimationConf) obj2).LIZIZ();
        if (fLIZIZ2 != null) {
            fFloatValue2 = fLIZIZ2.floatValue();
        }
        return ComparisonsKt__ComparisonsKt.compareValues(fValueOf, Float.valueOf(fFloatValue2));
    }

    public static final int compare$26(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((ISocialTipBannerProvider) obj).getPriority().ordinal()), Integer.valueOf(((ISocialTipBannerProvider) obj2).getPriority().ordinal()));
    }

    public static final int compare$3(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C1820150xMA) ((Map.Entry) obj).getValue()).LIZJ()), Integer.valueOf(((C1820150xMA) ((Map.Entry) obj2).getValue()).LIZJ()));
    }

    public static final int compare$6(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((IPhotosDetailInterceptor) obj).priority().getValue()), Integer.valueOf(((IPhotosDetailInterceptor) obj2).priority().getValue()));
    }

    public static final int compare$9(AComparatorS55S0000000_1 aComparatorS55S0000000_1, Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((C030L) ((Map.Entry) obj2).getKey()).LIZIZ), Integer.valueOf(((C030L) ((Map.Entry) obj).getKey()).LIZIZ));
    }
}
