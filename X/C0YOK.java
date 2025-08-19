package X;

import Y.ACallableS408S0100000_21;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdDynamicPatchData;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdEggData;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdHotSpotLogHelperService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdHotSpotLogHelperService;
import com.ss.android.ugc.aweme.commercialize.setting.SearchAdMonitorSetting;
import com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchMixCommodityData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0YOK, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YOK {
    public final List<C0YOF> LIZ;
    public SearchResultParam LIZIZ;
    public int LIZJ;

    public C0YOK() {
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        this.LIZJ = -1;
        arrayList.add(new C0YOF() { // from class: X.0YON
            @Override // X.C0YOF
            public final boolean LIZJ(SearchMixFeed searchMixFeed) {
                Aweme awemeLIZLLL;
                AwemeRawAd awemeRawAdLIZIZ;
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                C0YOR adModuleInfo = searchMixFeed.getAdModuleInfo();
                if (adModuleInfo != null && (awemeLIZLLL = adModuleInfo.LIZLLL()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) != null && awemeRawAdLIZIZ.getSearchAdEggData() != null) {
                    return true;
                }
                return false;
            }

            @Override // X.C0YOF
            public final void LIZLLL(SearchMixFeed searchMixFeed) {
                Aweme awemeLIZLLL;
                AwemeRawAd awemeRawAdLIZIZ;
                SearchAdEggData searchAdEggData;
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                C0YOR adModuleInfo = searchMixFeed.getAdModuleInfo();
                if (adModuleInfo != null && (awemeLIZLLL = adModuleInfo.LIZLLL()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) != null && (searchAdEggData = awemeRawAdLIZIZ.getSearchAdEggData()) != null) {
                    C0YOZ.LJFF(searchAdEggData);
                }
            }
        });
        arrayList.add(new C0YOF() { // from class: X.0YOE
            @Override // X.C0YOF
            public final boolean LIZJ(SearchMixFeed searchMixFeed) {
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                return SearchAdDataUtils.isSearchAdDownloadStrong(searchMixFeed);
            }

            @Override // X.C0YOF
            public final AwemeRawAd LIZ(SearchMixFeed searchMixFeed) {
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                Aweme aweme = searchMixFeed.getAweme();
                if (aweme != null) {
                    return AwemeRawAdExtensions.LIZIZ(aweme);
                }
                return null;
            }

            @Override // X.C0YOF
            public final void LIZLLL(SearchMixFeed searchMixFeed) {
                AwemeRawAd awemeRawAdLIZIZ;
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                Aweme aweme = searchMixFeed.getAweme();
                if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                    C0YOZ.LIZ.LIZLLL(awemeRawAdLIZIZ, C887780YlR.LIZ(searchMixFeed), Integer.valueOf(awemeRawAdLIZIZ.getAdStyleType()), Integer.valueOf(searchMixFeed.rank));
                }
            }
        });
        arrayList.add(new C0YOF() { // from class: X.0YOJ
            @Override // X.C0YOF
            public final AwemeRawAd LIZ(SearchMixFeed searchMixFeed) {
                C400020FfZ c400020FfZLIZ;
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                C0YOR adModuleInfo = searchMixFeed.getAdModuleInfo();
                if (adModuleInfo != null && (c400020FfZLIZ = adModuleInfo.LIZ()) != null) {
                    return c400020FfZLIZ.LIZ();
                }
                return null;
            }

            @Override // X.C0YOF
            public final boolean LIZJ(SearchMixFeed searchMixFeed) {
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                if (!SearchAdDataUtils.isSearchAdHotSpotBrand(searchMixFeed) && !SearchAdDataUtils.isSearchAdDownloadNormal(searchMixFeed)) {
                    return false;
                }
                return true;
            }

            @Override // X.C0YOF
            public final void LIZLLL(SearchMixFeed searchMixFeed) {
                C400020FfZ c400020FfZLIZ;
                AwemeRawAd awemeRawAdLIZ;
                Integer numLIZJ;
                ISearchAdHotSpotLogHelperService iSearchAdHotSpotLogHelperServiceLIZJ;
                C0YOR adModuleInfo;
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                C0YOR adModuleInfo2 = searchMixFeed.getAdModuleInfo();
                if (adModuleInfo2 != null && (c400020FfZLIZ = adModuleInfo2.LIZ()) != null && (awemeRawAdLIZ = c400020FfZLIZ.LIZ()) != null) {
                    if (SearchAdDataUtils.isSearchAdDownloadNormal(searchMixFeed) && (adModuleInfo = searchMixFeed.getAdModuleInfo()) != null) {
                        numLIZJ = adModuleInfo.LIZJ();
                    } else {
                        numLIZJ = null;
                    }
                    C0YOZ.LIZ.LIZLLL(awemeRawAdLIZ, searchMixFeed.getOriginFeedType(), numLIZJ, Integer.valueOf(searchMixFeed.rank));
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchAdHotSpotLogHelperService.class, false);
                    if (serviceFromMap != null) {
                        iSearchAdHotSpotLogHelperServiceLIZJ = (ISearchAdHotSpotLogHelperService) serviceFromMap;
                    } else {
                        iSearchAdHotSpotLogHelperServiceLIZJ = SearchAdHotSpotLogHelperService.LIZJ();
                    }
                    iSearchAdHotSpotLogHelperServiceLIZJ.LIZIZ(awemeRawAdLIZ, null);
                }
            }
        });
        arrayList.add(new C0YOP());
        arrayList.add(new C0YOF() { // from class: X.0YOH
            @Override // X.C0YOF
            public final boolean LIZJ(SearchMixFeed searchMixFeed) {
                List<Aweme> listLJ;
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                C0YOR adModuleInfo = searchMixFeed.getAdModuleInfo();
                boolean z = false;
                if (adModuleInfo != null && (listLJ = adModuleInfo.LJ()) != null) {
                    Iterator<T> it = listLJ.iterator();
                    while (it.hasNext()) {
                        if (((Aweme) it.next()).isAd()) {
                            z = true;
                        }
                    }
                }
                return z;
            }

            @Override // X.C0YOF
            public final void LIZLLL(SearchMixFeed searchMixFeed) {
                List<Aweme> listLJ;
                AwemeRawAd awemeRawAdLIZIZ;
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                C0YOR adModuleInfo = searchMixFeed.getAdModuleInfo();
                if (adModuleInfo != null && (listLJ = adModuleInfo.LJ()) != null) {
                    for (Aweme aweme : listLJ) {
                        if (aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                            C0YOZ.LIZ.LIZLLL(awemeRawAdLIZIZ, C887780YlR.LIZ(searchMixFeed), Integer.valueOf(awemeRawAdLIZIZ.getAdStyleType()), Integer.valueOf(searchMixFeed.rank));
                        }
                    }
                }
            }
        });
        arrayList.add(new C0YOF() { // from class: X.0YOD
            @Override // X.C0YOF
            public final AwemeRawAd LIZ(SearchMixFeed searchMixFeed) {
                List<SearchAggregateCommodity> list;
                AwemeRawAd awemeRawAdLIZIZ;
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                SearchMixCommodityData searchMixCommodityData = searchMixFeed.getSearchMixCommodityData();
                if (searchMixCommodityData != null && (list = searchMixCommodityData.newCommodityList) != null) {
                    for (SearchAggregateCommodity searchAggregateCommodity : list) {
                        Intrinsics.checkNotNull(searchAggregateCommodity);
                        if (SearchAdDataUtils.isAd(searchAggregateCommodity)) {
                            Aweme aweme = searchAggregateCommodity.getAweme();
                            if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
                                return searchAggregateCommodity.getAwemeRawAd();
                            }
                            return awemeRawAdLIZIZ;
                        }
                    }
                    return null;
                }
                return null;
            }

            @Override // X.C0YOF
            public final boolean LIZJ(SearchMixFeed searchMixFeed) {
                List<SearchAggregateCommodity> list;
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                SearchMixCommodityData searchMixCommodityData = searchMixFeed.getSearchMixCommodityData();
                boolean z = false;
                if (searchMixCommodityData != null && (list = searchMixCommodityData.newCommodityList) != null) {
                    for (SearchAggregateCommodity searchAggregateCommodity : list) {
                        Intrinsics.checkNotNull(searchAggregateCommodity);
                        if (SearchAdDataUtils.isAd(searchAggregateCommodity)) {
                            z = true;
                        }
                    }
                }
                return z;
            }

            @Override // X.C0YOF
            public final void LIZLLL(SearchMixFeed searchMixFeed) {
                List<SearchAggregateCommodity> list;
                Aweme aweme;
                AwemeRawAd awemeRawAd;
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                SearchMixCommodityData searchMixCommodityData = searchMixFeed.getSearchMixCommodityData();
                if (searchMixCommodityData != null && (list = searchMixCommodityData.newCommodityList) != null) {
                    for (SearchAggregateCommodity searchAggregateCommodity : list) {
                        Intrinsics.checkNotNull(searchAggregateCommodity);
                        if (SearchAdDataUtils.isAd(searchAggregateCommodity) && (((aweme = searchAggregateCommodity.getAweme()) != null && (awemeRawAd = AwemeRawAdExtensions.LIZIZ(aweme)) != null) || (awemeRawAd = searchAggregateCommodity.getAwemeRawAd()) != null)) {
                            C0YOZ.LIZ.LIZLLL(awemeRawAd, C887780YlR.LIZ(searchMixFeed), Integer.valueOf(awemeRawAd.getAdStyleType()), Integer.valueOf(searchMixFeed.rank));
                        }
                    }
                }
            }
        });
        arrayList.add(new C0YOF() { // from class: X.0YOL
            @Override // X.C0YOF
            public final boolean LIZJ(SearchMixFeed searchMixFeed) {
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                if (new C0YOP().LIZJ(searchMixFeed)) {
                    return false;
                }
                return true;
            }

            @Override // X.C0YOF
            public final AwemeRawAd LIZ(SearchMixFeed searchMixFeed) {
                C0YOR adModuleInfo;
                C0YOR adModuleInfo2;
                Aweme awemeLIZLLL;
                Aweme awemeLIZLLL2;
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                if (searchMixFeed.getAdModuleInfo() != null) {
                    C0YOR adModuleInfo3 = searchMixFeed.getAdModuleInfo();
                    if (adModuleInfo3 != null && adModuleInfo3.LIZLLL() != null && (adModuleInfo2 = searchMixFeed.getAdModuleInfo()) != null && (awemeLIZLLL = adModuleInfo2.LIZLLL()) != null && AwemeRawAdExtensions.LIZIZ(awemeLIZLLL) != null) {
                        C0YOR adModuleInfo4 = searchMixFeed.getAdModuleInfo();
                        if (adModuleInfo4 == null || (awemeLIZLLL2 = adModuleInfo4.LIZLLL()) == null) {
                            return null;
                        }
                        return AwemeRawAdExtensions.LIZIZ(awemeLIZLLL2);
                    }
                    C0YOR adModuleInfo5 = searchMixFeed.getAdModuleInfo();
                    if (adModuleInfo5 == null || adModuleInfo5.LJFF() == null || (adModuleInfo = searchMixFeed.getAdModuleInfo()) == null) {
                        return null;
                    }
                    return adModuleInfo.LJFF();
                }
                if (searchMixFeed.getAweme() != null) {
                    return AwemeRawAdExtensions.LIZIZ(searchMixFeed.getAweme());
                }
                return null;
            }

            @Override // X.C0YOF
            public final void LIZLLL(SearchMixFeed searchMixFeed) {
                AwemeRawAd awemeRawAdLIZIZ;
                AwemeRawAd awemeRawAdLIZIZ2;
                String string;
                int i;
                String creativeIdStr;
                C21403318ii c21403318ii;
                C0YOR adModuleInfo;
                AwemeRawAd awemeRawAdLJFF;
                C0YOR adModuleInfo2;
                Aweme awemeLIZLLL;
                Aweme awemeLIZLLL2;
                AwemeRawAd awemeRawAdLIZIZ3;
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                int iLIZ = C887780YlR.LIZ(searchMixFeed);
                if (searchMixFeed.getAdModuleInfo() != null) {
                    C0YOR adModuleInfo3 = searchMixFeed.getAdModuleInfo();
                    if (adModuleInfo3 != null && adModuleInfo3.LIZLLL() != null && (adModuleInfo2 = searchMixFeed.getAdModuleInfo()) != null && (awemeLIZLLL = adModuleInfo2.LIZLLL()) != null && AwemeRawAdExtensions.LIZIZ(awemeLIZLLL) != null) {
                        C0YOR adModuleInfo4 = searchMixFeed.getAdModuleInfo();
                        if (adModuleInfo4 != null && (awemeLIZLLL2 = adModuleInfo4.LIZLLL()) != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL2)) != null) {
                            C0YOZ.LIZ.LIZLLL(awemeRawAdLIZIZ3, iLIZ, null, Integer.valueOf(searchMixFeed.rank));
                        }
                    } else {
                        C0YOR adModuleInfo5 = searchMixFeed.getAdModuleInfo();
                        if (adModuleInfo5 != null && adModuleInfo5.LJFF() != null && (adModuleInfo = searchMixFeed.getAdModuleInfo()) != null && (awemeRawAdLJFF = adModuleInfo.LJFF()) != null) {
                            C0YOZ.LIZ.LIZLLL(awemeRawAdLJFF, iLIZ, null, Integer.valueOf(searchMixFeed.rank));
                        }
                    }
                } else if (searchMixFeed.getAweme() != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(searchMixFeed.getAweme())) != null && (awemeRawAdLIZIZ.getAdStyleType() == 10 || awemeRawAdLIZIZ.getAdStyleType() == 11 || awemeRawAdLIZIZ.getAdStyleType() == 16)) {
                    C0YOZ.LIZ.LIZLLL(awemeRawAdLIZIZ, iLIZ, Integer.valueOf(awemeRawAdLIZIZ.getAdStyleType()), Integer.valueOf(searchMixFeed.rank));
                }
                Aweme aweme = searchMixFeed.getAweme();
                if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                    LinkedHashMap linkedHashMap = (LinkedHashMap) C21403418ij.LIZ;
                    C21403318ii c21403318ii2 = (C21403318ii) linkedHashMap.get(awemeRawAdLIZIZ2.getCreativeIdStr());
                    IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
                    String creativeIdStr2 = awemeRawAdLIZIZ2.getCreativeIdStr();
                    if (creativeIdStr2 == null) {
                        creativeIdStr2 = "0";
                    }
                    String logExtra = awemeRawAdLIZIZ2.getLogExtra();
                    Long groupId = awemeRawAdLIZIZ2.getGroupId();
                    String str = "";
                    if (groupId == null || (string = groupId.toString()) == null) {
                        string = "";
                    }
                    C19818112Zc c19818112ZcLIZ = iAdLogServiceLIZIZ.LIZ("result_ad", "search_data_received", creativeIdStr2, logExtra, string, null);
                    c19818112ZcLIZ.LIZLLL("result_ad", "refer");
                    c19818112ZcLIZ.LIZJ(Integer.valueOf(awemeRawAdLIZIZ2.getAdStyleType()), "type");
                    c19818112ZcLIZ.LIZJ(null, "result");
                    c19818112ZcLIZ.LIZJ(null, MiPushCommandMessage.KEY_REASON);
                    c19818112ZcLIZ.LIZJ(null, "order");
                    if (c21403318ii2 != null) {
                        i = c21403318ii2.LJJIFFI;
                    } else {
                        i = -1;
                    }
                    c19818112ZcLIZ.LIZJ(Integer.valueOf(i), "show_pos");
                    c19818112ZcLIZ.LIZ(null);
                    c19818112ZcLIZ.LIZJ(C0YOZ.LIZIZ, "search_source");
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    if (SearchAdMonitorSetting.INSTANCE.isOpen() && (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) != null && (c21403318ii = (C21403318ii) linkedHashMap.get(creativeIdStr)) != null) {
                        linkedHashMap2.put("pricing_type", Integer.valueOf(c21403318ii.LIZIZ));
                        Object displayType = awemeRawAdLIZIZ2.getDisplayType();
                        if (displayType == null) {
                            displayType = "";
                        }
                        linkedHashMap2.put("display_type", displayType);
                        linkedHashMap2.put("ad_style_type", Integer.valueOf(awemeRawAdLIZIZ2.getAdStyleType()));
                        linkedHashMap2.put("rit", Integer.valueOf(c21403318ii.LIZ));
                        String str2 = c21403318ii.LJIJ;
                        if (str2 != null) {
                            str = str2;
                        }
                        linkedHashMap2.put("card_name", str);
                    }
                    c19818112ZcLIZ.LIZ(linkedHashMap2);
                    c19818112ZcLIZ.LJIIIZ();
                }
            }
        });
        arrayList.add(new C0YOF() { // from class: X.0YOM
            @Override // X.C0YOF
            public final boolean LIZJ(SearchMixFeed searchMixFeed) {
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                return SearchAdDataUtils.isSearchAdBid(searchMixFeed);
            }

            @Override // X.C0YOF
            public final AwemeRawAd LIZ(SearchMixFeed searchMixFeed) {
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                Aweme aweme = searchMixFeed.getAweme();
                if (aweme != null) {
                    return AwemeRawAdExtensions.LIZIZ(aweme);
                }
                return null;
            }

            @Override // X.C0YOF
            public final void LIZLLL(SearchMixFeed searchMixFeed) {
                AwemeRawAd awemeRawAdLIZIZ;
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                Aweme aweme = searchMixFeed.getAweme();
                if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                    C0YOZ.LIZ.LIZLLL(awemeRawAdLIZIZ, C887780YlR.LIZ(searchMixFeed), 0, Integer.valueOf(searchMixFeed.rank));
                }
            }

            @Override // X.C0YOF
            public final void LIZIZ(SearchMixFeed searchMixFeed, SearchResultParam searchResultParam) {
                AwemeRawAd awemeRawAdLIZIZ;
                String strLIZ;
                String strLIZ2;
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                super.LIZIZ(searchMixFeed, searchResultParam);
                Aweme aweme = searchMixFeed.getAweme();
                if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                    C869910Xxi c869910Xxi = searchMixFeed.feedback;
                    String strRelease = null;
                    if (c869910Xxi != null && (strLIZ = c869910Xxi.LIZ()) != null && strLIZ.length() != 0) {
                        C869910Xxi c869910Xxi2 = searchMixFeed.feedback;
                        if (c869910Xxi2 != null) {
                            strLIZ2 = c869910Xxi2.LIZ();
                        } else {
                            strLIZ2 = null;
                        }
                        URI uri = new URI(strLIZ2);
                        if (StringExtKt.isNotNullOrEmpty(awemeRawAdLIZIZ.getFeedbackUrl())) {
                            String feedbackUrl = awemeRawAdLIZIZ.getFeedbackUrl();
                            if (feedbackUrl != null) {
                                if (StringsKt__StringsJVMKt.endsWith$default(feedbackUrl, "&", false, 2, null)) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(feedbackUrl);
                                    sb.append(uri.getQuery());
                                    strRelease = StringBuilderCache.release(sb);
                                } else {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(feedbackUrl);
                                    sb2.append('&');
                                    sb2.append(uri.getQuery());
                                    strRelease = StringBuilderCache.release(sb2);
                                }
                            }
                            awemeRawAdLIZIZ.setFeedbackUrl(strRelease);
                        }
                    }
                }
            }
        });
        arrayList.add(new C0YOF() { // from class: X.0YOO
            @Override // X.C0YOF
            public final boolean LIZJ(SearchMixFeed searchMixFeed) {
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                return true;
            }

            @Override // X.C0YOF
            public final AwemeRawAd LIZ(SearchMixFeed searchMixFeed) {
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                return AdEventUtil.INSTANCE.getLynxAwemeRawAd(searchMixFeed.getDynamicPatch());
            }

            public static String LJ(AwemeRawAd awemeRawAd) {
                String lynxButtonUrl;
                if (awemeRawAd != null) {
                    lynxButtonUrl = awemeRawAd.getLynxButtonUrl();
                } else {
                    lynxButtonUrl = null;
                }
                String strLJFF = LJFF(103, awemeRawAd);
                if (strLJFF != null) {
                    lynxButtonUrl = strLJFF;
                }
                String strLJFF2 = LJFF(104, awemeRawAd);
                if (strLJFF2 != null) {
                    return strLJFF2;
                }
                return lynxButtonUrl;
            }

            @Override // X.C0YOF
            public final void LIZLLL(SearchMixFeed searchMixFeed) {
                AwemeRawAd awemeRawAdLIZIZ;
                Integer numLIZJ;
                C0YOR adModuleInfo;
                Aweme awemeLIZLLL;
                AwemeRawAd awemeRawAdLIZIZ2;
                List<Aweme> listLJ;
                Aweme awemeLIZLLL2;
                AwemeRawAd awemeRawAdLIZIZ3;
                AwemeRawAd awemeRawAdLIZIZ4;
                AwemeRawAd awemeRawAdLIZIZ5;
                AwemeRawAd awemeRawAdLIZIZ6;
                SearchDynamicPatch dynamicPatch;
                SearchAdDynamicPatchData searchAdDynamicPatchData;
                String schema;
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                int feedType = searchMixFeed.getFeedType();
                if (feedType != 100) {
                    int adStyleType = 0;
                    if (feedType != 107) {
                        if (feedType != 65280) {
                            if (feedType != 65469) {
                                if (feedType == 65514 && (dynamicPatch = searchMixFeed.getDynamicPatch()) != null && dynamicPatch.getAdStyleType() > 0) {
                                    AwemeRawAd awemeRawAd = new AwemeRawAd();
                                    SearchDynamicPatch dynamicPatch2 = searchMixFeed.getDynamicPatch();
                                    if (dynamicPatch2 != null && (searchAdDynamicPatchData = dynamicPatch2.getSearchAdDynamicPatchData()) != null) {
                                        SearchDynamicPatch dynamicPatch3 = searchMixFeed.getDynamicPatch();
                                        if (dynamicPatch3 != null) {
                                            schema = dynamicPatch3.getSchema();
                                        } else {
                                            schema = null;
                                        }
                                        awemeRawAd.setCreativeId(searchAdDynamicPatchData.getCreativeId());
                                        awemeRawAd.setGroupId(searchAdDynamicPatchData.getGroupId());
                                        awemeRawAd.setLogExtra(searchAdDynamicPatchData.getLogExtra());
                                        SearchDynamicPatch dynamicPatch4 = searchMixFeed.getDynamicPatch();
                                        if (dynamicPatch4 != null) {
                                            adStyleType = dynamicPatch4.getAdStyleType();
                                        }
                                        awemeRawAd.setAdStyleType(adStyleType);
                                        LJI(awemeRawAd, schema, null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        } else {
                            Aweme aweme = searchMixFeed.getAweme();
                            if (aweme != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ5.getAdStyleType() == 16) {
                                Aweme aweme2 = searchMixFeed.getAweme();
                                if (aweme2 == null || (awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme2)) == null) {
                                    return;
                                }
                                LJI(awemeRawAdLIZIZ6, LJFF(6, awemeRawAdLIZIZ6), null);
                                LJI(awemeRawAdLIZIZ6, LJFF(7, awemeRawAdLIZIZ6), null);
                                return;
                            }
                            Aweme aweme3 = searchMixFeed.getAweme();
                            if (aweme3 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
                                String strLJ = LJ(awemeRawAdLIZIZ4);
                                String strLJFF = LJFF(2, awemeRawAdLIZIZ4);
                                if (strLJFF != null) {
                                    strLJ = strLJFF;
                                }
                                LJI(awemeRawAdLIZIZ4, strLJ, null);
                                return;
                            }
                            return;
                        }
                    }
                    C0YOR adModuleInfo2 = searchMixFeed.getAdModuleInfo();
                    if (adModuleInfo2 == null || (numLIZJ = adModuleInfo2.LIZJ()) == null) {
                        return;
                    }
                    if (numLIZJ.intValue() == 18) {
                        C0YOR adModuleInfo3 = searchMixFeed.getAdModuleInfo();
                        if (adModuleInfo3 == null || (awemeLIZLLL2 = adModuleInfo3.LIZLLL()) == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL2)) == null) {
                            return;
                        }
                        LJI(awemeRawAdLIZIZ3, LJFF(8, awemeRawAdLIZIZ3), null);
                        return;
                    }
                    if (numLIZJ.intValue() == 12) {
                        C0YOR adModuleInfo4 = searchMixFeed.getAdModuleInfo();
                        if (adModuleInfo4 == null || (listLJ = adModuleInfo4.LJ()) == null) {
                            return;
                        }
                        for (Object obj : listLJ) {
                            int i = adStyleType + 1;
                            if (adStyleType < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            Aweme aweme4 = (Aweme) obj;
                            LJI(AwemeRawAdExtensions.LIZIZ(aweme4), LJ(AwemeRawAdExtensions.LIZIZ(aweme4)), Integer.valueOf(adStyleType));
                            adStyleType = i;
                        }
                        return;
                    }
                    if (numLIZJ.intValue() != 8 || (adModuleInfo = searchMixFeed.getAdModuleInfo()) == null || (awemeLIZLLL = adModuleInfo.LIZLLL()) == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) == null) {
                        return;
                    }
                    LJI(awemeRawAdLIZIZ2, LJ(awemeRawAdLIZIZ2), null);
                    return;
                }
                Aweme aweme5 = searchMixFeed.getAweme();
                if (aweme5 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme5)) == null) {
                    return;
                }
                LJI(awemeRawAdLIZIZ, LJ(awemeRawAdLIZIZ), null);
            }

            public static String LJFF(int i, AwemeRawAd awemeRawAd) {
                List<AdLynxContainerModel> adLynxContainerModel;
                if (awemeRawAd != null && (adLynxContainerModel = awemeRawAd.getAdLynxContainerModel()) != null) {
                    for (AdLynxContainerModel adLynxContainerModel2 : adLynxContainerModel) {
                        if (adLynxContainerModel2.getLynxType() == i) {
                            return adLynxContainerModel2.getTemplateUrl();
                        }
                    }
                    return null;
                }
                return null;
            }

            public static void LJI(AwemeRawAd awemeRawAd, String str, Integer num) {
                C0YOQ.LIZ(str, awemeRawAd, num, 8);
            }
        });
        arrayList.add(new C0YOF() { // from class: X.0YOI
            @Override // X.C0YOF
            public final void LIZLLL(SearchMixFeed searchMixFeed) {
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                Task.callInBackground(new ACallableS408S0100000_21(searchMixFeed, 17));
            }

            @Override // X.C0YOF
            public final AwemeRawAd LIZ(SearchMixFeed searchMixFeed) {
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                SearchDynamicPatch dynamicPatch = searchMixFeed.getDynamicPatch();
                if (dynamicPatch != null) {
                    return dynamicPatch.getAwemeRawAd();
                }
                return null;
            }

            @Override // X.C0YOF
            public final boolean LIZJ(SearchMixFeed searchMixFeed) {
                SearchDynamicPatch dynamicPatch;
                Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
                if (searchMixFeed.getOriginFeedType() != 999 || (dynamicPatch = searchMixFeed.getDynamicPatch()) == null || dynamicPatch.getAdStyleType() != 14) {
                    return false;
                }
                return true;
            }
        });
    }

    public final void LIZ(SearchMixFeed searchMixFeed) {
        Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
        Iterator<C0YOF> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(searchMixFeed, this.LIZIZ);
        }
    }
}
