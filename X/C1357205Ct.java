package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Ct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1357205Ct extends RecyclerView.ViewHolder {
    public final HSImageView a;
    public final TextView b;
    public InterfaceC1357105Cs c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1357205Ct(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mvk);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._15m_res_0x7f0ab6b9);
    }
}
