package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BPm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C291910BPm extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int b = 0;
    public final CircleImageView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C291910BPm(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kb__res_0x7f0a4671);
    }
}
