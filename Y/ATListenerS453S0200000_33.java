package Y;

import X.C1670800tTH;
import X.C1685400tqp;
import X.C1687710tuY;
import X.InterfaceC534800KrT;
import android.graphics.Point;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryVideoFeedViewHolder;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.playablevideo.top.gesture.GestureDispatchPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class ATListenerS453S0200000_33 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
    public Object l1;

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
            default:
                return false;
        }
    }

    public ATListenerS453S0200000_33(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final boolean onTouch$1(ATListenerS453S0200000_33 aTListenerS453S0200000_33, View view, MotionEvent motionEvent) {
        if (!((MLChannelStaticCardModel) aTListenerS453S0200000_33.l0).c && motionEvent.getActionMasked() == 0) {
            ((Point) ((AbsDoubleColumnHolder) aTListenerS453S0200000_33.l1).k.getValue()).x = (int) motionEvent.getRawX();
            ((Point) ((AbsDoubleColumnHolder) aTListenerS453S0200000_33.l1).k.getValue()).y = (int) motionEvent.getRawY();
        }
        return false;
    }

    public static final boolean onTouch$0(ATListenerS453S0200000_33 aTListenerS453S0200000_33, View view, MotionEvent motionEvent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event2 = ");
        sb.append(MotionEvent.actionToString(motionEvent.getAction()));
        IMLog.LIZIZ("pinchRSM", StringBuilderCache.release(sb));
        IMStoryVideoFeedViewHolder iMStoryVideoFeedViewHolder = (IMStoryVideoFeedViewHolder) aTListenerS453S0200000_33.l0;
        if (iMStoryVideoFeedViewHolder.N) {
            C1670800tTH c1670800tTH = iMStoryVideoFeedViewHolder.f10783J;
            Intrinsics.checkNotNull(motionEvent);
            c1670800tTH.getClass();
            c1670800tTH.b.LIZLLL(motionEvent);
            if (((IMStoryVideoFeedViewHolder) aTListenerS453S0200000_33.l0).f10783J.a) {
                return true;
            }
        }
        ((GestureDetector) aTListenerS453S0200000_33.l1).onTouchEvent(motionEvent);
        return true;
    }

    public static final boolean onTouch$3(ATListenerS453S0200000_33 aTListenerS453S0200000_33, View view, MotionEvent motionEvent) {
        MLChannelStaticCardModel mLChannelStaticCardModel = ((C1687710tuY) aTListenerS453S0200000_33.l0).f3647t;
        if ((mLChannelStaticCardModel == null || !mLChannelStaticCardModel.c) && motionEvent.getActionMasked() == 0) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow((View) aTListenerS453S0200000_33.l1, iArr);
            ((Point) ((C1687710tuY) aTListenerS453S0200000_33.l0).k.getValue()).x = ((int) motionEvent.getX()) + iArr[0];
            ((Point) ((C1687710tuY) aTListenerS453S0200000_33.l0).k.getValue()).y = ((int) motionEvent.getY()) + iArr[1];
        }
        return false;
    }

    public static final boolean onTouch$2(ATListenerS453S0200000_33 aTListenerS453S0200000_33, View view, MotionEvent motionEvent) {
        ViewParent parent;
        ViewParent parent2;
        ViewParent parent3;
        ((GestureDispatchPresenter) aTListenerS453S0200000_33.l0).b.x = (int) motionEvent.getRawX();
        ((GestureDispatchPresenter) aTListenerS453S0200000_33.l0).b.y = (int) motionEvent.getRawY();
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                GestureDispatchPresenter gestureDispatchPresenter = (GestureDispatchPresenter) aTListenerS453S0200000_33.l0;
                if (gestureDispatchPresenter.a == GestureDispatchPresenter.GestureState.LONG_PRESS) {
                    gestureDispatchPresenter.getCardContext().M70(new InterfaceC534800KrT() { // from class: X.0trl
                    }, IDispatcher.EventType.NONE);
                }
                ViewParent parent4 = ((View) aTListenerS453S0200000_33.l1).getParent();
                if (parent4 != null) {
                    parent4.requestDisallowInterceptTouchEvent(false);
                }
                ((GestureDispatchPresenter) aTListenerS453S0200000_33.l0).a = GestureDispatchPresenter.GestureState.END_PRESS;
            }
        } else {
            ((GestureDispatchPresenter) aTListenerS453S0200000_33.l0).a = GestureDispatchPresenter.GestureState.START_PRESS;
        }
        GestureDispatchPresenter gestureDispatchPresenter2 = (GestureDispatchPresenter) aTListenerS453S0200000_33.l0;
        Intrinsics.checkNotNull(motionEvent);
        if (gestureDispatchPresenter2.a != GestureDispatchPresenter.GestureState.LONG_PRESS) {
            if (motionEvent.getActionMasked() == 0) {
                View rootView = gestureDispatchPresenter2.getRootView();
                if (rootView != null && (parent3 = rootView.getParent()) != null) {
                    parent3.requestDisallowInterceptTouchEvent(true);
                }
                gestureDispatchPresenter2.getCardContext().M70(new C1685400tqp(motionEvent), IDispatcher.EventType.NONE);
                gestureDispatchPresenter2.d = motionEvent.getRawX();
                gestureDispatchPresenter2.e = motionEvent.getRawY();
            } else {
                if ((Math.abs(motionEvent.getRawX() - gestureDispatchPresenter2.d) > ((Number) gestureDispatchPresenter2.f.getValue()).intValue() || gestureDispatchPresenter2.a == GestureDispatchPresenter.GestureState.MOVE_HORIZONTAL) && gestureDispatchPresenter2.a != GestureDispatchPresenter.GestureState.MOVE_VERTICAL) {
                    View view2 = gestureDispatchPresenter2.c;
                    if (view2 != null && (parent = view2.getParent()) != null) {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                    gestureDispatchPresenter2.a = GestureDispatchPresenter.GestureState.MOVE_HORIZONTAL;
                    gestureDispatchPresenter2.getCardContext().M70(new C1685400tqp(motionEvent), IDispatcher.EventType.NONE);
                    return true;
                }
                if ((Math.abs(motionEvent.getRawY() - gestureDispatchPresenter2.e) > ((Number) gestureDispatchPresenter2.f.getValue()).intValue() || gestureDispatchPresenter2.a == GestureDispatchPresenter.GestureState.MOVE_VERTICAL) && gestureDispatchPresenter2.a != GestureDispatchPresenter.GestureState.MOVE_HORIZONTAL) {
                    View view3 = gestureDispatchPresenter2.c;
                    if (view3 != null && (parent2 = view3.getParent()) != null) {
                        parent2.requestDisallowInterceptTouchEvent(false);
                    }
                    gestureDispatchPresenter2.a = GestureDispatchPresenter.GestureState.MOVE_VERTICAL;
                    return false;
                }
            }
        }
        return false;
    }
}
