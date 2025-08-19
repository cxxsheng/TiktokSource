package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03yX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1060203yX extends RelativeLayout implements InterfaceC1476250oPU {
    public Map<Integer, View> a;
    public final View b;

    public final InterfaceC1060403yZ getListener() {
        return null;
    }

    public final void setListener(InterfaceC1060403yZ interfaceC1060403yZ) {
    }

    public final View getView() {
        return this.b;
    }

    public final View LIZ() {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(R.id.s5v));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s5v);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(R.id.s5v), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC1476250oPU
    public final void LJIIZILJ(Function0<Unit> endAction) {
        Intrinsics.checkNotNullParameter(endAction, "endAction");
        C03ZW.LIZ(this.b, 250L, 0.0f, endAction);
    }

    @Override // X.InterfaceC1476250oPU
    public final void LJJIJIIJIL(Function0<Unit> endAction) {
        Intrinsics.checkNotNullParameter(endAction, "endAction");
        C03ZW.LJ(this.b, endAction);
    }

    @Override // X.InterfaceC1476250oPU
    public final void LJJJIL(Function0<Unit> onHide) {
        Intrinsics.checkNotNullParameter(onHide, "onHide");
        C03ZW.LIZJ(this.b, 250L, 0.0f, onHide);
    }

    @Override // X.InterfaceC1476250oPU
    public final void LJJJJZI(Function0<Unit> onHide) {
        Intrinsics.checkNotNullParameter(onHide, "onHide");
        C03ZW.LJFF(this.b, onHide);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1060203yX(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d3ff0, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.b = viewInflate;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.v.FlowItemView", "com_bytedance_android_live_broadcastgame_opengame_view_FlowItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1476250oPU
    public final void LJJJLIIL(int i, Function1<? super Integer, Unit> onTextWidthUpdated) {
        Intrinsics.checkNotNullParameter(onTextWidthUpdated, "onTextWidthUpdated");
        TextView textView = (TextView) LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('+');
        sb.append(i);
        textView.setText(StringBuilderCache.release(sb));
        LIZ().measure(0, 0);
        onTextWidthUpdated.invoke(Integer.valueOf(LIZ().getMeasuredWidth()));
    }
}
