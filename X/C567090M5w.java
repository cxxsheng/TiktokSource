package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567090M5w extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Function1<MediaAlbum2, Unit> a;
    public final List<MediaAlbum2> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C567090M5w(Function1<? super MediaAlbum2, Unit> openAlbum) {
        Intrinsics.checkNotNullParameter(openAlbum, "openAlbum");
        this.a = openAlbum;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        int iHashCode;
        String str = ((MediaAlbum2) ((ArrayList) this.b).get(i)).b;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        MediaAlbum2 mediaAlbum2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof C567070M5u) && (mediaAlbum2 = (MediaAlbum2) CollectionsKt___CollectionsKt.getOrNull(this.b, i)) != null) {
            ((C567070M5u) holder).l2(mediaAlbum2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d18e4, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C567070M5u(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }
}
