package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.commercialize.setting.SearchAdMonitorSetting;
import com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.wechat.WeChatMiniAppInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YOP, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YOP extends C0YOF {
    public boolean LIZ;

    @Override // X.C0YOF
    public final AwemeRawAd LIZ(SearchMixFeed searchMixFeed) {
        Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
        return AdEventUtil.INSTANCE.getLynxAwemeRawAd(searchMixFeed.getDynamicPatch());
    }

    @Override // X.C0YOF
    public final boolean LIZJ(SearchMixFeed searchMixFeed) {
        List<Aweme> awemeList;
        Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
        SearchDynamicPatch dynamicPatch = searchMixFeed.getDynamicPatch();
        if (dynamicPatch != null && (awemeList = dynamicPatch.getAwemeList()) != null) {
            Iterator<T> it = awemeList.iterator();
            while (it.hasNext()) {
                if (((Aweme) it.next()).isAd()) {
                    return true;
                }
            }
        }
        if (AdEventUtil.INSTANCE.getLynxAwemeRawAd(searchMixFeed.getDynamicPatch()) != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0YOF
    public final void LIZLLL(SearchMixFeed searchMixFeed) {
        String schema;
        String schema2;
        List<Aweme> awemeList;
        String creativeIdStr;
        Integer numValueOf;
        String uid;
        Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
        SearchDynamicPatch dynamicPatch = searchMixFeed.getDynamicPatch();
        if (dynamicPatch != null && (awemeList = dynamicPatch.getAwemeList()) != null) {
            for (Aweme aweme : awemeList) {
                if (aweme.isAd()) {
                    Intrinsics.checkNotNull(aweme);
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ != null && (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) != null) {
                        Map<String, C21403318ii> map = C21403418ij.LIZ;
                        C21403318ii c21403318ii = (C21403318ii) ((LinkedHashMap) map).get(creativeIdStr);
                        if (c21403318ii == null) {
                            c21403318ii = new C21403318ii(0, 0, null, null, 0, 0, null, null, null, 0, 0, 0, false, 0, false, 67108863);
                        }
                        map.put(creativeIdStr, c21403318ii);
                        if (awemeRawAdLIZIZ.getAdStyleType() == 11) {
                            User author = aweme.getAuthor();
                            if (author != null && (uid = author.getUid()) != null) {
                                c21403318ii.LJII = uid;
                            }
                            User author2 = aweme.getAuthor();
                            if (author2 != null) {
                                c21403318ii.LJIIIIZZ = String.valueOf(author2.roomId);
                            }
                        }
                        WeChatMiniAppInfo weChatMiniAppInfo = awemeRawAdLIZIZ.getWeChatMiniAppInfo();
                        if (weChatMiniAppInfo == null || weChatMiniAppInfo.getWcSkipType() != 0) {
                            WeChatMiniAppInfo weChatMiniAppInfo2 = awemeRawAdLIZIZ.getWeChatMiniAppInfo();
                            if (weChatMiniAppInfo2 != null) {
                                numValueOf = Integer.valueOf(weChatMiniAppInfo2.getWcSkipType());
                            } else {
                                numValueOf = null;
                            }
                            c21403318ii.LJIIL = numValueOf;
                        }
                    }
                }
            }
        }
        if (SearchAdMonitorSetting.INSTANCE.isOpen() && !this.LIZ) {
            AdEventUtil adEventUtil = AdEventUtil.INSTANCE;
            AwemeRawAd lynxAwemeRawAd = adEventUtil.getLynxAwemeRawAd(searchMixFeed.getDynamicPatch());
            if (lynxAwemeRawAd != null) {
                C0YOZ c0yoz = C0YOZ.LIZ;
                SearchDynamicPatch dynamicPatch2 = searchMixFeed.getDynamicPatch();
                if (dynamicPatch2 != null) {
                    schema = dynamicPatch2.getSchema();
                } else {
                    schema = null;
                }
                String cardName = adEventUtil.getCardName(3, (Integer) 999, schema, false);
                Integer numValueOf2 = Integer.valueOf(lynxAwemeRawAd.getAdStyleType());
                Intrinsics.checkNotNullParameter(cardName, "cardName");
                if (!TextUtils.isEmpty(lynxAwemeRawAd.getCreativeIdStr())) {
                    C0YOZ.LIZIZ(c0yoz, lynxAwemeRawAd, numValueOf2, 0, 999, cardName, 0, 36);
                    C0YOZ.LIZJ(lynxAwemeRawAd);
                }
                SearchDynamicPatch dynamicPatch3 = searchMixFeed.getDynamicPatch();
                if (dynamicPatch3 != null) {
                    schema2 = dynamicPatch3.getSchema();
                } else {
                    schema2 = null;
                }
                C0YOQ.LIZ(schema2, lynxAwemeRawAd, null, 12);
            }
            this.LIZ = true;
        }
    }
}
