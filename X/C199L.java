package X;

import android.text.TextUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.model.EasterEggInfo;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.ItemCommentEggData;
import com.ss.android.ugc.aweme.feed.model.ItemLikeEggData;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.199L, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C199L {
    public String LIZ;
    public String LIZIZ;
    public Integer LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public final boolean LJII;
    public final int LJIIIIZZ;
    public final boolean LJIIIZ;
    public final AtomicBoolean LJIIJ;
    public C1355770lHA LJIIJJI;
    public C21416118km LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ;

    public C199L() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C199L(C215304197r c215304197r) {
        List<String> urlList;
        String str;
        String creativeIdStr;
        String creativeIdStr2;
        this.LJ = "";
        this.LJFF = "";
        this.LJI = "";
        this.LJII = c215304197r.LIZIZ;
        this.LJIIIIZZ = c215304197r.LIZJ;
        this.LJIIIZ = c215304197r.LIZLLL;
        this.LJIIJ = new AtomicBoolean(false);
        this.LJIILIIL = c215304197r.LJ;
        this.LJIILJJIL = c215304197r.LJFF;
        this.LJIILL = c215304197r.LJI;
        T t2 = c215304197r.LIZ;
        String string = null;
        if (t2 instanceof ItemLikeEggData) {
            ItemLikeEggData itemLikeEggData = (ItemLikeEggData) t2;
            this.LIZ = itemLikeEggData.getMaterialUrl();
            this.LIZIZ = itemLikeEggData.getFileType();
            this.LIZJ = Integer.valueOf(itemLikeEggData.subType);
            String str2 = itemLikeEggData.webUrl;
            this.LJ = str2 != null ? str2 : "";
            this.LJIIL = null;
            AwemeRawAd awemeRawAd = c215304197r.LJII;
            if (awemeRawAd != null) {
                creativeIdStr2 = awemeRawAd.getCreativeIdStr();
                string = awemeRawAd.getLogExtra();
            } else {
                creativeIdStr2 = null;
            }
            this.LJIIL = new C21416118km("like", creativeIdStr2, string, c215304197r.LJ);
            if (itemLikeEggData.subType == 1) {
                c215304197r.LIZLLL = false;
                return;
            }
            return;
        }
        if (t2 instanceof ItemCommentEggData) {
            ItemCommentEggData itemCommentEggData = (ItemCommentEggData) t2;
            this.LIZ = itemCommentEggData.getMaterialUrl();
            this.LIZIZ = itemCommentEggData.getFileType();
            this.LIZLLL = itemCommentEggData.getRegex();
            String eggId = itemCommentEggData.getEggId();
            this.LJI = eggId == null ? "" : eggId;
            String webUrl = itemCommentEggData.getWebUrl();
            this.LJ = webUrl == null ? "" : webUrl;
            String openUrl = itemCommentEggData.getOpenUrl();
            this.LJFF = openUrl != null ? openUrl : "";
            this.LJIIL = null;
            this.LJIILLIIL = itemCommentEggData.getComplianceData();
            this.LJIIZILJ = itemCommentEggData.getConfigId();
            if (this.LJIIL != null) {
                return;
            }
            AwemeRawAd awemeRawAd2 = c215304197r.LJII;
            if (awemeRawAd2 != null) {
                creativeIdStr = awemeRawAd2.getCreativeIdStr();
                string = awemeRawAd2.getLogExtra();
            } else {
                creativeIdStr = null;
            }
            this.LJIIL = new C21416118km(UGCMonitor.EVENT_COMMENT, creativeIdStr, string, c215304197r.LJFF);
            return;
        }
        if (!(t2 instanceof EasterEggInfo)) {
            return;
        }
        EasterEggInfo easterEggInfo = (EasterEggInfo) t2;
        UrlModel sourceUrl = easterEggInfo.getSourceUrl();
        if (sourceUrl != null && (urlList = sourceUrl.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) != null) {
            string = StringsKt__StringsKt.trim((CharSequence) str).toString();
        }
        if (!C199Z.LIZ(easterEggInfo) || TextUtils.isEmpty(string)) {
            return;
        }
        C21416118km c21416118km = new C21416118km("search", GeckoXAdapter.INVALID_BUCKET_ID, "", "", easterEggInfo.getId());
        this.LIZ = string;
        this.LIZIZ = easterEggInfo.getSourceType();
        this.LJIIL = c21416118km;
    }
}
