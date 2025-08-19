package X;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PSJ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PSJ extends RecyclerView.ViewHolder {
    public final HSImageView a;
    public final TextView b;
    public final CheckBox c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0PSJ(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dk__res_0x7f0a1b96);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dk__res_0x7f0a1b97);
        this.c = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dk7);
    }
}
