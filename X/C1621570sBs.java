package X;

import Y.AActionS583S0100000_19;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS106S0100000_19;
import Y.AFunctionS452S0100000_19;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.push.LiveCommonPushMessage;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.live.livehostimpl.innerpush.LiveCommonInnerPushView$env$1;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S0000100_1;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0sBs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621570sBs extends ConstraintLayout implements InterfaceC1621590sBu {
    public final CircleImageView a;
    public final DuxTextView b;
    public final DuxTextView c;
    public final DuxTextView d;
    public final ImageView e;
    public Disposable f;
    public Function1<? super View, Unit> g;

    @Override // X.InterfaceC1621590sBu
    public final C1621570sBs ui() {
        return this;
    }

    public Function1<View, Unit> getActionCallback() {
        return this.g;
    }

    @Override // X.InterfaceC1621590sBu
    public final void onRelease() {
        S();
    }

    @Override // X.InterfaceC1621590sBu
    public final void S() {
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public /* synthetic */ C1621570sBs() {
        this(AppContextManager.INSTANCE.getApplicationContext(), null, 0);
    }

    @Override // X.InterfaceC1621590sBu
    public void setActionCallback(Function1<? super View, Unit> function1) {
        this.g = function1;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.inn.LivePushNormalView", "com_ss_android_ugc_aweme_live_livehostimpl_innerpush_LivePushNormalView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1621590sBu
    public final void LLLLZLLLI(LiveCommonInnerPushView$env$1 env) {
        CharSequence content;
        Intrinsics.checkNotNullParameter(env, "env");
        LiveCommonPushMessage msg = env.LIZ.getMsg();
        DuxTextView duxTextView = this.b;
        if (duxTextView != null) {
            duxTextView.setText(msg.g);
        }
        DuxTextView duxTextView2 = this.c;
        String str = null;
        if (duxTextView2 != null) {
            if (msg != null) {
                content = msg.d;
                if (content == null) {
                    content = msg.getContent();
                }
            } else {
                content = null;
            }
            duxTextView2.setText(content);
        }
        DuxTextView duxTextView3 = this.d;
        if (duxTextView3 != null) {
            if (msg != null) {
                str = msg.i;
            }
            duxTextView3.setText(str);
        }
        if (msg.c) {
            ImageView imageView = this.e;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            DuxTextView duxTextView4 = this.d;
            if (duxTextView4 != null) {
                duxTextView4.setVisibility(8);
            }
            ImageView imageView2 = this.e;
            if (imageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 3046));
            }
        } else {
            ImageView imageView3 = this.e;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            DuxTextView duxTextView5 = this.d;
            if (duxTextView5 != null) {
                duxTextView5.setVisibility(0);
            }
            DuxTextView duxTextView6 = this.d;
            if (duxTextView6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView6, new ACListenerS40S0100000_2(this, 3047));
            }
            LiveCommonPushMessage.Countdown countdown = msg.b;
            if (countdown != null) {
                long j = countdown.LIZ;
                DuxTextView duxTextView7 = this.d;
                if (duxTextView7 != null) {
                    String str2 = msg.i;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append('(');
                    sb.append(j);
                    sb.append("s)");
                    duxTextView7.setText(StringBuilderCache.release(sb));
                }
                final ALambdaS255S0300000_32 aLambdaS255S0300000_32 = new ALambdaS255S0300000_32(this, countdown, msg, 38);
                ALambdaS863S0100000_32 aLambdaS863S0100000_32 = new ALambdaS863S0100000_32(env, 385);
                S();
                Disposable disposableSubscribe = Observable.interval(1L, TimeUnit.SECONDS).take(j).map(new AFunctionS452S0100000_19((Function1) new ALambdaS10S0000100_1(j, 8), 24)).observeOn(AndroidSchedulers.mainThread()).doOnComplete(new AActionS583S0100000_19((Function0) aLambdaS863S0100000_32, 100)).subscribe(new AConsumerS106S0100000_19((Function1) new Function1<Long, Unit>() { // from class: com.ss.android.ugc.aweme.live.livehostimpl.innerpush.LivePushNormalView$countdown$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                        Long l2 = l;
                        Function1<Long, Unit> function1 = aLambdaS255S0300000_32;
                        Intrinsics.checkNotNull(l2);
                        function1.invoke(l2);
                        return Unit.INSTANCE;
                    }
                }, 171));
                this.f = disposableSubscribe;
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "apply(...)");
                env.getController().LIZ();
            }
        }
        CircleImageView circleImageView = this.a;
        if (circleImageView != null) {
            circleImageView.setVisibility(0);
            ImageModel imageModel = msg.f;
            if (imageModel != null) {
                C682060QiP.LIZ(circleImageView, imageModel, null, -1, -1, null, null);
                return;
            }
            LiveCommonPushMessage.LocalIcon localIcon = msg.a;
            if (localIcon != null) {
                circleImageView.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, localIcon.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                circleImageView.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, localIcon.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                circleImageView.setBackgroundDrawable(localIcon.LIZJ);
                return;
            }
            circleImageView.setVisibility(8);
        }
    }

    public C1621570sBs(Context context, AttributeSet attributeSet, int i) {
        Drawable drawable;
        super(context, attributeSet, i);
        View.inflate(context, R.layout.__res_0x7f0d2299, this);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        marginLayoutParams.setMargins(iRoundToInt, iRoundToInt, iRoundToInt, iRoundToInt);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
        if (context != null) {
            drawable = context.getDrawable(R.drawable.__res_0x7f0843cc);
        } else {
            drawable = null;
        }
        setBackground(drawable);
        this.a = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u9a);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_title);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_content);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1lv_res_0x7f0ab39c);
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mgk);
    }
}
