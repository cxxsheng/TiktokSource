package X;

import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hJo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203650hJo {
    public final FragmentActivity LIZ;
    public RecyclerView LIZIZ;

    public C1203650hJo(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(activity.getWindow(), R.id.cj);
    }
}
