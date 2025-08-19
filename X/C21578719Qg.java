package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel;
import com.ss.android.ugc.aweme.search.helper.SearchWordTypeManager;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.SuggestOneWord;
import com.ss.ugc.aweme.SuggestWord;
import com.ss.ugc.aweme.SuggestWordOfSearchCommonBar;
import com.ss.ugc.aweme.UiInfoOfCommonSearchBar;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19Qg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21578719Qg extends SearchBarModel {
    public static final /* synthetic */ int LJ = 0;
    public final InterfaceC20352514dc LIZLLL;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final int LIZLLL() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final int LJFF() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final int LJI() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final String LJIIIZ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final int LJIIJJI() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final String LJIIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final int LJIILIIL() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final String LJIILJJIL() {
        return ProfileManager.VERSION;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final SuggestWordOfSearchCommonBar LJIILLIIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final String LJIIZILJ(int i) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final Uri LJIJ(int i) {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final List<InterfaceC21579719Qq> LJIJJ(InterfaceC20352514dc suggestWord) {
        Intrinsics.checkNotNullParameter(suggestWord, "suggestWord");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final UiInfoOfCommonSearchBar LJJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final boolean LJJII() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final boolean LJJIIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final SuggestWord LJIILL() {
        InterfaceC20352514dc interfaceC20352514dc = this.LIZLLL;
        if (interfaceC20352514dc instanceof SuggestWord) {
            return (SuggestWord) interfaceC20352514dc;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final String LJIL() {
        C21578819Qh c21578819QhLJJI = LJJI();
        if (c21578819QhLJJI != null) {
            return c21578819QhLJJI.LJII();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final String LIZJ() {
        C1777900wG1 c1777900wG1LIZIZ;
        C21578819Qh c21578819QhLJJI = LJJI();
        if (c21578819QhLJJI != null && (c1777900wG1LIZIZ = c21578819QhLJJI.LIZIZ()) != null) {
            return c1777900wG1LIZIZ.LIZ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final String LJ() {
        C1777900wG1 c1777900wG1LIZIZ;
        C21578819Qh c21578819QhLJJI = LJJI();
        if (c21578819QhLJJI != null && (c1777900wG1LIZIZ = c21578819QhLJJI.LIZIZ()) != null) {
            return c1777900wG1LIZIZ.LIZLLL();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final C21578819Qh LJJI() {
        InterfaceC21579719Qq interfaceC21579719QqLJIJJLI;
        SuggestOneWord suggestOneWord;
        InterfaceC20352514dc interfaceC20352514dc = this.LIZLLL;
        String str = null;
        if (interfaceC20352514dc != null) {
            interfaceC21579719QqLJIJJLI = LJIJJLI(interfaceC20352514dc);
        } else {
            interfaceC21579719QqLJIJJLI = null;
        }
        if ((interfaceC21579719QqLJIJJLI instanceof SuggestOneWord) && (suggestOneWord = (SuggestOneWord) interfaceC21579719QqLJIJJLI) != null) {
            str = suggestOneWord.info;
        }
        return (C21578819Qh) GsonUtil.fromJson(str, C21578819Qh.class);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final boolean LJJIFFI() {
        String strLIZLLL;
        C1777900wG1 c1777900wG1LIZIZ;
        C21578819Qh c21578819QhLJJI = LJJI();
        if (c21578819QhLJJI != null && (c1777900wG1LIZIZ = c21578819QhLJJI.LIZIZ()) != null) {
            strLIZLLL = c1777900wG1LIZIZ.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        return StringUtilKt.isNotNullOrEmpty(strLIZLLL);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final String LJIIIIZZ() {
        String infoOfOneWord;
        List<SuggestOneWord> list;
        SuggestOneWord suggestOneWord;
        try {
            SuggestWord suggestWordLJIILL = LJIILL();
            if (suggestWordLJIILL != null && (list = suggestWordLJIILL.words) != null && (suggestOneWord = (SuggestOneWord) CollectionsKt___CollectionsKt.getOrNull(list, this.LIZIZ)) != null) {
                infoOfOneWord = suggestOneWord.getInfoOfOneWord();
            } else {
                infoOfOneWord = null;
            }
            Map map = (Map) GsonUtil.fromJson(infoOfOneWord, Map.class);
            if (map == null) {
                return null;
            }
            Object obj = map.get("log_pb");
            if (!(obj instanceof String)) {
                return null;
            }
            return (String) obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.nor7", "getExtraLogStr$common_feed_release", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public C21578719Qg(InterfaceC20352514dc interfaceC20352514dc) {
        this.LIZLLL = interfaceC20352514dc;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final boolean LJJIIZI(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return C21578319Qc.LIZJ(aweme).LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final InterfaceC21579719Qq LJIJJLI(InterfaceC20352514dc suggestWord) {
        List<SuggestOneWord> list;
        Intrinsics.checkNotNullParameter(suggestWord, "suggestWord");
        SuggestWord suggestWordLJIILL = LJIILL();
        if (suggestWordLJIILL != null && (list = suggestWordLJIILL.words) != null) {
            return (SuggestOneWord) CollectionsKt___CollectionsKt.getOrNull(list, this.LIZIZ);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Object, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final String LJII(String str) throws JSONException {
        int i;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                boolean zOptBoolean = jSONObject.optBoolean("ecpm_boost_tag");
                String strOptString = jSONObject.optString("qrec_for_search");
                JSONObject jSONObject2 = new JSONObject();
                if (zOptBoolean) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject2.put("boost_ecom_word", i);
                jSONObject2.put("qrec_for_search", strOptString);
                ?? Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "run(...)");
                objectRef.element = Com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.nor7", "bucliengex", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (String) objectRef.element;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel
    public final void LIZ(SmartRoute router, InterfaceC21579719Qq word, boolean z) throws JSONException {
        String strLJI;
        String strLJIIIZ;
        Intrinsics.checkNotNullParameter(router, "router");
        Intrinsics.checkNotNullParameter(word, "word");
        C21578819Qh c21578819QhLJJI = LJJI();
        if (c21578819QhLJJI != null && (strLJI = c21578819QhLJJI.LJI()) != null && (!StringsKt__StringsKt.isBlank(strLJI))) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("recommend_word_type", strLJI);
                C21578819Qh c21578819QhLJJI2 = LJJI();
                if (c21578819QhLJJI2 != null) {
                    strLJIIIZ = c21578819QhLJJI2.LJIIIZ();
                } else {
                    strLJIIIZ = null;
                }
                jSONObject.put("query_extra", strLJIIIZ);
                router.withParam(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.nor7", "adjustExtraTransitToServer$common_feed_release", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (z) {
                Lazy lazy = SearchWordTypeManager.LIZ;
                String wordOfOneWord = word.getWordOfOneWord();
                if (wordOfOneWord != null) {
                    SearchWordTypeManager.LIZJ().storeString(wordOfOneWord, strLJI);
                }
            }
        }
    }
}
