package Y;

import X.AbstractViewOnAttachStateChangeListenerC872800Y5r;
import X.C0Y6K;
import X.C871290Xzw;
import X.C871860Y2b;
import X.C872770Y5o;
import X.C872880Y5z;
import X.InterfaceC871950Y2k;
import X.InterfaceC872790Y5q;
import X.ViewOnAttachStateChangeListenerC868360XvD;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.discover.helper.DoubleSpeedPlaybackHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardPressPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.widget.StaggerVideoItemActionHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.r;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.components.media.normal.SearchTouchActionView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class ATListenerS627S0100000_21 implements View.OnTouchListener {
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
            default:
                return false;
        }
    }

    public ATListenerS627S0100000_21(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$2(ATListenerS627S0100000_21 aTListenerS627S0100000_21, View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        SearchMixCommonVideoViewHolder searchMixCommonVideoViewHolder = (SearchMixCommonVideoViewHolder) aTListenerS627S0100000_21.l0;
        Aweme aweme = searchMixCommonVideoViewHolder.b;
        View itemView = searchMixCommonVideoViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        DoubleSpeedPlaybackHelper.LJI(aweme, v, itemView);
        View itemView2 = ((SearchMixCommonVideoViewHolder) aTListenerS627S0100000_21.l0).itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        C871860Y2b.LIZIZ(itemView2);
        return false;
    }

    public static final boolean onTouch$1(ATListenerS627S0100000_21 aTListenerS627S0100000_21, View view, MotionEvent motionEvent) {
        InterfaceC871950Y2k interfaceC871950Y2k;
        MotionEvent motionEvent2;
        long eventTime;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    SearchVideoView searchVideoView = (SearchVideoView) aTListenerS627S0100000_21.l0;
                    if (r.LIZIZ(searchVideoView.f9430m, motionEvent, searchVideoView.getContext())) {
                        QmiHandler.removeMessages2(((SearchVideoView) aTListenerS627S0100000_21.l0).getMHandler(), 0);
                    }
                }
                return false;
            }
            SearchVideoView searchVideoView2 = (SearchVideoView) aTListenerS627S0100000_21.l0;
            if (!searchVideoView2.l && (motionEvent2 = searchVideoView2.f9430m) != null && !r.LIZIZ(motionEvent2, motionEvent, searchVideoView2.getContext())) {
                WeakHandler mHandler = ((SearchVideoView) aTListenerS627S0100000_21.l0).getMHandler();
                Message messageObtainMessage = ((SearchVideoView) aTListenerS627S0100000_21.l0).getMHandler().obtainMessage(0);
                long doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout() - motionEvent.getEventTime();
                MotionEvent motionEvent3 = ((SearchVideoView) aTListenerS627S0100000_21.l0).f9430m;
                if (motionEvent3 != null) {
                    eventTime = motionEvent3.getEventTime();
                } else {
                    eventTime = 0;
                }
                mHandler.sendMessageDelayed(messageObtainMessage, doubleTapTimeout + eventTime);
            }
            MotionEvent motionEvent4 = ((SearchVideoView) aTListenerS627S0100000_21.l0).n;
            if (motionEvent4 != null) {
                motionEvent4.recycle();
            }
            ((SearchVideoView) aTListenerS627S0100000_21.l0).n = MotionEvent.obtain(motionEvent);
            return false;
        }
        if (QmiHandler.hasMessages2(((SearchVideoView) aTListenerS627S0100000_21.l0).getMHandler(), 0)) {
            QmiHandler.removeMessages2(((SearchVideoView) aTListenerS627S0100000_21.l0).getMHandler(), 0);
        }
        SearchVideoView searchVideoView3 = (SearchVideoView) aTListenerS627S0100000_21.l0;
        if (r.LIZ(searchVideoView3.f9430m, searchVideoView3.n, motionEvent, searchVideoView3.getContext())) {
            SearchVideoView searchVideoView4 = (SearchVideoView) aTListenerS627S0100000_21.l0;
            searchVideoView4.l = true;
            SearchVideoDataProvider searchVideoDataProvider = searchVideoView4.a;
            if (searchVideoDataProvider != null && (interfaceC871950Y2k = searchVideoDataProvider.p) != null) {
                interfaceC871950Y2k.LIZ();
            }
        } else {
            ((SearchVideoView) aTListenerS627S0100000_21.l0).l = false;
        }
        MotionEvent motionEvent5 = ((SearchVideoView) aTListenerS627S0100000_21.l0).f9430m;
        if (motionEvent5 != null) {
            motionEvent5.recycle();
        }
        ((SearchVideoView) aTListenerS627S0100000_21.l0).f9430m = MotionEvent.obtain(motionEvent);
        return false;
    }

    public static final boolean onTouch$3(ATListenerS627S0100000_21 aTListenerS627S0100000_21, View view, MotionEvent motionEvent) {
        long eventTime;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    SearchCardPressPresenter searchCardPressPresenter = (SearchCardPressPresenter) aTListenerS627S0100000_21.l0;
                    if (r.LIZIZ(searchCardPressPresenter.f9462m, motionEvent, searchCardPressPresenter.getView().getContext())) {
                        QmiHandler.removeMessages2(((SearchCardPressPresenter) aTListenerS627S0100000_21.l0).l, 0);
                    }
                }
                return false;
            }
            SearchCardPressPresenter searchCardPressPresenter2 = (SearchCardPressPresenter) aTListenerS627S0100000_21.l0;
            MotionEvent motionEvent2 = searchCardPressPresenter2.f9462m;
            if (motionEvent2 != null && !r.LIZIZ(motionEvent2, motionEvent, searchCardPressPresenter2.getView().getContext())) {
                WeakHandler weakHandler = ((SearchCardPressPresenter) aTListenerS627S0100000_21.l0).l;
                Message messageObtainMessage = weakHandler.obtainMessage(0);
                long doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout() - motionEvent.getEventTime();
                MotionEvent motionEvent3 = ((SearchCardPressPresenter) aTListenerS627S0100000_21.l0).f9462m;
                if (motionEvent3 != null) {
                    eventTime = motionEvent3.getEventTime();
                } else {
                    eventTime = 0;
                }
                weakHandler.sendMessageDelayed(messageObtainMessage, doubleTapTimeout + eventTime);
            }
            MotionEvent motionEvent4 = ((SearchCardPressPresenter) aTListenerS627S0100000_21.l0).n;
            if (motionEvent4 != null) {
                motionEvent4.recycle();
            }
            ((SearchCardPressPresenter) aTListenerS627S0100000_21.l0).n = MotionEvent.obtain(motionEvent);
            return false;
        }
        if (QmiHandler.hasMessages2(((SearchCardPressPresenter) aTListenerS627S0100000_21.l0).l, 0)) {
            QmiHandler.removeMessages2(((SearchCardPressPresenter) aTListenerS627S0100000_21.l0).l, 0);
        }
        MotionEvent motionEvent5 = ((SearchCardPressPresenter) aTListenerS627S0100000_21.l0).f9462m;
        if (motionEvent5 != null) {
            motionEvent5.recycle();
        }
        ((SearchCardPressPresenter) aTListenerS627S0100000_21.l0).f9462m = MotionEvent.obtain(motionEvent);
        return false;
    }

    public static final boolean onTouch$4(ATListenerS627S0100000_21 aTListenerS627S0100000_21, View view, MotionEvent motionEvent) {
        long eventTime;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    StaggerVideoItemActionHelper staggerVideoItemActionHelper = (StaggerVideoItemActionHelper) aTListenerS627S0100000_21.l0;
                    if (r.LIZIZ(staggerVideoItemActionHelper.s, motionEvent, staggerVideoItemActionHelper.a.getContext())) {
                        QmiHandler.removeMessages2(((StaggerVideoItemActionHelper) aTListenerS627S0100000_21.l0).r, 0);
                    }
                }
                return false;
            }
            StaggerVideoItemActionHelper staggerVideoItemActionHelper2 = (StaggerVideoItemActionHelper) aTListenerS627S0100000_21.l0;
            MotionEvent motionEvent2 = staggerVideoItemActionHelper2.s;
            if (motionEvent2 != null && !r.LIZIZ(motionEvent2, motionEvent, staggerVideoItemActionHelper2.a.getContext())) {
                WeakHandler weakHandler = ((StaggerVideoItemActionHelper) aTListenerS627S0100000_21.l0).r;
                Message messageObtainMessage = weakHandler.obtainMessage(0);
                long doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout() - motionEvent.getEventTime();
                MotionEvent motionEvent3 = ((StaggerVideoItemActionHelper) aTListenerS627S0100000_21.l0).s;
                if (motionEvent3 != null) {
                    eventTime = motionEvent3.getEventTime();
                } else {
                    eventTime = 0;
                }
                weakHandler.sendMessageDelayed(messageObtainMessage, doubleTapTimeout + eventTime);
            }
            MotionEvent motionEvent4 = ((StaggerVideoItemActionHelper) aTListenerS627S0100000_21.l0).f9476t;
            if (motionEvent4 != null) {
                motionEvent4.recycle();
            }
            ((StaggerVideoItemActionHelper) aTListenerS627S0100000_21.l0).f9476t = MotionEvent.obtain(motionEvent);
            return false;
        }
        if (QmiHandler.hasMessages2(((StaggerVideoItemActionHelper) aTListenerS627S0100000_21.l0).r, 0)) {
            QmiHandler.removeMessages2(((StaggerVideoItemActionHelper) aTListenerS627S0100000_21.l0).r, 0);
        }
        MotionEvent motionEvent5 = ((StaggerVideoItemActionHelper) aTListenerS627S0100000_21.l0).s;
        if (motionEvent5 != null) {
            motionEvent5.recycle();
        }
        ((StaggerVideoItemActionHelper) aTListenerS627S0100000_21.l0).s = MotionEvent.obtain(motionEvent);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$6(Y.ATListenerS627S0100000_21 r6, android.view.View r7, android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS627S0100000_21.onTouch$6(Y.ATListenerS627S0100000_21, android.view.View, android.view.MotionEvent):boolean");
    }

    public static final boolean onTouch$7(ATListenerS627S0100000_21 aTListenerS627S0100000_21, View view, MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD = (ViewOnAttachStateChangeListenerC868360XvD) aTListenerS627S0100000_21.l0;
                    if (r.LIZIZ(viewOnAttachStateChangeListenerC868360XvD.k4, motionEvent, viewOnAttachStateChangeListenerC868360XvD.getContext())) {
                        QmiHandler.removeMessages2(((ViewOnAttachStateChangeListenerC868360XvD) aTListenerS627S0100000_21.l0).L1, 0);
                    }
                }
                return false;
            }
            ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD2 = (ViewOnAttachStateChangeListenerC868360XvD) aTListenerS627S0100000_21.l0;
            if (!viewOnAttachStateChangeListenerC868360XvD2.b4 && (motionEvent2 = viewOnAttachStateChangeListenerC868360XvD2.k4) != null && !r.LIZIZ(motionEvent2, motionEvent, viewOnAttachStateChangeListenerC868360XvD2.getContext())) {
                ((ViewOnAttachStateChangeListenerC868360XvD) aTListenerS627S0100000_21.l0).J3("click_video");
                WeakHandler weakHandler = ((ViewOnAttachStateChangeListenerC868360XvD) aTListenerS627S0100000_21.l0).L1;
                weakHandler.sendMessageDelayed(weakHandler.obtainMessage(0), ((ViewOnAttachStateChangeListenerC868360XvD) aTListenerS627S0100000_21.l0).M2(motionEvent));
            }
            MotionEvent motionEvent3 = ((ViewOnAttachStateChangeListenerC868360XvD) aTListenerS627S0100000_21.l0).l4;
            if (motionEvent3 != null) {
                motionEvent3.recycle();
            }
            ((ViewOnAttachStateChangeListenerC868360XvD) aTListenerS627S0100000_21.l0).l4 = MotionEvent.obtain(motionEvent);
            return false;
        }
        if (QmiHandler.hasMessages2(((ViewOnAttachStateChangeListenerC868360XvD) aTListenerS627S0100000_21.l0).L1, 0)) {
            QmiHandler.removeMessages2(((ViewOnAttachStateChangeListenerC868360XvD) aTListenerS627S0100000_21.l0).L1, 0);
        }
        ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD3 = (ViewOnAttachStateChangeListenerC868360XvD) aTListenerS627S0100000_21.l0;
        if (viewOnAttachStateChangeListenerC868360XvD3.p3(viewOnAttachStateChangeListenerC868360XvD3.k4, viewOnAttachStateChangeListenerC868360XvD3.l4, motionEvent, viewOnAttachStateChangeListenerC868360XvD3.getContext()) && ((ViewOnAttachStateChangeListenerC868360XvD) aTListenerS627S0100000_21.l0).M2(motionEvent) > 0) {
            ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD4 = (ViewOnAttachStateChangeListenerC868360XvD) aTListenerS627S0100000_21.l0;
            viewOnAttachStateChangeListenerC868360XvD4.b4 = true;
            viewOnAttachStateChangeListenerC868360XvD4.H3(viewOnAttachStateChangeListenerC868360XvD4.b);
        } else {
            ((ViewOnAttachStateChangeListenerC868360XvD) aTListenerS627S0100000_21.l0).b4 = false;
        }
        MotionEvent motionEvent4 = ((ViewOnAttachStateChangeListenerC868360XvD) aTListenerS627S0100000_21.l0).k4;
        if (motionEvent4 != null) {
            motionEvent4.recycle();
        }
        ((ViewOnAttachStateChangeListenerC868360XvD) aTListenerS627S0100000_21.l0).k4 = MotionEvent.obtain(motionEvent);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$0(Y.ATListenerS627S0100000_21 r11, android.view.View r12, android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS627S0100000_21.onTouch$0(Y.ATListenerS627S0100000_21, android.view.View, android.view.MotionEvent):boolean");
    }

    public static final boolean onTouch$5(ATListenerS627S0100000_21 aTListenerS627S0100000_21, View view, MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        long eventTime;
        if (motionEvent.getActionIndex() != 0) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3 || action == 5) {
                        SearchTouchActionView searchTouchActionView = (SearchTouchActionView) aTListenerS627S0100000_21.l0;
                        QmiHandler.removeMessages2(searchTouchActionView.getMHandler(), 0);
                        QmiHandler.removeMessages2(searchTouchActionView.getMHandler(), 1);
                        QmiHandler.removeMessages2(searchTouchActionView.getMHandler(), 2);
                        return false;
                    }
                } else {
                    SearchTouchActionView searchTouchActionView2 = (SearchTouchActionView) aTListenerS627S0100000_21.l0;
                    if (r.LIZIZ(searchTouchActionView2.a, motionEvent, searchTouchActionView2.getContext())) {
                        QmiHandler.removeMessages2(((SearchTouchActionView) aTListenerS627S0100000_21.l0).getMHandler(), 0);
                        return false;
                    }
                }
                return false;
            }
            SearchTouchActionView searchTouchActionView3 = (SearchTouchActionView) aTListenerS627S0100000_21.l0;
            if (!searchTouchActionView3.c && (motionEvent2 = searchTouchActionView3.a) != null && !r.LIZIZ(motionEvent2, motionEvent, searchTouchActionView3.getContext())) {
                QmiHandler.removeMessages2(((SearchTouchActionView) aTListenerS627S0100000_21.l0).getMHandler(), 2);
                Message messageObtainMessage = ((SearchTouchActionView) aTListenerS627S0100000_21.l0).getMHandler().obtainMessage(0);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                messageObtainMessage.obj = new C871290Xzw((SearchTouchActionView) aTListenerS627S0100000_21.l0, motionEvent.getX(), motionEvent.getY());
                WeakHandler mHandler = ((SearchTouchActionView) aTListenerS627S0100000_21.l0).getMHandler();
                long doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout() - motionEvent.getEventTime();
                MotionEvent motionEvent3 = ((SearchTouchActionView) aTListenerS627S0100000_21.l0).a;
                if (motionEvent3 != null) {
                    eventTime = motionEvent3.getEventTime();
                } else {
                    eventTime = 0;
                }
                mHandler.sendMessageDelayed(messageObtainMessage, doubleTapTimeout + eventTime);
            }
            MotionEvent motionEvent4 = ((SearchTouchActionView) aTListenerS627S0100000_21.l0).b;
            if (motionEvent4 != null) {
                motionEvent4.recycle();
            }
            ((SearchTouchActionView) aTListenerS627S0100000_21.l0).b = MotionEvent.obtain(motionEvent);
            return false;
        }
        QmiHandler.removeMessages2(((SearchTouchActionView) aTListenerS627S0100000_21.l0).getMHandler(), 0);
        QmiHandler.removeMessages2(((SearchTouchActionView) aTListenerS627S0100000_21.l0).getMHandler(), 2);
        SearchTouchActionView searchTouchActionView4 = (SearchTouchActionView) aTListenerS627S0100000_21.l0;
        if (r.LIZ(searchTouchActionView4.a, searchTouchActionView4.b, motionEvent, searchTouchActionView4.getContext())) {
            SearchTouchActionView searchTouchActionView5 = (SearchTouchActionView) aTListenerS627S0100000_21.l0;
            searchTouchActionView5.c = true;
            Message messageObtainMessage2 = searchTouchActionView5.getMHandler().obtainMessage(1);
            Intrinsics.checkNotNullExpressionValue(messageObtainMessage2, "obtainMessage(...)");
            messageObtainMessage2.obj = new C871290Xzw((SearchTouchActionView) aTListenerS627S0100000_21.l0, motionEvent.getX(), motionEvent.getY());
            ((SearchTouchActionView) aTListenerS627S0100000_21.l0).getMHandler().sendMessage(messageObtainMessage2);
        } else {
            ((SearchTouchActionView) aTListenerS627S0100000_21.l0).c = false;
        }
        MotionEvent motionEvent5 = ((SearchTouchActionView) aTListenerS627S0100000_21.l0).a;
        if (motionEvent5 != null) {
            motionEvent5.recycle();
        }
        ((SearchTouchActionView) aTListenerS627S0100000_21.l0).a = MotionEvent.obtain(motionEvent);
        return false;
    }

    public static final boolean onTouch$8(ATListenerS627S0100000_21 aTListenerS627S0100000_21, View view, MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r = (AbstractViewOnAttachStateChangeListenerC872800Y5r) aTListenerS627S0100000_21.l0;
                    if (r.LIZIZ(abstractViewOnAttachStateChangeListenerC872800Y5r.V, motionEvent, abstractViewOnAttachStateChangeListenerC872800Y5r.B)) {
                        QmiHandler.removeMessages2(((AbstractViewOnAttachStateChangeListenerC872800Y5r) aTListenerS627S0100000_21.l0).H, 0);
                    }
                }
                return false;
            }
            AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r2 = (AbstractViewOnAttachStateChangeListenerC872800Y5r) aTListenerS627S0100000_21.l0;
            if (!abstractViewOnAttachStateChangeListenerC872800Y5r2.U && (motionEvent2 = abstractViewOnAttachStateChangeListenerC872800Y5r2.V) != null && !r.LIZIZ(motionEvent2, motionEvent, abstractViewOnAttachStateChangeListenerC872800Y5r2.B)) {
                WeakHandler weakHandler = ((AbstractViewOnAttachStateChangeListenerC872800Y5r) aTListenerS627S0100000_21.l0).H;
                weakHandler.sendMessageDelayed(weakHandler.obtainMessage(0), (ViewConfiguration.getDoubleTapTimeout() - motionEvent.getEventTime()) + ((AbstractViewOnAttachStateChangeListenerC872800Y5r) aTListenerS627S0100000_21.l0).V.getEventTime());
            }
            MotionEvent motionEvent3 = ((AbstractViewOnAttachStateChangeListenerC872800Y5r) aTListenerS627S0100000_21.l0).W;
            if (motionEvent3 != null) {
                motionEvent3.recycle();
            }
            ((AbstractViewOnAttachStateChangeListenerC872800Y5r) aTListenerS627S0100000_21.l0).W = MotionEvent.obtain(motionEvent);
            return false;
        }
        if (QmiHandler.hasMessages2(((AbstractViewOnAttachStateChangeListenerC872800Y5r) aTListenerS627S0100000_21.l0).H, 0)) {
            QmiHandler.removeMessages2(((AbstractViewOnAttachStateChangeListenerC872800Y5r) aTListenerS627S0100000_21.l0).H, 0);
        }
        AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r3 = (AbstractViewOnAttachStateChangeListenerC872800Y5r) aTListenerS627S0100000_21.l0;
        if (r.LIZ(abstractViewOnAttachStateChangeListenerC872800Y5r3.V, abstractViewOnAttachStateChangeListenerC872800Y5r3.W, motionEvent, abstractViewOnAttachStateChangeListenerC872800Y5r3.B)) {
            AbstractViewOnAttachStateChangeListenerC872800Y5r abstractViewOnAttachStateChangeListenerC872800Y5r4 = (AbstractViewOnAttachStateChangeListenerC872800Y5r) aTListenerS627S0100000_21.l0;
            abstractViewOnAttachStateChangeListenerC872800Y5r4.U = true;
            Aweme aweme = abstractViewOnAttachStateChangeListenerC872800Y5r4.G;
            if (aweme != null && aweme.getStatus() != null) {
                if (!AccountProxyService.userService().isLogin()) {
                    AccountProxyService.showLogin(AppMonitor.INSTANCE.getCurrentActivity(), abstractViewOnAttachStateChangeListenerC872800Y5r4.f2502O, "click_like");
                } else {
                    C0Y6K c0y6k = abstractViewOnAttachStateChangeListenerC872800Y5r4.S;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (c0y6k instanceof C872880Y5z) {
                        jCurrentTimeMillis = ((C872880Y5z) c0y6k).LJFF().LIZLLL;
                    }
                    C872770Y5o c872770Y5o = abstractViewOnAttachStateChangeListenerC872800Y5r4.M;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    c872770Y5o.getClass();
                    if (aweme.getForwardItem() != null && aweme.getStatus() != null && NetworkUtils.isNetworkAvailable(c872770Y5o.LJIILJJIL) && ((aweme.getUserDigg() == 0 || aweme.getForwardItem().getUserDigg() == 0) && aweme.isCanPlay() && !aweme.getStatus().isDelete() && !PrivacyPermissionService.LIZIZ.LIZ(aweme) && !c872770Y5o.LJIILIIL)) {
                        InterfaceC872790Y5q interfaceC872790Y5q = c872770Y5o.LJIIL;
                        if (interfaceC872790Y5q != null) {
                            interfaceC872790Y5q.LJJJZ(jCurrentTimeMillis2, c872770Y5o.LJIILL);
                        }
                        c872770Y5o.LJIILL(true);
                        c872770Y5o.LJIIL();
                    }
                    if (abstractViewOnAttachStateChangeListenerC872800Y5r4.e != null && !PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
                        abstractViewOnAttachStateChangeListenerC872800Y5r4.e.LIZIZ(abstractViewOnAttachStateChangeListenerC872800Y5r4.V.getX(), abstractViewOnAttachStateChangeListenerC872800Y5r4.V.getY());
                    }
                }
            }
        } else {
            ((AbstractViewOnAttachStateChangeListenerC872800Y5r) aTListenerS627S0100000_21.l0).U = false;
        }
        MotionEvent motionEvent4 = ((AbstractViewOnAttachStateChangeListenerC872800Y5r) aTListenerS627S0100000_21.l0).V;
        if (motionEvent4 != null) {
            motionEvent4.recycle();
        }
        ((AbstractViewOnAttachStateChangeListenerC872800Y5r) aTListenerS627S0100000_21.l0).V = MotionEvent.obtain(motionEvent);
        return false;
    }
}
