package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.054Q, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C054Q extends RecyclerView.ViewHolder {
    public final DuxTextView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C054Q(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.goj);
    }
}
