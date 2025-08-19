package X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.widget.CircleProgressView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0B1w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C285770B1w {
    public final int LIZ;
    public final ViewGroup LIZIZ;
    public HSImageView LIZJ;
    public TextView LIZLLL;
    public CircleProgressView LJ;
    public long LJFF;
    public ObjectAnimator LJI;
    public final Context LJII;
    public Bundle LJIIIIZZ;

    public C285770B1w(Context context, Lifecycle lifecycle, ViewGroup viewGroup) {
        this.LIZIZ = viewGroup;
        this.LJII = context;
        if (context != null) {
            this.LIZJ = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.user_avatar);
            this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.bkp);
            this.LJ = (CircleProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.dmb);
            UIUtils.updateLayout(viewGroup, -3, C1621630sBy.LIZJ(26.0f));
            viewGroup.setAlpha(0.9f);
        }
        this.LIZ = (int) UIUtils.dip2Px(context, 20.0f);
    }
}
