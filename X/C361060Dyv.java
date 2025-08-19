package X;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.shopping.yata.biz.popup.PopupLayer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Dyv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361060Dyv extends AbstractC360950Dyk {
    public final FrameLayout LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public final PopupLayer LJIIL() {
        return (PopupLayer) this.LIZJ.getValue();
    }

    @Override // X.AbstractC360950Dyk
    public final void LJI() {
        final Context contextLIZLLL = LIZLLL();
        if (contextLIZLLL != null) {
            LJIIL().LJIIIIZZ(new InterfaceC362430E2s() { // from class: X.0Dyw
                @Override // X.InterfaceC362430E2s
                public final Context getContext() {
                    return contextLIZLLL;
                }

                @Override // X.InterfaceC362430E2s
                public final FrameLayout.LayoutParams getLayoutParams() {
                    return new FrameLayout.LayoutParams(-1, -1);
                }

                @Override // X.InterfaceC362430E2s
                public final FrameLayout getHost() {
                    FrameLayout frameLayout = this.LIZIZ;
                    if (frameLayout == null) {
                        return new FrameLayout(contextLIZLLL);
                    }
                    return frameLayout;
                }
            });
        }
    }

    @Override // X.AbstractC360950Dyk
    public final void LJII() {
        C0E37 c0e37 = LJIIL().LIZLLL;
        if (c0e37 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("queue");
            c0e37 = null;
        }
        c0e37.LIZ.clear();
    }

    @Override // X.AbstractC360950Dyk
    public final void LJIIIIZZ() throws JSONException {
        C362460E2v c362460E2v;
        InterfaceC361150Dz4 interfaceC361150Dz4LIZ;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("visible", Boolean.FALSE);
            jSONObject.putOpt("timestamp", Long.valueOf(System.currentTimeMillis()));
            InterfaceC362450E2u interfaceC362450E2uLJIIIZ = LJIIL().LJIIIZ();
            if ((interfaceC362450E2uLJIIIZ instanceof C362460E2v) && (c362460E2v = (C362460E2v) interfaceC362450E2uLJIIIZ) != null && (interfaceC361150Dz4LIZ = c362460E2v.LIZ()) != null) {
                interfaceC361150Dz4LIZ.LIZIZ(jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.com7.CartPopupLayerComponent", "opau", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    @Override // X.AbstractC360950Dyk
    public final void LJIIIZ() throws JSONException {
        C362460E2v c362460E2v;
        InterfaceC361150Dz4 interfaceC361150Dz4LIZ;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("visible", Boolean.TRUE);
            jSONObject.putOpt("timestamp", Long.valueOf(System.currentTimeMillis()));
            InterfaceC362450E2u interfaceC362450E2uLJIIIZ = LJIIL().LJIIIZ();
            if ((interfaceC362450E2uLJIIIZ instanceof C362460E2v) && (c362460E2v = (C362460E2v) interfaceC362450E2uLJIIIZ) != null && (interfaceC361150Dz4LIZ = c362460E2v.LIZ()) != null) {
                interfaceC361150Dz4LIZ.LIZIZ(jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.com7.CartPopupLayerComponent", "ores3", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    public final void LJIILIIL() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup viewGroup;
        Integer numValueOf;
        FrameLayout frameLayout = this.LIZIZ;
        ViewParent parent = null;
        if (frameLayout != null) {
            parent = frameLayout.getParent();
        }
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null && (numValueOf = Integer.valueOf(viewGroup.indexOfChild(this.LIZIZ))) != null) {
            int iIntValue = numValueOf.intValue();
            if (numValueOf.intValue() == viewGroup.getChildCount() - 1) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup, iIntValue);
                viewGroup.addView(this.LIZIZ, viewGroup.getChildCount() - 2);
            }
        }
        FrameLayout frameLayout2 = this.LIZIZ;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = 0;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C361060Dyv(C360930Dyi objectContainer, FrameLayout frameLayout) {
        super(objectContainer);
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZIZ = frameLayout;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(422));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 634));
    }
}
