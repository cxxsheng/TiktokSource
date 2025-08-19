package com.bytedance.android.live.ktv.common.ordersong.view;

import X.C0B7F;
import X.C0XNL;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C1637570sbg;
import X.C945080aal;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.ktv.common.ordersong.view.KtvTextSwitcher;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvTextSwitcher extends TextSwitcher {
    public final Disposable a;
    public final ArrayList<String> b;
    public int c;
    public final ArrayList<TextView> d;
    public C0B7F e;

    public final ArrayList<String> getItems() {
        return this.b;
    }

    public final C0B7F getTextSwitchClickListener() {
        return this.e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Disposable disposable = this.a;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        Animation inAnimation = getInAnimation();
        if (inAnimation != null) {
            inAnimation.cancel();
        }
        Animation outAnimation = getOutAnimation();
        if (outAnimation != null) {
            outAnimation.cancel();
        }
        super.onDetachedFromWindow();
    }

    public final void setTextSwitchClickListener(C0B7F c0b7f) {
        this.e = c0b7f;
    }

    public final void LIZ(int i) {
        Iterator<TextView> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().setTextColor(i);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.ordersong.v.KtvTextSwitcher", "com_bytedance_android_live_ktv_common_ordersong_view_KtvTextSwitcher_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setItems(List<String> list) {
        int size;
        Intrinsics.checkNotNullParameter(list, "list");
        this.b.clear();
        if (list.isEmpty()) {
            this.b.add(C1621630sBy.LJJIII(R.string.__res_0x7f119ef3));
            return;
        }
        CollectionsKt__CollectionsJVMKt.shuffled(list);
        if (list.size() >= 5) {
            size = 4;
        } else {
            size = list.size();
            if (size < 0) {
                return;
            }
        }
        int i = 0;
        while (true) {
            this.b.add(C1621630sBy.LJJIII(R.string.__res_0x7f119ef3));
            ArrayList<String> arrayList = this.b;
            Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, i);
            if (orNull == null) {
                orNull = "";
            }
            arrayList.add(orNull);
            if (i == size) {
                return;
            } else {
                i++;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvTextSwitcher(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new ArrayList<>();
        this.d = new ArrayList<>();
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(new AlphaAnimation(0.0f, 1.0f));
        animationSet.addAnimation(new TranslateAnimation(0, 0.0f, 0, 0.0f, 1, 1.4f, 1, 0.0f));
        animationSet.setFillAfter(true);
        animationSet.setDuration(375L);
        animationSet.setInterpolator(PathInterpolatorCompat.create(0.5f, 0.0f, 0.5f, 1.0f));
        AnimationSet animationSet2 = new AnimationSet(true);
        animationSet2.addAnimation(new AlphaAnimation(1.0f, 0.0f));
        animationSet2.addAnimation(new TranslateAnimation(0, 0.0f, 0, 0.0f, 1, 0.0f, 1, -1.4f));
        animationSet2.setFillAfter(true);
        animationSet2.setDuration(375L);
        animationSet2.setInterpolator(PathInterpolatorCompat.create(0.5f, 0.0f, 0.5f, 1.0f));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040d32, R.attr.__res_0x7f040d33});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        final int color = typedArrayObtainStyledAttributes.getColor(0, C1621630sBy.LJ(R.color.__res_0x7f062048));
        final float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, C1621630sBy.LIZJ(15.0f));
        typedArrayObtainStyledAttributes.recycle();
        setFactory(new ViewSwitcher.ViewFactory() { // from class: X.0BOS
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                TextView textView = new TextView(context);
                float f = dimensionPixelSize;
                int i = color;
                KtvTextSwitcher ktvTextSwitcher = this;
                textView.setEllipsize(TextUtils.TruncateAt.valueOf("END"));
                textView.setSingleLine(true);
                textView.setLines(1);
                textView.setTextSize(0, f);
                textView.setTextColor(i);
                textView.setGravity(8388627);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS43S0100000_6(ktvTextSwitcher, 100));
                ktvTextSwitcher.d.add(textView);
                return textView;
            }
        });
        setInAnimation(animationSet);
        setOutAnimation(animationSet2);
        Observable<Long> observableLIZIZ = C1631590sS2.LIZIZ(1L, 5L, TimeUnit.SECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.a = observableLIZIZ.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 63), 27), new AConsumerS94S0100000_6((Function1) AFLambdaS356S0000000_4.get$arr$(54), 27));
    }
}
