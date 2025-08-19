package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.CircleProgressView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lNn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1359880lNn extends RecyclerView.ViewHolder {
    public static final int d = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 2.0f);
    public static final int e = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 3.0f);
    public final CircleProgressView a;
    public final SimpleDraweeView b;
    public final View c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1359880lNn(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.b = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.npc);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3_b_res_0x7f0ac43e);
        CircleProgressView circleProgressView = (CircleProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kf__res_0x7f0a4712);
        this.a = circleProgressView;
        if (circleProgressView != null) {
            circleProgressView.setProgressColor(-1);
            circleProgressView.setMaxProgress(100);
            circleProgressView.setCircleWidth(d);
            circleProgressView.setBgCircleWidth(e);
        }
    }
}
