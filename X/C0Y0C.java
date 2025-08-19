package X;

import Y.AObjectS742S0100000_21;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchExperienceImageViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Y0C, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0Y0C extends BaseSearchExperienceImageViewHolder {
    public final Function2<C0Y0H, RecyclerView.ViewHolder, Unit> q;
    public final C0Y0F r;
    public final String s;

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public final boolean o2() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchExperienceImageViewHolder
    /* renamed from: C2, reason: merged with bridge method [inline-methods] */
    public C0Y0F x2() {
        return this.r;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchExperienceImageViewHolder
    public final String u2() {
        return this.s;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchExperienceImageViewHolder
    public final void LJJIL() {
        String aid;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("search_id", LJJJIL().LJIIL);
        Aweme aweme = this.h;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilder.appendParam("search_result_id", aid);
        eventMapBuilder.appendParam("enter_from", "search_image");
        eventMapBuilder.appendParam("token_type", "aweme_image");
        eventMapBuilder.appendParam("rank", this.i);
        eventMapBuilder.appendParam("search_keyword", LJJJIL().LJFF);
        eventMapBuilder.appendParam("impr_id", LJJJIL().LJIILJJIL);
        eventMapBuilder.appendParam("log_pb", LJJJIL().LJIILLIIL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.discover.ui.feedcontainer.image.viewholder.BaseSearchImageGeneralViewHolder", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.image.viewholder.BaseSearchImageGeneralViewHolder", "mobShow", "()V", "0");
    }

    public final void D2() throws JSONException {
        String authorUid;
        Integer numValueOf;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        Aweme aweme = this.h;
        String str = "";
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilder.appendParam("author_id", authorUid);
        Lazy lazy = SearchCardMobHelper.LIZ;
        String strLIZJ = SearchCardMobHelper.LIZJ(this.h);
        if (strLIZJ != null) {
            str = strLIZJ;
        }
        eventMapBuilder.appendParam("group_id", str);
        Aweme aweme2 = this.h;
        String aid = null;
        if (aweme2 != null) {
            numValueOf = Integer.valueOf(aweme2.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilder.appendParam("aweme_type", numValueOf);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_id", LJJJIL().LJIIL);
        Aweme aweme3 = this.h;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        }
        jSONObject.put("search_result_id", aid);
        jSONObject.put("search_keyword", LJJJIL().LJFF);
        eventMapBuilder.appendParam("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        eventMapBuilder.appendParam("enter_from", "search_image");
        eventMapBuilder.appendParam("token_type", "aweme_image");
        eventMapBuilder.appendParam("rank", this.i);
        eventMapBuilder.appendParam("impr_id", LJJJIL().LJIILJJIL);
        eventMapBuilder.appendParam("log_pb", C1972707hK.LIZ.LJFF(LJJJIL().LJIILJJIL));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_enter", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.discover.ui.feedcontainer.image.viewholder.BaseSearchImageGeneralViewHolder", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.image.viewholder.BaseSearchImageGeneralViewHolder", "mobFeedEnter", "()V", "0");
    }

    public final void F2() {
        String authorUid;
        Integer numValueOf;
        String aid;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        Aweme aweme = this.h;
        String str = "";
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilder.appendParam("author_id", authorUid);
        eventMapBuilder.appendParam("button_type", "click_image");
        Lazy lazy = SearchCardMobHelper.LIZ;
        String strLIZJ = SearchCardMobHelper.LIZJ(this.h);
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        eventMapBuilder.appendParam("group_id", strLIZJ);
        Aweme aweme2 = this.h;
        if (aweme2 != null) {
            numValueOf = Integer.valueOf(aweme2.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilder.appendParam("aweme_type", numValueOf);
        eventMapBuilder.appendParam("search_id", LJJJIL().LJIIL);
        Aweme aweme3 = this.h;
        if (aweme3 != null && (aid = aweme3.getAid()) != null) {
            str = aid;
        }
        eventMapBuilder.appendParam("search_result_id", str);
        eventMapBuilder.appendParam("enter_from", "search_image");
        eventMapBuilder.appendParam("token_type", "aweme_image");
        eventMapBuilder.appendParam("rank", this.i);
        eventMapBuilder.appendParam("search_keyword", LJJJIL().LJFF);
        eventMapBuilder.appendParam("impr_id", LJJJIL().LJIILJJIL);
        eventMapBuilder.appendParam("log_pb", LJJJIL().LJIILLIIL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.discover.ui.feedcontainer.image.viewholder.BaseSearchImageGeneralViewHolder", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.image.viewholder.BaseSearchImageGeneralViewHolder", "mobResultClick", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchExperienceImageViewHolder
    public final void A2(C869740XxR c869740XxR) throws JSONException {
        D2();
        F2();
        C878160YQh.LIZ.LIZ(LJJJIL());
        if ((c869740XxR instanceof C0Y0H) && c869740XxR != null) {
            this.q.invoke(c869740XxR, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Y0C(View itemView, AObjectS742S0100000_21 jumpCallback, CachalotContext cachalotContext) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(jumpCallback, "jumpCallback");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        this.q = jumpCallback;
        this.r = new C0Y0F(itemView);
        this.s = "ImagesGeneralCard";
    }
}
