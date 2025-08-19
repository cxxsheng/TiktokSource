package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.danmuinterceptor;

import X.AbstractC18494076b;
import X.AnonymousClass0731;
import X.C07SV;
import X.C0XNL;
import X.C1621630sBy;
import X.C1740206kv;
import X.C1740306kw;
import X.C289910BHu;
import X.InterfaceC1162704Zy;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.ReplayBarrageSettingDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.ReplayBarrageSetting;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.ReplayBarrageSettingFont;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.ReplayBarrageSettingSpeed;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes34.dex */
public final class VSBarrageSettingAreaSeek extends AbstractC18494076b {
    public static float e = 10.0f;
    public final TextView d;

    @Override // X.AbstractC18494076b
    public String getTitle() {
        return "显示区域";
    }

    public static void L1() {
        InterfaceC1162704Zy<ReplayBarrageSetting> interfaceC1162704ZyZk1;
        ReplayBarrageSetting value;
        ReplayBarrageSettingDataContext.f.getClass();
        ReplayBarrageSettingDataContext replayBarrageSettingDataContextLIZ = C1740206kv.LIZ();
        if (replayBarrageSettingDataContextLIZ != null && (interfaceC1162704ZyZk1 = replayBarrageSettingDataContextLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
            float barrageArea = value.getBarrageArea();
            Intrinsics.checkNotNullExpressionValue(value.getFontSize(), "getFontSize(...)");
            float alpha = value.getAlpha();
            Intrinsics.checkNotNullExpressionValue(value.getSpeed(), "getSpeed(...)");
            e = (new C07SV(barrageArea, r3, alpha, r1).LIZ.LIZ / (C1621630sBy.LJIL() * 0.75f)) * 100;
        }
    }

    @Override // X.AbstractC18494076b
    public final String D1(int i) {
        StringBuilder sb = StringBuilderCache.get();
        float f = e;
        sb.append(MathKt__MathJVMKt.roundToInt(f + (((100.0f - f) / 100.0f) * i)));
        sb.append('%');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC18494076b, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.rep2.int13.dan.set.danmuinterceptor.VSBarrageSettingAreaSeek", "com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_danmuinterceptor_VSBarrageSettingAreaSeek_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static int I1(Float f) {
        ReplayBarrageSetting value;
        InterfaceC1162704Zy<ReplayBarrageSetting> interfaceC1162704ZyZk1;
        ReplayBarrageSettingDataContext.f.getClass();
        ReplayBarrageSettingDataContext replayBarrageSettingDataContextLIZ = C1740206kv.LIZ();
        if (replayBarrageSettingDataContextLIZ != null && (interfaceC1162704ZyZk1 = replayBarrageSettingDataContextLIZ.Zk1()) != null) {
            value = interfaceC1162704ZyZk1.getValue();
        } else {
            value = null;
        }
        if (value == null || f == null) {
            return 1;
        }
        f.floatValue();
        float fFloatValue = f.floatValue();
        ReplayBarrageSettingFont fontSize = value.getFontSize();
        Intrinsics.checkNotNullExpressionValue(fontSize, "getFontSize(...)");
        float alpha = value.getAlpha();
        ReplayBarrageSettingSpeed speed = value.getSpeed();
        Intrinsics.checkNotNullExpressionValue(speed, "getSpeed(...)");
        return ((int) ((C1621630sBy.LJIL() * 0.75f) * f.floatValue())) / new C07SV(fFloatValue, fontSize, alpha, speed).LIZ.LIZ;
    }

    @Override // X.AbstractC18494076b
    public final int E1(ReplayBarrageSetting barrageSetting) {
        Intrinsics.checkNotNullParameter(barrageSetting, "barrageSetting");
        L1();
        float barrageArea = barrageSetting.getBarrageArea();
        float f = barrageArea * 100.0f;
        float f2 = e;
        if (f < f2) {
            barrageArea = f2 / 100.0f;
            barrageSetting.setBarrageArea(barrageArea);
            PluginProperty<ReplayBarrageSetting> pluginProperty = AnonymousClass0731.LJIIIIZZ;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, barrageSetting);
            RxBus.LIZJ().LIZ(new C1740306kw(barrageSetting));
        }
        TextView textView = this.d;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append(I1(Float.valueOf(barrageArea)));
            sb.append("行)");
            textView.setText(StringBuilderCache.release(sb));
        }
        float f3 = e;
        return MathKt__MathJVMKt.roundToInt(((barrageArea * 100.0f) - f3) / ((100.0f - f3) / 100.0f));
    }

    @Override // X.AbstractC18494076b
    public final void H1(int i) {
        InterfaceC1162704Zy<ReplayBarrageSetting> interfaceC1162704ZyZk1;
        ReplayBarrageSetting value;
        float f = e;
        float f2 = (f + (((100.0f - f) / 100.0f) * i)) / 100.0f;
        ReplayBarrageSettingDataContext.f.getClass();
        ReplayBarrageSettingDataContext replayBarrageSettingDataContextLIZ = C1740206kv.LIZ();
        if (replayBarrageSettingDataContextLIZ != null && (interfaceC1162704ZyZk1 = replayBarrageSettingDataContextLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
            value.setBarrageArea(f2);
        }
        TextView textView = this.d;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append(I1(Float.valueOf(f2)));
            sb.append("行)");
            textView.setText(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VSBarrageSettingAreaSeek(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSBarrageSettingAreaSeek(Context context, AttributeSet attributeSet, int i) {
        Float fValueOf;
        InterfaceC1162704Zy<ReplayBarrageSetting> interfaceC1162704ZyZk1;
        ReplayBarrageSetting value;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        L1();
        TextView textView = new TextView(context);
        textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0623b1));
        textView.setTextSize(10.0f);
        ReplayBarrageSettingDataContext.f.getClass();
        ReplayBarrageSettingDataContext replayBarrageSettingDataContextLIZ = C1740206kv.LIZ();
        if (replayBarrageSettingDataContextLIZ != null && (interfaceC1162704ZyZk1 = replayBarrageSettingDataContextLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
            fValueOf = Float.valueOf(value.getBarrageArea());
        } else {
            fValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(I1(fValueOf));
        sb.append("行)");
        textView.setText(StringBuilderCache.release(sb));
        this.d = textView;
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams.leftToRight = R.id.title;
        layoutParams.topToTop = R.id.title;
        layoutParams.bottomToBottom = R.id.title;
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = UtilityKotlinExtentionsKt.LIZJ(6);
        addView(textView, layoutParams);
    }
}
