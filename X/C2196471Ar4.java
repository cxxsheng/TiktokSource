package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ar4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196471Ar4 extends RecyclerView.ViewHolder {
    public final C05C6 a;
    public final RemoteImageView b;
    public final RemoteImageView c;
    public final View d;
    public final DuxTextView e;
    public final DuxTextView f;
    public final DuxTextView g;
    public final DuxTextView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2196471Ar4(View itemView, C05C6 interaction) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.a = interaction;
        this.b = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b3);
        this.c = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fb__res_0x7f0a270b);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fc7);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_title);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_7_res_0x7f0a5980);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._13g_res_0x7f0ab663);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2_p_res_0x7f0abe4d);
    }
}
