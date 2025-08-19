package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B4d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C286360B4d extends RecyclerView.ViewHolder {
    public final ViewGroup a;
    public ICollectClickListener b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C286360B4d(int i, ViewGroup parent) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i, parent, false));
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = parent;
    }
}
