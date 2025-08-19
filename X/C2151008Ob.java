package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Ob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2151008Ob extends RecyclerView.ViewHolder {
    public InterfaceC2150908Oa a;
    public final TextView b;
    public final int c;
    public final int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2151008Ob(ViewGroup parent) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d29d0, parent, false));
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tut);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(parent.getContext(), R.color.TextPrimary);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(parent.getContext(), R.color.__res_0x7f060180);
    }
}
