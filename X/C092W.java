package X;

import Y.ACListenerS18S0200000_4;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.ugc.aweme.AlbumInfoStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.092W, reason: invalid class name */
/* loaded from: classes45.dex */
public class C092W extends RecyclerView.ViewHolder {
    public AlbumInfoStruct a;
    public boolean b;

    public void h2(AnonymousClass0928 data, ACListenerS18S0200000_4 aCListenerS18S0200000_4) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public void i2(boolean z) {
    }

    public void onUnbind() {
        this.a = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C092W(int i, LayoutInflater inflater, ViewGroup parent) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, parent, false));
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
    }
}
