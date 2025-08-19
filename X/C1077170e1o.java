package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e1o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1077170e1o extends RecyclerView.ViewHolder {
    public final RemoteImageView a;
    public final /* synthetic */ C2190401AhH b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1077170e1o(C2190401AhH c2190401AhH, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.b = c2190401AhH;
        this.a = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u6m);
    }
}
