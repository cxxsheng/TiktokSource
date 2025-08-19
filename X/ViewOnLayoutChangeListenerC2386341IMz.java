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
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import t.TimonTransmit;

/* renamed from: X.1IMz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class ViewOnLayoutChangeListenerC2386341IMz implements View.OnLayoutChangeListener {
    public Rect a;
    public Rect b;
    public final /* synthetic */ View c;
    public final /* synthetic */ View d;
    public final /* synthetic */ LokiLayoutParams e;

    public ViewOnLayoutChangeListenerC2386341IMz(View view, View view2, LokiLayoutParams lokiLayoutParams) {
        this.c = view;
        this.d = view2;
        this.e = lokiLayoutParams;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int iLIZ;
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
                sb.append("layout changed no diff, at [createBottomLayoutChangeListener], ");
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
            int iHeight = rectLIZIZ.height();
            int i9 = rectLIZIZ2.top;
            int i10 = rectLIZIZ.top;
            int i11 = i9 - i10;
            int i12 = rectLIZIZ2.bottom - i10;
            ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
            if (layoutParams != null) {
                final RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                if (this.e.getBottomToTopOf() != null) {
                    int i13 = iHeight - i11;
                    Integer processedOffsetBottom = this.e.getProcessedOffsetBottom();
                    if (processedOffsetBottom != null) {
                        iLIZ2 = C2334051GHw.LIZ(processedOffsetBottom.intValue());
                    } else {
                        iLIZ2 = 0;
                    }
                    layoutParams2.bottomMargin = i13 - iLIZ2;
                } else if (this.e.getBottomToBottomOf() != null) {
                    int i14 = iHeight - i12;
                    Integer processedOffsetBottom2 = this.e.getProcessedOffsetBottom();
                    if (processedOffsetBottom2 != null) {
                        iLIZ = C2334051GHw.LIZ(processedOffsetBottom2.intValue());
                    } else {
                        iLIZ = 0;
                    }
                    layoutParams2.bottomMargin = i14 - iLIZ;
                }
                TimonTransmit.android_view_View_post(this.c, new Runnable() { // from class: X.1IJG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.c, layoutParams2);
                    }
                });
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("rectOfParent ");
                sb2.append(rectLIZIZ);
                sb2.append(", rectOfAnchor ");
                sb2.append(rectLIZIZ2);
                sb2.append(", containerParentHeight ");
                sb2.append(iHeight);
                C1519230pWo.LIZ(4, "main_process", "依赖锚点位置计算", null, "LokiLpGenerator", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchorHashCode", String.valueOf(this.d.hashCode())), TuplesKt.to("state", "layoutChange state"), TuplesKt.to("method", "createBottomLayoutChangeListener"), TuplesKt.to("msg", StringBuilderCache.release(sb2))));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
    }
}
