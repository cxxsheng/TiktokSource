package X;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1AaV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2186201AaV extends RecyclerView.ViewHolder {
    public final View a;
    public final SmartImageView b;
    public final TextView c;
    public final ImageView d;
    public final Animation e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2186201AaV(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uzt);
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uzu);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.uzv);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m9j);
        this.e = AnimationUtils.loadAnimation(itemView.getContext(), R.anim.__res_0x7f010494);
    }

    public final void h2(boolean z) {
        if (z) {
            this.d.setVisibility(0);
            TimonTransmit.android_view_View_post(this.d, new Runnable() { // from class: X.1AaW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d.clearAnimation();
                    C2186201AaV c2186201AaV = this.a;
                    c2186201AaV.d.startAnimation(c2186201AaV.e);
                }
            });
            return;
        }
        this.d.setVisibility(4);
        ImageView imageView = this.d;
        if (imageView == null) {
            return;
        }
        TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.1AaX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.d.clearAnimation();
            }
        });
    }
}
