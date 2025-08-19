package X;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.ChallengeElasticLayer;
import com.ss.android.ugc.aweme.discover.model.SimpleAdInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0kZt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328940kZt extends RecyclerView.Adapter<C1329020ka1> {
    public List<? extends ChallengeElasticLayer> a;
    public final int b;
    public String c;
    public SimpleAdInfo d;
    public final Runnable e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0715, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1329020ka1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        C1329020ka1 holder = (C1329020ka1) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (this.a.get(i).getDownloadComponent() != null) {
            holder.h2(this.a.get(i), this.b, this.c, this.d, this.e);
            return;
        }
        ChallengeElasticLayer challengeElasticLayer = this.a.get(i);
        int i2 = this.b;
        String str = this.c;
        Regex regex = C1329020ka1.c;
        holder.h2(challengeElasticLayer, i2, str, null, null);
    }

    public C1328940kZt(List list, int i, String str, SimpleAdInfo simpleAdInfo, RunnableC1328970kZw runnableC1328970kZw) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.a = list;
        this.b = i;
        this.c = str;
        this.d = simpleAdInfo;
        this.e = runnableC1328970kZw;
    }
}
