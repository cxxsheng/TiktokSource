package X;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aqf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196221Aqf extends RecyclerView.ViewHolder {
    public final DuxImageView a;
    public final DuxTextView b;
    public final DuxTextView c;
    public final DuxTextView d;
    public final ImageView e;

    public final void h2() {
        DuxTextView duxTextView = this.c;
        if (duxTextView != null) {
            duxTextView.setTextSize(0, C1900440zRf.LIZLLL(R.dimen.__res_0x7f070870));
        }
        DuxTextView duxTextView2 = this.c;
        if (duxTextView2 != null) {
            duxTextView2.setText(C1900440zRf.LJI(R.string.__res_0x7f116813, C1900440zRf.LJFF(R.string.__res_0x7f1156f1)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2196221Aqf(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j78);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._13g_res_0x7f0ab663);
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_title);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2w4_res_0x7f0abbad);
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m_f_res_0x7f0a58eb);
    }
}
