package X;

import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.model.CommerceVideoLoadMoreAweme;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchData;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.abtest.experiment.AddSearchParamsInFlowPageExp;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiService;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.pipeline.event.SearchParamsTools;
import com.ss.android.ugc.aweme.search.videoabstract.detailbutton.SearchAiRefineHelper;
import com.ss.android.ugc.aweme.topic.TopicDetailActivity;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.CoCreatorStruct;
import com.ss.ugc.aweme.CooperationInfoStruct;
import com.ss.ugc.aweme.DcmInfo;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C878160YQh implements C0YAK {
    public static final C878160YQh LIZ = new C878160YQh();
    public static final C0YQZ LIZIZ = new AbstractC878150YQg() { // from class: X.0YQZ
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            String str2;
            String innerReRankSearchId;
            SearchCommonMobParam searchCommonMobParamLIZ;
            String str3;
            SearchData searchData;
            String mobSearchId;
            if (itemMobParam == null || (str2 = itemMobParam.LJIIL) == null) {
                str2 = "";
            }
            if ((aweme instanceof CommerceVideoLoadMoreAweme) && (mobSearchId = ((CommerceVideoLoadMoreAweme) aweme).getMobSearchId()) != null) {
                str2 = mobSearchId;
            }
            if (aweme != null && (searchData = aweme.getSearchData()) != null) {
                innerReRankSearchId = searchData.getInnerReRankSearchId();
            } else {
                innerReRankSearchId = null;
            }
            if (!TextUtils.isEmpty(innerReRankSearchId)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[howToGetSearchId] 1 ");
                sb.append(i);
                sb.append(" innerReRankSearchId:");
                sb.append(innerReRankSearchId);
                sb.append(' ');
                sb.append(C0YYD.LIZ(aweme));
                C1181120gjT.LIZ("SearchEventDataCenter", StringBuilderCache.release(sb));
                if (innerReRankSearchId == null) {
                    return "";
                }
                return innerReRankSearchId;
            }
            if (!TextUtils.isEmpty(str2)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[howToGetSearchId] 2 ");
                sb2.append(i);
                sb2.append(' ');
                sb2.append(C0YYD.LIZ(aweme));
                C1181120gjT.LIZ("SearchEventDataCenter", StringBuilderCache.release(sb2));
                return str2;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[howToGetSearchId] 3 ");
            sb3.append(i);
            sb3.append(' ');
            sb3.append(C0YYD.LIZ(aweme));
            C1181120gjT.LIZ("SearchEventDataCenter", StringBuilderCache.release(sb3));
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
            if (iSearchCommonMobParamProviderLIZ == null || (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) == null || (str3 = searchCommonMobParamLIZ.LIZ) == null) {
                return "";
            }
            return str3;
        }
    };
    public static final C878130YQe LIZJ = new AbstractC878150YQg() { // from class: X.0YQe
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[howToGetSearchParamsWrapInJson] ");
            sb.append(i);
            sb.append(' ');
            sb.append(C0YYD.LIZ(aweme));
            C1181120gjT.LIZ("SearchEventDataCenter", StringBuilderCache.release(sb));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C878160YQh.LIZ.getClass();
            String strLIZLLL = C878160YQh.LIZIZ.LIZLLL(aweme, str, i, itemMobParam);
            String strLIZLLL2 = C878160YQh.LJIIIIZZ.LIZLLL(aweme, str, i, itemMobParam);
            String strLIZLLL3 = C878160YQh.LJIIL.LIZLLL(aweme, str, i, itemMobParam);
            String strLIZLLL4 = C878160YQh.LJ.LIZLLL(aweme, str, i, itemMobParam);
            String strLIZLLL5 = C878160YQh.LJIIJJI.LIZLLL(aweme, str, i, itemMobParam);
            linkedHashMap.put("search_id", strLIZLLL);
            if (strLIZLLL2 == null) {
                strLIZLLL2 = "";
            }
            linkedHashMap.put("search_result_id", strLIZLLL2);
            linkedHashMap.put("list_item_id", strLIZLLL3);
            linkedHashMap.put("search_keyword", strLIZLLL4);
            linkedHashMap.put("list_result_type", strLIZLLL5);
            String json = GsonUtil.toJson(linkedHashMap);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        }
    };
    public static final C878120YQd LIZLLL = new AbstractC878150YQg() { // from class: X.0YQd
        @Override // X.AbstractC878150YQg, X.C0YR1
        public final boolean LIZJ(String str, Aweme aweme, int i) {
            if (!super.LIZJ(str, aweme, i) && !Intrinsics.areEqual(str, "search_middle_page")) {
                return false;
            }
            return true;
        }

        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) throws JSONException {
            String innerReRankSearchId;
            String strLIZLLL;
            String str2;
            String strLIZLLL2;
            JSONObject jSONObjectLJI;
            String innerReRankSearchId2;
            DcmInfo dcmInfo;
            SearchData searchData;
            SearchData searchData2;
            boolean z;
            HashMap<String, String> mapBuildParams;
            String str3;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[howToGetSearchParamsFromItemMob] ");
            sb.append(i);
            sb.append(' ');
            sb.append(C0YYD.LIZ(aweme));
            C1181120gjT.LIZ("SearchEventDataCenter", StringBuilderCache.release(sb));
            if (AddSearchParamsInFlowPageExp.LIZ() && Intrinsics.areEqual(str, "search_middle_page")) {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity == null || !(currentActivity instanceof AnonymousClass1463) || (mapBuildParams = C0YWG.LIZIZ(currentActivity).buildParams()) == null || (str3 = mapBuildParams.get("search_params")) == null) {
                    return "";
                }
                return str3;
            }
            JSONObject jSONObjectLIZLLL = SearchParamsTools.LIZ.LIZLLL(AppMonitor.INSTANCE.getCurrentActivity(), aweme);
            DcmInfo dcmInfo2 = null;
            if (jSONObjectLIZLLL != null) {
                if (jSONObjectLIZLLL.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    jSONObjectLIZLLL = null;
                }
                if (jSONObjectLIZLLL != null) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                }
            }
            if (aweme != null && (searchData2 = aweme.getSearchData()) != null) {
                innerReRankSearchId = searchData2.getInnerReRankSearchId();
            } else {
                innerReRankSearchId = null;
            }
            if (!TextUtils.isEmpty(innerReRankSearchId)) {
                if (itemMobParam == null) {
                    str2 = null;
                } else {
                    try {
                        str2 = itemMobParam.LJIILIIL;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.uti.SearchEventDataCenter$howToGetSearchParamsFromItemMob$1", "app1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                if (!TextUtils.isEmpty(str2)) {
                    if (itemMobParam == null) {
                        strLIZLLL2 = null;
                    } else {
                        strLIZLLL2 = itemMobParam.LJIILIIL;
                    }
                } else {
                    C878160YQh.LIZ.getClass();
                    strLIZLLL2 = C878160YQh.LIZJ.LIZLLL(aweme, str, i, itemMobParam);
                    if (strLIZLLL2 == null) {
                        strLIZLLL2 = "";
                    }
                }
                JSONObject jsonObject = C1192580h1x.LIZIZ.jsonObject(strLIZLLL2);
                if (jsonObject != null) {
                    if (aweme == null || (searchData = aweme.getSearchData()) == null || (innerReRankSearchId2 = searchData.getInnerReRankSearchId()) == null) {
                        innerReRankSearchId2 = "";
                    }
                    jsonObject.put("search_id", innerReRankSearchId2);
                    jsonObject.put("token_type", SearchCardMobHelper.LIZLLL(aweme));
                    if (aweme == null) {
                        dcmInfo = null;
                    } else {
                        dcmInfo = aweme.getDcmInfo();
                    }
                    jSONObjectLJI = SearchParamsTools.LJI(jsonObject, dcmInfo);
                } else {
                    jSONObjectLJI = null;
                }
                return String.valueOf(jSONObjectLJI);
            }
            if (itemMobParam == null || (strLIZLLL = itemMobParam.LJIILIIL) == null) {
                C878160YQh.LIZ.getClass();
                strLIZLLL = C878160YQh.LIZJ.LIZLLL(aweme, str, i, itemMobParam);
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
            }
            SearchParamsTools searchParamsTools = SearchParamsTools.LIZ;
            if (aweme != null) {
                dcmInfo2 = aweme.getDcmInfo();
            }
            String strLJ = searchParamsTools.LJ(strLIZLLL, dcmInfo2);
            if (strLJ == null) {
                return "";
            }
            return strLJ;
        }
    };
    public static final C874690YCy LJ = new AbstractC878150YQg() { // from class: X.0YCy
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            String str2;
            SearchCommonMobParam searchCommonMobParamLIZ;
            String str3;
            if (itemMobParam == null || (str2 = itemMobParam.LJFF) == null) {
                str2 = "";
            }
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
            ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
            if (iSearchCommonMobParamProviderLIZ == null || (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) == null || (str3 = searchCommonMobParamLIZ.LIZIZ) == null) {
                return "";
            }
            return str3;
        }
    };
    public static final C874490YCe LJFF = new AbstractC878150YQg() { // from class: X.0YCe
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            return C0YA2.LIZJ(aweme);
        }
    };
    public static final C874700YCz LJI = new AbstractC878150YQg() { // from class: X.0YCz
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            CooperationInfoStruct cooperationInfoStruct;
            List<CoCreatorStruct> list;
            if (aweme != null && aweme.cooperationInfo != null && (cooperationInfoStruct = aweme.cooperationInfo) != null && (list = cooperationInfoStruct.coCreators) != null && !list.isEmpty()) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
    };
    public static final C874670YCw LJII = new AbstractC878150YQg() { // from class: X.0YCw
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            User author;
            String relationLabel;
            if (aweme == null || (author = aweme.getAuthor()) == null || (relationLabel = author.getRelationLabel()) == null) {
                return "";
            }
            return relationLabel;
        }
    };
    public static final C877430YNm LJIIIIZZ = new AbstractC878150YQg() { // from class: X.0YNm
        /* JADX WARN: Removed duplicated region for block: B:10:0x0012  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
        @Override // X.AbstractC878150YQg
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r4, java.lang.String r5, int r6, com.ss.android.ugc.aweme.search.mob.ItemMobParam r7) {
            /*
                r3 = this;
                r2 = 0
                if (r4 == 0) goto L16
                com.ss.android.ugc.aweme.feed.model.search.SearchData r0 = r4.getSearchData()
                if (r0 == 0) goto L52
                java.lang.String r0 = r0.getSearchResultId()
                if (r0 == 0) goto L50
                return r0
            L10:
                if (r4 == 0) goto L16
            L12:
                java.lang.String r2 = r4.getSearchFeedType()
            L16:
                java.lang.String r0 = "SearchMixFeed"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
                if (r0 == 0) goto L37
                java.lang.String r0 = r4.getMixId()
                boolean r0 = android.text.TextUtils.isEmpty(r0)
                if (r0 != 0) goto L30
                java.lang.String r0 = r4.getMixId()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                return r0
            L30:
                java.lang.String r0 = r4.getAid()
                if (r0 != 0) goto L69
                goto L4d
            L37:
                if (r7 == 0) goto L45
                kotlin.jvm.functions.Function1<? super com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String> r0 = r7.LJIL
                if (r0 == 0) goto L45
                java.lang.Object r0 = r0.invoke(r4)
                java.lang.String r0 = (java.lang.String) r0
                if (r0 != 0) goto L69
            L45:
                if (r4 == 0) goto L4d
                java.lang.String r0 = r4.getAid()
                if (r0 != 0) goto L69
            L4d:
                java.lang.String r0 = ""
                return r0
            L50:
                if (r4 == 0) goto L16
            L52:
                boolean r1 = r4.isAd()
                r0 = 1
                if (r1 != r0) goto L12
                boolean r0 = X.C861680XkR.LIZ()
                if (r0 == 0) goto L10
                com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r4)
                if (r0 == 0) goto L4d
                java.lang.String r0 = X.C877410YNk.LJII(r0)
            L69:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C877430YNm.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, int, com.ss.android.ugc.aweme.search.mob.ItemMobParam):java.lang.String");
        }
    };
    public static final C0YO9 LJIIIZ = new AbstractC878150YQg() { // from class: X.0YO9
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            SearchData searchData;
            String innerReRankImplId;
            if (aweme == null || (searchData = aweme.getSearchData()) == null || (innerReRankImplId = searchData.getInnerReRankImplId()) == null) {
                if (itemMobParam != null) {
                    return itemMobParam.LJIILJJIL;
                }
                return "";
            }
            return innerReRankImplId;
        }
    };
    public static final C0YOA LJIIJ = new AbstractC878150YQg() { // from class: X.0YOA
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            SearchData searchData;
            String innerReRankLogPbStr;
            if (aweme == null || (searchData = aweme.getSearchData()) == null || (innerReRankLogPbStr = searchData.getInnerReRankLogPbStr()) == null) {
                if (itemMobParam != null) {
                    return itemMobParam.LJIILLIIL;
                }
                return "";
            }
            return innerReRankLogPbStr;
        }
    };
    public static final C878140YQf LJIIJJI = new AbstractC878150YQg() { // from class: X.0YQf
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            String str2;
            if (itemMobParam == null || (str2 = itemMobParam.LJJ) == null) {
                return "";
            }
            return str2;
        }
    };
    public static final C874660YCv LJIIL = new AbstractC878150YQg() { // from class: X.0YCv
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            Function1<? super Aweme, String> function1;
            String strInvoke;
            String creativeIdStr;
            if (aweme != null && aweme.isAd() && C861680XkR.LIZ()) {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null && (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) != null) {
                    return creativeIdStr;
                }
            } else if (itemMobParam != null && (function1 = itemMobParam.LJJIFFI) != null && (strInvoke = function1.invoke(aweme)) != null) {
                return strInvoke;
            }
            return "";
        }
    };
    public static final C0YIA LJIILIIL = new AbstractC878150YQg() { // from class: X.0YIA
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            Function1<? super Aweme, String> function1;
            String strInvoke;
            if (itemMobParam == null || (function1 = itemMobParam.LJJII) == null || (strInvoke = function1.invoke(aweme)) == null) {
                return "";
            }
            return strInvoke;
        }
    };
    public static final C878240YQp LJIILJJIL = new AbstractC878150YQg() { // from class: X.0YQp
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            String str2;
            if (Intrinsics.areEqual("search_ecommerce", str)) {
                return "video_anchor";
            }
            if (itemMobParam != null && (str2 = itemMobParam.LJJI) != null) {
                return str2;
            }
            return "";
        }
    };
    public static final C0YI9 LJIILL = new AbstractC878150YQg() { // from class: X.0YI9
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            Function1<? super Aweme, String> function1;
            String strInvoke;
            if (itemMobParam == null || (function1 = itemMobParam.LJJIII) == null || (strInvoke = function1.invoke(aweme)) == null) {
                return "";
            }
            return strInvoke;
        }
    };
    public static final C874500YCf LJIILLIIL = new AbstractC878150YQg() { // from class: X.0YCf
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            return "";
        }

        @Override // X.AbstractC878150YQg
        public final Map LJ(Aweme aweme, ItemMobParam itemMobParam) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null && (currentActivity instanceof AnonymousClass1463)) {
                if (itemMobParam != null) {
                    if (itemMobParam.LJIJJLI) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.putAll(itemMobParam.LJJIIJZLJL);
                        linkedHashMap.put("enter_from", "trending_page");
                        return linkedHashMap;
                    }
                } else {
                    return null;
                }
            } else if (itemMobParam == null) {
                return null;
            }
            return itemMobParam.LJJIIJZLJL;
        }
    };
    public static final C0YEA LJIIZILJ = new AbstractC878150YQg() { // from class: X.0YEA
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            return "";
        }

        @Override // X.AbstractC878150YQg
        public final Map LJ(Aweme aweme, ItemMobParam itemMobParam) {
            Map<String, ? extends Function1<? super Aweme, String>> map;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (itemMobParam != null && (map = itemMobParam.LJJIIZ) != null) {
                for (Map.Entry<String, ? extends Function1<? super Aweme, String>> entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue().invoke(aweme));
                }
            }
            return linkedHashMap;
        }
    };
    public static final C874640YCt LJIJ = new AbstractC878150YQg() { // from class: X.0YCt
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            return "";
        }

        @Override // X.AbstractC878150YQg
        public final Map LJ(Aweme aweme, ItemMobParam itemMobParam) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (currentActivity != null && (currentActivity instanceof AnonymousClass1463) && aweme != null && C1699130uCy.LJIIIIZZ(aweme)) {
                MixStruct mixInfo = aweme.getMixInfo();
                Long lValueOf = null;
                if (mixInfo != null && Long.valueOf(mixInfo.watchedEpisode) != null) {
                    MixStruct mixInfo2 = aweme.getMixInfo();
                    if (mixInfo2 != null) {
                        lValueOf = Long.valueOf(mixInfo2.watchedEpisode);
                    }
                    linkedHashMap.put("resume_episode", String.valueOf(lValueOf));
                }
            }
            return linkedHashMap;
        }
    };
    public static final C878260YQr LJIJI = new AbstractC878150YQg() { // from class: X.0YQr
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            if (Intrinsics.areEqual("others_homepage", str)) {
                return "search";
            }
            return "";
        }
    };
    public static final C0YIF LJIJJ = new AbstractC878150YQg() { // from class: X.0YIF
        /* JADX WARN: Removed duplicated region for block: B:12:0x001a  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0041  */
        @Override // X.AbstractC878150YQg
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme r5, java.lang.String r6, int r7, com.ss.android.ugc.aweme.search.mob.ItemMobParam r8) {
            /*
                r4 = this;
                if (r8 == 0) goto L45
                int r1 = r8.LJIJ
                r0 = 83
                if (r0 != r1) goto L45
                r0 = 1
            L9:
                r3 = 0
                java.lang.String r2 = ""
                if (r0 != 0) goto L1a
                if (r8 == 0) goto L43
                java.lang.String r1 = r8.LJIJI
            L12:
                java.lang.String r0 = "aweme_mix"
                boolean r0 = android.text.TextUtils.equals(r0, r1)
                if (r0 == 0) goto L41
            L1a:
                if (r8 == 0) goto L1e
                java.lang.String r3 = r8.LJIJJ
            L1e:
                java.lang.String r1 = "compilation_detail"
                boolean r0 = android.text.TextUtils.equals(r3, r1)
                if (r0 == 0) goto L2d
                java.lang.String r0 = "search_compilation_detail"
            L28:
                if (r8 == 0) goto L2c
                r8.LJIJJ = r2
            L2c:
                return r0
            L2d:
                java.lang.String r0 = "general_search"
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
                if (r0 == 0) goto L38
                java.lang.String r0 = "search_result_page"
                goto L28
            L38:
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
                if (r0 == 0) goto L41
                java.lang.String r0 = "search_compilation_fullscreen"
                goto L28
            L41:
                r0 = r2
                goto L28
            L43:
                r1 = r3
                goto L12
            L45:
                r0 = 0
                goto L9
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C0YIF.LIZLLL(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, int, com.ss.android.ugc.aweme.search.mob.ItemMobParam):java.lang.String");
        }
    };
    public static final C0YIE LJIJJLI = new AbstractC878150YQg() { // from class: X.0YIE
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            String str2;
            if (itemMobParam != null) {
                if (83 != itemMobParam.LJIJ) {
                    str2 = itemMobParam.LJIJI;
                } else {
                    return "video_mix";
                }
            } else {
                str2 = null;
            }
            if (!TextUtils.equals("aweme_mix", str2)) {
                return "";
            }
            return "video_mix";
        }
    };
    public static final C878220YQn LJIL = new AbstractC878150YQg() { // from class: X.0YQn
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            if (aweme != null && aweme.isMultiImage()) {
                return String.valueOf(aweme.getAwemeType());
            }
            return "";
        }
    };
    public static final C878180YQj LJJ = new AbstractC878150YQg() { // from class: X.0YQj
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            String string;
            if (itemMobParam == null || (string = Integer.valueOf(itemMobParam.LJIIZILJ).toString()) == null) {
                return "";
            }
            return string;
        }
    };
    public static final C878250YQq LJJI = new AbstractC878150YQg() { // from class: X.0YQq
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            if (C1066960dlL.LIZ) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
    };
    public static final C874650YCu LJJIFFI = new AbstractC878150YQg() { // from class: X.0YCu
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            int iHashCode = str.hashCode();
            if (iHashCode != 453547012) {
                if (iHashCode != 998835423) {
                    if (iHashCode != 1952297057 || !str.equals("search_experience")) {
                        return "";
                    }
                } else if (!str.equals("general_search")) {
                    return "";
                }
            } else if (!str.equals("search_image")) {
                return "";
            }
            if (itemMobParam != null) {
                return itemMobParam.LJJIIZI;
            }
            return null;
        }
    };
    public static final C878210YQm LJJII = new AbstractC878150YQg() { // from class: X.0YQm
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            ISearchAiService iSearchAiServiceLIZ = C1191840h0l.LIZ();
            if (iSearchAiServiceLIZ != null && iSearchAiServiceLIZ.LJLLLLLL(aweme)) {
                return "ai_chat_original_feed_page";
            }
            return "";
        }
    };
    public static final C878330YQy LJJIII = new AbstractC878310YQw() { // from class: X.0YQy
        @Override // X.AbstractC878310YQw
        public final String LJFF(ItemMobParam itemMobParam) {
            Integer numValueOf;
            if (itemMobParam != null) {
                numValueOf = Integer.valueOf(itemMobParam.LJJIJLIJ);
            } else {
                numValueOf = null;
            }
            return String.valueOf(numValueOf);
        }
    };
    public static final C878320YQx LJJIIJ = new AbstractC878310YQw() { // from class: X.0YQx
        @Override // X.AbstractC878310YQw
        public final String LJFF(ItemMobParam itemMobParam) {
            Integer numValueOf;
            if (itemMobParam != null) {
                numValueOf = Integer.valueOf(itemMobParam.LJJIL);
            } else {
                numValueOf = null;
            }
            return String.valueOf(numValueOf);
        }
    };
    public static final C878300YQv LJJIIJZLJL = new AbstractC878310YQw() { // from class: X.0YQv
        @Override // X.AbstractC878310YQw
        public final String LJFF(ItemMobParam itemMobParam) {
            Integer numValueOf;
            if (itemMobParam != null) {
                numValueOf = Integer.valueOf(itemMobParam.LJJIZ);
            } else {
                numValueOf = null;
            }
            return String.valueOf(numValueOf);
        }
    };
    public static final C878340YQz LJJIIZ = new AbstractC878310YQw() { // from class: X.0YQz
        @Override // X.AbstractC878310YQw
        public final String LJFF(ItemMobParam itemMobParam) {
            String str;
            if (itemMobParam == null || (str = itemMobParam.LJJJ) == null) {
                return "";
            }
            return str;
        }
    };
    public static final C0YQT LJJIIZI = new AbstractC878150YQg() { // from class: X.0YQT
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                if (currentActivity instanceof AnonymousClass1463) {
                    return "feed";
                }
                if (currentActivity instanceof InterfaceC1181330gjo) {
                    return "result";
                }
                return "";
            }
            return "";
        }
    };
    public static final C0YR0 LJJIJ = new AbstractC878310YQw() { // from class: X.0YR0
        @Override // X.AbstractC878310YQw
        public final String LJFF(ItemMobParam itemMobParam) {
            return "search_trace_single_video";
        }
    };
    public static final C874460YCb LJJIJIIJI = new AbstractC878150YQg() { // from class: X.0YCb
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            return C405220Fnx.LIZJ(aweme);
        }
    };
    public static final C878270YQs LJJIJIIJIL = new AbstractC878150YQg() { // from class: X.0YQs
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            String str2;
            if (itemMobParam == null || (str2 = itemMobParam.LJJJLL) == null) {
                return "";
            }
            return str2;
        }
    };
    public static final C874450YCa LJJIJIL = new AbstractC878150YQg() { // from class: X.0YCa
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            return C874000YAh.LJI(aweme);
        }
    };
    public static final C878230YQo LJJIJL = new AbstractC878150YQg() { // from class: X.0YQo
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            if (C0W41.LIZ(aweme)) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
    };
    public static final C0YCZ LJJIJLIJ = new AbstractC878150YQg() { // from class: X.0YCZ
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            if (aweme != null && aweme.videoAbstract != null && C0W41.LIZ(aweme)) {
                VideoAbstract videoAbstract = aweme.videoAbstract;
                Intrinsics.checkNotNull(videoAbstract);
                ShortAnswer shortAnswer = videoAbstract.getShortAnswer();
                if (shortAnswer != null && !TextUtils.isEmpty(shortAnswer.getAnswerText())) {
                    return ProfileManager.VERSION;
                }
                return "0";
            }
            return "0";
        }
    };
    public static final C874520YCh LJJIL = new AbstractC878150YQg() { // from class: X.0YCh
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            Map<String, String> map;
            String str2;
            if (itemMobParam == null || (map = itemMobParam.LJJJIL) == null || (str2 = (String) ((LinkedHashMap) map).get("aladdin_filter")) == null) {
                return "";
            }
            return str2;
        }
    };
    public static final C878170YQi LJJIZ = new AbstractC878150YQg() { // from class: X.0YQi
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            String str2;
            String strOptString = null;
            try {
                C1192580h1x c1192580h1x = C1192580h1x.LIZIZ;
                if (itemMobParam != null) {
                    str2 = itemMobParam.LJIILIIL;
                } else {
                    str2 = null;
                }
                strOptString = c1192580h1x.jsonObject(str2).optString("hashtag_from_group_id", "");
                return strOptString;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.uti.SearchEventDataCenter$getHashTagFromGroupId$1", "app1", "java/lang/Throwable", ProfileManager.VERSION);
                return strOptString;
            }
        }
    };
    public static final C874680YCx LJJJ = new AbstractC878150YQg() { // from class: X.0YCx
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            if (aweme != null && SearchAiRefineHelper.LIZ(aweme)) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
    };
    public static final C0YIC LJJJI = new AbstractC878150YQg() { // from class: X.0YIC
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            int i2;
            if (itemMobParam != null) {
                i2 = itemMobParam.LJLI;
            } else {
                i2 = 0;
            }
            return String.valueOf(i2);
        }
    };
    public static final C0YID LJJJIL = new AbstractC878150YQg() { // from class: X.0YID
        @Override // X.AbstractC878150YQg
        public final String LIZLLL(Aweme aweme, String str, int i, ItemMobParam itemMobParam) {
            if (itemMobParam != null) {
                return itemMobParam.LJLIIIL;
            }
            return null;
        }
    };
    public static final ConcurrentHashMap<String, WeakReference<ItemMobParam>> LJJJJ = new ConcurrentHashMap<>();

    public static ItemMobParam LIZIZ() {
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ;
        Map<String, Object> mapLIZIZ;
        Object obj;
        Object obj2;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return null;
        }
        if ((!(currentActivity instanceof AnonymousClass1463) && !(currentActivity instanceof InterfaceC1181330gjo) && !(currentActivity instanceof TopicDetailActivity)) || (iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ()) == null || (mapLIZIZ = iSearchCommonMobParamProviderLIZ.LIZIZ()) == null || (obj = mapLIZIZ.get(ItemMobParam.LJLIL.getClass().getSimpleName())) == null || !(obj instanceof WeakReference) || (obj2 = ((Reference) obj).get()) == null || !(obj2 instanceof ItemMobParam)) {
            return null;
        }
        return (ItemMobParam) obj2;
    }

    public static void LJI(int i) {
        C0YR2.LJI("enter_compilation_detail", "search_id", LIZIZ, i);
        C0YR2.LJI("enter_compilation_detail", "search_keyword", LJ, i);
        C0YR2.LJI("enter_compilation_detail", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("enter_compilation_detail", "search_params", LIZJ, i);
    }

    public static void LJIIJJI(int i) {
        C0YR2.LJI("enter_text", "lynx_fixed_params", LJIILLIIL, i);
        C0YR2.LJI("enter_text", "search_id", LIZIZ, i);
        C0YR2.LJI("enter_text", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("enter_text", "search_params", LIZLLL, i);
    }

    public static void LJIJJ(int i) {
        C0YR2.LJI("product_entrance_click", "search_method", LJIILJJIL, i);
        C0YR2.LJI("product_entrance_click", "search_id", LIZIZ, i);
        C0YR2.LJI("product_entrance_click", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("product_entrance_click", "column_type", LJJIJIIJIL, i);
    }

    public static void LIZJ(int i) {
        C0YR2.LJI("cancel_favourite_video", "lynx_fixed_params", LJIILLIIL, i);
        C0YR2.LJI("cancel_favourite_video", "search_id", LIZIZ, i);
        C0YR2.LJI("cancel_favourite_video", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("cancel_favourite_video", "search_keyword", LJ, i);
        C0YR2.LJI("cancel_favourite_video", "search_params", LIZLLL, i);
        C0YR2.LJI("cancel_favourite_video", "video_tag", LJFF, i);
        C0YR2.LJI("cancel_favourite_video", "has_out_comment", LJJJI, i);
        C0YR2.LJI("cancel_favourite_video", "out_comment_id", LJJJIL, i);
    }

    public static void LJFF(int i) {
        C0YR2.LJI("download", "search_id", LIZIZ, i);
        C0YR2.LJI("download", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("download", "search_keyword", LJ, i);
        C0YR2.LJI("download", "is_fullscreen", LJJI, i);
        C0YR2.LJI("download", "search_params", LIZLLL, i);
        C0YR2.LJI("download", "hashtag_from_group_id", LJJIZ, i);
        C0YR2.LJI("download", "rank", LJJ, i);
    }

    public static void LJII(int i) {
        C0YR2.LJI("enter_compilation_play", "lynx_mix_extra_params", LJIJ, i);
        C0YR2.LJI("enter_compilation_play", "search_id", LIZIZ, i);
        C0YR2.LJI("enter_compilation_play", "search_keyword", LJ, i);
        C0YR2.LJI("enter_compilation_play", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("enter_compilation_play", "search_params", LIZJ, i);
        C0YR2.LJI("enter_compilation_play", "is_fullscreen", LJJI, i);
    }

    public static void LJIIIIZZ(int i) {
        C0YR2.LJI("enter_music_detail", "lynx_fixed_params", LJIILLIIL, i);
        C0YR2.LJI("enter_music_detail", "lynx_dynamic_params", LJIIZILJ, i);
        C0YR2.LJI("enter_music_detail", "search_id", LIZIZ, i);
        C0YR2.LJI("enter_music_detail", "search_keyword", LJ, i);
        C0YR2.LJI("enter_music_detail", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("enter_music_detail", "search_params", LIZLLL, i);
        LJJIIZI(i, "enter_music_detail");
    }

    public static void LJIIJ(int i) {
        C0YR2.LJI("enter_tag_detail", "lynx_fixed_params", LJIILLIIL, i);
        C0YR2.LJI("enter_tag_detail", "lynx_dynamic_params", LJIIZILJ, i);
        C0YR2.LJI("enter_tag_detail", "search_id", LIZIZ, i);
        C0YR2.LJI("enter_tag_detail", "search_keyword", LJ, i);
        C0YR2.LJI("enter_tag_detail", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("enter_tag_detail", "search_trace_token_type", LJJIJ, i);
        LJJIIZI(i, "enter_tag_detail");
    }

    public static void LJIILIIL(int i) {
        C0YR2.LJI("feed_enter", "video_tag", LJFF, i);
        C0YR2.LJI("feed_enter", "search_user_tag", LJII, i);
        C878260YQr c878260YQr = LJIJI;
        C0YR2.LJI("feed_enter", "SEARCH_EVENT", c878260YQr, i);
        C0YR2.LJI("feed_enter", "duration", c878260YQr, i);
        C0YR2.LJI("feed_enter", "search_params", LIZLLL, i);
        C0YR2.LJI("feed_enter", "is_co_publish", LJI, i);
        LJJIIZ(i, "feed_enter");
    }

    public static void LJIIZILJ(int i) {
        C0YR2.LJI("like_comment", "search_id", LIZIZ, i);
        C0YR2.LJI("like_comment", "search_keyword", LJ, i);
        C0YR2.LJI("like_comment", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("like_comment", "impr_id", LJIIIZ, i);
        C0YR2.LJI("like_comment", "search_params", LIZLLL, i);
    }

    public static void LJIJJLI(int i) {
        C0YR2.LJI("product_entrance_show", "search_method", LJIILJJIL, i);
        C0YR2.LJI("product_entrance_show", "search_id", LIZIZ, i);
        C0YR2.LJI("product_entrance_show", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("product_entrance_show", "list_item_id", LJIIL, i);
        C0YR2.LJI("product_entrance_show", "column_type", LJJIJIIJIL, i);
    }

    public static void LJJII(int i) {
        C0YR2.LJI("show_compilation_entrance", "search_id", LIZIZ, i);
        C0YR2.LJI("show_compilation_entrance", "search_keyword", LJ, i);
        C0YR2.LJI("show_compilation_entrance", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("show_compilation_entrance", "search_params", LIZJ, i);
        C0YR2.LJI("show_compilation_entrance", "is_fullscreen", LJJI, i);
    }

    public static void LJJIJ(Activity activity) {
        int iHashCode;
        if (activity != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        Map<String, Set<C0YR3>> map = C0YR2.LIZ;
        Intrinsics.checkNotNull(map);
        for (Set set : ((HashMap) map).values()) {
            Intrinsics.checkNotNull(set);
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (((C0YR3) it.next()).LIZJ == iHashCode) {
                    it.remove();
                }
            }
        }
    }

    @Override // X.C0YAK
    public final void LIZ(ItemMobParam itemMobParam) {
        Map<String, Object> mapLIZIZ;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (iSearchCommonMobParamProviderLIZ != null) {
            mapLIZIZ = iSearchCommonMobParamProviderLIZ.LIZIZ();
        } else {
            mapLIZIZ = null;
        }
        if (itemMobParam != null) {
            if (mapLIZIZ != null) {
                String simpleName = ItemMobParam.LJLIL.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                mapLIZIZ.put(simpleName, new WeakReference(itemMobParam));
                return;
            }
            return;
        }
        if (mapLIZIZ == null) {
            return;
        }
        mapLIZIZ.remove(ItemMobParam.LJLIL.getClass().getSimpleName());
    }

    public static void LIZLLL(int i) {
        C0YR2.LJI("click_comment_button", "lynx_fixed_params", LJIILLIIL, i);
        C0YR2.LJI("click_comment_button", "lynx_dynamic_params", LJIIZILJ, i);
        C0YR2.LJI("click_comment_button", "search_id", LIZIZ, i);
        C0YR2.LJI("click_comment_button", "search_keyword", LJ, i);
        C0YR2.LJI("click_comment_button", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("click_comment_button", "list_item_id", LJIIL, i);
        C0YR2.LJI("click_comment_button", "search_params", LIZLLL, i);
        C0YR2.LJI("click_comment_button", "impr_id", LJIIIZ, i);
        C0YR2.LJI("click_comment_button", "token_type", LJJIFFI, i);
        C0YR2.LJI("click_comment_button", "rank", LJJ, i);
        C0YR2.LJI("click_comment_button", "video_tag", LJFF, i);
        C0YR2.LJI("click_comment_button", "has_out_comment", LJJJI, i);
        C0YR2.LJI("click_comment_button", "out_comment_id", LJJJIL, i);
    }

    public static void LJ(int i) {
        C0YR2.LJI("click_more_button", "lynx_fixed_params", LJIILLIIL, i);
        C0YR2.LJI("click_more_button", "lynx_dynamic_params", LJIIZILJ, i);
        C0YR2.LJI("click_more_button", "search_id", LIZIZ, i);
        C0YR2.LJI("click_more_button", "search_keyword", LJ, i);
        C0YR2.LJI("click_more_button", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("click_more_button", "impr_id", LJIIIZ, i);
        C0YR2.LJI("click_more_button", "list_item_id", LJIIL, i);
        C0YR2.LJI("click_more_button", "search_params", LIZLLL, i);
        C0YR2.LJI("click_more_button", "video_tag", LJFF, i);
        C0YR2.LJI("click_more_button", "has_out_comment", LJJJI, i);
        C0YR2.LJI("click_more_button", "out_comment_id", LJJJIL, i);
    }

    public static void LJIIIZ(int i) {
        C0YR2.LJI("enter_personal_detail", "lynx_fixed_params", LJIILLIIL, i);
        C0YR2.LJI("enter_personal_detail", "lynx_dynamic_params", LJIIZILJ, i);
        C0YR2.LJI("enter_personal_detail", "video_tag", LJFF, i);
        C0YR2.LJI("enter_personal_detail", "search_user_tag", LJII, i);
        C0YR2.LJI("enter_personal_detail", "search_id", LIZIZ, i);
        C0YR2.LJI("enter_personal_detail", "search_keyword", LJ, i);
        C0YR2.LJI("enter_personal_detail", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("enter_personal_detail", "search_trace_token_type", LJJIJ, i);
        C0YR2.LJI("enter_personal_detail", "column_type", LJJIJIIJIL, i);
        C0YR2.LJI("enter_personal_detail", "search_params", LIZLLL, i);
        LJJIIZI(i, "enter_personal_detail");
    }

    public static void LJIIL(int i) {
        C0YR2.LJI("favourite_video", "lynx_fixed_params", LJIILLIIL, i);
        C0YR2.LJI("favourite_video", "search_id", LIZIZ, i);
        C0YR2.LJI("favourite_video", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("favourite_video", "search_keyword", LJ, i);
        C0YR2.LJI("favourite_video", "search_params", LIZLLL, i);
        C0YR2.LJI("favourite_video", "is_fullscreen", LJJI, i);
        C0YR2.LJI("favourite_video", "token_type", LJJIFFI, i);
        C0YR2.LJI("favourite_video", "rank", LJJ, i);
        C0YR2.LJI("favourite_video", "video_tag", LJFF, i);
        C0YR2.LJI("favourite_video", "has_out_comment", LJJJI, i);
        C0YR2.LJI("favourite_video", "out_comment_id", LJJJIL, i);
    }

    public static void LJIILJJIL(int i) {
        C0YR2.LJI("follow", "lynx_fixed_params", LJIILLIIL, i);
        C0YR2.LJI("follow", "lynx_dynamic_params", LJIIZILJ, i);
        C0YR2.LJI("follow", "search_id", LIZIZ, i);
        C0YR2.LJI("follow", "search_keyword", LJ, i);
        C0YR2.LJI("follow", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("follow", "SEARCH_EVENT", LJIJI, i);
        C0YR2.LJI("follow", "search_params", LIZLLL, i);
        C0YR2.LJI("follow", "token_type", LJJIFFI, i);
        C0YR2.LJI("follow", "rank", LJJ, i);
    }

    public static void LJIILL(int i) {
        C0YR2.LJI("like", "lynx_fixed_params", LJIILLIIL, i);
        C0YR2.LJI("like", "lynx_dynamic_params", LJIIZILJ, i);
        C0YR2.LJI("like", "search_id", LIZIZ, i);
        C0YR2.LJI("like", "search_keyword", LJ, i);
        C0YR2.LJI("like", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("like", "SEARCH_EVENT", LJIJI, i);
        C0YR2.LJI("like", "list_item_id", LJIIL, i);
        C0YR2.LJI("like", "search_params", LIZLLL, i);
        C0YR2.LJI("like", "token_type", LJJIFFI, i);
        C0YR2.LJI("like", "log_pb", LJIIJ, i);
        C0YR2.LJI("like", "is_fullscreen", LJJI, i);
        C0YR2.LJI("like", "column_type", LJJIJIIJIL, i);
        C0YR2.LJI("like", "rank", LJJ, i);
        C0YR2.LJI("like", "hashtag_from_group_id", LJJIZ, i);
        C0YR2.LJI("like", "has_out_comment", LJJJI, i);
        C0YR2.LJI("like", "out_comment_id", LJJJIL, i);
    }

    public static void LJIILLIIL(int i) {
        C0YR2.LJI("like_cancel", "lynx_fixed_params", LJIILLIIL, i);
        C0YR2.LJI("like_cancel", "lynx_dynamic_params", LJIIZILJ, i);
        C0YR2.LJI("like_cancel", "search_id", LIZIZ, i);
        C0YR2.LJI("like_cancel", "search_keyword", LJ, i);
        C0YR2.LJI("like_cancel", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("like_cancel", "video_tag", LJFF, i);
        C0YR2.LJI("like_cancel", "rank", LJJ, i);
        C0YR2.LJI("like_cancel", "is_fullscreen", LJJI, i);
        C0YR2.LJI("like_cancel", "SEARCH_EVENT", LJIJI, i);
        C0YR2.LJI("like_cancel", "impr_id", LJIIIZ, i);
        C0YR2.LJI("like_cancel", "list_item_id", LJIIL, i);
        C0YR2.LJI("like_cancel", "search_params", LIZLLL, i);
        C0YR2.LJI("like_cancel", "token_type", LJJIFFI, i);
        C0YR2.LJI("like_cancel", "log_pb", LJIIJ, i);
        C0YR2.LJI("like_cancel", "column_type", LJJIJIIJIL, i);
        C0YR2.LJI("like_cancel", "has_out_comment", LJJJI, i);
        C0YR2.LJI("like_cancel", "out_comment_id", LJJJIL, i);
    }

    public static void LJIJI(int i) {
        C0YR2.LJI("post_comment", "search_id", LIZIZ, i);
        C0YR2.LJI("post_comment", "search_keyword", LJ, i);
        C0YR2.LJI("post_comment", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("post_comment", "lynx_fixed_params", LJIILLIIL, i);
        C0YR2.LJI("post_comment", "lynx_dynamic_params", LJIIZILJ, i);
        C0YR2.LJI("post_comment", "impr_id", LJIIIZ, i);
        C0YR2.LJI("post_comment", "search_params", LIZLLL, i);
        C0YR2.LJI("post_comment", "token_type", LJJIFFI, i);
        C0YR2.LJI("post_comment", "rank", LJJ, i);
    }

    public static void LJIL(int i) {
        C0YR2.LJI("search_result_click", "search_id", LIZIZ, i);
        C0YR2.LJI("search_result_click", "search_keyword", LJ, i);
        C0YR2.LJI("search_result_click", "impr_id", LJIIIZ, i);
        C0YR2.LJI("search_result_click", "log_pb", LJIIJ, i);
        C0YR2.LJI("search_result_click", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("search_result_click", "list_result_type", LJIIJJI, i);
        C0YR2.LJI("search_result_click", "list_item_id", LJIIL, i);
        C0YR2.LJI("search_result_click", "is_jump", LJJIJIIJI, i);
        C0YR2.LJI("search_result_click", "column_type", LJJIJIIJIL, i);
        C0YR2.LJI("search_result_click", "is_co_publish", LJI, i);
        C0YR2.LJI("search_result_click", "has_abstract", LJJIJL, i);
        C0YR2.LJI("search_result_click", "has_summary_answer", LJJIJLIJ, i);
        C0YR2.LJI("search_result_click", "has_out_comment", LJJJI, i);
        C0YR2.LJI("search_result_click", "out_comment_id", LJJJIL, i);
        LJJIIZI(i, "search_result_click");
    }

    public static void LJJ(int i) {
        C0YR2.LJI("search_result_show", "search_id", LIZIZ, i);
        C0YR2.LJI("search_result_show", "search_keyword", LJ, i);
        C0YR2.LJI("search_result_show", "impr_id", LJIIIZ, i);
        C0YR2.LJI("search_result_show", "log_pb", LJIIJ, i);
        C0YR2.LJI("search_result_show", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("search_result_show", "list_result_type", LJIIJJI, i);
        C0YR2.LJI("search_result_show", "list_item_id", LJIIL, i);
        C0YR2.LJI("search_result_show", "column_type", LJJIJIIJIL, i);
        C0YR2.LJI("search_result_show", "is_co_publish", LJI, i);
        C0YR2.LJI("search_result_show", "has_abstract", LJJIJL, i);
        C0YR2.LJI("search_result_show", "has_summary_answer", LJJIJLIJ, i);
        C0YR2.LJI("search_result_show", "has_out_comment", LJJJI, i);
        C0YR2.LJI("search_result_show", "out_comment_id", LJJJIL, i);
    }

    public static void LJJI(int i) {
        C0YR2.LJI("search_result_show_video", "video_tag", LJFF, i);
        C0YR2.LJI("search_result_show_video", "search_user_tag", LJII, i);
        C0YR2.LJI("search_result_show_video", "search_id", LIZIZ, i);
        C0YR2.LJI("search_result_show_video", "search_keyword", LJ, i);
        C0YR2.LJI("search_result_show_video", "impr_id", LJIIIZ, i);
        C0YR2.LJI("search_result_show_video", "log_pb", LJIIJ, i);
        C0YR2.LJI("search_result_show_video", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("search_result_show_video", "search_trace_token_type", LJJIJ, i);
        C0YR2.LJI("search_result_show_video", "is_jump", LJJIJIIJI, i);
        C0YR2.LJI("search_result_show_video", "column_type", LJJIJIIJIL, i);
        C0YR2.LJI("search_result_show_video", "is_co_publish", LJI, i);
        C0YR2.LJI("search_result_show_video", "aladdin_filter", LJJIL, i);
        C0YR2.LJI("search_result_show_video", "has_out_comment", LJJJI, i);
        C0YR2.LJI("search_result_show_video", "out_comment_id", LJJJIL, i);
        C0YR2.LJI("search_result_show_video", "has_ai_abstract_icon", LJJJ, i);
        LJJIIZI(i, "search_result_show_video");
    }

    public static void LJJIFFI(int i) {
        C0YR2.LJI("share_video", "lynx_fixed_params", LJIILLIIL, i);
        C0YR2.LJI("share_video", "lynx_dynamic_params", LJIIZILJ, i);
        C0YR2.LJI("share_video", "search_id", LIZIZ, i);
        C0YR2.LJI("share_video", "search_keyword", LJ, i);
        C0YR2.LJI("share_video", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("share_video", "impr_id", LJIIIZ, i);
        C0YR2.LJI("share_video", "search_params", LIZLLL, i);
        C0YR2.LJI("share_video", "token_type", LJJIFFI, i);
        C0YR2.LJI("share_video", "rank", LJJ, i);
    }

    public static void LJIJ(int i) {
        C0YR2.LJI("play_time", "lynx_mix_extra_params", LJIJ, i);
        C0YR2.LJI("play_time", "is_fullscreen", LJJI, i);
        C0YR2.LJI("play_time", "lynx_dynamic_params", LJIIZILJ, i);
        C0YR2.LJI("play_time", "video_tag", LJFF, i);
        C0YR2.LJI("play_time", "search_user_tag", LJII, i);
        C0YR2.LJI("play_time", "search_id", LIZIZ, i);
        C0YR2.LJI("play_time", "search_keyword", LJ, i);
        C0YR2.LJI("play_time", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("play_time", "impr_id", LJIIIZ, i);
        C0YR2.LJI("play_time", "log_pb", LJIIJ, i);
        C0YR2.LJI("play_time", "list_result_type", LJIIJJI, i);
        C0YR2.LJI("play_time", "list_item_id", LJIIL, i);
        C0YR2.LJI("play_time", "search_third_item_id", LJIILIIL, i);
        C0YR2.LJI("play_time", "search_result_page", LJIILL, i);
        C0YR2.LJI("play_time", "SEARCH_EVENT", LJIJI, i);
        C0YR2.LJI("play_time", "search_compilation_page", LJIJJ, i);
        C0YR2.LJI("play_time", "search_compilation_type", LJIJJLI, i);
        C0YR2.LJI("play_time", "aweme_type", LJIL, i);
        C0YR2.LJI("play_time", "is_jump", LJJIJIIJI, i);
        C0YR2.LJI("play_time", "column_type", LJJIJIIJIL, i);
        C0YR2.LJI("play_time", "search_params", LIZLLL, i);
        C0YR2.LJI("play_time", "rank", LJJ, i);
        C0YR2.LJI("play_time", "log_extra", C878280YQt.LIZ, i);
        C0YR2.LJI("play_time", "value", C878280YQt.LIZIZ, i);
        LJJIIZI(i, "play_time");
    }

    public static void LJJIII(int i) {
        C0YR2.LJI("video_play", "lynx_mix_extra_params", LJIJ, i);
        C0YR2.LJI("video_play", "lynx_dynamic_params", LJIIZILJ, i);
        C0YR2.LJI("video_play", "video_tag", LJFF, i);
        C0YR2.LJI("video_play", "search_user_tag", LJII, i);
        C0YR2.LJI("video_play", "search_id", LIZIZ, i);
        C0YR2.LJI("video_play", "search_keyword", LJ, i);
        C0YR2.LJI("video_play", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("video_play", "impr_id", LJIIIZ, i);
        C0YR2.LJI("video_play", "log_pb", LJIIJ, i);
        C0YR2.LJI("video_play", "list_result_type", LJIIJJI, i);
        C0YR2.LJI("video_play", "list_item_id", LJIIL, i);
        C0YR2.LJI("video_play", "search_third_item_id", LJIILIIL, i);
        C0YR2.LJI("video_play", "search_result_page", LJIILL, i);
        C0YR2.LJI("video_play", "SEARCH_EVENT", LJIJI, i);
        C0YR2.LJI("video_play", "search_compilation_page", LJIJJ, i);
        C0YR2.LJI("video_play", "search_compilation_type", LJIJJLI, i);
        C0YR2.LJI("video_play", "aweme_type", LJIL, i);
        C0YR2.LJI("video_play", "is_jump", LJJIJIIJI, i);
        C0YR2.LJI("video_play", "column_type", LJJIJIIJIL, i);
        C0YR2.LJI("video_play", "search_params", LIZLLL, i);
        C0YR2.LJI("video_play", "log_extra", C878280YQt.LIZ, i);
        C0YR2.LJI("video_play", "value", C878280YQt.LIZIZ, i);
        C0YR2.LJI("video_play", "rank", LJJ, i);
        C0YR2.LJI("video_play", "token_type", LJJIFFI, i);
        C0YR2.LJI("video_play", "page_name", LJJII, i);
        LJJIIZI(i, "video_play");
    }

    public static void LJJIIJ(int i) {
        C0YR2.LJI("video_play_finish", "lynx_mix_extra_params", LJIJ, i);
        C0YR2.LJI("video_play_finish", "lynx_dynamic_params", LJIIZILJ, i);
        C0YR2.LJI("video_play_finish", "video_tag", LJFF, i);
        C0YR2.LJI("video_play_finish", "search_user_tag", LJII, i);
        C0YR2.LJI("video_play_finish", "search_id", LIZIZ, i);
        C0YR2.LJI("video_play_finish", "search_keyword", LJ, i);
        C0YR2.LJI("video_play_finish", "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI("video_play_finish", "impr_id", LJIIIZ, i);
        C0YR2.LJI("video_play_finish", "log_pb", LJIIJ, i);
        C0YR2.LJI("video_play_finish", "list_result_type", LJIIJJI, i);
        C0YR2.LJI("video_play_finish", "list_item_id", LJIIL, i);
        C0YR2.LJI("video_play_finish", "search_third_item_id", LJIILIIL, i);
        C0YR2.LJI("video_play_finish", "search_result_page", LJIILL, i);
        C0YR2.LJI("video_play_finish", "SEARCH_EVENT", LJIJI, i);
        C0YR2.LJI("video_play_finish", "search_compilation_page", LJIJJ, i);
        C0YR2.LJI("video_play_finish", "search_compilation_type", LJIJJLI, i);
        C0YR2.LJI("video_play_finish", "aweme_type", LJIL, i);
        C0YR2.LJI("video_play_finish", "is_jump", LJJIJIIJI, i);
        C0YR2.LJI("video_play_finish", "column_type", LJJIJIIJIL, i);
        C0YR2.LJI("video_play_finish", "rank", LJJ, i);
        C0YR2.LJI("video_play_finish", "search_params", LIZLLL, i);
        C0YR2.LJI("video_play_finish", "log_extra", C878280YQt.LIZ, i);
        C0YR2.LJI("video_play_finish", "value", C878280YQt.LIZIZ, i);
        LJJIIZI(i, "video_play_finish");
    }

    public static void LJJIIJZLJL(Activity activity) {
        int iHashCode;
        if (activity != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        LJJI(iHashCode);
        LJJ(iHashCode);
        LJIL(iHashCode);
        LJIILIIL(iHashCode);
        LJJIIZ(iHashCode, "pass_to_feed_inner");
        LJJIII(iHashCode);
        C878130YQe c878130YQe = LIZJ;
        C0YR2.LJI("video_pause", "search_params", c878130YQe, iHashCode);
        C0YR2.LJI("video_play_pause", "search_params", c878130YQe, iHashCode);
        C0YR2.LJI("seek_progress_bar", "search_params", c878130YQe, iHashCode);
        C0YR2.LJI("click_progress_bar", "search_params", c878130YQe, iHashCode);
        LJIJ(iHashCode);
        LJJIIJ(iHashCode);
        LJIIIZ(iHashCode);
        LJIIJ(iHashCode);
        LJIIIIZZ(iHashCode);
        LJI(iHashCode);
        LJII(iHashCode);
        LJJII(iHashCode);
        LJIILJJIL(iHashCode);
        LJIILL(iHashCode);
        C878120YQd c878120YQd = LIZLLL;
        C0YR2.LJI("dislike", "search_params", c878120YQd, iHashCode);
        C0YR2.LJI("dislike", "hashtag_from_group_id", LJJIZ, iHashCode);
        LJIILLIIL(iHashCode);
        LIZLLL(iHashCode);
        LJIJI(iHashCode);
        C0YR2.LJI("post_comment_finish", "lynx_fixed_params", LJIILLIIL, iHashCode);
        C0YR2.LJI("post_comment_finish", "search_params", c878120YQd, iHashCode);
        LJIIZILJ(iHashCode);
        LJ(iHashCode);
        LJJIFFI(iHashCode);
        C0YR2.LJI("share_video_success", "search_params", c878120YQd, iHashCode);
        LJFF(iHashCode);
        C0YQZ c0yqz = LIZIZ;
        C0YR2.LJI("pinch_zoom", "search_id", c0yqz, iHashCode);
        C877430YNm c877430YNm = LJIIIIZZ;
        C0YR2.LJI("pinch_zoom", "search_result_id", c877430YNm, iHashCode);
        C0YR2.LJI("pinch_zoom", "search_params", c878120YQd, iHashCode);
        LJIIJJI(iHashCode);
        C0YR2.LJI("enter_graphic_detail", "search_id", c0yqz, iHashCode);
        C0YR2.LJI("enter_graphic_detail", "search_result_id", c877430YNm, iHashCode);
        C0YR2.LJI("enter_graphic_detail", "search_params", c878120YQd, iHashCode);
        LJIIL(iHashCode);
        LIZJ(iHashCode);
        C0YR2.LJI("enter_poi_detail", "search_id", c0yqz, iHashCode);
        C0YR2.LJI("enter_poi_detail", "search_keyword", LJ, iHashCode);
        C0YR2.LJI("enter_poi_detail", "search_result_id", c877430YNm, iHashCode);
        LJIJJ(iHashCode);
        LJIJJLI(iHashCode);
        LJJIIZI(iHashCode, "search_live_play");
        LJJIIZI(iHashCode, "search_live_duration");
        C0YR2.LJI("search_related_video_bar_show", "search_id", c0yqz, iHashCode);
        C0YR2.LJI("search_related_video_bar_click", "search_id", c0yqz, iHashCode);
        C0YR2.LJI("life_anchor_entrance_show", "search_params", c878120YQd, iHashCode);
        C878270YQs c878270YQs = LJJIJIIJIL;
        C0YR2.LJI("life_anchor_entrance_show", "column_type", c878270YQs, iHashCode);
        C0YR2.LJI("life_anchor_entrance_click", "search_params", c878120YQd, iHashCode);
        C0YR2.LJI("life_anchor_entrance_show", "column_type", c878270YQs, iHashCode);
        C0YR2.LJI("close_comment", "search_params", c878120YQd, iHashCode);
        C0YR2.LJI("graphic_playtime", "search_params", c878120YQd, iHashCode);
        C0YR2.LJI("graphic_detail_finish", "search_params", c878120YQd, iHashCode);
        C0YR2.LJI("graphic_detail_playtime", "search_params", c878120YQd, iHashCode);
        C0YR2.LJI("video_title", "search_params", c878120YQd, iHashCode);
        C0YR2.LJI("finish_tuji", "search_params", c878120YQd, iHashCode);
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("search_result_show_video", "search_result_click", "feed_enter", "video_play", "play_time", "video_play_finish");
        for (Pair pair : CollectionsKt__CollectionsKt.mutableListOf(new Pair("has_note", LJJIJIL))) {
            Iterator it = listMutableListOf.iterator();
            while (it.hasNext()) {
                C0YR2.LJI((String) it.next(), (String) pair.getFirst(), (C0YR1) pair.getSecond(), iHashCode);
            }
        }
        C0YR2.LJI("search_result_dual_duration", "search_method", LJIILJJIL, iHashCode);
        C0YR2.LJI("search_result_dual_duration", "search_id", LIZIZ, iHashCode);
        C0YR2.LJI("search_result_dual_duration", "search_result_id", LJIIIIZZ, iHashCode);
        C0YR2.LJI("search_result_dual_duration", "list_item_id", LJIIL, iHashCode);
        C0YR2.LJI("search_result_dual_duration", "log_pb", LJIIJ, iHashCode);
        C0YR2.LJI("search_result_dual_duration", "rank", LJJ, iHashCode);
        C0YR2.LJI("search_result_dual_duration", "search_keyword", LJ, iHashCode);
        C0YR2.LJI("search_result_dual_duration", "token_type", LJJIFFI, iHashCode);
        C878120YQd c878120YQd2 = LIZLLL;
        C0YR2.LJI("multi_photo_slide", "search_params", c878120YQd2, iHashCode);
        C0YR2.LJI("inner_doc_show", "search_params", c878120YQd2, iHashCode);
    }

    public static void LJJIIZI(int i, String str) {
        C0YR2.LJI(str, "search_trace_is_refresh", LJJIII, i);
        C0YR2.LJI(str, "search_trace_is_chunk", LJJIIJ, i);
        C0YR2.LJI(str, "search_trace_position", LJJIIJZLJL, i);
        C0YR2.LJI(str, "search_trace_source", LJJIIZ, i);
        C0YR2.LJI(str, "search_trace_scene", LJJIIZI, i);
    }

    public static void LJJIIZ(int i, String str) {
        C0YR2.LJI(str, "search_id", LIZIZ, i);
        C0YR2.LJI(str, "search_keyword", LJ, i);
        C0YR2.LJI(str, "search_result_id", LJIIIIZZ, i);
        C0YR2.LJI(str, "impr_id", LJIIIZ, i);
        C0YR2.LJI(str, "log_pb", LJIIJ, i);
        C0YR2.LJI(str, "search_trace_token_type", LJJIJ, i);
        C0YR2.LJI(str, "is_jump", LJJIJIIJI, i);
        C0YR2.LJI(str, "column_type", LJJIJIIJIL, i);
        C0YR2.LJI(str, "has_out_comment", LJJJI, i);
        C0YR2.LJI(str, "out_comment_id", LJJJIL, i);
        LJJIIZI(i, str);
    }
}
