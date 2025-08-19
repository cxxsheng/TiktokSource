package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0934, reason: invalid class name */
/* loaded from: classes45.dex */
public class AnonymousClass0934 extends RecyclerView.ViewHolder {
    public EpisodeInfoStructNew a;
    public boolean b;

    public void h2(C092A data, AnonymousClass0936 listener) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public void i2(boolean z) {
    }

    public void onUnbind() {
        this.a = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass0934(int i, LayoutInflater inflater, ViewGroup parent) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, parent, false));
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
    }
}
