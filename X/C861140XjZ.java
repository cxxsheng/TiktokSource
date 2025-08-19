package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.vm.SearchCardClickArea;
import com.ss.android.ugc.aweme.base.vm.SearchDescAreaClick;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.videoabstractshortanswer.ShortAnswerDescHelper;
import com.ss.ugc.aweme.DcmInfo;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0XjZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861140XjZ extends QViewModel {
    public final QLiveData<Unit> a;
    public final QLiveData<C20996084h> b;
    public final QLiveData<Unit> c;
    public final QLiveData<Pair<Aweme, Long>> d;
    public final QLiveData<Pair<Integer, Boolean>> e;
    public final QLiveData<Long> f;
    public final QLiveData<Integer> g;
    public final QLiveData<Integer> h;
    public final QLiveData<Pair<Integer, Boolean>> i;
    public final QLiveData<Unit> j;
    public final QLiveData<SearchCardClickArea> k;
    public final QLiveData<SearchCardClickArea> l;

    /* renamed from: m, reason: collision with root package name */
    public final QLiveData<Unit> f2447m;
    public final QLiveData<C861570XkG> n;
    public final QLiveData<C861570XkG> o;
    public final QLiveData<SearchDescAreaClick> p;
    public final QLiveData<Boolean> q;
    public final QLiveData<C861560XkF> r;

    public C861140XjZ() {
        C0Y5K.LIZ();
        this.a = C0Y5K.LIZ();
        this.b = C0Y5K.LIZ();
        this.c = C0Y5K.LIZ();
        this.d = C0Y5K.LIZ();
        this.e = C0Y5K.LIZ();
        this.f = C0Y5K.LIZ();
        this.g = C0Y5K.LIZ();
        this.h = C0Y5K.LIZ();
        this.i = C0Y5K.LIZ();
        this.j = C0Y5K.LIZ();
        this.k = C0Y5K.LIZ();
        this.l = C0Y5K.LIZ();
        C0Y5K.LIZ();
        this.f2447m = C0Y5K.LIZ();
        this.n = C0Y5K.LIZ();
        this.o = C0Y5K.LIZ();
        this.p = C0Y5K.LIZ();
        this.q = C0Y5K.LIZ();
        this.r = C0Y5K.LIZ();
    }

    public static void Zk1(SearchCardParams searchCardParams) {
        int i;
        int i2;
        int size;
        DcmInfo dcmInfo;
        String aid;
        String aid2;
        int i3;
        String contentText;
        List<ImageUrlStruct> list;
        Aweme aweme = searchCardParams.f8617m;
        int iLIZ = C860320XiF.LIZ(aweme);
        int i4 = 1;
        if ((iLIZ & 1) != 0) {
            i = 1;
        } else {
            i = 0;
        }
        if ((iLIZ & 16) != 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if ((iLIZ & 256) != 0) {
            i2 = 2;
        }
        ItemMobParam itemMobParamLIZJ = searchCardParams.LIZJ();
        if (itemMobParamLIZJ == null) {
            ItemMobParam.LJLIL.getClass();
            itemMobParamLIZJ = new ItemMobParam();
        }
        ShortAnswer shortAnswerLIZLLL = ShortAnswerDescHelper.LIZLLL(aweme);
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(itemMobParamLIZJ);
        searchResultClickMobEventLIZIZ.LJJLIIJ(Integer.valueOf(searchCardParams.p));
        searchResultClickMobEventLIZIZ.LJLLI("0");
        searchResultClickMobEventLIZIZ.LJZ("video_mix");
        searchResultClickMobEventLIZIZ.LJJI("button_type", "click_video");
        if (aweme != null && (list = aweme.images) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        searchResultClickMobEventLIZIZ.LJJIZ(Integer.valueOf(size));
        searchResultClickMobEventLIZIZ.appendExtraParams(C0YR2.LJ(aweme, "search_result_click", itemMobParamLIZJ.LJII, itemMobParamLIZJ));
        SearchResultClickMobEvent searchResultClickMobEvent = searchResultClickMobEventLIZIZ;
        String authorUid = null;
        if (aweme != null) {
            dcmInfo = aweme.getDcmInfo();
        } else {
            dcmInfo = null;
        }
        searchResultClickMobEvent.LJJIJ(dcmInfo, false);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        searchResultClickMobEvent.LJJIJIL(aid);
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        searchResultClickMobEvent.LJ("btm", "a1128.b9768.c58056.d427597", c8398039t);
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        searchResultClickMobEvent.LJ("list_item_id", aid2, c8398039t);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        }
        searchResultClickMobEvent.LJ("author_id", authorUid, c8398039t);
        searchResultClickMobEvent.LJ("mix_pic_type", C874000YAh.LIZJ(aweme), c8398039t);
        searchResultClickMobEvent.LJ("is_red", String.valueOf(i2), c8398039t);
        searchResultClickMobEvent.LJ("is_bold", String.valueOf(i), c8398039t);
        searchResultClickMobEvent.LJ("video_tag", C874000YAh.LJ(aweme), c8398039t);
        if (shortAnswerLIZLLL != null && (contentText = shortAnswerLIZLLL.getContentText()) != null && contentText.length() != 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        searchResultClickMobEvent.LJ("has_topic_sentence", String.valueOf(i3 ^ 1), c8398039t);
        if (shortAnswerLIZLLL == null) {
            i4 = 0;
        }
        searchResultClickMobEvent.LJ("is_search_selected", String.valueOf(i4), c8398039t);
        searchResultClickMobEvent.LJ("search_params", (String) ((HashMap) Yk1(searchCardParams, aweme, searchCardParams.LIZJ())).get("search_params"), c8398039t);
        searchResultClickMobEvent.post();
    }

    public final void al1(String buttonType, SearchCardParams searchCardParams) {
        Aweme aweme;
        int i;
        ItemMobParam itemMobParam;
        Integer numValueOf;
        String authorUid;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        String aid = null;
        if (searchCardParams != null) {
            aweme = searchCardParams.f8617m;
        } else {
            aweme = null;
        }
        int iLIZ = C860320XiF.LIZ(aweme);
        int i2 = 1;
        if ((iLIZ & 1) != 0) {
            i = 1;
        } else {
            i = 0;
        }
        if ((iLIZ & 16) == 0) {
            i2 = 0;
        }
        if ((iLIZ & 256) != 0) {
            i2 = 2;
        }
        if (searchCardParams == null || (itemMobParam = searchCardParams.LIZJ()) == null) {
            ItemMobParam.LJLIL.getClass();
            itemMobParam = new ItemMobParam();
        }
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(itemMobParam);
        searchResultClickMobEventLIZIZ.LJZ("xigua_mp");
        searchResultClickMobEventLIZIZ.LJLLI("0");
        if (searchCardParams != null) {
            numValueOf = Integer.valueOf(searchCardParams.p);
        } else {
            numValueOf = null;
        }
        searchResultClickMobEventLIZIZ.LJJLIIJ(numValueOf);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        searchResultClickMobEventLIZIZ.LJJIFFI(authorUid);
        if (aweme != null) {
            aid = aweme.getAid();
        }
        searchResultClickMobEventLIZIZ.LJJIJIL(aid);
        if (this.k.getValue() == SearchCardClickArea.CLICK_CONTAINER) {
            buttonType = "click_container";
        }
        searchResultClickMobEventLIZIZ.LJJI("button_type", buttonType);
        searchResultClickMobEventLIZIZ.appendExtraParams(C0YR2.LJ(aweme, "search_result_click", itemMobParam.LJII, itemMobParam));
        String strValueOf = String.valueOf(i2);
        searchResultClickMobEventLIZIZ.getClass();
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        searchResultClickMobEventLIZIZ.LJ("is_red", strValueOf, c8398039t);
        searchResultClickMobEventLIZIZ.LJ("is_bold", String.valueOf(i), c8398039t);
        searchResultClickMobEventLIZIZ.post();
    }

    public static Map Yk1(SearchCardParams searchCardParams, Aweme aweme, ItemMobParam itemMobParam) {
        String str;
        Context context;
        InterfaceC862100Xl7 interfaceC862100Xl7;
        Fragment fragment;
        String aid;
        String str2;
        Integer numValueOf;
        String str3;
        Context context2;
        SearchResultParam searchResultParamLJ;
        InterfaceC862100Xl7 interfaceC862100Xl72;
        Fragment fragment2;
        String str4;
        String str5;
        String aid2;
        HashMap map = new HashMap();
        JSONObject jSONObject = new JSONObject();
        SearchResultParam searchResultParamLJ2 = null;
        if (itemMobParam != null) {
            try {
                str = itemMobParam.LJIIL;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.vm.sea405", "con6seamp", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            str = null;
        }
        jSONObject.put("search_id", str);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        jSONObject.put("search_result_id", aid);
        if (itemMobParam != null) {
            str2 = itemMobParam.LJFF;
        } else {
            str2 = null;
        }
        jSONObject.put("search_keyword", str2);
        if (itemMobParam != null) {
            numValueOf = Integer.valueOf(itemMobParam.LJIIZILJ);
        } else {
            numValueOf = null;
        }
        jSONObject.put("rank", numValueOf);
        jSONObject.put("is_fullscreen", 0);
        if (itemMobParam != null) {
            str3 = itemMobParam.LJII;
        } else {
            str3 = null;
        }
        jSONObject.put("enter_from", str3);
        if (C21629519e6.LJJJIL(aweme)) {
            jSONObject.put("token_type", SearchCardMobHelper.LIZLLL(aweme));
            if (itemMobParam != null) {
                str4 = itemMobParam.LJIIL;
            } else {
                str4 = null;
            }
            jSONObject.put("outer_search_id", str4);
            if (itemMobParam != null) {
                str5 = itemMobParam.LJFF;
            } else {
                str5 = null;
            }
            jSONObject.put("outer_search_keyword", str5);
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            jSONObject.put("outer_search_result_id", aid2);
        }
        if (searchCardParams != null && (interfaceC862100Xl72 = searchCardParams.a) != null && (fragment2 = interfaceC862100Xl72.fragment()) != null) {
            context2 = fragment2.getContext();
        } else {
            context2 = null;
        }
        if (searchCardParams == null) {
            searchResultParamLJ = null;
        } else {
            searchResultParamLJ = searchCardParams.LJ();
        }
        C1074280dx9.LIZIZ(jSONObject, context2, searchResultParamLJ);
        Result.m1866constructorimpl(Unit.INSTANCE);
        if (searchCardParams != null && (interfaceC862100Xl7 = searchCardParams.a) != null && (fragment = interfaceC862100Xl7.fragment()) != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        if (searchCardParams != null) {
            searchResultParamLJ2 = searchCardParams.LJ();
        }
        C1074280dx9.LIZ(map, context, searchResultParamLJ2);
        map.put("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        return map;
    }
}
