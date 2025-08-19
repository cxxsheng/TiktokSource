package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.viewmodel.DeviceStatus;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.viewmodel.RoomStatus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05bv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1429605bv extends FrameLayout implements InterfaceC1429805bx {
    public final C1454450nqK a;
    public final DataCenter b;
    public View c;
    public TextView d;
    public final LifecycleRegistry e;
    public final C1429705bw f;

    public final DataCenter getDataCenter() {
        return this.b;
    }

    @Override // X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        return this.f;
    }

    public final C1454450nqK getViewModel() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tja);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tjc);
        LIZ(RoomStatus.LIVING.getType(), DeviceStatus.CONNECTING.getType());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 4705));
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.c.b.a.l.bro.v.PlayStatusView", "com_bytedance_android_live_broadcast_com_bytedance_android_live_broadcast_view_PlayStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(int i, View view) throws Resources.NotFoundException {
        if (view == null) {
            return;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i);
        Drawable background = view.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        } else if (background instanceof ShapeDrawable) {
            ((ShapeDrawable) background).getPaint().setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        } else {
            if (!(background instanceof ColorDrawable)) {
                return;
            }
            ((ColorDrawable) background).setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
        }
    }

    public final void LIZ(int i, int i2) {
        if (i == RoomStatus.PAUSE.getType()) {
            LIZIZ(R.color.__res_0x7f061dc2, this.c);
            TextView textView = this.d;
            if (textView != null) {
                textView.setText(getResources().getText(R.string.__res_0x7f1191b1));
                return;
            }
            return;
        }
        if (i2 == DeviceStatus.PLAYING.getType()) {
            LIZIZ(R.color.__res_0x7f061e8b, this.c);
            TextView textView2 = this.d;
            if (textView2 == null) {
                return;
            }
            textView2.setText(getResources().getText(R.string.__res_0x7f1191c7));
            return;
        }
        if (i2 != DeviceStatus.CONNECTING.getType()) {
            return;
        }
        LIZIZ(R.color.__res_0x7f061dc2, this.c);
        TextView textView3 = this.d;
        if (textView3 == null) {
            return;
        }
        textView3.setText(getResources().getText(R.string.__res_0x7f1191bf));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.05bw] */
    public C1429605bv(Context context, C1454450nqK c1454450nqK, DataCenter dataCenter) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c1454450nqK;
        this.b = dataCenter;
        this.e = new LifecycleRegistry(this);
        this.f = new AbstractC1430105c0() { // from class: X.05bw
            @Override // X.AbstractC1430105c0
            public final Lifecycle.State LIZLLL() {
                return this.a.e.getCurrentState();
            }

            @Override // androidx.lifecycle.Lifecycle
            public final void addObserver(LifecycleObserver observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                this.a.e.addObserver(observer);
            }

            @Override // androidx.lifecycle.Lifecycle
            public final void removeObserver(LifecycleObserver observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                this.a.e.removeObserver(observer);
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d38b7, this, true);
    }
}
