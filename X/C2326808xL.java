package X;

import Y.AObjectS118S0300000_4;
import Y.AObjectS144S0100000_4;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feedliveshare.api.model.ScreenChangedEvent;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longvideo.LongVideoFeedViewHolder;
import com.ss.android.ugc.aweme.longvideo.modules.LongVideoFeedRootModule;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* renamed from: X.08xL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2326808xL implements InterfaceC1653590t1W {
    public final VideoViewHolderProducerParams a;
    public final LongVideoFeedViewHolder b;
    public final QUIManager c;
    public Aweme d;
    public AObjectS118S0300000_4 e;
    public VideoItemParams f;
    public final AObjectS144S0100000_4 g;

    @Override // X.InterfaceC1653590t1W
    public final void onDestroyView() {
    }

    @Override // X.InterfaceC1653590t1W
    public final View getView() {
        Context contextP = this.a.LIZLLL.getContextP();
        if (contextP != null) {
            this.c.init(new LongVideoFeedRootModule(), contextP);
        }
        return this.c.rootView();
    }

    @Override // X.InterfaceC1653590t1W
    public final void unBind() throws JSONException {
        C1025120cfr c1025120cfr;
        ALog.i("lv_feed_share_tag", "LongVideoFeedView: unbind");
        VideoItemParams videoItemParams = this.f;
        if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null) {
            ((FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr).get(FeedItemFragmentVM.class)).getDoAdaptation().removeObserver(this.g);
        }
        this.c.unbind(LongVideoFeedRootModule.class);
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // X.InterfaceC1653590t1W
    public final void LIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1653590t1W
    public final void LIZIZ(InterfaceC1659530tB6 context) {
        InterfaceC2230608hp interfaceC2230608hpLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        VideoItemParams videoItemParams = this.f;
        if (videoItemParams != null && (interfaceC2230608hpLIZ = C2297908sg.LIZ(videoItemParams)) != null) {
            interfaceC2230608hpLIZ.updateTextureViewVisible(true);
        }
    }

    public static void LJFF(VideoItemParams videoItemParams) {
        C2327008xN c2327008xN = new C2327008xN();
        C2326908xM c2326908xM = new C2326908xM();
        c2326908xM.LIZ = "click_progress_bar";
        HashMap<String, String> mapLJFF = C2379609Dz.LJFF(videoItemParams.getAweme());
        mapLJFF.put("enter_from", videoItemParams.getEventType());
        mapLJFF.put("is_landscape_status", String.valueOf(videoItemParams.isFeedLongVideoCardInLandscape ? 1 : 0));
        c2326908xM.LIZIZ = mapLJFF;
        c2327008xN.LIZ = c2326908xM;
        videoItemParams.mOSeekbarMobInfo = c2327008xN;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onScreenChangedEvent(ScreenChangedEvent event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = this.d;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, event.getAwemeId())) {
            this.b.LJJLJ();
        }
        AObjectS118S0300000_4 aObjectS118S0300000_4 = this.e;
        if (aObjectS118S0300000_4 != null) {
            aObjectS118S0300000_4.onChanged(event);
        }
    }

    @Override // X.InterfaceC1653590t1W
    public final void LIZLLL(InterfaceC1659530tB6 context, C1690660tzJ c1690660tzJ) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1653590t1W
    public final void LJ(InterfaceC1659530tB6 context, C1690660tzJ c1690660tzJ) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public C2326808xL(VideoViewHolderProducerParams vvhProducerParams, LongVideoFeedViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(vvhProducerParams, "vvhProducerParams");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.a = vvhProducerParams;
        this.b = viewHolder;
        this.c = new QUIManager();
        this.g = new AObjectS144S0100000_4(this, 173);
    }

    @Override // X.InterfaceC1653590t1W
    public final void LIZJ(InterfaceC1659530tB6 feedContext, Aweme aweme, VideoItemParams itemParams) {
        boolean zLIZLLL;
        VideoControl videoControl;
        VideoControl videoControl2;
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(itemParams, "itemParams");
        this.f = itemParams;
        EventBusWrapper.register(this);
        this.d = aweme;
        Aweme aweme2 = itemParams.getAweme();
        if (aweme2 != null && (videoControl2 = aweme2.getVideoControl()) != null) {
            videoControl2.showProgressBar = 0;
        }
        Aweme aweme3 = itemParams.getAweme();
        if (aweme3 != null && (videoControl = aweme3.getVideoControl()) != null) {
            videoControl.draftProgressBar = 0;
        }
        AwemeService.LJIJI().LLIIIZ(itemParams.getAweme());
        QUIManager qUIManager = this.c;
        InterfaceC2230608hp interfaceC2230608hpLIZ = C2297908sg.LIZ(itemParams);
        if (interfaceC2230608hpLIZ != null) {
            zLIZLLL = ((C202543146w) interfaceC2230608hpLIZ).LIZLLL();
        } else {
            zLIZLLL = true;
        }
        itemParams.isFeedLongVideoCardCanOperate = zLIZLLL;
        itemParams.isFeedLongVideoCardInLandscape = C2297908sg.LIZJ(feedContext);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongVideoFeedView: onBind aid = ");
        sb.append(aweme.getAid());
        sb.append(", canOperate = ");
        sb.append(itemParams.isFeedLongVideoCardCanOperate);
        sb.append(", isLandscape = ");
        sb.append(itemParams.isFeedLongVideoCardInLandscape);
        ALog.i("lv_feed_share_tag", StringBuilderCache.release(sb));
        LJFF(itemParams);
        qUIManager.bind(LongVideoFeedRootModule.class, itemParams);
        QLiveData<Integer> doAdaptation = ((FeedItemFragmentVM) ViewModelProviders.of(itemParams.feedItemFragment).get(FeedItemFragmentVM.class)).getDoAdaptation();
        C1025120cfr feedItemFragment = itemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        doAdaptation.observe(feedItemFragment, this.g);
        this.e = new AObjectS118S0300000_4(this, feedContext, itemParams, 3);
    }
}
