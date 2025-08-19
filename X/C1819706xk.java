package X;

import Y.ARunnableS342S0100000_3;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import t.TimonTransmit;

/* renamed from: X.06xk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1819706xk implements InterfaceC20610315e6 {
    public final /* synthetic */ C1819606xj LIZ;

    public C1819706xk(C1819606xj c1819606xj) {
        this.LIZ = c1819606xj;
    }

    @Override // X.InterfaceC20610315e6
    public final void onLoadError(Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadRecentContact fail");
        sb.append(th.getMessage());
        ALogger.e("QrCodeConfig", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC20610315e6
    public final void onLoadSuccess(List<C1585380rFV> list) {
        if (!list.isEmpty()) {
            C1585380rFV c1585380rFV = list.get(0);
            ImageModel imageModel = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, list.get(0).LJI);
            C1819606xj c1819606xj = this.LIZ;
            c1819606xj.v = true;
            View view = c1819606xj.u;
            if (view != null && c1819606xj.w != null) {
                if (view.getParent() != null) {
                    UtilityKotlinExtentionsKt.removeFromParent(this.LIZ.u);
                }
                C1819606xj c1819606xj2 = this.LIZ;
                ((ViewGroup) c1819606xj2.h).addView(c1819606xj2.u);
                this.LIZ.u.setVisibility(8);
                ViewGroup.LayoutParams layoutParams = this.LIZ.u.getLayoutParams();
                layoutParams.width = C1621630sBy.LIZJ(38.0f);
                layoutParams.height = C1621630sBy.LIZJ(38.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ.u, layoutParams);
                if (!c1585380rFV.LIZLLL) {
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.LIZ.w.getLayoutParams();
                    layoutParams2.addRule(14, -1);
                    layoutParams2.setMargins(C1621630sBy.LIZJ(3.0f), C1621630sBy.LIZJ(4.0f), C1621630sBy.LIZJ(3.0f), C1621630sBy.LIZJ(5.0f));
                    layoutParams2.width = C1621630sBy.LIZJ(31.0f);
                    layoutParams2.height = C1621630sBy.LIZJ(29.0f);
                    layoutParams2.topMargin = C1621630sBy.LIZJ(4.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ.w, layoutParams2);
                    C1819606xj c1819606xj3 = this.LIZ;
                    c1819606xj3.LIZJ(imageModel, c1819606xj3.w, null);
                } else {
                    ImageLoader.LIZ(this.LIZ.w, imageModel, C1621630sBy.LIZJ(29.0f), C1621630sBy.LIZJ(29.0f));
                }
                this.LIZ.w.setShareType(!c1585380rFV.LIZLLL ? 1 : 0);
            }
            int iIntValue = new SSettingKey<Integer>() { // from class: X.04V2
            }.getValue().intValue();
            View view2 = this.LIZ.h;
            if (view2 != null) {
                TimonTransmit.android_view_View_postDelayed(view2, new ARunnableS342S0100000_3(this, 38), iIntValue);
            }
        }
    }
}
