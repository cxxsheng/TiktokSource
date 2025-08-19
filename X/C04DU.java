package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.04DU, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04DU {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(final View subViewOfFrameLayout) {
        Intrinsics.checkNotNullParameter(subViewOfFrameLayout, "subViewOfFrameLayout");
        final ViewParent parent = subViewOfFrameLayout.getParent();
        if (!(parent instanceof FrameLayout) || ((View) parent).findViewWithTag("shadowView") != null) {
            return;
        }
        TimonTransmit.android_view_View_post(subViewOfFrameLayout, new Runnable() { // from class: X.04DT
            public CallbackRunnable _d_p;
            public final /* synthetic */ float a = 0.25f;
            public final /* synthetic */ float b = 0.2f;
            public final /* synthetic */ String e = "shadowView";

            @Override // java.lang.Runnable
            public final void run() {
                float f = this.a;
                float f2 = this.b;
                int measuredHeight = ((View) parent).getMeasuredHeight();
                Context context = subViewOfFrameLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                float f3 = measuredHeight;
                FrameLayout frameLayout = new FrameLayout(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
                View view = new View(context);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) (f * f3));
                ViewCompat.setBackground(view, ResourcesCompat.getDrawable(context.getResources(), R.drawable.__res_0x7f085aaa, context.getTheme()));
                frameLayout.addView(view, layoutParams);
                View view2 = new View(context);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, (int) (f2 * f3));
                layoutParams2.gravity = 80;
                ViewCompat.setBackground(view2, ResourcesCompat.getDrawable(context.getResources(), R.drawable.__res_0x7f085aa9, context.getTheme()));
                frameLayout.addView(view2, layoutParams2);
                frameLayout.setTag(this.e);
                ViewParent viewParent = parent;
                ((ViewGroup) viewParent).addView(frameLayout, ((ViewGroup) viewParent).indexOfChild(subViewOfFrameLayout) + 1);
            }
        });
    }
}
