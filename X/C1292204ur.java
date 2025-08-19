package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04ur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1292204ur extends RecyclerView.ViewHolder {
    public final FragmentManager a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1292204ur(ViewGroup parent, LifecycleOwner owner, FragmentManager fm) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d131c, parent, false));
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.a = fm;
    }
}
