package X;

import Y.ACListenerS48S0100000_11;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0J8v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C491420J8v extends RecyclerView.ViewHolder {
    public final RoundedImageView a;
    public final TextView b;
    public final TextView c;

    public C491420J8v(View view, ACListenerS48S0100000_11 aCListenerS48S0100000_11) {
        super(view);
        RoundedImageView roundedImageView = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q3k);
        this.a = roundedImageView;
        double microAppLogoCornerRadiusRatio = BdpCustomUiConfig.getMicroAppLogoCornerRadiusRatio();
        int i = (int) (roundedImageView.getLayoutParams().height * microAppLogoCornerRadiusRatio);
        if (Double.compare(microAppLogoCornerRadiusRatio, 0.5d) == 0) {
            roundedImageView.setIsOval(true);
        } else {
            roundedImageView.setCornerRadius(i);
        }
        roundedImageView.getContext();
        roundedImageView.setBorderWidth(C496360JRv.LIZIZ(1.0f));
        if (C492550JDe.LIZIZ == null) {
            C492550JDe.LIZIZ();
        }
        roundedImageView.setBorderColor(C492550JDe.LIZIZ.LJIIIZ);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q3n);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q3h);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, aCListenerS48S0100000_11);
    }
}
