package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.FormItem;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h8N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1196560h8N extends FrameLayout implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int f = 0;
    public FeelGoodEntranceParams a;
    public FormItem b;
    public RecyclerView c;
    public long d;
    public final TransmitHandler e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            reset();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void reset() {
        LIZ();
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void LIZ() {
        ViewGroup viewGroup;
        setVisibility(8);
        ViewParent parent = getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
        }
        QmiHandler.removeCallbacksAndMessages2(this.e, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1196560h8N(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchFeelGoodBottomBarView_<init>_mainHandler");
        this.e = transmitHandler;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3228, this);
        this.c = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v59);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.SearchFeelGoodBottomBarView", "com_ss_android_ugc_aweme_discover_widget_SearchFeelGoodBottomBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r12) {
        /*
            r11 = this;
            java.lang.String r0 = "clickType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            X.0h8M r4 = X.C1196550h8M.a
            r8 = 0
            com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams r3 = r11.a
            java.lang.String r0 = "button_content"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r12)
            java.util.Map r9 = kotlin.collections.MapsKt.mapOf(r0)
            r4.getClass()
            java.util.HashMap<java.lang.String, X.0cOt> r1 = X.C1196550h8M.f
            r2 = 0
            if (r3 == 0) goto L55
            java.lang.String r0 = r3.LIZJ
        L1e:
            java.lang.Object r1 = r1.get(r0)
            X.0cOt r1 = (X.C1014600cOt) r1
            if (r1 == 0) goto L2a
            java.lang.String r5 = r1.LIZ
            if (r5 != 0) goto L2c
        L2a:
            java.lang.String r5 = ""
        L2c:
            java.lang.String r0 = r4.LJIIIZ(r3)
            if (r0 == 0) goto L33
            r5 = r0
        L33:
            if (r1 == 0) goto L53
            java.lang.String r6 = r1.LIZIZ
        L37:
            if (r3 == 0) goto L43
            java.lang.String r10 = r3.LJIILLIIL
            if (r10 != 0) goto L4b
            int r0 = r3.LIZLLL
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L43:
            boolean r0 = r4.LJIJI(r2)
            if (r0 == 0) goto L50
            java.lang.String r10 = "h5_page"
        L4b:
            r7 = -1
            r4.LJIILL(r5, r6, r7, r8, r9, r10)
            return
        L50:
            java.lang.String r10 = "pop_up"
            goto L4b
        L53:
            r6 = r2
            goto L37
        L55:
            r0 = r2
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1196560h8N.LIZIZ(java.lang.String):void");
    }
}
