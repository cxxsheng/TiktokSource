package X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityOptionsCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchBottomBlock;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchExperienceImageViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.pipeline.event.SearchParamsTools;
import com.ss.android.ugc.aweme.search.utils.SearchRouter;
import com.ss.ugc.aweme.DcmInfo;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Y03, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y03 extends BaseSearchExperienceImageViewHolder {
    public final C0Y00 q;
    public final String r;
    public C0Y04 s;

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public final boolean o2() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchExperienceImageViewHolder
    public final String v2() {
        return "search_experience";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchExperienceImageViewHolder
    public final String u2() {
        return this.r;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchExperienceImageViewHolder
    public final BaseSearchBottomBlock x2() {
        return this.q;
    }

    public final String C2() {
        if (C21629519e6.LJJJIL(this.h)) {
            return "a1128.b4038.c572528";
        }
        return "a1128.b4038.c825997";
    }

    public final void F2() {
        String str;
        String str2;
        String aid;
        DcmInfo dcmInfo;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (C21629519e6.LJJJIL(this.h)) {
            str = "aweme_image";
        } else {
            str = "aweme_video";
        }
        eventMapBuilder.appendParam("token_type", str);
        eventMapBuilder.appendParam("enter_from", "search_experience");
        if (C21629519e6.LJJJIL(this.h)) {
            str2 = "click_image";
        } else {
            str2 = "click_video";
        }
        eventMapBuilder.appendParam("button_type", str2);
        eventMapBuilder.appendParam("impr_id", LJJJIL().LJIILJJIL);
        eventMapBuilder.appendParam("search_id", LJJJIL().LJIIL);
        eventMapBuilder.appendParam("rank", this.i);
        eventMapBuilder.appendParam("search_keyword", LJJJIL().LJFF);
        Aweme aweme = this.h;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilder.appendParam("search_result_id", aid);
        eventMapBuilder.appendParam("log_pb", LJJJIL().LJIILLIIL);
        eventMapBuilder.appendParam("btm_id", EventTrackingUtils.getBtmMobParam(C2(), this.itemView));
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Aweme aweme2 = this.h;
        if (aweme2 != null) {
            dcmInfo = aweme2.getDcmInfo();
        } else {
            dcmInfo = null;
        }
        EventTrackingUtils.mergeSearchParamsFromDcm(mapBuilder, dcmInfo, Boolean.FALSE);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_click", mapBuilder, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.experience.viewholder.SearchExperienceViewHolder", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.experience.viewholder.SearchExperienceViewHolder", "mobResultClick", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchExperienceImageViewHolder
    public final void LJJIL() {
        String str;
        String aid;
        DcmInfo dcmInfo;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (C21629519e6.LJJJIL(this.h)) {
            str = "aweme_image";
        } else {
            str = "aweme_video";
        }
        eventMapBuilder.appendParam("token_type", str);
        eventMapBuilder.appendParam("enter_from", "search_experience");
        eventMapBuilder.appendParam("impr_id", LJJJIL().LJIILJJIL);
        eventMapBuilder.appendParam("search_id", LJJJIL().LJIIL);
        eventMapBuilder.appendParam("rank", this.i);
        eventMapBuilder.appendParam("search_keyword", LJJJIL().LJFF);
        Aweme aweme = this.h;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilder.appendParam("search_result_id", aid);
        eventMapBuilder.appendParam("log_pb", LJJJIL().LJIILLIIL);
        eventMapBuilder.appendParam("btm_id", EventTrackingUtils.getBtmMobParam(C2(), this.itemView));
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Aweme aweme2 = this.h;
        if (aweme2 != null) {
            dcmInfo = aweme2.getDcmInfo();
        } else {
            dcmInfo = null;
        }
        EventTrackingUtils.mergeSearchParamsFromDcm(mapBuilder, dcmInfo, Boolean.FALSE);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_show", mapBuilder, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.experience.viewholder.SearchExperienceViewHolder", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.experience.viewholder.SearchExperienceViewHolder", "mobShow", "()V", "0");
    }

    public final void D2() throws JSONException {
        String authorUid;
        String str;
        String aid;
        String str2;
        DcmInfo dcmInfo;
        String aid2;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", "search_experience");
        Aweme aweme = this.h;
        String str3 = "";
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilder.appendParam("author_id", authorUid);
        Lazy lazy = SearchCardMobHelper.LIZ;
        String strLIZJ = SearchCardMobHelper.LIZJ(this.h);
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        eventMapBuilder.appendParam("group_id", strLIZJ);
        eventMapBuilder.appendParam("impr_id", LJJJIL().LJIILJJIL);
        if (C1066960dlL.LIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilder.appendParam("is_fullscreen", str);
        eventMapBuilder.appendParam("rank", this.i);
        eventMapBuilder.appendParam("search_id", LJJJIL().LJIIL);
        eventMapBuilder.appendParam("search_keyword", LJJJIL().LJFF);
        Aweme aweme2 = this.h;
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        eventMapBuilder.appendParam("search_result_id", aid);
        eventMapBuilder.appendParam("log_pb", LJJJIL().LJIILLIIL);
        eventMapBuilder.appendParam("btm_id", EventTrackingUtils.getBtmMobParam(C2(), this.itemView));
        if (C21629519e6.LJJJIL(this.h)) {
            str2 = "aweme_image";
            eventMapBuilder.appendParam("token_type", "aweme_image");
            eventMapBuilder.appendParam("aweme_type", "68");
        } else {
            str2 = "aweme_video";
            eventMapBuilder.appendParam("token_type", "aweme_video");
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_id", LJJJIL().LJIIL);
        Aweme aweme3 = this.h;
        if (aweme3 != null && (aid2 = aweme3.getAid()) != null) {
            str3 = aid2;
        }
        jSONObject.put("search_result_id", str3);
        jSONObject.put("search_keyword", LJJJIL().LJFF);
        jSONObject.put("enter_from", "search_experience");
        jSONObject.put("token_type", str2);
        eventMapBuilder.appendParam("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        Aweme aweme4 = this.h;
        if (aweme4 != null) {
            dcmInfo = aweme4.getDcmInfo();
        } else {
            dcmInfo = null;
        }
        EventTrackingUtils.mergeSearchParamsFromDcm(mapBuilder, dcmInfo, Boolean.FALSE);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_enter", mapBuilder, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.experience.viewholder.SearchExperienceViewHolder", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.experience.viewholder.SearchExperienceViewHolder", "mobFeedEnter", "()V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Y00] */
    public C0Y03(final View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.q = new BaseSearchBottomBlock(itemView) { // from class: X.0Y00
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(itemView);
                Intrinsics.checkNotNullParameter(itemView, "itemView");
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchBottomBlock
            public final void LIZIZ(int i, Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                super.LIZIZ(2, aweme);
            }
        };
        this.r = "ExperienceCard";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchExperienceImageViewHolder
    public final void t2(Aweme it) {
        int width;
        ConstraintLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        Video video = it.getVideo();
        int height = 0;
        if (video != null) {
            width = video.getWidth();
        } else {
            width = 0;
        }
        Video video2 = it.getVideo();
        if (video2 != null) {
            height = video2.getHeight();
        }
        float f = height / width;
        ViewGroup.LayoutParams layoutParams2 = z2().getLayoutParams();
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
            if (f < 0.75f) {
                layoutParams.dimensionRatio = "W,3:4";
            } else if (f > 1.3333334f) {
                layoutParams.dimensionRatio = "W,4:3";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("W,");
                sb.append(height);
                sb.append(':');
                sb.append(width);
                layoutParams.dimensionRatio = StringBuilderCache.release(sb);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(z2(), layoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchExperienceImageViewHolder
    public final void A2(C869740XxR c869740XxR) throws JSONException {
        Aweme awemeLIZ;
        String str;
        String str2;
        String aid;
        SearchCommonMobParam searchCommonMobParamLIZ;
        String str3;
        SearchCommonMobParam searchCommonMobParamLIZ2;
        SearchCommonMobParam searchCommonMobParamLIZ3;
        String str4;
        String aid2;
        String aid3;
        SearchCommonMobParam searchCommonMobParamLIZ4;
        D2();
        F2();
        C878160YQh.LIZ.LIZ(LJJJIL());
        if (c869740XxR != null && (awemeLIZ = c869740XxR.LIZ()) != null) {
            String str5 = "";
            if (C21629519e6.LJJJIL(awemeLIZ)) {
                JSONObject jSONObject = new JSONObject();
                ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                if (iSearchCommonMobParamProviderLIZ == null || (searchCommonMobParamLIZ4 = iSearchCommonMobParamProviderLIZ.LIZ()) == null || (str4 = searchCommonMobParamLIZ4.LIZ) == null) {
                    str4 = "";
                }
                jSONObject.put("search_id", str4);
                jSONObject.put("search_keyword", LJJJIL().LJFF);
                Aweme aweme = this.h;
                if (aweme == null || (aid2 = aweme.getAid()) == null) {
                    aid2 = "";
                }
                jSONObject.put("search_result_id", aid2);
                jSONObject.put("enter_from", "search_experience");
                jSONObject.put("is_fullscreen", "0");
                jSONObject.put("token_type", "aweme_image");
                SearchParamsTools searchParamsTools = SearchParamsTools.LIZ;
                DcmInfo dcmInfo = awemeLIZ.getDcmInfo();
                Boolean bool = Boolean.FALSE;
                if (dcmInfo != null) {
                    try {
                        jSONObject.put("dcm", dcmInfo.getDcm());
                        Map<String, Object> dcmExtra = dcmInfo.getDcmExtra();
                        if (dcmExtra != null) {
                            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                                String strLJ = searchParamsTools.LJ(jSONObject.optString("search_params"), dcmInfo);
                                if (strLJ != null && strLJ.length() != 0) {
                                    jSONObject.put("search_params", strLJ);
                                }
                            } else {
                                C0YR2.LIZIZ(dcmExtra, jSONObject);
                            }
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.pip1.ev.sea50", "merseapfdc", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                jSONObject.put("outer_search_id", LJJJIL().LJIIL);
                jSONObject.put("outer_search_keyword", LJJJIL().LJFF);
                Aweme aweme2 = this.h;
                if (aweme2 != null && (aid3 = aweme2.getAid()) != null) {
                    str5 = aid3;
                }
                jSONObject.put("outer_search_result_id", str5);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "with(...)");
                EventTrackingUtils.willJumpToNextPage(C2(), this.itemView);
                C1675830tbO c1675830tbOLIZ = C860260Xi9.LIZ(getContext());
                if (c1675830tbOLIZ != null) {
                    c1675830tbOLIZ.LIZIZ = awemeLIZ;
                    C1675830tbO.LJFF(c1675830tbOLIZ, "search_experience", "click", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, LJJJIL().LJIIL, null, 176);
                    Boolean bool2 = Boolean.TRUE;
                    C1675830tbO.LJ(c1675830tbOLIZ, bool2, Boolean.FALSE, null, null, null, bool2, null, null, 220);
                    C1675830tbO.LIZIZ(c1675830tbOLIZ, LJJJIL().LJII, false, false, true, null, 22);
                    return;
                }
                return;
            }
            C0Y04 c0y04 = this.s;
            if (c0y04 != null) {
                c0y04.LLLIIIIL();
            }
            C0YXW c0yxwLIZ = SearchRouter.LIZ(SearchRouter.LIZ, getContext(), "//aweme/detail");
            Bundle bundle = new Bundle();
            bundle.putString("refer", "search_experience");
            bundle.putString("video_from", "from_experience_detail");
            bundle.putInt("page_type", 9);
            C1178580gfN c1178580gfN = C1178580gfN.LIZ;
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ2 = c1178580gfN.LIZ();
            if (iSearchCommonMobParamProviderLIZ2 == null || (searchCommonMobParamLIZ3 = iSearchCommonMobParamProviderLIZ2.LIZ()) == null || (str = searchCommonMobParamLIZ3.LIZ) == null) {
                str = "";
            }
            bundle.putString("search_id", str);
            JSONObject jSONObject2 = new JSONObject();
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ3 = c1178580gfN.LIZ();
            if (iSearchCommonMobParamProviderLIZ3 == null || (searchCommonMobParamLIZ2 = iSearchCommonMobParamProviderLIZ3.LIZ()) == null || (str2 = searchCommonMobParamLIZ2.LIZ) == null) {
                str2 = "";
            }
            jSONObject2.put("search_id", str2);
            Aweme aweme3 = this.h;
            if (aweme3 == null || (aid = aweme3.getAid()) == null) {
                aid = "";
            }
            jSONObject2.put("search_result_id", aid);
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ4 = c1178580gfN.LIZ();
            if (iSearchCommonMobParamProviderLIZ4 != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ4.LIZ()) != null && (str3 = searchCommonMobParamLIZ.LIZIZ) != null) {
                str5 = str3;
            }
            jSONObject2.put("search_keyword", str5);
            jSONObject2.put("enter_from", "search_experience");
            jSONObject2.put("is_fullscreen", ProfileManager.VERSION);
            jSONObject2.put("pipeline_version", ProfileManager.VERSION);
            jSONObject2.put("token_type", "aweme_video");
            bundle.putString("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("search_result_id", "aweme_id");
            bundle.putString("search_track_map", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            bundle.putString("id", awemeLIZ.getAid());
            View view = this.itemView;
            C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
            Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "let(...)");
            EventTrackingUtils.willJumpToNextPage(C2(), this.itemView);
            c0yxwLIZ.LIZIZ(bundle);
            c0yxwLIZ.LIZLLL.withBundleAnimation(c1eaqLIZ.toBundle());
            c0yxwLIZ.LIZ();
        }
    }
}
