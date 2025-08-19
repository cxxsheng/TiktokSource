package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.utils.SearchRouter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Y7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873210Y7g extends SearchMultiVideoAladdinCard implements InterfaceC549410LZw {
    public static final /* synthetic */ int o = 0;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f2536m;
    public final C0Y83 n;

    @Override // X.AbstractC873540Y8n
    public final void LJI() {
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard, X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        C875950YHu c875950YHu;
        super.LJIIIIZZ();
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.f2536m);
        if (c0yd0LIZIZ != null && (c875950YHu = c0yd0LIZIZ.LJIIJJI) != null) {
            c875950YHu.setScene("pause");
            c875950YHu.LIZJ();
            c875950YHu.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard, X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        C875950YHu c875950YHu;
        super.LJIIIZ();
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.f2536m);
        if (c0yd0LIZIZ != null && (c875950YHu = c0yd0LIZIZ.LJIIJJI) != null) {
            c875950YHu.setScene("pause");
            c875950YHu.LIZJ();
            c875950YHu.LIZLLL();
        }
    }

    public final String LJIJJ() {
        String str = this.c.LJJIIJZLJL.get("search_result_id");
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard, X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        C875950YHu c875950YHu;
        super.LJJLIIIJLJLI();
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.f2536m);
        if (c0yd0LIZIZ != null && (c875950YHu = c0yd0LIZIZ.LJIIJJI) != null) {
            c875950YHu.LIZ();
            c875950YHu.onFirstFrame();
        }
    }

    @Override // X.InterfaceC1220630hlC
    public final void LJII() {
        C875950YHu c875950YHu;
        List<? extends Aweme> list = this.f;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (!list.isEmpty()) {
                List<? extends Aweme> list2 = this.f;
                Intrinsics.checkNotNull(list2);
                Aweme aweme = list2.get(0);
                if (aweme.getAuthor() != null) {
                    User author = aweme.getAuthor();
                    Intrinsics.checkNotNull(author);
                    if (!TextUtils.isEmpty(author.getUid())) {
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this.a.itemView.getContext(), "//user/profile");
                        User author2 = aweme.getAuthor();
                        Intrinsics.checkNotNull(author2);
                        smartRouteBuildRoute.withParam("uid", author2.getUid());
                        User author3 = aweme.getAuthor();
                        Intrinsics.checkNotNull(author3);
                        smartRouteBuildRoute.withParam("sec_user_id", author3.getSecUid());
                        smartRouteBuildRoute.withParam("enter_from", "general_search");
                        User author4 = aweme.getAuthor();
                        Intrinsics.checkNotNull(author4);
                        smartRouteBuildRoute.withParam("profile_enterprise_type", author4.getCommerceUserLevel());
                        User author5 = aweme.getAuthor();
                        Intrinsics.checkNotNull(author5);
                        smartRouteBuildRoute.withParam("enter_from_request_id", author5.getRequestId());
                        smartRouteBuildRoute.withParam("extra_previous_page_position", "main_head");
                        smartRouteBuildRoute.open();
                    }
                }
            }
        }
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.f2536m);
        if (c0yd0LIZIZ != null && (c875950YHu = c0yd0LIZIZ.LJIIJJI) != null) {
            c875950YHu.setScene("jump");
            c875950YHu.LIZJ();
            c875950YHu.LIZLLL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C873210Y7g(C885400Yhb viewHolder, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11) {
        super(viewHolder, interfaceC872300Y3t, c0y11);
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.l = -1;
        this.f2536m = -1;
        Context context = viewHolder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C0Y83 c0y83 = new C0Y83(context, this, this, (InterfaceC872300Y3t) LJIJ().i.getValue(), LJIJ().LIZ(), LJIIZILJ());
        c0y83.b = c0y11;
        this.n = c0y83;
        LJIJ().g = c0y83;
    }

    @Override // X.InterfaceC549410LZw
    public final void LIZ(int i, View view, Aweme aweme, List<? extends Aweme> awemeList) {
        String str;
        String aid;
        String string;
        Room roomLIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        SearchResultShowMobEvent searchResultShowMobEventLIZJ = C862750XmA.LIZJ(this.c);
        String str2 = this.c.LJJIIJZLJL.get("token_type");
        if (str2 == null) {
            str2 = "";
        }
        searchResultShowMobEventLIZJ.LJZ(str2);
        if (aweme.isLive()) {
            str = "live";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        searchResultShowMobEventLIZJ.LJLLJ(str);
        searchResultShowMobEventLIZJ.LJLJLJ(aweme.getDesc());
        searchResultShowMobEventLIZJ.LJJLIIJ(Integer.valueOf(this.c.LJIIZILJ));
        searchResultShowMobEventLIZJ.LJLJL(Integer.valueOf(i));
        if (aweme.isLive()) {
            aid = aweme.getGroupId();
        } else {
            aid = aweme.getAid();
        }
        searchResultShowMobEventLIZJ.LJLLILLLL(aid);
        String str3 = this.c.LJJIIJZLJL.get("log_pb");
        if (str3 == null) {
            str3 = this.c.LJIILLIIL;
        }
        searchResultShowMobEventLIZJ.LJJLIIIJL(str3);
        String str4 = this.c.LJJIIJZLJL.get("impr_id");
        if (str4 == null) {
            str4 = this.c.LJIILJJIL;
        }
        searchResultShowMobEventLIZJ.LJJLIIIJ(str4);
        if (aweme.isLive() && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null) {
            string = Long.valueOf(roomLIZ.getId()).toString();
        } else {
            string = null;
        }
        searchResultShowMobEventLIZJ.LJJLIIIJJIZ(string);
        searchResultShowMobEventLIZJ.LJLI(LJIJJ());
        Map<String, String> map = this.c.LJJIIJZLJL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), "enter_method")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        searchResultShowMobEventLIZJ.appendExtraParams(linkedHashMap);
        searchResultShowMobEventLIZJ.post();
    }

    @Override // X.InterfaceC549410LZw
    public final void LIZJ(int i, View view, Aweme aweme, List<? extends Aweme> awemeList) throws JSONException {
        String str;
        String str2;
        String aid;
        String string;
        Room roomLIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        C878160YQh.LIZ.LIZ(this.c);
        C1213590hZq c1213590hZqLIZ = C1213630hZu.LIZ();
        List<? extends Aweme> list = this.f;
        Intrinsics.checkNotNull(list);
        c1213590hZqLIZ.LJJZ(list, false);
        C562600LvD.LIZ = c1213590hZqLIZ;
        Bundle bundle = new Bundle();
        bundle.putString("id", aweme.getAid());
        bundle.putString("video_from", "from_no_request");
        bundle.putString("refer", "general_search");
        bundle.putInt("page_type", 9);
        bundle.putString("impr_id", this.c.LJIILJJIL);
        String str3 = this.c.LJJIIJZLJL.get("search_id");
        if (str3 != null && str3.length() > 0) {
            bundle.putString("impr_id", this.c.LJJIIJZLJL.get("search_id"));
        }
        Map<String, String> map = this.c.LJJIIJZLJL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), "search_keyword")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            bundle.putString((String) entry2.getKey(), (String) entry2.getValue());
        }
        if (bundle.keySet().contains("enter_method")) {
            bundle.putString("live_enter_method", bundle.getString("enter_method"));
        }
        bundle.putInt("profile_enterprise_type", aweme.getEnterpriseType());
        bundle.putBoolean("force_sync_player", true);
        bundle.putBoolean("report_play_time_in_detail", true);
        JSONObject jSONObject = new JSONObject();
        Map<String, String> map2 = this.c.LJJIIJZLJL;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, String> entry3 : map2.entrySet()) {
            if (Intrinsics.areEqual(entry3.getKey(), "search_id") || Intrinsics.areEqual(entry3.getKey(), "search_result_id")) {
                linkedHashMap2.put(entry3.getKey(), entry3.getValue());
            }
        }
        for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
            jSONObject.put((String) entry4.getKey(), entry4.getValue());
        }
        bundle.putString("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        Context context = this.a.itemView.getContext();
        SearchRouter searchRouter = SearchRouter.LIZ;
        Intrinsics.checkNotNull(context);
        C0YXW c0yxwLIZIZ = SearchRouter.LIZIZ(searchRouter, context);
        c0yxwLIZIZ.LIZIZ(bundle);
        c0yxwLIZIZ.LIZ();
        C0Y8U c0y8u = LJIJ().k;
        if (c0y8u != null) {
            c0y8u.xd();
        }
        SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
        SearchMediaCenter.LJIILLIIL(this.l);
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(this.c);
        String str4 = this.c.LJJIIJZLJL.get("token_type");
        if (str4 == null) {
            str4 = "";
        }
        searchResultClickMobEventLIZIZ.LJZ(str4);
        if (aweme.isLive()) {
            str = "live";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        searchResultClickMobEventLIZIZ.LJLLJ(str);
        if (aweme.isLive()) {
            str2 = "click_live";
        } else {
            str2 = "click_video";
        }
        searchResultClickMobEventLIZIZ.LJJI("aladdin_button_type", str2);
        searchResultClickMobEventLIZIZ.LJLJLJ(aweme.getDesc());
        searchResultClickMobEventLIZIZ.LJJLIIJ(Integer.valueOf(this.c.LJIIZILJ));
        searchResultClickMobEventLIZIZ.LJLJL(Integer.valueOf(i));
        if (aweme.isLive()) {
            aid = aweme.getGroupId();
        } else {
            aid = aweme.getAid();
        }
        searchResultClickMobEventLIZIZ.LJLLILLLL(aid);
        String str5 = this.c.LJJIIJZLJL.get("log_pb");
        if (str5 == null) {
            str5 = this.c.LJIILLIIL;
        }
        searchResultClickMobEventLIZIZ.LJJLIIIJL(str5);
        String str6 = this.c.LJJIIJZLJL.get("impr_id");
        if (str6 == null) {
            str6 = this.c.LJIILJJIL;
        }
        searchResultClickMobEventLIZIZ.LJJLIIIJ(str6);
        searchResultClickMobEventLIZIZ.LJLI(LJIJJ());
        if (aweme.isLive() && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null) {
            string = Long.valueOf(roomLIZ.getId()).toString();
        } else {
            string = null;
        }
        searchResultClickMobEventLIZIZ.LJJLIIIJJIZ(string);
        Map<String, String> map3 = this.c.LJJIIJZLJL;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry<String, String> entry5 : map3.entrySet()) {
            if (!Intrinsics.areEqual(entry5.getKey(), "enter_method")) {
                linkedHashMap3.put(entry5.getKey(), entry5.getValue());
            }
        }
        searchResultClickMobEventLIZIZ.appendExtraParams(linkedHashMap3);
        searchResultClickMobEventLIZIZ.post();
        ItemMobParam itemMobParam = this.c;
        C0YSV.LJI(view, "general_search", aweme, itemMobParam.LJFF, itemMobParam.LJIIZILJ, LJIJJ(), aweme.getAid());
    }
}
