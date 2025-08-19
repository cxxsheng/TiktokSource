package X;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1309700k4r {
    public final Context LIZ;

    public C1309700k4r(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    public static void LIZ(View view, C1309730k4u c1309730k4u, boolean z) {
        view.setTag(R.id.z7g, c1309730k4u.LIZLLL);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.desc);
        if (imageView != null) {
            imageView.setImageResource(c1309730k4u.LIZJ);
        }
        if (textView != null) {
            textView.setText(c1309730k4u.LIZ);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getContext().getResources(), c1309730k4u.LIZIZ));
        }
        if (z && textView != null) {
            textView.setTextSize(1, 11.0f);
        }
    }
}
