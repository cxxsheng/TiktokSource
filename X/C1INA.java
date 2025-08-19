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
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1INA, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1INA implements View.OnLayoutChangeListener {
    public float[] a;
    public float[] b;
    public final /* synthetic */ View c;
    public final /* synthetic */ View d;
    public final /* synthetic */ LokiLayoutParams e;

    public C1INA(View view, View view2, LokiLayoutParams lokiLayoutParams) {
        this.c = view;
        this.d = view2;
        this.e = lokiLayoutParams;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int iLIZ;
        int iHashCode;
        int iLIZ2;
        float[] fArr;
        Object parent = this.c.getParent();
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
                sb.append("layout changed no diff, at [createRightLayoutChangeListener], ");
                sb.append("left anchor = ");
                sb.append(this.d.getClass().getName());
                sb.append(", ");
                sb.append("lastLeftAnchorLTPoint = ");
                String string = Arrays.toString(this.a);
                Intrinsics.checkNotNullExpressionValue(string, "java.util.Arrays.toString(this)");
                sb.append(string);
                sb.append(", ");
                sb.append("lastLeftAnchorRBPoint = ");
                String string2 = Arrays.toString(this.b);
                Intrinsics.checkNotNullExpressionValue(string2, "java.util.Arrays.toString(this)");
                sb.append(string2);
                LokiLogger.LJ("LokiMatrixLpGenerator", StringBuilderCache.release(sb));
                return;
            }
            this.a = fArr2;
            this.b = fArr3;
            int width = view2.getWidth();
            ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
            if (layoutParams != null) {
                final RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                if (this.e.getRightToLeftOf() != null) {
                    int i9 = width - ((int) fArr2[0]);
                    Integer processedOffsetRight = this.e.getProcessedOffsetRight();
                    if (processedOffsetRight != null) {
                        iLIZ2 = C2334051GHw.LIZ(processedOffsetRight.intValue());
                    } else {
                        iLIZ2 = 0;
                    }
                    layoutParams2.rightMargin = i9 - iLIZ2;
                } else if (this.e.getRightToRightOf() != null) {
                    int i10 = width - ((int) fArr3[0]);
                    Integer processedOffsetRight2 = this.e.getProcessedOffsetRight();
                    if (processedOffsetRight2 != null) {
                        iLIZ = C2334051GHw.LIZ(processedOffsetRight2.intValue());
                    } else {
                        iLIZ = 0;
                    }
                    layoutParams2.rightMargin = i10 - iLIZ;
                }
                TimonTransmit.android_view_View_post(this.c, new Runnable() { // from class: X.1IJP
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
                pairArr[2] = TuplesKt.to("method", "createRightLayoutChangeListener");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("rightAnchorMatrix: ");
                sb2.append(matrix);
                sb2.append(", ");
                sb2.append("rightAnchorLTPoint: ");
                String string3 = Arrays.toString(fArr2);
                Intrinsics.checkNotNullExpressionValue(string3, "java.util.Arrays.toString(this)");
                sb2.append(string3);
                sb2.append(", ");
                sb2.append("rightAnchorRBPoint: ");
                String string4 = Arrays.toString(fArr3);
                Intrinsics.checkNotNullExpressionValue(string4, "java.util.Arrays.toString(this)");
                sb2.append(string4);
                pairArr[3] = TuplesKt.to("msg", StringBuilderCache.release(sb2));
                C1519230pWo.LIZ(4, "main_process", "依赖锚点位置计算", null, "LokiMatrixLpGenerator", MapsKt__MapsKt.mutableMapOf(pairArr));
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        }
    }
}
