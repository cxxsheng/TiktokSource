package com.bytedance.android.live.effect.sticker.ui;

import X.C0XNL;
import X.InterfaceC845960X0l;
import X.InterfaceC846000X0p;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.effect.sticker.ui.StickerFavoriteView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class StickerFavoriteView extends LinearLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public boolean f;
    public Sticker g;
    public boolean h;
    public InterfaceC846000X0p i;
    public boolean j;
    public Sticker k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5781m;

    public final InterfaceC846000X0p getFavoriteStatusListener() {
        return this.i;
    }

    public final boolean getShowEnable() {
        return this.j;
    }

    private final View getClickProxy() {
        return (View) this.c.getValue();
    }

    public final StickerFavoriteImageView getMIconIV() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (StickerFavoriteImageView) value;
    }

    public final TextView getMTipTV() {
        return (TextView) this.b.getValue();
    }

    public final String getMTipTextNormal() {
        return (String) this.d.getValue();
    }

    public final String getMTipTextSelected() {
        return (String) this.e.getValue();
    }

    public final void setFavoriteStatusListener(InterfaceC846000X0p interfaceC846000X0p) {
        this.i = interfaceC846000X0p;
    }

    public final void setShowEnable(boolean z) {
        this.j = z;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.StickerFavoriteView", "com_bytedance_android_live_effect_sticker_ui_StickerFavoriteView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(Sticker sticker, boolean z) {
        if (!this.h) {
            this.k = sticker;
            this.l = z;
            this.f5781m = true;
            return;
        }
        LIZIZ(sticker, z, new ALambdaS851S0100000_20(this, 30));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerFavoriteView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 28));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 29));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 27));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(context, 30));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(context, 31));
        this.h = true;
        this.j = true;
        this.l = true;
        LinearLayout.inflate(context, R.layout.__res_0x7f0d3b02, this);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.android.live.effect.sticker.ui.StickerFavoriteView$bindClickListener$listener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, StickerFavoriteView$bindClickListener$listener$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(StickerFavoriteView$bindClickListener$listener$1 stickerFavoriteView$bindClickListener$listener$1, View view) {
                stickerFavoriteView$bindClickListener$listener$1.getClass();
                if (view.getVisibility() == 0) {
                    StickerFavoriteView stickerFavoriteView = stickerFavoriteView$bindClickListener$listener$1.a;
                    if (stickerFavoriteView.h) {
                        stickerFavoriteView.h = false;
                        stickerFavoriteView.LIZIZ(stickerFavoriteView.g, !stickerFavoriteView.f, new ALambdaS851S0100000_20(stickerFavoriteView, 26));
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + stickerFavoriteView$bindClickListener$listener$1.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.StickerFavoriteView$bindClickListener$listener$1", "com_bytedance_android_live_effect_sticker_ui_StickerFavoriteView$bindClickListener$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, onClickListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getClickProxy(), onClickListener);
        LiveAccessibilityHelper.LIZLLL(getClickProxy(), new AccessibilityDelegateCompat() { // from class: X.0X0o
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                String str;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClassName(Button.class.getName());
                if (this.a.f) {
                    str = "已收藏";
                } else {
                    str = "收藏";
                }
                info.setContentDescription(str);
            }
        });
        getMIconIV().setOnStateChangeListener(new InterfaceC845960X0l() { // from class: X.0X0n
            @Override // X.InterfaceC845960X0l
            public final void onAnimationEnd() {
                InterfaceC846000X0p favoriteStatusListener = this.LIZ.getFavoriteStatusListener();
                if (favoriteStatusListener != null) {
                    StickerFavoriteView stickerFavoriteView = this.LIZ;
                    favoriteStatusListener.LIZ(stickerFavoriteView.g, stickerFavoriteView.f);
                }
                StickerFavoriteView stickerFavoriteView2 = this.LIZ;
                stickerFavoriteView2.h = true;
                if (stickerFavoriteView2.f5781m) {
                    stickerFavoriteView2.f5781m = false;
                    stickerFavoriteView2.LIZ(stickerFavoriteView2.k, stickerFavoriteView2.l);
                }
            }

            @Override // X.InterfaceC845960X0l
            public final void onStateChange(int i) {
                if (i == 1) {
                    this.LIZ.getMIconIV().setSelected(this.LIZ.f);
                }
            }
        });
    }

    public final void LIZIZ(Sticker sticker, boolean z, Function0<Unit> function0) {
        if (!this.j) {
            setVisibility(8);
            return;
        }
        if (sticker == null) {
            setVisibility(4);
            return;
        }
        setVisibility(0);
        this.g = sticker;
        this.f = z;
        function0.invoke();
    }
}
