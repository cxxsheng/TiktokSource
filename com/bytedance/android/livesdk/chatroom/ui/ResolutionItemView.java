package com.bytedance.android.livesdk.chatroom.ui;

import X.C07G4;
import X.C07G5;
import X.C0XNL;
import X.C1948207dN;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ResolutionItemView extends ConstraintLayout {
    public Function1<? super String, Unit> a;
    public Function1<? super String, Unit> b;
    public ConstraintLayout c;
    public TextView d;
    public TextView e;
    public View f;
    public TextView g;
    public final C07G5 h;

    public final Function1<String, Unit> getSelectedCallback() {
        return this.a;
    }

    public final Function1<String, Unit> getToastAction() {
        return this.b;
    }

    public final int getHighFramerateThresh() {
        return new SettingKey<C1948207dN>() { // from class: X.07dT
            {
                new C1948207dN();
                new C1948207dN();
            }
        }.getValue().LJ();
    }

    public final void setToastAction(Function1<? super String, Unit> function1) {
        this.b = function1;
    }

    public final void setSelectedCallback(Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.a = function1;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.ResolutionItemView", "com_bytedance_android_livesdk_chatroom_ui_ResolutionItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResolutionItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.a = AFLambdaS355S0000000_3.get$arr$(242);
        this.h = C07G4.LIZ.getValue();
    }
}
