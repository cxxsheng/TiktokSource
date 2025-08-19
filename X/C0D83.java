package X;

import Y.ACListenerS44S0100000_7;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0D83, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D83 extends LinearLayout implements InterfaceC601020Naz {
    public final LifecycleOwner a;
    public final View b;
    public final ViewGroup c;
    public final long d;
    public final Function0<Unit> e;
    public final ImageView f;
    public final int g;
    public final int h;
    public final int i;

    public final LifecycleOwner getLifecycleOwner() {
        return this.a;
    }

    @Override // X.InterfaceC601020Naz
    public final void LJIIL() {
        ViewGroup viewGroup;
        int width = this.b.getWidth();
        int height = this.b.getHeight();
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this.b, iArr);
        C333070Cus.LJ(this.f, RangesKt___RangesKt.coerceAtLeast((((ScreenUtils.getScreenWidth(getContext()) - iArr[0]) - (width / 2)) - this.h) - (this.g / 2), 0));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.rightMargin = this.h;
        layoutParams.topMargin = iArr[1] + height + this.i;
        layoutParams.gravity = 8388661;
        ViewParent parent = getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
        }
        ViewGroup viewGroup2 = this.c;
        if (viewGroup2 != null) {
            viewGroup2.addView(this, layoutParams);
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECStoreShareGuideBubbleView_popUpBelow");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0D85
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0D83 c0d83 = this.a;
                ViewGroup viewGroup3 = c0d83.c;
                if (viewGroup3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, c0d83);
                }
                C600720NaV c600720NaVLIZ = C600710NaU.LIZ.LIZ(c0d83.a);
                c600720NaVLIZ.LIZLLL();
                C600720NaV.LJ(c600720NaVLIZ);
            }
        }, this.d);
        this.e.invoke();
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.v.ECStoreShareGuideBubbleView", "com_bytedance_android_shopping_store_home_view_ECStoreShareGuideBubbleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0D83(Context context, LifecycleOwner lifecycleOwner, View anchorView, ViewGroup viewGroup, String contentString, long j, Function0 showAction) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(contentString, "contentString");
        Intrinsics.checkNotNullParameter(showAction, "showAction");
        this.a = lifecycleOwner;
        this.b = anchorView;
        this.c = viewGroup;
        this.d = j;
        this.e = showAction;
        this.g = C357840Dtj.LIZIZ(20);
        this.h = C357840Dtj.LIZIZ(4);
        this.i = C357840Dtj.LIZIZ(2);
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0ec2, this, true);
        setOrientation(1);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g_1_res_0x7f0a32ca);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g9__res_0x7f0a32ab);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.g99);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS44S0100000_7(this, 71));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "apply(...)");
        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2).setText(contentString);
    }
}
