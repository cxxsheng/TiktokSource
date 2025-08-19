package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04qL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1264204qL extends RecyclerView.ViewHolder {
    public final HSImageView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1264204qL(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ac5);
    }
}
