package com.bytedance.android.livesdk.gamesticker.t01;

import X.C0XNL;
import X.C541610L5w;
import X.C830890Wbs;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.livesdk.chatroom.model.T01RoleInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class T01GameRoleView extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public String d;
    public String e;
    public String f;
    public T01RoleInfo g;

    public View getView() {
        return this;
    }

    public final T01RoleInfo getRoleInfo() {
        return this.g;
    }

    private final SmartImageView getRoleIconView() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    private final TextView getRoleNameView() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getRoleTagView() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gam10.t01.T01GameRoleView", "com_bytedance_android_livesdk_gamesticker_t01_T01GameRoleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setRoleInfo(T01RoleInfo t01RoleInfo) {
        String strLIZ;
        int i = 8;
        String str = "";
        if (t01RoleInfo == null) {
            this.g = t01RoleInfo;
            setVisibility(8);
            this.d = "";
            this.e = "";
            return;
        }
        String strLIZIZ = t01RoleInfo.LIZIZ();
        if (strLIZIZ != null && strLIZIZ.length() != 0 && (strLIZ = t01RoleInfo.LIZ()) != null && strLIZ.length() != 0) {
            String strLIZIZ2 = t01RoleInfo.LIZIZ();
            if (strLIZIZ2 == null) {
                strLIZIZ2 = "";
            }
            this.d = strLIZIZ2;
            String strLIZ2 = t01RoleInfo.LIZ();
            if (strLIZ2 == null) {
                strLIZ2 = "";
            }
            this.e = strLIZ2;
            String strLIZJ = t01RoleInfo.LIZJ();
            if (strLIZJ != null) {
                str = strLIZJ;
            }
            this.f = str;
            this.g = t01RoleInfo;
            setVisibility(0);
            C830890Wbs.LIZ(LivePhotoEditExperiments.DEFAULT, getRoleNameView().getPaint());
            getRoleNameView().setText(this.d);
            getRoleTagView().setText(this.f);
            TextView roleTagView = getRoleTagView();
            if (this.f.length() > 0) {
                i = 0;
            }
            roleTagView.setVisibility(i);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(this.e);
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.roundAsCircle(true);
            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
            lightenImageRequestBuilderLoad.with(getRoleIconView().getContext());
            lightenImageRequestBuilderLoad.into(getRoleIconView());
            lightenImageRequestBuilderLoad.callerId("game_sticker");
            lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f08681f);
            lightenImageRequestBuilderLoad.display(new C541610L5w("role_icon"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T01GameRoleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 47));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 46));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 48));
        this.d = "";
        this.e = "";
        this.f = "";
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3c1b, this);
    }
}
