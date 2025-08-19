package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Of, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2151408Of extends RecyclerView.ViewHolder {
    public final ViewGroup a;
    public InterfaceC2151308Oe b;
    public final TextView c;
    public final int d;
    public final int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2151408Of(ViewGroup parent) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d29d0, parent, false));
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = parent;
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tut);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(parent.getContext(), R.color.__res_0x7f060245);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(parent.getContext(), R.color.__res_0x7f060242);
    }
}
