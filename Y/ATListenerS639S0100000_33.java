package Y;

import X.C0YXE;
import X.C1240980iI1;
import X.C1685160tqR;
import X.C19818112Zc;
import X.C2337208z1;
import X.C2337708z6;
import X.InterfaceC1658360t9D;
import X.InterfaceC1660710tD0;
import X.InterfaceC1661250tDs;
import android.graphics.Point;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.EventHandlePresenter;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.control.speed.presenter.FeedLongPressFastSpeedPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder.LynxItemViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder.SlidesDetailPhotoItemViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder.SlidesDetailVideoItemViewHolder;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.MonitorScrollFrameLayout;
import com.ss.android.ugc.aweme.feed.ui.seekbar.CustomizedUISeekBar;
import com.ss.android.ugc.aweme.horizon.holder.lynx.HorizonLynxViewHolder;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.PlayableVideoCardHolder;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.seekbar.PlayableCardExpendSeekBarPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.gesture.GesturePresenter;
import com.ss.android.ugc.aweme.ml.video.channel.smallwindow.presenter.MLChannelSmallWindowClosePresenter;
import com.ss.android.ugc.aweme.playlet.uimodule.presenter.PlayletInnerStickyBottomPresenter;
import com.ss.android.ugc.aweme.rewarded_ad.draw.v3.DrawRewardDelegateV3;
import com.ss.android.ugc.aweme.seekbar.FeedPauseModeThumbPresenter;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class ATListenerS639S0100000_33 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            case 5:
                return onTouch$5(this, view, motionEvent);
            case 6:
                return onTouch$6(this, view, motionEvent);
            case 7:
                return onTouch$7(this, view, motionEvent);
            case 8:
                return onTouch$8(this, view, motionEvent);
            case 9:
                return onTouch$9(this, view, motionEvent);
            case 10:
                return onTouch$10(this, view, motionEvent);
            case 11:
                return onTouch$11(this, view, motionEvent);
            case 12:
                return onTouch$12(this, view, motionEvent);
            case 13:
                return onTouch$13(this, view, motionEvent);
            case 14:
                return onTouch$14(this, view, motionEvent);
            case 15:
                return onTouch$15(this, view, motionEvent);
            case 16:
                return onTouch$16(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS639S0100000_33(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$3(ATListenerS639S0100000_33 aTListenerS639S0100000_33, View view, MotionEvent motionEvent) {
        InterfaceC1661250tDs interfaceC1661250tDs = ((LynxItemViewHolder) aTListenerS639S0100000_33.l0).e.LJ;
        if (interfaceC1661250tDs != null) {
            interfaceC1661250tDs.onTouchEvent(motionEvent);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$5(ATListenerS639S0100000_33 aTListenerS639S0100000_33, View view, MotionEvent motionEvent) {
        InterfaceC1661250tDs interfaceC1661250tDs = ((SlidesDetailVideoItemViewHolder) aTListenerS639S0100000_33.l0).e.LJ;
        if (interfaceC1661250tDs != null) {
            interfaceC1661250tDs.onTouchEvent(motionEvent);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$7(ATListenerS639S0100000_33 aTListenerS639S0100000_33, View view, MotionEvent motionEvent) {
        InterfaceC1660710tD0 interfaceC1660710tD0 = ((HorizonLynxViewHolder) aTListenerS639S0100000_33.l0).k.LJIILIIL;
        if (interfaceC1660710tD0 != null) {
            interfaceC1660710tD0.onTouchEvent(motionEvent);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$8(ATListenerS639S0100000_33 aTListenerS639S0100000_33, View view, MotionEvent motionEvent) {
        ((IMStoryVideoFeedViewHolder) aTListenerS639S0100000_33.l0).LJJIJIIJI().onTouchEvent(motionEvent);
        return true;
    }

    public static final boolean onTouch$9(ATListenerS639S0100000_33 aTListenerS639S0100000_33, View view, MotionEvent motionEvent) {
        PlayableVideoCardHolder playableVideoCardHolder = (PlayableVideoCardHolder) aTListenerS639S0100000_33.l0;
        Intrinsics.checkNotNull(motionEvent);
        playableVideoCardHolder.t2(motionEvent);
        return false;
    }

    public static final boolean onTouch$12(ATListenerS639S0100000_33 aTListenerS639S0100000_33, View view, MotionEvent motionEvent) {
        C1685160tqR c1685160tqR = (C1685160tqR) ((MLChannelSmallWindowClosePresenter) aTListenerS639S0100000_33.l0).j.getValue();
        if (c1685160tqR != null) {
            Intrinsics.checkNotNull(motionEvent);
            c1685160tqR.Zk1(motionEvent);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$14(ATListenerS639S0100000_33 aTListenerS639S0100000_33, View view, MotionEvent motionEvent) {
        FrameLayout frameLayout = ((PlayletInnerStickyBottomPresenter) aTListenerS639S0100000_33.l0).d;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playletBottomContainer");
            frameLayout = null;
        }
        return frameLayout.dispatchTouchEvent(motionEvent);
    }

    public static final boolean onTouch$11(ATListenerS639S0100000_33 aTListenerS639S0100000_33, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            ((Point) ((GesturePresenter) aTListenerS639S0100000_33.l0).a.getValue()).x = (int) motionEvent.getRawX();
            ((Point) ((GesturePresenter) aTListenerS639S0100000_33.l0).a.getValue()).y = (int) motionEvent.getRawY();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$6(ATListenerS639S0100000_33 aTListenerS639S0100000_33, View view, MotionEvent motionEvent) {
        if (((MonitorScrollFrameLayout) aTListenerS639S0100000_33.l0).getDisablePinch()) {
            return false;
        }
        View.OnTouchListener pinchListener = ((MonitorScrollFrameLayout) aTListenerS639S0100000_33.l0).getPinchListener();
        if (pinchListener != null) {
            pinchListener.onTouch(view, motionEvent);
        }
        View.OnTouchListener slidesGalleryListener = ((MonitorScrollFrameLayout) aTListenerS639S0100000_33.l0).getSlidesGalleryListener();
        if (slidesGalleryListener != null) {
            slidesGalleryListener.onTouch(view, motionEvent);
        }
        return ((MonitorScrollFrameLayout) aTListenerS639S0100000_33.l0).h;
    }

    public static final boolean onTouch$1(ATListenerS639S0100000_33 aTListenerS639S0100000_33, View view, MotionEvent motionEvent) {
        InterfaceC1658360t9D interfaceC1658360t9D;
        String aid;
        EventHandlePresenter eventHandlePresenter = (EventHandlePresenter) aTListenerS639S0100000_33.l0;
        IPinchViewModel iPinchViewModel = eventHandlePresenter.q;
        if (iPinchViewModel != null) {
            Aweme aweme = eventHandlePresenter.k.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (iPinchViewModel.Su(aid)) {
                return false;
            }
        }
        if (((EventHandlePresenter) aTListenerS639S0100000_33.l0).k.LIZIZ().LJJJJLL && (interfaceC1658360t9D = ((EventHandlePresenter) aTListenerS639S0100000_33.l0).r) != null) {
            Intrinsics.checkNotNull(motionEvent);
            interfaceC1658360t9D.as(motionEvent);
        }
        InterfaceC1660710tD0 interfaceC1660710tD0 = ((EventHandlePresenter) aTListenerS639S0100000_33.l0).k.LJIILIIL;
        if (interfaceC1660710tD0 != null) {
            interfaceC1660710tD0.onTouchEvent(motionEvent);
        }
        return false;
    }

    public static final boolean onTouch$15(ATListenerS639S0100000_33 aTListenerS639S0100000_33, View view, MotionEvent motionEvent) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (motionEvent.getAction() == 0) {
            float fDip2Px = UIUtils.dip2Px(((DrawRewardDelegateV3) aTListenerS639S0100000_33.l0).a, 48.0f);
            int width = view.getWidth();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float f = width;
            if (x >= f - fDip2Px && x <= f && y >= 0.0f && y <= fDip2Px) {
                DrawRewardDelegateV3 drawRewardDelegateV3 = (DrawRewardDelegateV3) aTListenerS639S0100000_33.l0;
                drawRewardDelegateV3.getClass();
                IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                Aweme aweme = drawRewardDelegateV3.A;
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "otherclick", null);
                c19818112ZcLJ.LIZLLL("draw_icon_click", "refer");
                c19818112ZcLJ.LIZJ(1, "is_main");
                c19818112ZcLJ.LJIIIZ();
                return false;
            }
            return false;
        }
        return false;
    }

    public static final boolean onTouch$16(ATListenerS639S0100000_33 aTListenerS639S0100000_33, View view, MotionEvent motionEvent) {
        float y;
        RecyclerView recyclerView;
        FeedPauseModeThumbPresenter feedPauseModeThumbPresenter = (FeedPauseModeThumbPresenter) aTListenerS639S0100000_33.l0;
        if (feedPauseModeThumbPresenter.LJIILJJIL == 1 && (recyclerView = feedPauseModeThumbPresenter.LJII) != null) {
            recyclerView.isShown();
        }
        CustomizedUISeekBar customizedUISeekBar = ((FeedPauseModeThumbPresenter) aTListenerS639S0100000_33.l0).LJFF;
        if (customizedUISeekBar != null) {
            y = customizedUISeekBar.getY();
        } else {
            y = 0.0f;
        }
        float rawY = motionEvent.getRawY();
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        if (rawY <= y - eCDensityUtil.getDp(36) && motionEvent.getRawY() >= y - eCDensityUtil.getDp(48)) {
            RecyclerView recyclerView2 = ((FeedPauseModeThumbPresenter) aTListenerS639S0100000_33.l0).LJII;
            if (recyclerView2 != null) {
                recyclerView2.dispatchTouchEvent(motionEvent);
            }
            return true;
        }
        return false;
    }

    public static final boolean onTouch$2(ATListenerS639S0100000_33 aTListenerS639S0100000_33, View view, MotionEvent motionEvent) {
        String aid;
        Aweme aweme;
        FeedLongPressFastSpeedPresenter feedLongPressFastSpeedPresenter = (FeedLongPressFastSpeedPresenter) aTListenerS639S0100000_33.l0;
        if (feedLongPressFastSpeedPresenter.D != null) {
            C1240980iI1 c1240980iI1 = C1240980iI1.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fastSpeedListener-");
            sb.append(((FeedLongPressFastSpeedPresenter) aTListenerS639S0100000_33.l0).videoItemParams.getEventType());
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("outerTriggerConfig not null. ");
            sb2.append(motionEvent.getActionMasked());
            sb2.append(", ");
            VideoItemParams videoItemParams = ((FeedLongPressFastSpeedPresenter) aTListenerS639S0100000_33.l0).videoItemParams;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb2.append(aid);
            c1240980iI1.i(strRelease, StringBuilderCache.release(sb2));
            return false;
        }
        Intrinsics.checkNotNull(motionEvent);
        Intrinsics.checkNotNull(view);
        return feedLongPressFastSpeedPresenter.a0(motionEvent, view);
    }

    public static final boolean onTouch$4(ATListenerS639S0100000_33 aTListenerS639S0100000_33, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        InterfaceC1661250tDs interfaceC1661250tDs = ((SlidesDetailPhotoItemViewHolder) aTListenerS639S0100000_33.l0).e.LJ;
        if (interfaceC1661250tDs != null) {
            interfaceC1661250tDs.onTouchEvent(motionEvent);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlidesDetailPhotoItemViewHolder onTouch called:event:");
        sb.append(MotionEvent.actionToString(motionEvent.getAction()));
        String strRelease = StringBuilderCache.release(sb);
        SlidesDetailPhotoItemViewHolder slidesDetailPhotoItemViewHolder = (SlidesDetailPhotoItemViewHolder) aTListenerS639S0100000_33.l0;
        slidesDetailPhotoItemViewHolder.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Aweme aweme = slidesDetailPhotoItemViewHolder.e.LIZLLL;
        String aid = null;
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        linkedHashMap.put("aweme_type", numValueOf);
        Aweme aweme2 = slidesDetailPhotoItemViewHolder.e.LIZLLL;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        linkedHashMap.put("aid", aid);
        linkedHashMap.put("message", strRelease);
        linkedHashMap.put("enter_from", slidesDetailPhotoItemViewHolder.e.LIZ);
        PhotosScaleService.INSTANCE.LIZLLL(linkedHashMap);
        return false;
    }

    public static final boolean onTouch$0(ATListenerS639S0100000_33 aTListenerS639S0100000_33, View view, MotionEvent motionEvent) {
        InterfaceC1658360t9D interfaceC1658360t9D;
        Aweme aweme;
        String aid;
        com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.EventHandlePresenter eventHandlePresenter = (com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.EventHandlePresenter) aTListenerS639S0100000_33.l0;
        IPinchViewModel iPinchViewModel = eventHandlePresenter.f7799t;
        if (iPinchViewModel != null) {
            Aweme aweme2 = eventHandlePresenter.k.getAweme();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (iPinchViewModel.Su(aid)) {
                return false;
            }
        }
        com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.EventHandlePresenter eventHandlePresenter2 = (com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.EventHandlePresenter) aTListenerS639S0100000_33.l0;
        eventHandlePresenter2.getClass();
        if (motionEvent != null && motionEvent.getAction() == 0) {
            eventHandlePresenter2.q.l = false;
        }
        if (((com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.EventHandlePresenter) aTListenerS639S0100000_33.l0).LJIIIZ()) {
            com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.EventHandlePresenter eventHandlePresenter3 = (com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.EventHandlePresenter) aTListenerS639S0100000_33.l0;
            Intrinsics.checkNotNull(motionEvent);
            if (eventHandlePresenter3.q.LJI(motionEvent, eventHandlePresenter3.a)) {
                return true;
            }
        } else if (((com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.EventHandlePresenter) aTListenerS639S0100000_33.l0).k.LIZIZ().LJJJJLL) {
            com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.EventHandlePresenter eventHandlePresenter4 = (com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.EventHandlePresenter) aTListenerS639S0100000_33.l0;
            if ((eventHandlePresenter4.h == eventHandlePresenter4.k.LIZIZ().LJIILL || (aweme = ((com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.EventHandlePresenter) aTListenerS639S0100000_33.l0).k.getAweme()) == null || !aweme.isAd()) && !((com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.EventHandlePresenter) aTListenerS639S0100000_33.l0).k.LIZIZ().LJJJZ && (interfaceC1658360t9D = ((com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.EventHandlePresenter) aTListenerS639S0100000_33.l0).u) != null) {
                Intrinsics.checkNotNull(motionEvent);
                interfaceC1658360t9D.as(motionEvent);
            }
        }
        InterfaceC1660710tD0 interfaceC1660710tD0 = ((com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.normal.EventHandlePresenter) aTListenerS639S0100000_33.l0).k.LJIILIIL;
        if (interfaceC1660710tD0 != null) {
            interfaceC1660710tD0.onTouchEvent(motionEvent);
        }
        return false;
    }

    public static final boolean onTouch$10(ATListenerS639S0100000_33 aTListenerS639S0100000_33, View view, MotionEvent motionEvent) {
        MutableLiveData<Boolean> mutableLiveData;
        QArchLiveData<Boolean> qArchLiveData;
        C2337208z1 c2337208z1;
        NextLiveData<C2337708z6> nextLiveData;
        C0YXE c0yxe = (C0YXE) ((PlayableCardExpendSeekBarPresenter) aTListenerS639S0100000_33.l0).d.getValue();
        if (c0yxe == null || (mutableLiveData = c0yxe.b) == null || !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            return false;
        }
        C1685160tqR c1685160tqRLIZJ = ((PlayableCardExpendSeekBarPresenter) aTListenerS639S0100000_33.l0).LIZJ();
        if (c1685160tqRLIZJ != null) {
            Intrinsics.checkNotNull(motionEvent);
            c1685160tqRLIZJ.Zk1(motionEvent);
        }
        ((GestureDetector) ((PlayableCardExpendSeekBarPresenter) aTListenerS639S0100000_33.l0).k.getValue()).onTouchEvent(motionEvent);
        PlayableCardExpendSeekBarPresenter playableCardExpendSeekBarPresenter = (PlayableCardExpendSeekBarPresenter) aTListenerS639S0100000_33.l0;
        Intrinsics.checkNotNull(motionEvent);
        playableCardExpendSeekBarPresenter.LIZIZ(motionEvent, ((PlayableCardExpendSeekBarPresenter) aTListenerS639S0100000_33.l0).h);
        C1685160tqR c1685160tqRLIZJ2 = ((PlayableCardExpendSeekBarPresenter) aTListenerS639S0100000_33.l0).LIZJ();
        if (c1685160tqRLIZJ2 != null && (qArchLiveData = c1685160tqRLIZJ2.b) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.FALSE) && (c2337208z1 = (C2337208z1) ((PlayableCardExpendSeekBarPresenter) aTListenerS639S0100000_33.l0).c.getValue()) != null && (nextLiveData = c2337208z1.e) != null) {
            nextLiveData.setValue(new C2337708z6(motionEvent));
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$13(Y.ATListenerS639S0100000_33 r8, android.view.View r9, android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 782
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS639S0100000_33.onTouch$13(Y.ATListenerS639S0100000_33, android.view.View, android.view.MotionEvent):boolean");
    }
}
