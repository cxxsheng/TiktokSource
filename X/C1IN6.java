package X;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1IN6, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IN6 implements View.OnLayoutChangeListener {
    public float[] a;
    public float[] b;
    public final /* synthetic */ View c;
    public final /* synthetic */ View d;
    public final /* synthetic */ LokiLayoutParams e;

    public C1IN6(View view, View view2, LokiLayoutParams lokiLayoutParams) {
        this.c = view;
        this.d = view2;
        this.e = lokiLayoutParams;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int iLIZ;
        int iLIZ2;
        float[] fArr;
        Object parent = this.c.getParent();
        String name = null;
        if (!(parent instanceof View)) {
            parent = null;
        }
        View view2 = (View) parent;
        if (view2 != null) {
            Matrix matrix = new Matrix();
            C2334051GHw.LJFF(this.d, view2, matrix);
            float[] fArr2 = new float[2];
            float[] fArr3 = new float[2];
            matrix.mapPoints(fArr2, new float[]{0.0f, 0.0f});
            matrix.mapPoints(fArr3, new float[]{this.d.getWidth(), this.d.getHeight()});
            float[] fArr4 = this.a;
            if (fArr4 != null && C2334051GHw.LIZJ(fArr4, fArr2) && (fArr = this.b) != null && C2334051GHw.LIZJ(fArr, fArr3)) {
                Lazy lazy = LokiLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("layout changed no diff, at [createBottomLayoutChangeListener], ");
                sb.append("v = ");
                if (view != null) {
                    name = view.getClass().getName();
                }
                sb.append(name);
                sb.append("lastBottomAnchorLTPoint = ");
                String string = Arrays.toString(this.a);
                Intrinsics.checkNotNullExpressionValue(string, "java.util.Arrays.toString(this)");
                sb.append(string);
                sb.append(", ");
                sb.append("lastBottomAnchorLTPoint = ");
                String string2 = Arrays.toString(this.b);
                Intrinsics.checkNotNullExpressionValue(string2, "java.util.Arrays.toString(this)");
                sb.append(string2);
                LokiLogger.LJ("LokiMatrixLpGenerator", StringBuilderCache.release(sb));
                return;
            }
            this.a = fArr2;
            this.b = fArr3;
            int height = view2.getHeight();
            ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
            if (layoutParams != null) {
                final RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                if (this.e.getBottomToTopOf() != null) {
                    int i9 = height - ((int) fArr2[1]);
                    Integer processedOffsetBottom = this.e.getProcessedOffsetBottom();
                    if (processedOffsetBottom != null) {
                        iLIZ2 = C2334051GHw.LIZ(processedOffsetBottom.intValue());
                    } else {
                        iLIZ2 = 0;
                    }
                    layoutParams2.bottomMargin = i9 - iLIZ2;
                } else if (this.e.getBottomToBottomOf() != null) {
                    int i10 = height - ((int) fArr3[1]);
                    Integer processedOffsetBottom2 = this.e.getProcessedOffsetBottom();
                    if (processedOffsetBottom2 != null) {
                        iLIZ = C2334051GHw.LIZ(processedOffsetBottom2.intValue());
                    } else {
                        iLIZ = 0;
                    }
                    layoutParams2.bottomMargin = i10 - iLIZ;
                }
                TimonTransmit.android_view_View_post(this.c, new Runnable() { // from class: X.1IJM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.c, layoutParams2);
                    }
                });
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("bottomAnchorMatrix: ");
                sb2.append(matrix);
                sb2.append(", ");
                sb2.append("bottomAnchorLTPoint: ");
                String string3 = Arrays.toString(fArr2);
                Intrinsics.checkNotNullExpressionValue(string3, "java.util.Arrays.toString(this)");
                sb2.append(string3);
                sb2.append(", ");
                sb2.append("bottomAnchorRBPoint: ");
                String string4 = Arrays.toString(fArr3);
                Intrinsics.checkNotNullExpressionValue(string4, "java.util.Arrays.toString(this)");
                sb2.append(string4);
                C1519230pWo.LIZ(4, "main_process", "依赖锚点位置计算", null, "LokiMatrixLpGenerator", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchorHashCode", String.valueOf(this.d.hashCode())), TuplesKt.to("state", "layoutChange state"), TuplesKt.to("method", "createBottomLayoutChangeListener"), TuplesKt.to("msg", StringBuilderCache.release(sb2))));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
    }
}
