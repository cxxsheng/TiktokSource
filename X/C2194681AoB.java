package X;

import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AoB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194681AoB extends RecyclerView.ViewHolder {
    public final View a;
    public final Fragment b;
    public final DuxTextView c;
    public final DuxTextView d;
    public final DuxTextView e;
    public final DuxTextView f;
    public final RemoteImageView g;
    public final DuxTextView h;
    public final ImageView i;
    public final Lazy j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2194681AoB(MDBaseFragment hostFragment, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(hostFragment, "hostFragment");
        this.a = itemView;
        this.b = hostFragment;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 393));
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2n__res_0x7f0aba4c);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2n8_res_0x7f0aba48);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2n__res_0x7f0aba4a);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2n__res_0x7f0aba4b);
        this.g = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_q_res_0x7f0a58f6);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2n9_res_0x7f0aba49);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_r_res_0x7f0a58f7);
    }
}
