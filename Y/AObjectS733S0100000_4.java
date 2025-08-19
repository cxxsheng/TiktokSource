package Y;

import X.C1231970i3U;
import X.C21621719cq;
import X.InterfaceC1964307fy;
import X.InterfaceC1992507kW;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.collection.FeedCollectPresenterV2;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayTimeEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class AObjectS733S0100000_4 implements Function2 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS733S0100000_4(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public AObjectS733S0100000_4(VideoPlayTimeEvent videoPlayTimeEvent, int i) {
        this.$t = i;
        if (1 - i != 0) {
            this.l0 = videoPlayTimeEvent;
        } else {
            this.l0 = videoPlayTimeEvent;
        }
    }

    public static final Object invoke$1(AObjectS733S0100000_4 aObjectS733S0100000_4, Object obj, Object obj2) {
        ((VideoPlayTimeEvent) aObjectS733S0100000_4.l0).LIZLLL((String) obj, (String) obj2);
        return null;
    }

    public static final Object invoke$5(AObjectS733S0100000_4 aObjectS733S0100000_4, Object obj, Object obj2) {
        ((EventJsonBuilder) aObjectS733S0100000_4.l0).addValuePair((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS733S0100000_4 aObjectS733S0100000_4, Object obj, Object obj2) {
        ((EventJsonBuilder) aObjectS733S0100000_4.l0).addValuePair((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS733S0100000_4 aObjectS733S0100000_4, Object obj, Object obj2) {
        ((Number) obj).intValue();
        Function1 handle = (Function1) obj2;
        Intrinsics.checkNotNullParameter(handle, "handle");
        Context context = ((FeedCollectPresenterV2) aObjectS733S0100000_4.l0).getView().getContext();
        if (context != null) {
            handle.invoke(context);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$10(AObjectS733S0100000_4 aObjectS733S0100000_4, Object obj, Object obj2) {
        DmtToast.makeNegativeToast((Context) aObjectS733S0100000_4.l0, ((Integer) obj2).intValue()).show();
        return null;
    }

    public static final Object invoke$11(AObjectS733S0100000_4 aObjectS733S0100000_4, Object obj, Object obj2) {
        DmtToast.makeNegativeToast((Context) aObjectS733S0100000_4.l0, ((Integer) obj2).intValue()).show();
        return null;
    }

    public static final Object invoke$12(AObjectS733S0100000_4 aObjectS733S0100000_4, Object obj, Object obj2) {
        DmtToast.makeNegativeToast((Context) aObjectS733S0100000_4.l0, ((Integer) obj2).intValue()).show();
        return null;
    }

    public static final Object invoke$3(AObjectS733S0100000_4 aObjectS733S0100000_4, Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        if (!TextUtils.isEmpty(str2) && !TextUtils.equals(str2, "null")) {
            ((FollowUserEvent) aObjectS733S0100000_4.l0).LIZLLL(str, str2);
            return null;
        }
        return null;
    }

    public static final Object invoke$4(AObjectS733S0100000_4 aObjectS733S0100000_4, Object obj, Object obj2) {
        Aweme aweme = (Aweme) obj2;
        C1231970i3U c1231970i3U = (C1231970i3U) aObjectS733S0100000_4.l0;
        if (aweme != null) {
            InterfaceC1964307fy interfaceC1964307fy = c1231970i3U.mDeleteItemListener;
            if (interfaceC1964307fy != null && interfaceC1964307fy.PU(aweme)) {
                c1231970i3U.onPageSelected();
                return null;
            }
            return null;
        }
        c1231970i3U.getClass();
        return null;
    }

    public static final Object invoke$7(AObjectS733S0100000_4 aObjectS733S0100000_4, Object obj, Object obj2) {
        VideoPlayTimeEvent videoPlayTimeEvent = (VideoPlayTimeEvent) aObjectS733S0100000_4.l0;
        videoPlayTimeEvent.getClass();
        videoPlayTimeEvent.LJ((String) obj, (String) obj2, InterfaceC1992507kW.LIZ);
        return videoPlayTimeEvent;
    }

    public static final Object invoke$8(AObjectS733S0100000_4 aObjectS733S0100000_4, Object obj, Object obj2) {
        DmtToast.makeNegativeToast((Context) aObjectS733S0100000_4.l0, ((Integer) obj2).intValue()).show();
        return null;
    }

    public static final Object invoke$9(AObjectS733S0100000_4 aObjectS733S0100000_4, Object obj, Object obj2) {
        DmtToast.makeNegativeToast((Context) aObjectS733S0100000_4.l0, ((Integer) obj2).intValue()).show();
        return null;
    }

    public static final Object invoke$2(AObjectS733S0100000_4 aObjectS733S0100000_4, Object obj, Object obj2) {
        Aweme aweme = (Aweme) obj2;
        if (((Boolean) obj).booleanValue()) {
            ((BaseListFragmentPanel) aObjectS733S0100000_4.l0).onItemDeleteSuccess(aweme.getAid(), null);
        } else {
            IFeedViewHolder curViewHolder = ((BaseListFragmentPanel) aObjectS733S0100000_4.l0).getCurViewHolder();
            if (C21621719cq.LJJ(curViewHolder) && TextUtils.equals(aweme.getAid(), curViewHolder.getWrappedOriginalAweme().getAid())) {
                curViewHolder.bindStoryList(aweme, ((BaseListFragmentPanel) aObjectS733S0100000_4.l0).mViewPager.getCurrentItem());
                IFeedViewHolder currentViewHolder = curViewHolder.getCurrentViewHolder();
                if (currentViewHolder != null && !((BaseListFragmentPanel) aObjectS733S0100000_4.l0).basePanelProxy.LJIILJJIL(currentViewHolder)) {
                    ((BaseListFragmentPanel) aObjectS733S0100000_4.l0).pauseCurrentPlayerWithListener();
                    ((BaseListFragmentPanel) aObjectS733S0100000_4.l0).tryPlay(currentViewHolder.getOriginalAweme(), true, curViewHolder);
                    return null;
                }
            }
        }
        return null;
    }
}
