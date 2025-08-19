package X;

import Y.ACListenerS41S0100000_3;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model.TeenRecommendAuthorAndWorks;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.adapter.TeenRecommendWorkAdapter;
import com.ss.android.ugc.aweme.teen.recommendfeed.ui.viewholder.TeenRecommendAuthorHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08jd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2241808jd extends AbstractC1331840keZ<TeenRecommendAuthorAndWorks> {
    public Function1<? super TeenRecommendAuthorAndWorks, Unit> B;
    public Function2<? super TeenRecommendAuthorAndWorks, ? super Boolean, Unit> C;
    public Function2<? super TeenRecommendAuthorAndWorks, ? super Integer, Unit> D;

    @Override // X.AbstractC1331840keZ
    public final void LLLLZLL(int i, RecyclerView.ViewHolder viewHolder) {
        Function1<? super TeenRecommendAuthorAndWorks, Unit> function1;
        TeenRecommendAuthorHolder teenRecommendAuthorHolder;
        TeenRecommendAuthorAndWorks teenRecommendAuthorAndWorks = (TeenRecommendAuthorAndWorks) this.mItems.get(i);
        if (teenRecommendAuthorAndWorks == null) {
            return;
        }
        if ((viewHolder instanceof TeenRecommendAuthorHolder) && (teenRecommendAuthorHolder = (TeenRecommendAuthorHolder) viewHolder) != null) {
            teenRecommendAuthorHolder.h2(teenRecommendAuthorAndWorks);
        }
        ArrayList<Aweme> awemeList = teenRecommendAuthorAndWorks.getAwemeList();
        if ((awemeList == null || awemeList.isEmpty()) && (function1 = this.B) != null) {
            function1.invoke(teenRecommendAuthorAndWorks);
        }
    }

    @Override // X.AbstractC1331840keZ
    public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d366c, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        TeenRecommendAuthorHolder teenRecommendAuthorHolder = new TeenRecommendAuthorHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Function2<? super TeenRecommendAuthorAndWorks, ? super Boolean, Unit> function2 = this.C;
        if (function2 != null) {
            teenRecommendAuthorHolder.a = function2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(teenRecommendAuthorHolder.itemView, new ACListenerS41S0100000_3(teenRecommendAuthorHolder, 427));
        }
        Function2<? super TeenRecommendAuthorAndWorks, ? super Integer, Unit> function22 = this.D;
        if (function22 != null) {
            teenRecommendAuthorHolder.b = function22;
        }
        return teenRecommendAuthorHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if ((!payloads.isEmpty()) && (holder instanceof TeenRecommendAuthorHolder)) {
            TeenRecommendWorkAdapter teenRecommendWorkAdapter = ((TeenRecommendAuthorHolder) holder).i;
            if (teenRecommendWorkAdapter != null) {
                teenRecommendWorkAdapter.notifyDataSetChanged();
                return;
            }
            return;
        }
        super.onBindViewHolder(holder, i, payloads);
    }
}
