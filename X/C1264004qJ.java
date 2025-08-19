package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04qJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1264004qJ extends RecyclerView.ViewHolder {
    public final HSImageView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1264004qJ(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tm__res_0x7f0a8132);
    }
}
