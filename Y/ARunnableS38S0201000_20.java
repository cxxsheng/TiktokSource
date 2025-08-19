package Y;

import X.C834950WiQ;
import X.C850540XIb;
import X.C850570XIe;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.widget.TransparentCircleIconView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class ARunnableS38S0201000_20 implements Runnable {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS38S0201000_20 aRunnableS38S0201000_20) {
        C850540XIb this$0 = (C850540XIb) aRunnableS38S0201000_20.l0;
        int i = aRunnableS38S0201000_20.i2;
        View widgetView = (View) aRunnableS38S0201000_20.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(widgetView, "$widgetView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("post show image marginTop ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this$0.getClass();
        widgetView.setVisibility(0);
    }

    public static final void run$2(ARunnableS38S0201000_20 aRunnableS38S0201000_20) {
        C850570XIe this$0 = (C850570XIe) aRunnableS38S0201000_20.l0;
        int i = aRunnableS38S0201000_20.i2;
        View widgetView = (View) aRunnableS38S0201000_20.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(widgetView, "$widgetView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("post show image marginTop ");
        sb.append(i);
        StringBuilderCache.release(sb);
        this$0.getClass();
        widgetView.setVisibility(0);
    }

    public static final void run$1(ARunnableS38S0201000_20 aRunnableS38S0201000_20) {
        int width;
        View view;
        C834950WiQ c834950WiQ = (C834950WiQ) aRunnableS38S0201000_20.l0;
        int i = aRunnableS38S0201000_20.i2;
        C834950WiQ c834950WiQ2 = (C834950WiQ) aRunnableS38S0201000_20.l1;
        HSImageView hSImageView = c834950WiQ.c;
        if (hSImageView instanceof TransparentCircleIconView) {
            ((TransparentCircleIconView) hSImageView).setDrawAction(new AObjectS106S0101000_20(i, c834950WiQ, 0));
        }
        HSImageView hSImageView2 = c834950WiQ.d;
        if ((hSImageView2 instanceof TransparentCircleIconView) && hSImageView2.getVisibility() == 0) {
            ((TransparentCircleIconView) c834950WiQ.d).setDrawAction(new AObjectS106S0101000_20(i, c834950WiQ, 1));
        }
        View view2 = c834950WiQ.itemView;
        if (view2 != null && (view2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) c834950WiQ.itemView.getLayoutParams();
            if (i <= 0) {
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams.rightMargin = 0;
                return;
            }
            if (c834950WiQ.c == null) {
                return;
            }
            if (c834950WiQ2 != null && (view = c834950WiQ2.itemView) != null && c834950WiQ2.c != null) {
                width = (view.getWidth() - c834950WiQ2.c.getWidth()) / 2;
            } else {
                width = 0;
            }
            int width2 = (c834950WiQ.itemView.getWidth() - c834950WiQ.c.getWidth()) / 2;
            int i2 = ((-width) - width2) - c834950WiQ.j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preW=");
            sb.append(width);
            sb.append(" curW=");
            sb.append(width2);
            sb.append(" leftMargin=");
            sb.append(i2);
            ALogger.i("AudienceViewHolder", StringBuilderCache.release(sb));
            marginLayoutParams.leftMargin = i2;
            marginLayoutParams.rightMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c834950WiQ.itemView, marginLayoutParams);
        }
    }

    public ARunnableS38S0201000_20(C834950WiQ c834950WiQ, int i, C834950WiQ c834950WiQ2, int i2) {
        this.$t = i2;
        this.l0 = c834950WiQ;
        this.i2 = i;
        this.l1 = c834950WiQ2;
    }

    public ARunnableS38S0201000_20(C850540XIb c850540XIb, int i, CharSequence charSequence, int i2, View view, int i3) {
        this.$t = i3;
        this.l0 = c850540XIb;
        this.i2 = i;
        this.l1 = view;
    }

    public ARunnableS38S0201000_20(C850570XIe c850570XIe, int i, CharSequence charSequence, int i2, View view, int i3) {
        this.$t = i3;
        this.l0 = c850570XIe;
        this.i2 = i;
        this.l1 = view;
    }
}
