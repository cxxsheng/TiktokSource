package X;

import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.ReplayBarrageSettingDataContext;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.seekbar.RangeSeekBar;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.ReplayBarrageSetting;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.076b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC18494076b extends ConstraintLayout {
    public TextView a;
    public RangeSeekBar b;
    public TextView c;

    public abstract String D1(int i);

    public abstract int E1(ReplayBarrageSetting replayBarrageSetting);

    public abstract void H1(int i);

    public int getStepCount() {
        return 0;
    }

    public abstract String getTitle();

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.set.danmuinterceptor.AbsReplayDanmakuSettingSeekView", "com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_danmuinterceptor_AbsReplayDanmakuSettingSeekView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC18494076b(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC18494076b(Context context, AttributeSet attributeSet, int i) {
        int i2;
        Observable<AbstractC1443570nYm<ReplayBarrageSetting>> observableOnValueChanged;
        Disposable disposableSubscribe;
        ReplayBarrageSettingDataContext replayBarrageSettingDataContextLIZ;
        InterfaceC1702506eq interfaceC1702506eq;
        CompositeDisposable compositeDisposable;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (ReplayRoomFragmentScopeUtil.LIZ(C1738106ka.class).LJIIL()) {
            i2 = R.layout.__res_0x7f0d3eb4;
        } else {
            i2 = R.layout.__res_0x7f0d3eb3;
        }
        View.inflate(context, i2, this);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        this.b = (RangeSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tay);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.knx);
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(getTitle());
        }
        RangeSeekBar rangeSeekBar = this.b;
        if (rangeSeekBar != null) {
            rangeSeekBar.setStepCount(getStepCount());
        }
        RangeSeekBar rangeSeekBar2 = this.b;
        if (rangeSeekBar2 != null) {
            rangeSeekBar2.setOnRangeChangedListener(new InterfaceC2370331Hjo() { // from class: X.076a
                @Override // X.InterfaceC2370331Hjo
                public final void onStartTrackingTouch() {
                }

                @Override // X.InterfaceC2370331Hjo
                public final void LIZ() {
                    InterfaceC1162704Zy<ReplayBarrageSetting> interfaceC1162704ZyZk1;
                    ReplayBarrageSetting value;
                    ReplayBarrageSettingDataContext.f.getClass();
                    ReplayBarrageSettingDataContext replayBarrageSettingDataContextLIZ2 = C1740206kv.LIZ();
                    if (replayBarrageSettingDataContextLIZ2 != null && (interfaceC1162704ZyZk1 = replayBarrageSettingDataContextLIZ2.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
                        this.LIZ.getClass();
                        PluginProperty<ReplayBarrageSetting> pluginProperty = AnonymousClass0731.LJIIIIZZ;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, value);
                        RxBus.LIZJ().LIZ(new C1740306kw(value));
                    }
                }

                @Override // X.InterfaceC2370331Hjo
                public final void LIZJ(RangeSeekBar rangeSeekBar3, float f) {
                    if (rangeSeekBar3 == null || rangeSeekBar3.getStepCount() <= 0) {
                        AbstractC18494076b abstractC18494076b = this.LIZ;
                        TextView textView2 = abstractC18494076b.c;
                        if (textView2 != null) {
                            textView2.setText(abstractC18494076b.D1((int) f));
                        }
                        this.LIZ.H1((int) f);
                    }
                }

                @Override // X.InterfaceC2370331Hjo
                public final void LIZIZ(RangeSeekBar rangeSeekBar3, int i3, boolean z) {
                    if (!z && rangeSeekBar3 != null && rangeSeekBar3.getStepCount() > 0) {
                        AbstractC18494076b abstractC18494076b = this.LIZ;
                        TextView textView2 = abstractC18494076b.c;
                        if (textView2 != null) {
                            textView2.setText(abstractC18494076b.D1(i3));
                        }
                        this.LIZ.H1(i3);
                    }
                }
            });
        }
        ReplayBarrageSettingDataContext.f.getClass();
        ReplayBarrageSettingDataContext replayBarrageSettingDataContextLIZ2 = C1740206kv.LIZ();
        if (replayBarrageSettingDataContextLIZ2 != null) {
            InterfaceC1162704Zy<ReplayBarrageSetting> interfaceC1162704ZyZk1 = replayBarrageSettingDataContextLIZ2.Zk1();
            if (interfaceC1162704ZyZk1 != null) {
                ReplayBarrageSetting value = interfaceC1162704ZyZk1.getValue();
                if (value != null) {
                    int iE1 = E1(value);
                    RangeSeekBar rangeSeekBar3 = this.b;
                    if (rangeSeekBar3 != null && rangeSeekBar3.getStepCount() > 0) {
                        RangeSeekBar rangeSeekBar4 = this.b;
                        if (rangeSeekBar4 != null) {
                            rangeSeekBar4.setStep(iE1);
                        }
                    } else {
                        RangeSeekBar rangeSeekBar5 = this.b;
                        if (rangeSeekBar5 != null) {
                            rangeSeekBar5.setProgress(iE1);
                        }
                    }
                    TextView textView2 = this.c;
                    if (textView2 != null) {
                        textView2.setText(D1(iE1));
                    }
                }
                if (replayBarrageSettingDataContextLIZ2 == null) {
                    return;
                }
            }
            InterfaceC1162704Zy<ReplayBarrageSetting> interfaceC1162704ZyZk12 = replayBarrageSettingDataContextLIZ2.Zk1();
            if (interfaceC1162704ZyZk12 != null && (observableOnValueChanged = interfaceC1162704ZyZk12.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 316), 171))) != null && (replayBarrageSettingDataContextLIZ = C1740206kv.LIZ()) != null && (interfaceC1702506eq = (InterfaceC1702506eq) replayBarrageSettingDataContextLIZ.d.LIZ(replayBarrageSettingDataContextLIZ, ReplayBarrageSettingDataContext.g[2])) != null && (compositeDisposable = (CompositeDisposable) interfaceC1702506eq.getValue()) != null) {
                compositeDisposable.add(disposableSubscribe);
            }
        }
    }
}
