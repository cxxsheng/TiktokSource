package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.widget.OvalClipImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xFk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1816170xFk extends RecyclerView.ViewHolder {
    public final ViewGroup a;
    public final OvalClipImageView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1816170xFk(ViewGroup parent) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d4521, parent, false));
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = parent;
        this.b = (OvalClipImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3qe_res_0x7f0ac0f4);
    }
}
