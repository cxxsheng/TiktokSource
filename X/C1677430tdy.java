package X;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tdy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1677430tdy extends FrameLayout {
    public HybridCard a;
    public InterfaceC1677460te1 b;
    public final C1677440tdz c;
    public boolean d;
    public final C1677450te0 e;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.d) {
            EventCenter.unregisterJsEventSubscriber("share_panel_close", this.e);
            this.d = false;
        }
    }

    public final void setActionListener(InterfaceC1677460te1 actionListener) {
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        this.b = actionListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0tdz] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0te0] */
    public C1677430tdy(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new CommonLifecycle() { // from class: X.0tdz
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                super.onLoadSuccess(view);
                C1677430tdy c1677430tdy = this.LIZ;
                c1677430tdy.addView(c1677430tdy.a);
                this.LIZ.getClass();
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str, String str2) {
                super.onLoadFail(view, str, str2);
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2245, this, true);
        this.e = new JsEventSubscriber() { // from class: X.0te0
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                InterfaceC1677460te1 interfaceC1677460te1;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual("share_panel_close", jsEvent.getEventName()) && (interfaceC1677460te1 = this.a.b) != null) {
                    interfaceC1677460te1.close();
                }
            }
        };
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.sha.AnnieCardContainerView", "com_ss_android_ugc_aweme_live_share_AnnieCardContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setData(Map<String, ? extends Object> lynxData) {
        String str;
        Map<String, ? extends Object> map;
        Intrinsics.checkNotNullParameter(lynxData, "lynxData");
        Object obj = lynxData.get("url");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj2 = lynxData.get("data");
        if (obj2 instanceof Map) {
            map = (Map) obj2;
        } else {
            map = null;
        }
        Uri uri = Uri.parse(str);
        if (uri != null) {
            if (getChildCount() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            }
            C14O7 c14o7LLF = LiveOuterService.LLLLLLIL().LLF();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            HybridCard hybridCardLIZIZ = c14o7LLF.LIZIZ(context, uri, this.c);
            this.a = hybridCardLIZIZ;
            if (map != null && hybridCardLIZIZ != null) {
                hybridCardLIZIZ.load(null, map);
            }
            if (!this.d) {
                EventCenter.registerJsEventSubscriber("share_panel_close", this.e);
                this.d = true;
            }
        }
    }
}
