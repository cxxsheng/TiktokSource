package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.popup.LiveRepelPopupRegion;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1438120nPz {
    public TextView LIZ;
    public View LIZIZ;
    public View LIZJ;

    public final void LIZ(View view, long j, String content) {
        View view2;
        Intrinsics.checkNotNullParameter(content, "content");
        if (view == null) {
            return;
        }
        View viewInflate = LayoutInflater.from(view.getContext()).inflate(R.layout.__res_0x7f0d4047, (ViewGroup) null);
        this.LIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ub9);
        this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ubv);
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uby);
        TextView textView = this.LIZ;
        if (textView != null) {
            textView.setText(content);
        }
        Object parent = view.getParent();
        if ((parent instanceof ViewGroup) && (view2 = (View) parent) != null) {
            int i = 4;
            if (view.getLeft() + (view.getWidth() / 2) < view2.getWidth() / 2) {
                View view3 = this.LIZJ;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                View view4 = this.LIZIZ;
                if (view4 != null) {
                    view4.setVisibility(4);
                }
                i = 3;
            } else {
                View view5 = this.LIZJ;
                if (view5 != null) {
                    view5.setVisibility(4);
                }
                View view6 = this.LIZIZ;
                if (view6 != null) {
                    view6.setVisibility(0);
                }
            }
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1438090nPw c1438090nPwLIZ = C1438080nPv.LIZ(context, LiveRepelPopupRegion.PREVIEW_FULL);
            c1438090nPwLIZ.l = true;
            c1438090nPwLIZ.f6901m = j;
            c1438090nPwLIZ.d = viewInflate;
            c1438090nPwLIZ.e = 0;
            c1438090nPwLIZ.LIZ();
            c1438090nPwLIZ.LJIIIIZZ(view, 1, i, 0, 0);
        }
    }
}
