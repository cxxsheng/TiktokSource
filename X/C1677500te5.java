package X;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS446S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0te5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1677500te5 extends FrameLayout {
    public View a;
    public InterfaceC1677520te7 b;
    public boolean c;
    public final C1677510te6 d;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.c) {
            EventCenter.unregisterJsEventSubscriber("share_panel_close", this.d);
            this.c = false;
        }
    }

    public final void setActionListener(InterfaceC1677520te7 actionListener) {
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        this.b = actionListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0te6] */
    public C1677500te5(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2cff, this, true);
        this.d = new JsEventSubscriber() { // from class: X.0te6
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                InterfaceC1677520te7 interfaceC1677520te7;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual("share_panel_close", jsEvent.getEventName()) && (interfaceC1677520te7 = this.a.b) != null) {
                    interfaceC1677520te7.close();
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
                CatcherTrace.reportThrowable(e, "c.b.lo.l.sha.AnnieCardContainerView", "com_bytedance_locallife_live_share_AnnieCardContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setData(Map<String, ? extends Object> lynxData) {
        String str;
        Intrinsics.checkNotNullParameter(lynxData, "lynxData");
        Object obj = lynxData.get("url");
        Map<String, ? extends Object> map = null;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj2 = lynxData.get("data");
        if (obj2 instanceof Map) {
            map = (Map) obj2;
        }
        Uri uri = Uri.parse(str);
        if (uri != null) {
            if (getChildCount() > 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            }
            InterfaceC1677370tds interfaceC1677370tdsLJJIIJ = HostServiceUtilsKt.LJJIIJ();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            this.a = interfaceC1677370tdsLJJIIJ.LIZ(context, uri, AFLambdaS446S0000000_33.get$arr$(9), new ALambdaS864S0100000_33(this, 133));
            if (map != null) {
                HostServiceUtilsKt.LJJIIJ().LIZJ(this.a, map);
            }
            if (!this.c) {
                EventCenter.registerJsEventSubscriber("share_panel_close", this.d);
                this.c = true;
            }
        }
    }
}
