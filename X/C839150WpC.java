package X;

import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WpC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C839150WpC {
    public final View LIZ;
    public ImageView LIZIZ;
    public TextView LIZJ;
    public TextView LIZLLL;

    public C839150WpC(View contentView) {
        ViewParent parent;
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.LIZ = contentView;
        this.LIZIZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.m6y);
        this.LIZJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.tv_title);
        this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id._13__res_0x7f0ab684);
        TextView textView = this.LIZJ;
        if (textView != null && (parent = textView.getParent()) != null) {
            parent.requestLayout();
        }
    }
}
