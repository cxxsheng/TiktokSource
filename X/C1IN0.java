package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import t.TimonTransmit;

/* renamed from: X.1IN0, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IN0 implements View.OnLayoutChangeListener {
    public Rect a;
    public Rect b;
    public final /* synthetic */ View c;
    public final /* synthetic */ View d;
    public final /* synthetic */ LokiLayoutParams e;

    public C1IN0(View view, View view2, LokiLayoutParams lokiLayoutParams) {
        this.c = view;
        this.d = view2;
        this.e = lokiLayoutParams;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int iLIZ;
        int iHashCode;
        int iLIZ2;
        Rect rect;
        Object parent = this.c.getParent();
        String name = null;
        if (!(parent instanceof View)) {
            parent = null;
        }
        View view2 = (View) parent;
        if (view2 != null) {
            Rect rectLIZIZ = C2334051GHw.LIZIZ(view2);
            Rect rectLIZIZ2 = C2334051GHw.LIZIZ(this.d);
            Rect rect2 = this.a;
            if (rect2 != null && rect2.equals(rectLIZIZ) && (rect = this.b) != null && rect.equals(rectLIZIZ2)) {
                Lazy lazy = LokiLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("layout changed no diff, at [createLeftLayoutChangeListener], ");
                sb.append("anchor = ");
                sb.append(this.d.getClass().getName());
                sb.append(", ");
                sb.append("v = ");
                if (view != null) {
                    name = view.getClass().getName();
                }
                sb.append(name);
                LokiLogger.LJ("LokiLpGenerator", StringBuilderCache.release(sb));
                return;
            }
            this.a = rectLIZIZ;
            this.b = rectLIZIZ2;
            ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
            if (layoutParams != null) {
                final RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                if (this.e.getLeftToLeftOf() != null) {
                    int i9 = rectLIZIZ2.left - rectLIZIZ.left;
                    Integer processedOffsetLeft = this.e.getProcessedOffsetLeft();
                    if (processedOffsetLeft != null) {
                        iLIZ2 = C2334051GHw.LIZ(processedOffsetLeft.intValue());
                    } else {
                        iLIZ2 = 0;
                    }
                    layoutParams2.leftMargin = i9 + iLIZ2;
                } else if (this.e.getLeftToRightOf() != null) {
                    int i10 = rectLIZIZ2.right - rectLIZIZ.left;
                    Integer processedOffsetLeft2 = this.e.getProcessedOffsetLeft();
                    if (processedOffsetLeft2 != null) {
                        iLIZ = C2334051GHw.LIZ(processedOffsetLeft2.intValue());
                    } else {
                        iLIZ = 0;
                    }
                    layoutParams2.leftMargin = i10 + iLIZ;
                }
                TimonTransmit.android_view_View_post(this.c, new Runnable() { // from class: X.1IJI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.c, layoutParams2);
                    }
                });
                Pair[] pairArr = new Pair[4];
                if (view != null) {
                    iHashCode = view.hashCode();
                } else {
                    iHashCode = 0;
                }
                pairArr[0] = TuplesKt.to("anchorHashCode", String.valueOf(iHashCode));
                pairArr[1] = TuplesKt.to("state", "layoutChange state");
                pairArr[2] = TuplesKt.to("method", "createLeftLayoutChangeListener");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("rectOfParent ");
                sb2.append(rectLIZIZ);
                sb2.append(", rectOfAnchor ");
                sb2.append(rectLIZIZ2);
                pairArr[3] = TuplesKt.to("msg", StringBuilderCache.release(sb2));
                C1519230pWo.LIZ(4, "main_process", "依赖锚点位置计算", null, "LokiLpGenerator", MapsKt__MapsKt.mutableMapOf(pairArr));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
    }
}
