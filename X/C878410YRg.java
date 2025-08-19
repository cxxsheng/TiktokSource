package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.SearchSquareAdapter;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestChallenge;
import com.ss.android.ugc.aweme.search.mob.EnterTagDetailMobEvent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YRg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C878410YRg extends AbstractC878390YRe implements InterfaceC883070Ydq {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C878410YRg(SearchSquareAdapter<?> adapter) {
        super(adapter);
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    @Override // X.AbstractC878390YRe
    public final RecyclerView.ViewHolder LJI(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1347120l3D c1347120l3DT2 = C1347120l3D.t2(parent, this);
        Intrinsics.checkNotNullExpressionValue(c1347120l3DT2, "create(...)");
        c1347120l3DT2.o = "search_for_you_list";
        return c1347120l3DT2;
    }

    @Override // X.InterfaceC883070Ydq
    public final void LIZ(Challenge challenge) {
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        EnterTagDetailMobEvent enterTagDetailMobEvent = new EnterTagDetailMobEvent(null);
        enterTagDetailMobEvent.LJJIJIIJI("search_for_you_list");
        enterTagDetailMobEvent.LJJI("tag_id", challenge.getCid());
        enterTagDetailMobEvent.LJJI("hashtag", challenge.getChallengeName());
        enterTagDetailMobEvent.LJJLIIIJL(C1972707hK.LIZ.LIZIZ(challenge.getRequestId()));
        enterTagDetailMobEvent.LJJLIIIJLJLI(Integer.valueOf(LJ(challenge)));
        enterTagDetailMobEvent.post();
    }

    @Override // X.AbstractC878390YRe
    public final void LJFF(List<? extends Object> items, int i, RecyclerView.ViewHolder holder, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Object obj = items.get(i);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.model.suggest.SuggestChallenge");
        SuggestChallenge suggestChallenge = (SuggestChallenge) obj;
        C1347120l3D c1347120l3D = (C1347120l3D) holder;
        c1347120l3D.getClass();
        if (suggestChallenge != null && suggestChallenge.LIZ() != null) {
            c1347120l3D.n = "";
            c1347120l3D.l = suggestChallenge.LIZ();
            c1347120l3D.i.setText(c1347120l3D.itemView.getContext().getString(R.string.__res_0x7f111124, C865630Xqo.LIZ(c1347120l3D.l.getDisplayCount())));
            c1347120l3D.h.setText(c1347120l3D.l.getChallengeName());
        }
    }
}
