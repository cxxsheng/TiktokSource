package com.bytedance.android.livesdk.ktvimpl.ktvroom.view;

import X.AbstractC1443570nYm;
import X.C05F3;
import X.C0PV9;
import X.C0XNL;
import X.C269920AbD;
import X.C269950AbG;
import X.C648950PQs;
import X.InterfaceC1162704Zy;
import X.InterfaceC659110PmU;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.KtvModeOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomInteractViewModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvOpusOrderSongButton extends ConstraintLayout {
    public final TextView a;
    public final TextView b;
    public final View c;
    public KtvContext d;
    public CompositeDisposable e;

    public final CompositeDisposable getMCompositeDisposable() {
        return this.e;
    }

    public final boolean E1() {
        KtvModeOrderSongDataContext.f.getClass();
        InterfaceC659110PmU interfaceC659110PmULJ = KtvModeOrderSongDataContext.Companion.LJ();
        if (interfaceC659110PmULJ != null && interfaceC659110PmULJ.Im()) {
            return true;
        }
        return false;
    }

    public final void D1() {
        int iLJ = 0;
        View view = null;
        if (E1()) {
            View view2 = this.c;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mKtvDressYellowDot");
                view2 = null;
            }
            view2.setVisibility(0);
        } else {
            View view3 = this.c;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mKtvDressYellowDot");
                view3 = null;
            }
            view3.setVisibility(8);
        }
        KtvContext ktvContext = this.d;
        if (ktvContext != null) {
            iLJ = C269950AbG.LJ(ktvContext);
        }
        L1(iLJ);
        C0PV9 c0pv9 = C0PV9.LIZ;
        View view4 = this.c;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mKtvDressYellowDot");
        } else {
            view = view4;
        }
        c0pv9.getClass();
        C0PV9.LJII(view);
    }

    public final void I1() {
        InterfaceC1162704Zy<Long> interfaceC1162704ZyHl1;
        Observable<AbstractC1443570nYm<Long>> observableOnValueChanged;
        Disposable disposableSubscribe;
        Disposable disposableLl1;
        if (this.e.isDisposed()) {
            this.e = new CompositeDisposable();
        }
        int i = C648950PQs.g;
        C648950PQs c648950PQsLIZ = C269920AbD.LIZ();
        if (c648950PQsLIZ != null && (disposableLl1 = c648950PQsLIZ.ll1(null, false, new AConsumerS102S0100000_15(this, 262))) != null) {
            RxUtilKt.LIZIZ(disposableLl1, this.e);
        }
        KtvContext ktvContext = this.d;
        if (ktvContext != null && (interfaceC1162704ZyHl1 = ktvContext.hl1()) != null && (observableOnValueChanged = interfaceC1162704ZyHl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 593), 263))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.e);
        }
    }

    public final void setMCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.e = compositeDisposable;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.KtvOpusOrderSongButton", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_KtvOpusOrderSongButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void L1(int i) {
        TextView textView = null;
        if (E1()) {
            TextView textView2 = this.b;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSongCountTextView");
            } else {
                textView = textView2;
            }
            textView.setVisibility(8);
            return;
        }
        if (i > 0) {
            String strValueOf = String.valueOf(i);
            if (i > 99) {
                strValueOf = "99+";
            }
            TextView textView3 = this.b;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSongCountTextView");
                textView3 = null;
            }
            textView3.setVisibility(0);
            TextView textView4 = this.b;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSongCountTextView");
                textView4 = null;
            }
            textView4.setText(strValueOf);
        } else {
            TextView textView5 = this.b;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSongCountTextView");
                textView5 = null;
            }
            textView5.setText("0");
            TextView textView6 = this.b;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSongCountTextView");
                textView6 = null;
            }
            textView6.setVisibility(8);
        }
        TextView textView7 = this.b;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSongCountTextView");
            textView7 = null;
        }
        textView7.setClickable(false);
        TextView textView8 = this.a;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOrderSongBtn");
            textView8 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("点歌");
        sb.append(i);
        sb.append((char) 39318);
        LiveAccessibilityHelper.LIZ(textView8, StringBuilderCache.release(sb));
        TextView textView9 = this.b;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSongCountTextView");
            textView9 = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("点歌");
        sb2.append(i);
        sb2.append((char) 39318);
        LiveAccessibilityHelper.LIZ(textView9, StringBuilderCache.release(sb2));
        C0PV9 c0pv9 = C0PV9.LIZ;
        TextView textView10 = this.b;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSongCountTextView");
        } else {
            textView = textView10;
        }
        c0pv9.getClass();
        C0PV9.LJII(textView);
    }

    public final void H1(KtvContext ktvContext, KtvRoomInteractViewModel vm) {
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        Intrinsics.checkNotNullParameter(vm, "vm");
        if (this.e.isDisposed()) {
            this.e = new CompositeDisposable();
        }
        this.d = ktvContext;
        TextView textView = this.a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mOrderSongBtn");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, C05F3.LIZ(500L, new ALambdaS488S0200000_15(ktvContext, this, 107)));
        D1();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvOpusOrderSongButton(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.e = new CompositeDisposable();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3dab, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n1f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.n1s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nzq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }
}
