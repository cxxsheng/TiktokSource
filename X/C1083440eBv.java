package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.CollapsibleTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eBv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1083440eBv extends RecyclerView.ViewHolder {
    public final CollapsibleTextView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1083440eBv(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (CollapsibleTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.x4o);
    }
}
