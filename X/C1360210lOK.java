package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.CameraUIUnifyV1;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.CircleProgressView;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lOK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1360210lOK extends RecyclerView.ViewHolder {
    public static final int g = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 2.0f);
    public static final int h = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 3.0f);
    public static final RoundingParams i;
    public final InterfaceC1360200lOJ a;
    public final C1355040lFz b;
    public final SimpleDraweeView c;
    public final View d;
    public final CircleProgressView e;
    public C1359930lNs f;

    static {
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setCornersRadius(UIUtils.dip2Px(CukaieManifest.LIZ(), 8.0f));
        i = roundingParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1360210lOK(View itemView, C1360180lOH c1360180lOH, C1355040lFz c1355040lFz) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = c1360180lOH;
        this.b = c1355040lFz;
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.npc);
        this.c = simpleDraweeView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3_b_res_0x7f0ac43e);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CircleProgressView circleProgressView = (CircleProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kf__res_0x7f0a4712);
        this.e = circleProgressView;
        if (circleProgressView != null) {
            circleProgressView.setProgressColor(-1);
            circleProgressView.setMaxProgress(100);
            circleProgressView.setCircleWidth(g);
            circleProgressView.setBgCircleWidth(h);
        }
        C1373670lk2.LJ(itemView, 300, new ALambdaS554S0200000_29(this, itemView, 67));
        if (CameraUIUnifyV1.LIZ()) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f080513);
            }
            if (simpleDraweeView != null) {
                int iDip2Px = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 4.0f);
                simpleDraweeView.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
                simpleDraweeView.getHierarchy().setRoundingParams(i);
            }
        }
    }
}
