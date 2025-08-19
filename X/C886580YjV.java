package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.discover.api.SuggestWordsApi;
import com.ss.android.ugc.aweme.discover.model.suggest.AwemeVideoType;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendRequestData;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YjV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886580YjV {
    public int LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public final HashMap<String, String> LJIIIZ;
    public final HashMap<String, String> LJIIJ;
    public final HashMap<String, String> LJIIJJI;
    public final String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public Integer LJIILLIIL;
    public String LJIIZILJ;
    public Integer LJIJ;
    public AwemeVideoType LJIJI;
    public boolean LJIJJ;
    public String LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;

    public final PopularRecommendRequestData LIZ() {
        return new PopularRecommendRequestData(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIIZILJ, this.LJIJ, this.LJIJI, this.LJIJJ, this.LJIJJLI, this.LJIL, this.LJJ);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void LIZIZ(String str, String str2) {
        if (str2 != null) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mix1.car.pop24.ext2.pop25", "upro1", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(O.C("RequestParams updateProperty value:", str2));
            }
            if (str2.length() != 0) {
                switch (str.hashCode()) {
                    case -1390724367:
                        if (!str.equals("searchPosition")) {
                            this.LJIIIZ.put(str, str2);
                            break;
                        }
                        this.LJIILIIL = str2;
                        break;
                    case -552395762:
                        if (str.equals("penetrateParams")) {
                            this.LJIIJ.putAll(C0YBQ.LIZJ(new JSONObject(str2)));
                            break;
                        }
                        this.LJIIIZ.put(str, str2);
                        break;
                    case -428965164:
                        if (!str.equals("srcTitle")) {
                            this.LJIIIZ.put(str, str2);
                            break;
                        }
                        this.LJII = str2;
                        break;
                    case -88258499:
                        if (!str.equals("src_title")) {
                            this.LJIIIZ.put(str, str2);
                            break;
                        }
                        this.LJII = str2;
                        break;
                    case 3572:
                        if (str.equals("pd")) {
                            this.LIZLLL = str2;
                            break;
                        }
                        this.LJIIIZ.put(str, str2);
                        break;
                    case 2988190:
                        if (!str.equals("adId")) {
                            this.LJIIIZ.put(str, str2);
                            break;
                        }
                        this.LJI = str2;
                        break;
                    case 92655287:
                        if (!str.equals("ad_id")) {
                            this.LJIIIZ.put(str, str2);
                            break;
                        }
                        this.LJI = str2;
                        break;
                    case 107944136:
                        if (str.equals("query")) {
                            this.LIZJ = str2;
                            break;
                        }
                        this.LJIIIZ.put(str, str2);
                        break;
                    case 338683180:
                        if (!str.equals("category_name")) {
                            this.LJIIIZ.put(str, str2);
                            break;
                        }
                        this.LJ = str2;
                        break;
                    case 353749232:
                        if (!str.equals("fromGroupId")) {
                            this.LJIIIZ.put(str, str2);
                            break;
                        }
                        this.LIZIZ = str2;
                        break;
                    case 426048681:
                        if (!str.equals("categoryName")) {
                            this.LJIIIZ.put(str, str2);
                            break;
                        }
                        this.LJ = str2;
                        break;
                    case 726831056:
                        if (!str.equals("from_group_id")) {
                            this.LJIIIZ.put(str, str2);
                            break;
                        }
                        this.LIZIZ = str2;
                        break;
                    case 1225234938:
                        if (!str.equals("business_id")) {
                            this.LJIIIZ.put(str, str2);
                            break;
                        }
                        this.LJFF = str2;
                        break;
                    case 1259422176:
                        if (!str.equals("search_position")) {
                            this.LJIIIZ.put(str, str2);
                            break;
                        }
                        this.LJIILIIL = str2;
                        break;
                    case 1702091003:
                        if (!str.equals("businessId")) {
                            this.LJIIIZ.put(str, str2);
                            break;
                        }
                        this.LJFF = str2;
                        break;
                    default:
                        this.LJIIIZ.put(str, str2);
                        break;
                }
            }
        }
    }

    public C886580YjV(String trendingSource, C886570YjU cardData, Map<String, String> map, JSONObject jSONObject) {
        String string;
        Set<Map.Entry<String, String>> setEntrySet;
        Intrinsics.checkNotNullParameter(trendingSource, "trendingSource");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.LIZJ = "";
        this.LIZLLL = "aweme_general";
        this.LJ = "aweme_general";
        this.LJFF = "30003";
        SuggestWordsApi.LIZ.getClass();
        this.LJI = null;
        this.LJII = null;
        this.LJIIIZ = new HashMap<>();
        this.LJIIJ = new HashMap<>();
        this.LJIIJJI = new HashMap<>();
        this.LJIIL = trendingSource;
        this.LJIILIIL = "general";
        AwemeVideoType.Companion companion = AwemeVideoType.Companion;
        this.LIZ = cardData.LIZ;
        this.LIZIZ = cardData.LIZIZ;
        this.LIZJ = cardData.LIZJ;
        this.LJFF = cardData.LJFF;
        this.LJI = cardData.LJI;
        this.LJII = cardData.LJII;
        this.LJIIIIZZ = cardData.LJIIIIZZ;
        this.LJIILIIL = cardData.LJIIIZ;
        this.LJIILJJIL = cardData.LJIIJ;
        this.LJIILL = cardData.LJIIJJI;
        this.LJIILLIIL = cardData.LJIIL;
        this.LJIIZILJ = cardData.LJIILIIL;
        this.LJIJ = cardData.LJIILJJIL;
        this.LJIJI = cardData.LJIILL;
        this.LJIJJ = cardData.LJIILLIIL;
        this.LJIJJLI = cardData.LJIIZILJ;
        this.LJIL = cardData.LJIJ;
        this.LJJ = cardData.LJIJI;
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                LIZIZ((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                Intrinsics.checkNotNull(next);
                if (objOpt != null) {
                    string = objOpt.toString();
                } else {
                    string = null;
                }
                LIZIZ(next, string);
            }
        }
        String str = this.LJIIIIZZ;
        if (str != null) {
            this.LJIIJJI.put("feed_gid", str);
        }
        this.LJIIJJI.put("search_id", C1176270gbe.LIZLLL());
        this.LJIIJJI.putAll(this.LJIIIZ);
        this.LJIIJJI.putAll(this.LJIIJ);
    }
}
