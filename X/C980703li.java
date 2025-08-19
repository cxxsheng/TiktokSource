package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;

/* renamed from: X.03li, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C980703li extends RecyclerView.ViewHolder {
    public final ImageView a;

    public C980703li(ViewGroup viewGroup) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0f91, viewGroup, false));
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.iv_image);
        this.a = imageView;
        if (TiktokSkinHelper.isNightMode()) {
            imageView.setImageResource(R.drawable.__res_0x7f081be4);
        } else {
            imageView.setImageResource(R.drawable.__res_0x7f081be3);
        }
    }
}
