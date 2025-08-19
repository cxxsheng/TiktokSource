package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.commercialize.model.EasterEggInfo;
import com.ss.android.ugc.aweme.commercialize.service.AdComponentMonitorLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.ItemCommentEggGroup;
import com.ss.android.ugc.aweme.feed.model.ItemLikeEggData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.18kl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21416018kl {
    public static final C21416018kl LIZ = new C21416018kl();

    public final void LIZJ(EasterEggInfo easterEggInfo) {
        if (easterEggInfo != null) {
            C21415718ki c21415718ki = new C21415718ki("egg", "data_received", -1);
            c21415718ki.LJII = "search";
            c21415718ki.LJIIIIZZ = easterEggInfo.getId();
            AdComponentMonitorLogService.LJ().LIZIZ(c21415718ki);
        }
    }

    public final void LIZ(List<? extends Aweme> list) {
        String creativeIdStr;
        String logExtra;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                ItemCommentEggGroup commentEggGroup = ((Aweme) obj).getCommentEggGroup();
                if (commentEggGroup != null && commentEggGroup.getCommentEggData() != null) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                C21415718ki c21415718ki = new C21415718ki("egg", "data_received", -1);
                c21415718ki.LIZLLL = aweme.getAid();
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
                } else {
                    creativeIdStr = null;
                }
                c21415718ki.LJ = creativeIdStr;
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ2 != null) {
                    logExtra = awemeRawAdLIZIZ2.getLogExtra();
                } else {
                    logExtra = null;
                }
                c21415718ki.LJFF = logExtra;
                c21415718ki.LJII = UGCMonitor.EVENT_COMMENT;
                AdComponentMonitorLogService.LJ().LIZIZ(c21415718ki);
            }
        }
    }

    public final void LIZIZ(List<? extends Aweme> list) {
        String creativeIdStr;
        String fileType;
        String materialUrl;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                ItemLikeEggData commerceAdLikeDigg = ((Aweme) obj).getCommerceAdLikeDigg();
                if (commerceAdLikeDigg != null && (fileType = commerceAdLikeDigg.getFileType()) != null && fileType.length() != 0 && (materialUrl = commerceAdLikeDigg.getMaterialUrl()) != null && materialUrl.length() != 0) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                C21415718ki c21415718ki = new C21415718ki("egg", "data_received", -1);
                c21415718ki.LIZLLL = aweme.getAid();
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                String logExtra = null;
                if (awemeRawAdLIZIZ != null) {
                    creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
                } else {
                    creativeIdStr = null;
                }
                c21415718ki.LJ = creativeIdStr;
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ2 != null) {
                    logExtra = awemeRawAdLIZIZ2.getLogExtra();
                }
                c21415718ki.LJFF = logExtra;
                c21415718ki.LJII = "like";
                AdComponentMonitorLogService.LJ().LIZIZ(c21415718ki);
            }
        }
    }

    public static void LIZLLL(String str, C21416118km c21416118km, int i, String str2) {
        if (c21416118km == null) {
            return;
        }
        C21415718ki c21415718ki = new C21415718ki("egg", str, i);
        c21415718ki.LIZLLL = c21416118km.LIZLLL;
        c21415718ki.LJ = c21416118km.LIZIZ;
        c21415718ki.LJFF = c21416118km.LIZJ;
        c21415718ki.LJII = c21416118km.LIZ;
        c21415718ki.LJIIIIZZ = c21416118km.LJ;
        c21415718ki.LJI = str2;
        AdComponentMonitorLogService.LJ().LIZIZ(c21415718ki);
    }
}
