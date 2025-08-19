package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1INF, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1INF implements View.OnLayoutChangeListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ LokiLayoutParams b;

    public C1INF(View view, LokiLayoutParams lokiLayoutParams) {
        this.a = view;
        this.b = lokiLayoutParams;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View slotView, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            Lazy lazy = LokiLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("layout changed no diff, at [createParentWidthChangeListener], view = ");
            sb.append(slotView.getClass().getName());
            LokiLogger.LJ("LokiMatrixLpGenerator", StringBuilderCache.release(sb));
            return;
        }
        Lazy lazy2 = LokiLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("WIDTH ~ slot view layout changed, slot width = ");
        Intrinsics.checkNotNullExpressionValue(slotView, "slotView");
        sb2.append(slotView.getWidth());
        LokiLogger.LIZ("LokiMatrixLpGenerator", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("WIDTH ~ slot view layout changed, left = ");
        sb3.append(i);
        sb3.append(", top = ");
        sb3.append(i2);
        sb3.append(", right = ");
        sb3.append(i3);
        sb3.append(", bottom = ");
        sb3.append(i4);
        sb3.append(',');
        sb3.append(" oldLeft = ");
        sb3.append(i5);
        sb3.append(", oldTop = ");
        sb3.append(i6);
        sb3.append(", oldRight = ");
        sb3.append(i7);
        sb3.append(", oldBottom = ");
        sb3.append(i8);
        LokiLogger.LIZ("LokiMatrixLpGenerator", StringBuilderCache.release(sb3));
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        if (layoutParams != null) {
            final RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            ViewGroup.LayoutParams layoutParams3 = slotView.getLayoutParams();
            if (layoutParams3 != null && layoutParams3.width == -2) {
                layoutParams2.width = -2;
            } else {
                int width = slotView.getWidth();
                Integer processedOffsetLeft = this.b.getProcessedOffsetLeft();
                Intrinsics.checkNotNull(processedOffsetLeft);
                int iLIZ = width - C2334051GHw.LIZ(processedOffsetLeft.intValue());
                Integer processedOffsetRight = this.b.getProcessedOffsetRight();
                Intrinsics.checkNotNull(processedOffsetRight);
                int iLIZ2 = iLIZ + C2334051GHw.LIZ(processedOffsetRight.intValue());
                layoutParams2.width = iLIZ2;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("WIDTH ~ target view width = ");
                sb4.append(iLIZ2);
                LokiLogger.LIZ("LokiMatrixLpGenerator", StringBuilderCache.release(sb4));
            }
            TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.1INL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.a, layoutParams2);
                    LokiLogger.LIZ("LokiMatrixLpGenerator", "WIDTH ~ target view width set success");
                }
            });
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    }
}
