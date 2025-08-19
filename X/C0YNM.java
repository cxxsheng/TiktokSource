package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.BaseHolderGoodCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YNM, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0YNM extends BaseHolderGoodCard<SearchAggregateCommodity> implements InterfaceC2422821JmH, C0Z68, C0YNN {
    public SearchAggregateCommodity j;

    public void LJIJJLI() {
    }

    @Override // X.C0Z68
    public final void LJIL() {
    }

    @Override // X.C0Z68
    public final void LJJIJIL() {
    }

    @Override // X.InterfaceC2422821JmH
    public final boolean LLLLZLLIL() {
        return false;
    }

    @Override // X.C0YNN
    public final RecyclerView.ViewHolder getHolder() {
        return this.i;
    }

    @Override // X.InterfaceC2422821JmH
    public final boolean LJJJJ(boolean z) {
        C0YJO c0yjo;
        RecyclerView.ViewHolder viewHolder = this.i;
        if (viewHolder instanceof C0YJO) {
            c0yjo = (C0YJO) viewHolder;
        } else {
            c0yjo = null;
        }
        if (c0yjo == null || !c0yjo.LLLLZLLIL() || getCardLocationHelper().getCardTop() < getCardLocationHelper().getContainerTop() || getCardLocationHelper().getCardBottom() > getCardLocationHelper().getCardBottom()) {
            return false;
        }
        c0yjo.LJJJJ(z);
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YNM(ViewGroup parent, CachalotContext context) {
        super(parent, context);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.BaseHolderGoodCard, X.C0YLH
    public final void LJJLIIIJJIZ(int i, SearchAggregateCommodity data, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.j = data;
        C887540Yl3.LIZ(this.i, i, data, (SearchBackgroundConfig) getContext().LJFF("searchBackgroundConfig"));
        super.LJJLIIIJJIZ(i, data, jSONObject);
    }
}
