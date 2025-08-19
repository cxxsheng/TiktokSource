package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ui.select.utils.ChallengeSelectAppLogger;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallenge;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallengeList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kgH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332900kgH extends RecyclerView.Adapter<C1332910kgI> {
    public final Function1<Challenge, Unit> a;
    public SearchSugChallengeList b;
    public List<SearchSugChallenge> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<SearchSugChallenge> list = this.c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1332900kgH(Function1<? super Challenge, Unit> onChallengeSelect) {
        Intrinsics.checkNotNullParameter(onChallengeSelect, "onChallengeSelect");
        this.a = onChallengeSelect;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d064c, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1332910kgI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        List<SearchSugChallenge> list;
        final SearchSugChallenge searchSugChallenge;
        final C1332910kgI holder = (C1332910kgI) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final SearchSugChallengeList searchSugChallengeList = this.b;
        if (searchSugChallengeList != null && (list = this.c) != null && (searchSugChallenge = list.get(holder.getAdapterPosition())) != null) {
            String string = holder.itemView.getContext().getString(R.string.__res_0x7f1110b0, searchSugChallenge.getChallengeName());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            UIUtils.setText(holder.a, string);
            UIUtils.setText(holder.b, C1HGI.LIZ(searchSugChallenge.getViewCount()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new DebounceOnClickListener() { // from class: X.0kgG
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    Challenge challenge = new Challenge();
                    SearchSugChallenge searchSugChallenge2 = searchSugChallenge;
                    challenge.setCid(searchSugChallenge2.getCid());
                    challenge.setChallengeName(searchSugChallenge2.getChallengeName());
                    this.a.a.invoke(challenge);
                    ChallengeSelectAppLogger.LJII(searchSugChallengeList, holder.getAdapterPosition(), searchSugChallenge);
                    SearchSugChallengeList searchSugChallengeList2 = searchSugChallengeList;
                    SearchSugChallenge searchSugChallenge3 = searchSugChallenge;
                    holder.getAdapterPosition();
                    ChallengeSelectAppLogger.LJFF(searchSugChallengeList2, searchSugChallenge3);
                }
            });
            ChallengeSelectAppLogger.LJIIIIZZ(searchSugChallengeList, holder.getAdapterPosition(), searchSugChallenge);
        }
    }
}
