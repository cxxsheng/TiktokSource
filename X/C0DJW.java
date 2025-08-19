package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.utils.ActivityCountDownTimer;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ec.core.utils.UICountDown;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0DJW, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0DJW extends FrameLayout implements SecKillCountDownTimer.CountDownTimerListener, ByteXGenericLifecycleObserver {
    public Function1<? super ActivityVO, Unit> a;
    public long b;
    public long c;
    public ActivityVO d;

    public abstract void LIZIZ(UICountDown uICountDown);

    public abstract void LIZLLL(ActivityVO activityVO, Long l, PromotionProductStruct promotionProductStruct);

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public abstract int getLayout();

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onStart() {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            resumeCountDown();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            pauseCountDown();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            stopCountDown();
        }
    }

    public final ActivityVO getMActivityVO() {
        return this.d;
    }

    public final long getMEndTime() {
        return this.c;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void pauseCountDown() {
        ActivityCountDownTimer.Companion.getInstance().pauseCountDown();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void resumeCountDown() {
        ActivityCountDownTimer.Companion.getInstance().resumeCountDown();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void stopCountDown() {
        ActivityCountDownTimer.Companion.getInstance().stopCountDown();
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0D6o
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getContext() instanceof LifecycleOwner) {
                    Object context = this.a.getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                    ((LifecycleOwner) context).getLifecycle().removeObserver(this.a);
                }
            }
        });
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onFinish() {
        final ActivityVO activityVO;
        ActivityCountDownTimer.Companion companion = ActivityCountDownTimer.Companion;
        ActivityCountDownTimer companion2 = companion.getInstance();
        companion2.setListenerStartNum(companion2.getListenerStartNum() - 1);
        if (companion.getInstance().getListenerStartNum() == 0 && (activityVO = this.d) != null) {
            int activityType = activityVO.getActivityType();
            if (activityType != 1) {
                if (activityType != 2) {
                    activityVO.setOnActivity(false);
                    activityVO.setActivityType(0);
                } else {
                    activityVO.setOnActivity(false);
                    activityVO.setActivityType(4);
                    LIZ(activityVO);
                }
            } else if (!activityVO.isOnActivity()) {
                activityVO.setOnActivity(true);
            } else {
                activityVO.setOnActivity(false);
                activityVO.setActivityType(0);
                LIZ(activityVO);
            }
            TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.0DKF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Function1<? super ActivityVO, Unit> function1 = this.a.a;
                    if (function1 != null) {
                        function1.invoke(activityVO);
                    }
                }
            }, 1000L);
        }
    }

    public final void setMActivityVO(ActivityVO activityVO) {
        this.d = activityVO;
    }

    public final void setMEndTime(long j) {
        this.c = j;
    }

    public final void setOnActivityChangeListener(Function1<? super ActivityVO, Unit> onActivityChangeListener) {
        Intrinsics.checkNotNullParameter(onActivityChangeListener, "onActivityChangeListener");
        this.a = onActivityChangeListener;
    }

    @Subscribe
    public final void onActivityCountDownStopEvent(C0DJJ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        stopCountDown();
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
    public final void onTick(long j) {
        UICountDown.Companion companion = UICountDown.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LIZIZ(companion.getCountDown(context, j, false));
    }

    public final void LIZ(ActivityVO activityVO) {
        if (activityVO.getIpActivityInfo() != null) {
            activityVO.setActivityType(7);
            activityVO.setOnActivity(true);
            LIZJ(System.currentTimeMillis(), activityVO.getIpActivityInfo().getEndTime());
            return;
        }
        activityVO.setActivityType(0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.act18.v.AbsActivitiesBarView", "com_bytedance_android_shopping_anchorv3_activities_view_AbsActivitiesBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(long j, long j2) {
        EventBusWrapper.register(this);
        this.b = j;
        this.c = j2;
        ActivityCountDownTimer.Companion.getInstance().startCountDown(this.b, this.c, this, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DJW(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        if (C337190D3q.LIZ()) {
            ShoppingAsyncCacheInflater.Companion companion = ShoppingAsyncCacheInflater.Companion;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            companion.get(context2).getView(getLayout(), this, true);
        } else {
            C2162908Sq.LIZ(getContext(), getLayout(), this, true);
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0D6p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getContext() instanceof LifecycleOwner) {
                    Object context3 = this.a.getContext();
                    Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                    ((LifecycleOwner) context3).getLifecycle().addObserver(this.a);
                }
            }
        });
    }

    public final void LJ(ActivityVO activityVO, Long l, AnchorV3Param anchorV3Param, PromotionProductStruct promotionProductStruct) {
        PromotionProductBaseStruct baseInfo;
        Intrinsics.checkNotNullParameter(activityVO, "activityVO");
        ActivityVO activityVOCopy = activityVO.copy(activityVO.title, activityVO.startTime, activityVO.endTime, activityVO.serverTime, activityVO.minPrice, activityVO.maxPrice, activityVO.discountPrice, activityVO.activityText, activityVO.isAppoint, activityVO.sales, activityVO.buttonPrefix, activityVO.activityType, activityVO.isOnActivity, activityVO.marketPrice, activityVO.originMaxPrice, activityVO.originMinPrice, activityVO.groupInfo, activityVO.groupDiscountPrice, activityVO.ipActivityInfo, activityVO.depositPrice, activityVO.stickSales, activityVO.mfPromotionEvent, activityVO.auctionState, activityVO.subsidizedActivity, activityVO.commonGirdleStruct, activityVO.depositPresaleActivity);
        this.d = activityVOCopy;
        if (activityVOCopy != null) {
            int activityType = activityVOCopy.getActivityType();
            if (activityType != 0) {
                if (activityType != 1) {
                    if (activityType != 2) {
                        if (activityType != 3) {
                            if (activityType != 6) {
                                if (activityType != 7) {
                                    if (activityType != 8) {
                                        if (activityType != 12) {
                                            if (activityType != 14) {
                                                setVisibility(8);
                                                stopCountDown();
                                                return;
                                            } else {
                                                setVisibility(0);
                                                LIZLLL(activityVOCopy, null, promotionProductStruct);
                                                return;
                                            }
                                        }
                                        setVisibility(0);
                                        LIZLLL(activityVOCopy, null, promotionProductStruct);
                                        return;
                                    }
                                    if (C02YH.LIZ() == 1) {
                                        setVisibility(0);
                                        LIZLLL(activityVOCopy, l, promotionProductStruct);
                                        stopCountDown();
                                        return;
                                    } else {
                                        setVisibility(8);
                                        stopCountDown();
                                        return;
                                    }
                                }
                                if (activityVOCopy.isOnActivity()) {
                                    setVisibility(0);
                                    LIZJ(System.currentTimeMillis() / 1000, activityVOCopy.getEndTime());
                                }
                                LIZLLL(activityVOCopy, null, promotionProductStruct);
                                return;
                            }
                            if (activityVOCopy.isOnActivity()) {
                                setVisibility(0);
                                LIZJ(System.currentTimeMillis() / 1000, activityVOCopy.getEndTime());
                            }
                            LIZLLL(activityVOCopy, l, promotionProductStruct);
                            return;
                        }
                        setVisibility(0);
                        LIZJ(System.currentTimeMillis() / 1000, activityVOCopy.getEndTime());
                        LIZLLL(activityVOCopy, l, promotionProductStruct);
                        return;
                    }
                    setVisibility(0);
                    LIZJ(System.currentTimeMillis() / 1000, activityVOCopy.getEndTime());
                    LIZLLL(activityVOCopy, l, promotionProductStruct);
                    return;
                }
                if (activityVOCopy.isOnActivity() || activityVO.getIpActivityInfo() != null) {
                    setVisibility(0);
                }
                if (!activityVOCopy.isOnActivity()) {
                    if (activityVOCopy.getIpActivityInfo() != null) {
                        if (promotionProductStruct != null && (baseInfo = promotionProductStruct.getBaseInfo()) != null && baseInfo.isSoldOut()) {
                            LIZJ(System.currentTimeMillis() / 1000, activityVOCopy.getStartTime());
                        } else {
                            LIZJ(System.currentTimeMillis() / 1000, activityVOCopy.getIpActivityInfo().getEndTime());
                        }
                    } else {
                        LIZJ(System.currentTimeMillis() / 1000, activityVOCopy.getStartTime());
                    }
                } else {
                    LIZJ(System.currentTimeMillis() / 1000, activityVOCopy.getEndTime());
                }
                LIZLLL(activityVOCopy, l, promotionProductStruct);
                return;
            }
            setVisibility(8);
            stopCountDown();
        }
    }
}
