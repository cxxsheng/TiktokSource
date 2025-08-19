package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ar9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196521Ar9 extends RecyclerView.ViewHolder {
    public final C05C6 a;
    public final DuxTextView b;
    public final View c;
    public final DuxTextView d;
    public ViewTreeObserverOnPreDrawListenerC1077090e1g e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2196521Ar9(View itemView, C05C6 interaction) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        this.a = interaction;
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tp_);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pn__res_0x7f0a684e);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2xt_res_0x7f0abbca);
    }
}
