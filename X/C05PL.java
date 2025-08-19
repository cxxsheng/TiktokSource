package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05PL, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05PL extends RecyclerView.ViewHolder {
    public final SmartImageView a;
    public final DuxCheckBox b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C05PL(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dj_);
        this.b = (DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dj__res_0x7f0a1b6c);
    }
}
