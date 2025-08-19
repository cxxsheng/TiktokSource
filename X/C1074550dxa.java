package X;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.module.photodetail.indesc.RelatedSearchBarPresenter;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.ugc.aweme.SuggestOneWord;
import com.ss.ugc.aweme.SuggestWord;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0dxa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074550dxa extends RecyclerView.Adapter<C1074560dxb> {
    public int a;
    public final /* synthetic */ RelatedSearchBarPresenter b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size;
        List<SuggestOneWord> list;
        SuggestWord suggestWord = this.b.l;
        if (suggestWord != null && (list = suggestWord.words) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        return Math.min(size, this.b.r);
    }

    public C1074550dxa(RelatedSearchBarPresenter relatedSearchBarPresenter) {
        this.b = relatedSearchBarPresenter;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d30fe, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1074560dxb(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        List<SuggestOneWord> list;
        ViewGroup.LayoutParams layoutParams;
        C1074560dxb holder = (C1074560dxb) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        SuggestWord suggestWord = this.b.l;
        if (suggestWord != null) {
            list = suggestWord.words;
            String str = suggestWord.extraInfo;
            if (str != null && str.length() != 0) {
                try {
                    if (Intrinsics.areEqual(new JSONObject(str).optString("hide_words"), ProfileManager.VERSION)) {
                        RecyclerView recyclerView = this.b.j;
                        if (recyclerView != null) {
                            recyclerView.setVisibility(8);
                        }
                        View viewLJJIFFI = this.b.LJJIFFI();
                        if (viewLJJIFFI != null) {
                            layoutParams = viewLJJIFFI.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.height = 1;
                            }
                        } else {
                            layoutParams = null;
                        }
                        View viewLJJIFFI2 = this.b.LJJIFFI();
                        if (viewLJJIFFI2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJJIFFI2, layoutParams);
                            return;
                        }
                        return;
                    }
                    LLLLJI(i, list, holder);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.mod.photodetail.indesc.RelatedSearchBarPresenter$RelatedSearchAdapter", "obivhol", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parse failed, extraInfo: ");
                    sb.append(str);
                    sb.append(", ");
                    sb.append(e.getMessage());
                    C1181130gjU.LIZIZ("search_log", StringBuilderCache.release(sb), null);
                    EnsureManager.ensureNotReachHere(e, "photo detail rs extra info parse error");
                    return;
                }
            }
        } else {
            list = null;
        }
        LLLLJI(i, list, holder);
    }

    public final void LLLLIL(SuggestOneWord suggestOneWord, int i) {
        String str;
        String aid;
        String str2;
        String requestId;
        String aid2;
        String str3;
        String str4;
        Integer numValueOf;
        String aid3;
        String str5;
        String strOptString;
        String requestId2 = null;
        if (suggestOneWord != null && (str = suggestOneWord.word) != null && str.length() != 0) {
            String string = new Uri.Builder().scheme("aweme").authority("search").appendQueryParameter("keyword", str).appendQueryParameter("search_from", "related_search_anchor_v2").appendQueryParameter("enter_from", "graphic_detail").appendQueryParameter("enter_from_second", "graphic_detail").build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), string);
            Aweme awemeLJJJI = this.b.LJJJI();
            if (awemeLJJJI != null) {
                aid = awemeLJJJI.getAid();
            } else {
                aid = null;
            }
            String str6 = "";
            if (aid == null) {
                aid = "";
            }
            smartRouteBuildRoute.withParam("group_id", aid);
            smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
            smartRouteBuildRoute.withParam("is_anchor", ProfileManager.VERSION);
            if (suggestOneWord != null) {
                str2 = suggestOneWord.wordId;
            } else {
                str2 = null;
            }
            smartRouteBuildRoute.withParam("comment_word_query_id", str2);
            Aweme awemeLJJJI2 = this.b.LJJJI();
            if (awemeLJJJI2 != null) {
                requestId = awemeLJJJI2.getRequestId();
            } else {
                requestId = null;
            }
            smartRouteBuildRoute.withParam("search_qrec_impr_id", requestId);
            smartRouteBuildRoute.withParam("previous_page", this.b.LJJIJL().getEventType());
            smartRouteBuildRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
            Aweme awemeLJJJI3 = this.b.LJJJI();
            if (awemeLJJJI3 != null) {
                aid2 = awemeLJJJI3.getAid();
            } else {
                aid2 = null;
            }
            smartRouteBuildRoute.withParam("aweme_id", aid2);
            RelatedSearchBarPresenter relatedSearchBarPresenter = this.b;
            if (suggestOneWord != null) {
                str3 = suggestOneWord.info;
            } else {
                str3 = null;
            }
            String strAppendClientEngineExtra = C1IUN.LIZJ.LLLLLL().appendClientEngineExtra(str3, relatedSearchBarPresenter.LJJJI());
            if (strAppendClientEngineExtra != null) {
                str6 = strAppendClientEngineExtra;
            }
            smartRouteBuildRoute.withParam("client_engine_extra", str6);
            SuggestWord suggestWord = this.b.l;
            if (suggestWord != null) {
                str4 = suggestWord.extraInfo;
            } else {
                str4 = null;
            }
            if (str4 != null && (strOptString = new JSONObject(str4).optString("resp_from")) != null) {
                smartRouteBuildRoute.withParam("resp_from", strOptString);
            }
            smartRouteBuildRoute.open();
            TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
            Aweme awemeLJJJI4 = this.b.LJJJI();
            if (awemeLJJJI4 != null) {
                numValueOf = Integer.valueOf(awemeLJJJI4.getAwemeType());
            } else {
                numValueOf = null;
            }
            trendingWordsClickMobEvent.LJJI("aweme_type", String.valueOf(numValueOf));
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(this.b.LJJIFFI());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            trendingWordsClickMobEvent.LJJIIZ(btmSDK.createReportParams("a1128.b24542.c77303.d0", pageFinderVia));
            trendingWordsClickMobEvent.LJJIJIIJI("graphic_detail");
            trendingWordsClickMobEvent.LJJJLL("graphic_detail");
            trendingWordsClickMobEvent.LJZI("graphic_detail");
            trendingWordsClickMobEvent.LLIIL("related_search_anchor_v2");
            trendingWordsClickMobEvent.LJJJ(this.b.LJJIJL().getEventType());
            trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(i));
            trendingWordsClickMobEvent.LLIIIZ(str);
            Aweme awemeLJJJI5 = this.b.LJJJI();
            if (awemeLJJJI5 != null) {
                aid3 = awemeLJJJI5.getAid();
            } else {
                aid3 = null;
            }
            trendingWordsClickMobEvent.LJJIJIIJIL(aid3);
            if (suggestOneWord != null) {
                str5 = suggestOneWord.wordId;
            } else {
                str5 = null;
            }
            trendingWordsClickMobEvent.LJJIJIL(str5);
            Aweme awemeLJJJI6 = this.b.LJJJI();
            if (awemeLJJJI6 != null) {
                requestId2 = awemeLJJJI6.getRequestId();
            }
            trendingWordsClickMobEvent.LJJLIIIJ(requestId2);
            trendingWordsClickMobEvent.post();
            return;
        }
        EnsureManager.ensureNotReachHere("photo detail rs keyword is null or empty");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLJI(int r7, java.util.List<com.ss.ugc.aweme.SuggestOneWord> r8, X.C1074560dxb r9) {
        /*
            r6 = this;
            r1 = 1
            r5 = 0
            r4 = 0
            if (r7 == 0) goto L31
            if (r7 != r1) goto L2e
            if (r8 == 0) goto Ld
            int r5 = r8.size()
        Ld:
            int r0 = r6.a
            if (r5 <= r0) goto L2e
            if (r0 <= 0) goto L2e
            if (r8 == 0) goto L2f
            java.lang.Object r3 = r8.get(r0)
            com.ss.ugc.aweme.SuggestOneWord r3 = (com.ss.ugc.aweme.SuggestOneWord) r3
            if (r3 == 0) goto L1f
            java.lang.String r4 = r3.word
        L1f:
            r9.h2(r4)
            android.view.View r2 = r9.itemView
            Y.ACListenerS1S0201000_2 r1 = new Y.ACListenerS1S0201000_2
            r0 = 9
            r1.<init>(r7, r6, r3, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L2e:
            return
        L2f:
            r3 = r4
            goto L1f
        L31:
            if (r8 == 0) goto L2e
            int r0 = r8.size()
            if (r0 <= 0) goto L2e
            if (r8 == 0) goto L82
            java.lang.Object r3 = r8.get(r7)
            com.ss.ugc.aweme.SuggestOneWord r3 = (com.ss.ugc.aweme.SuggestOneWord) r3
            if (r3 == 0) goto L83
            java.lang.String r2 = r3.word
        L45:
            com.ss.android.ugc.aweme.base.module.photodetail.indesc.RelatedSearchBarPresenter r0 = r6.b
            int r0 = r0.s
            if (r0 <= r1) goto L7e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            if (r2 == 0) goto L62
            com.ss.android.ugc.aweme.base.module.photodetail.indesc.RelatedSearchBarPresenter r0 = r6.b
            int r0 = r0.s
            int r0 = java.lang.Math.max(r0, r5)
            java.lang.String r4 = r2.substring(r5, r0)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
        L62:
            r1.append(r4)
            r0 = 8230(0x2026, float:1.1533E-41)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r9.h2(r0)
        L71:
            android.view.View r2 = r9.itemView
            Y.ACListenerS1S0201000_2 r1 = new Y.ACListenerS1S0201000_2
            r0 = 8
            r1.<init>(r7, r6, r3, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            return
        L7e:
            r9.h2(r2)
            goto L71
        L82:
            r3 = r4
        L83:
            r2 = r4
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1074550dxa.LLLLJI(int, java.util.List, X.0dxb):void");
    }
}
