package com.bytedance.android.live.liveinteract.voicechat.view;

import X.C05UP;
import X.C0XNL;
import X.C1621630sBy;
import X.C308510BwM;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class VoiceChatRecyclerView extends LinkMicRecyclerView {
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final int k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5977m;

    private final Drawable getBlueTeamBg() {
        return (Drawable) this.h.getValue();
    }

    private final Rect getBlueTeamRect() {
        return (Rect) this.i.getValue();
    }

    private final Drawable getRedTeamBg() {
        return (Drawable) this.f.getValue();
    }

    private final Rect getRedTeamRect() {
        return (Rect) this.g.getValue();
    }

    private final C05UP getTeamFightDecoration() {
        return (C05UP) this.j.getValue();
    }

    public final void LJJ() {
        this.l = false;
        this.f5977m = false;
        removeItemDecoration(getTeamFightDecoration());
        invalidate();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.voi1.v.VoiceChatRecyclerView", "com_bytedance_android_live_liveinteract_voicechat_view_VoiceChatRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onDraw(Canvas c) {
        Intrinsics.checkNotNullParameter(c, "c");
        if (this.l && !C308510BwM.LJ()) {
            getRedTeamRect().right = (getWidth() / 2) - (this.k / 2);
            getRedTeamRect().bottom = getHeight();
            if (this.f5977m) {
                getRedTeamRect().top = (getHeight() * 95) / 285;
            }
            Drawable redTeamBg = getRedTeamBg();
            if (redTeamBg != null) {
                redTeamBg.setBounds(getRedTeamRect());
            }
            Drawable redTeamBg2 = getRedTeamBg();
            if (redTeamBg2 != null) {
                redTeamBg2.draw(c);
            }
            getBlueTeamRect().left = (getWidth() / 2) + (this.k / 2);
            getBlueTeamRect().right = getWidth();
            getBlueTeamRect().bottom = getHeight();
            if (this.f5977m) {
                getBlueTeamRect().top = (getHeight() * 95) / 285;
            }
            Drawable blueTeamBg = getBlueTeamBg();
            if (blueTeamBg != null) {
                blueTeamBg.setBounds(getBlueTeamRect());
            }
            Drawable blueTeamBg2 = getBlueTeamBg();
            if (blueTeamBg2 != null) {
                blueTeamBg2.draw(c);
            }
        }
        super.onDraw(c);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VoiceChatRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceChatRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS312S0000000_15.get$arr$(86));
        this.g = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS846S0100000_15(this, 193));
        this.h = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS312S0000000_15.get$arr$(85));
        this.i = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS846S0100000_15(this, 192));
        this.j = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS298S0000000_2.get$arr$(36));
        this.k = C1621630sBy.LIZJ(1.0f);
    }
}
