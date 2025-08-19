package com.bytedance.android.livesdk.feedback.view.preview;

import X.C0B8F;
import X.C0B8I;
import X.C0B8K;
import X.C0XNL;
import X.C1637570sbg;
import X.C915390Zos;
import X.C915400Zot;
import X.C945080aal;
import X.InterfaceC915360Zop;
import Y.AConsumerS94S0100000_6;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feedback.RoomCardStruct;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class SmallCardCardPreviewView extends FrameLayout implements InterfaceC915360Zop {
    public final C0B8I a;
    public final GridLayout b;
    public final Map<Boolean, List<C0B8K>> c;
    public boolean d;
    public Disposable e;
    public final int f;
    public List<RoomCardStruct> g;

    @Override // X.InterfaceC915360Zop
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC915360Zop
    public List<RoomCardStruct> getRoomInfo() {
        return this.g;
    }

    @Override // X.InterfaceC915360Zop
    public final void stopPreview() {
        this.d = true;
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        List list = (List) ((LinkedHashMap) this.c).get(Boolean.valueOf(this.d));
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((C0B8K) it.next()).stopPreview();
            }
        }
        List list2 = (List) ((LinkedHashMap) this.c).get(Boolean.valueOf(true ^ this.d));
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                ((C0B8K) it2.next()).stopPreview();
            }
        }
    }

    @Override // X.InterfaceC915360Zop
    public final void startPreview() {
        List list = (List) ((LinkedHashMap) this.c).get(Boolean.valueOf(this.d));
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((C0B8K) it.next()).startPreview();
            }
        }
        List list2 = (List) ((LinkedHashMap) this.c).get(Boolean.valueOf(!this.d));
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                ((C0B8K) it2.next()).stopPreview();
            }
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable observableDelay = Observable.just(this).delay(this.f, TimeUnit.SECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.e = observableDelay.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 566), 335), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(217), 335));
    }

    @Override // X.InterfaceC915360Zop
    public final void LIZ(final Function0<Unit> onFinish) {
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03ku
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                onFinish.invoke();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation, z);
            }
        });
        objectAnimatorOfFloat.start();
    }

    @Override // X.InterfaceC915360Zop
    public final void LIZIZ(final Function0<Unit> onFinish) {
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 0.7f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03kv
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                onFinish.invoke();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation, z);
            }
        });
        objectAnimatorOfFloat.start();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.pre2.SmallCardCardPreviewView", "com_bytedance_android_livesdk_feedback_view_preview_SmallCardCardPreviewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC915360Zop
    public final void LIZJ(List<RoomCardStruct> roomCardStructs) {
        boolean z;
        Intrinsics.checkNotNullParameter(roomCardStructs, "roomCardStructs");
        this.d = true;
        this.g = roomCardStructs;
        ((LinkedHashMap) this.c).clear();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.b);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(roomCardStructs, 10));
        for (RoomCardStruct roomCardStruct : roomCardStructs) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            arrayList.add(new C0B8F(context, roomCardStruct, this.a));
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = (View) next;
            this.b.addView(view);
            if (i < 2) {
                z = true;
            } else {
                z = false;
            }
            List<C0B8K> arrayList2 = (List) ((LinkedHashMap) this.c).get(Boolean.valueOf(z));
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
            }
            arrayList2.add(view);
            this.c.put(Boolean.valueOf(z), arrayList2);
            i = i2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallCardCardPreviewView(Context context, C0B8I c0b8i) {
        int iIntValue;
        Integer num;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c0b8i;
        this.c = new LinkedHashMap();
        this.d = true;
        C915390Zos value = C915400Zot.LIZ.getValue();
        if (value != null && (num = value.LIZJ) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 5;
        }
        this.f = iIntValue;
        FrameLayout.inflate(context, R.layout.__res_0x7f0d4237, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j8p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (GridLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
