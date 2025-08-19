package X;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallLayoutPreloadAB;

/* renamed from: X.0OCF, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OCF implements InterfaceC587300Mtx {
    public final Context LIZ;

    @Override // X.InterfaceC587300Mtx
    public final View LIZ() {
        Activity activity;
        if (this.LIZ == null) {
            return null;
        }
        if (MallLayoutPreloadAB.LIZ()) {
            AbsGlobalNitaView absGlobalNitaView = (AbsGlobalNitaView) Nita.INSTANCE.getNitaView("ECMallNoMoreFooterNitaView");
            Context context = this.LIZ;
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                return AbsGlobalNitaView.getReuseViewWithActvity$default(absGlobalNitaView, R.layout.__res_0x7f0d077e, activity, false, 4, null);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d077e, null, false);
    }

    @Override // X.InterfaceC587300Mtx
    public final View LIZIZ() {
        Activity activity;
        if (this.LIZ == null) {
            return null;
        }
        if (MallLayoutPreloadAB.LIZ()) {
            AbsGlobalNitaView absGlobalNitaView = (AbsGlobalNitaView) Nita.INSTANCE.getNitaView("ECMallHasMoreFooterNitaView");
            Context context = this.LIZ;
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                return AbsGlobalNitaView.getReuseViewWithActvity$default(absGlobalNitaView, R.layout.__res_0x7f0d077d, activity, false, 4, null);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d077d, null, false);
    }

    public C0OCF(Context context) {
        this.LIZ = context;
    }
}
