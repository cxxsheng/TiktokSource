package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.danmuinterceptor;

import X.AbstractC18494076b;
import X.C076Y;
import X.C0XNL;
import X.C1740206kv;
import X.InterfaceC1162704Zy;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.setting.ReplayBarrageSettingDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.ReplayBarrageSetting;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.ReplayBarrageSettingSpeed;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSBarrageSettingSpeedSeek extends AbstractC18494076b {
    public VSBarrageSettingSpeedSeek() {
        throw null;
    }

    @Override // X.AbstractC18494076b
    public String getTitle() {
        return "速度";
    }

    @Override // X.AbstractC18494076b
    public int getStepCount() {
        return ReplayBarrageSettingSpeed.values().length - 1;
    }

    @Override // X.AbstractC18494076b
    public final String D1(int i) {
        ReplayBarrageSettingSpeed.Companion.getClass();
        return C076Y.LIZ(i).getDes();
    }

    @Override // X.AbstractC18494076b
    public final int E1(ReplayBarrageSetting barrageSetting) {
        Intrinsics.checkNotNullParameter(barrageSetting, "barrageSetting");
        return barrageSetting.getSpeed().getLevel();
    }

    @Override // X.AbstractC18494076b
    public final void H1(int i) {
        InterfaceC1162704Zy<ReplayBarrageSetting> interfaceC1162704ZyZk1;
        ReplayBarrageSetting value;
        ReplayBarrageSettingDataContext.f.getClass();
        ReplayBarrageSettingDataContext replayBarrageSettingDataContextLIZ = C1740206kv.LIZ();
        if (replayBarrageSettingDataContextLIZ != null && (interfaceC1162704ZyZk1 = replayBarrageSettingDataContextLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
            ReplayBarrageSettingSpeed.Companion.getClass();
            value.setSpeed(C076Y.LIZ(i));
        }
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
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.set.danmuinterceptor.VSBarrageSettingSpeedSeek", "com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_setting_danmuinterceptor_VSBarrageSettingSpeedSeek_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSBarrageSettingSpeedSeek(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
