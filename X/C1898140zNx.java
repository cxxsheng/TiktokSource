package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterPointKnowledgeViewHolder;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterPointViewHolder;
import com.ss.ugc.aweme.creative.ChapterPoint;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zNx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898140zNx extends RecyclerView.Adapter<AbstractC1898150zNy> {
    public final List<C1897960zNf> a;
    public final C1898120zNv b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C1898140zNx(List<C1897960zNf> dataList, C1898120zNv actions) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(actions, "actions");
        this.a = dataList;
        this.b = actions;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC1898150zNy vh = (AbstractC1898150zNy) viewHolder;
        Intrinsics.checkNotNullParameter(vh, "vh");
        vh.h2(vh, i, this.a.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        List<C1897960zNf> list = this.a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<ChapterPoint> points = ((C1897960zNf) it.next()).LIZ.getPoints();
                if (points != null && !points.isEmpty()) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1fd8, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new ChapterPointKnowledgeViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
                }
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1fd7, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new ChapterPointViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.b);
    }
}
