package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gcg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423710Gcg extends RecyclerView.ViewHolder implements InterfaceC423780Gcn {
    public final SmartImageView a;

    @Override // X.InterfaceC423780Gcn
    public final SmartImageView getCoverView() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C423710Gcg(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mjp);
    }
}
