package X;

import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lMS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1359050lMS extends RecyclerView.ViewHolder {
    public final DmtTextView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1359050lMS(DmtTextView view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
    }
}
