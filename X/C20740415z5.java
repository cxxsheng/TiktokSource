package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.poi.model.PoiProduct;

/* renamed from: X.15z5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20740415z5 extends RecyclerView.ViewHolder {
    public ViewGroup a;
    public RemoteImageView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public TextView f;

    public C20740415z5(View view) {
        super(view);
        this.a = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container);
        this.b = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ma7);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ma8);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ma9);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ma__res_0x7f0a535d);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ma_);
    }

    public static void h2(PoiProduct poiProduct, EventMapBuilder eventMapBuilder) {
        int i = poiProduct.houseType;
        if (i != 1) {
            if (i == 2) {
                eventMapBuilder.appendParam("house_type", "old");
                return;
            }
            return;
        }
        eventMapBuilder.appendParam("house_type", "new");
    }
}
