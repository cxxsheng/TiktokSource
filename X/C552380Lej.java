package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.exview.ImImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552380Lej extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int f = 0;
    public final ImImageView a;
    public final DuxTextView b;
    public final View c;
    public final RemoteImageView d;
    public final ImImageView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C552380Lej(View v) {
        super(v);
        Intrinsics.checkNotNullParameter(v, "v");
        this.a = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nt1);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0f__res_0x7f0aac61);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0f__res_0x7f0aac60);
        this.d = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0f__res_0x7f0aac62);
        this.e = (ImImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.selected_bg);
    }
}
