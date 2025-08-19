package com.bytedance.android.livesdk.gamesticker.hok;

import X.C0XNL;
import X.C1HQH;
import X.C541610L5w;
import X.C830890Wbs;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.livesdk.chatroom.model.RoleInfo;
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
public final class HokGameRoleView extends LinearLayout implements C1HQH {
    public final Lazy a;
    public final Lazy b;
    public String c;
    public String d;
    public RoleInfo e;

    @Override // X.C1HQH
    public View getView() {
        return this;
    }

    public final RoleInfo getRoleInfo() {
        return this.e;
    }

    @Override // X.C1HQH
    public final void LLILLJJLI() {
        setRoleInfo(null);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gam10.hok.HokGameRoleView", "com_bytedance_android_livesdk_gamesticker_hok_HokGameRoleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setRoleInfo(RoleInfo roleInfo) {
        String strLIZJ;
        String strLJFF;
        String strLIZIZ;
        String str = "";
        if (roleInfo == null) {
            this.e = roleInfo;
            setVisibility(8);
            this.c = "";
            this.d = "";
            return;
        }
        String strLIZ = roleInfo.LIZ();
        if (strLIZ != null && strLIZ.length() != 0 && (strLIZIZ = roleInfo.LIZIZ()) != null && strLIZIZ.length() != 0) {
            String strLIZ2 = roleInfo.LIZ();
            if (strLIZ2 == null) {
                strLIZ2 = "";
            }
            this.c = strLIZ2;
            String strLIZIZ2 = roleInfo.LIZIZ();
            if (strLIZIZ2 != null) {
                str = strLIZIZ2;
            }
            this.d = str;
            if (this.c.length() <= 0 || this.d.length() <= 0) {
                return;
            }
        } else {
            String strLJ = roleInfo.LJ();
            if (strLJ != null && strLJ.length() != 0 && (strLJFF = roleInfo.LJFF()) != null && strLJFF.length() != 0) {
                String strLJ2 = roleInfo.LJ();
                if (strLJ2 == null) {
                    strLJ2 = "";
                }
                this.c = strLJ2;
                String strLJFF2 = roleInfo.LJFF();
                if (strLJFF2 != null) {
                    str = strLJFF2;
                }
                this.d = str;
                if (this.c.length() <= 0 || this.d.length() <= 0) {
                    return;
                }
            } else {
                String strLIZLLL = roleInfo.LIZLLL();
                if (strLIZLLL != null && strLIZLLL.length() != 0 && (strLIZJ = roleInfo.LIZJ()) != null && strLIZJ.length() != 0) {
                    String strLIZLLL2 = roleInfo.LIZLLL();
                    if (strLIZLLL2 == null) {
                        strLIZLLL2 = "";
                    }
                    this.c = strLIZLLL2;
                    String strLIZJ2 = roleInfo.LIZJ();
                    if (strLIZJ2 != null) {
                        str = strLIZJ2;
                    }
                    this.d = str;
                    if (this.c.length() <= 0 || this.d.length() <= 0) {
                        return;
                    }
                } else if (this.c.length() <= 0 || this.d.length() <= 0) {
                    return;
                }
            }
        }
        this.e = roleInfo;
        setVisibility(0);
        C830890Wbs.LIZ(LivePhotoEditExperiments.DEFAULT, getRoleNameView().getPaint());
        getRoleNameView().setText(this.c);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(this.d);
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.roundAsCircle(true);
        lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
        lightenImageRequestBuilderLoad.with(getRoleIconView().getContext());
        lightenImageRequestBuilderLoad.into(getRoleIconView());
        lightenImageRequestBuilderLoad.callerId("game_sticker");
        lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f08681f);
        lightenImageRequestBuilderLoad.display(new C541610L5w("role_icon"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HokGameRoleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 43));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 42));
        this.c = "";
        this.d = "";
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3c13, this);
    }
}
