package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.utils.JsonUtils;
import com.ss.android.ugc.aweme.playlet.experiment.SearchPlayletOptExperiment;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesFlowVM;
import com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.GrantByStrategyConfig;
import com.ss.ugc.aweme.SeriesPlayDetailInfo;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0uAQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697550uAQ {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(Aweme aweme) {
        String str;
        SeriesStructV2 seriesStructV2;
        if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null) {
            str = seriesStructV2.extra;
        } else {
            str = null;
        }
        try {
            String json = GsonUtil.toJson((C372301Py) GsonUtil.fromJson(new JSONObject(str).optString("log_extra"), C372301Py.class));
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.uti.PlayletSchemeHelper", "gadp", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static JSONObject LIZJ(Context context, String str, Aweme aweme, C1695010u6K c1695010u6K) throws JSONException {
        int tabCount;
        int tabPosition;
        String str2;
        SeriesFlowVM seriesFlowVM;
        SeriesStructV2 seriesStructV2;
        GrantByStrategyConfig grantByStrategyConfig;
        String str3;
        String strLl1;
        String seriesId;
        Long lValueOf;
        SeriesFlowVM seriesFlowVM2;
        SeriesFlowVM seriesFlowVM3;
        String strValueOf;
        int tabCount2;
        int tabPosition2;
        HashMap map = new HashMap();
        String str4 = "";
        if (!TextUtils.equals(str, "homepage_playlet_stream") && !TextUtils.equals(str, "playlet_center_page_stream")) {
            PlayletCenterSourceHolder.INSTANCE.getClass();
            HashMap mapLIZIZ = PlayletCenterSourceHolder.LIZIZ();
            if (mapLIZIZ != null) {
                String str5 = (String) mapLIZIZ.get("first_page");
                if (str5 == null) {
                    str5 = "";
                }
                if (TextUtils.equals(str5, "homepage_playlet_stream")) {
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        tabCount2 = topTabAbility.getTabCount();
                    } else {
                        tabCount2 = 0;
                    }
                    ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                    if (topTabAbility2 != null) {
                        tabPosition2 = topTabAbility2.getTabPosition("homepage_playlet_stream");
                    } else {
                        tabPosition2 = 0;
                    }
                    strValueOf = String.valueOf(tabCount2 - tabPosition2);
                } else if (TextUtils.equals(str5, "homepage_playlet_cinema")) {
                    IPlayletCinemaService.LIZ.getClass();
                    strValueOf = String.valueOf(C1700620uFN.LIZ().LJIJ(false));
                } else {
                    strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                map.put("first_page", str5);
                map.put("entrance", "playlet_bottom_bar");
                Object obj = mapLIZIZ.get("sub_enter_method");
                if (obj == null) {
                    obj = "";
                }
                map.put("sub_enter_method", obj);
                map.put("enter_method", "feed");
                if (str != null) {
                    str4 = str;
                }
                map.put("previous_page", str4);
                if (TextUtils.equals(str5, "homepage_playlet_stream") || TextUtils.equals(str5, "homepage_playlet_cinema")) {
                    map.put("rank_num", strValueOf);
                }
            }
        } else {
            ITopTabAbility topTabAbility3 = EzHomePage.getTopTabAbility();
            if (topTabAbility3 != null) {
                tabCount = topTabAbility3.getTabCount();
            } else {
                tabCount = 0;
            }
            ITopTabAbility topTabAbility4 = EzHomePage.getTopTabAbility();
            if (topTabAbility4 != null) {
                tabPosition = topTabAbility4.getTabPosition("homepage_playlet_stream");
            } else {
                tabPosition = 0;
            }
            String strValueOf2 = String.valueOf(tabCount - tabPosition);
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            map.put("first_page", str2);
            map.put("entrance", "playlet_bottom_bar");
            map.put("sub_enter_method", "feed");
            map.put("enter_method", "feed");
            if (str != null) {
                str4 = str;
            }
            map.put("previous_page", str4);
            if (TextUtils.equals(str, "homepage_playlet_stream")) {
                map.put("rank_num", strValueOf2);
            }
        }
        if (TextUtils.equals(str, "general_search")) {
            if (!(context instanceof DetailActivity)) {
                if (SearchPlayletOptExperiment.INSTANCE.getConfig().getNeedContinuePlay()) {
                    map.put("session_id", "-2147483648");
                }
                map.put("enter_method_for_performance", "lynx_bar");
            } else {
                map.put("enter_method_for_performance", "video_detail_page_lynx_bar");
            }
        }
        String str6 = null;
        if (c1695010u6K != null) {
            seriesFlowVM = c1695010u6K.a;
        } else {
            seriesFlowVM = null;
        }
        if (seriesFlowVM != null) {
            if (c1695010u6K != null && (seriesFlowVM3 = c1695010u6K.a) != null) {
                strLl1 = seriesFlowVM3.Ll1();
            } else {
                strLl1 = null;
            }
            if (aweme != null) {
                seriesId = aweme.getSeriesId();
            } else {
                seriesId = null;
            }
            if (Intrinsics.areEqual(strLl1, seriesId)) {
                if (c1695010u6K != null && (seriesFlowVM2 = c1695010u6K.a) != null) {
                    lValueOf = Long.valueOf(seriesFlowVM2.Jl1());
                } else {
                    lValueOf = null;
                }
                map.put("pre_current_episode", String.valueOf(lValueOf));
            }
        }
        if (aweme != null && (grantByStrategyConfig = aweme.grantByStrategyConfig) != null && (str3 = grantByStrategyConfig.grantStrategyType) != null) {
            map.put("strategy_type", str3);
        }
        if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null) {
            str6 = seriesStructV2.extra;
        }
        JSONObject jSONObject = FormatExtensionKtKt.toJSONObject(map);
        if (!TextUtils.isEmpty(str6)) {
            try {
                String strOptString = new JSONObject(str6).optString("log_extra");
                if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                    JsonUtils.LIZ(jSONObject, new JSONObject(strOptString));
                }
                jSONObject.put("log_extra", strOptString);
                return jSONObject;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.uti.PlayletSchemeHelper", "gmerlexj", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return jSONObject;
    }

    public static String LIZ(Fragment fragment, String str, Aweme aweme, FeedParam feedParam, String str2) {
        C1695010u6K c1695010u6K;
        Context context;
        String str3;
        String groupId;
        String aid;
        String str4;
        String playletSchemaTransferParams;
        String playletSchemaBizParam;
        String str5;
        String string;
        String str6;
        String strLl1;
        String seriesId;
        String str7;
        String str8;
        SeriesFlowVM seriesFlowVM;
        SeriesStatsStruct seriesStatsStruct;
        SeriesStatsStruct seriesStatsStruct2;
        SeriesStructV2 seriesStructV2;
        ViewModelProvider viewModelProviderLIZ = C549080LYp.LIZ(fragment);
        if (viewModelProviderLIZ != null) {
            c1695010u6K = (C1695010u6K) viewModelProviderLIZ.get(C1695010u6K.class);
        } else {
            c1695010u6K = null;
        }
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("aweme").authority("playlet").appendQueryParameter("from", str);
        if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null) {
            str3 = seriesStructV2.seriesId;
        } else {
            str3 = null;
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("playlet_id", str3);
        if (aweme != null) {
            groupId = aweme.getGroupId();
        } else {
            groupId = null;
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("group_id", groupId);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("aid", aid).appendQueryParameter("from_bar_name", "playlet");
        String str9 = "feed";
        Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("enter_method", "feed").appendQueryParameter("is_feed_playlet", ProfileManager.VERSION);
        if (str == null) {
            str4 = "";
        } else {
            str4 = str;
        }
        Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("previous_page", str4);
        if (feedParam == null || (playletSchemaTransferParams = feedParam.getPlayletSchemaTransferParams()) == null) {
            playletSchemaTransferParams = "";
        }
        Uri.Builder builderAppendQueryParameter7 = builderAppendQueryParameter6.appendQueryParameter("transfer_params", playletSchemaTransferParams);
        if (feedParam == null || (playletSchemaBizParam = feedParam.getPlayletSchemaBizParam()) == null) {
            playletSchemaBizParam = "";
        }
        Uri.Builder builderAppendQueryParameter8 = builderAppendQueryParameter7.appendQueryParameter("biz_param", playletSchemaBizParam);
        MobTracker mobTracker = MobTracker.INSTANCE;
        if (str == null) {
            str5 = "";
        } else {
            str5 = str;
        }
        mobTracker.getClass();
        Map mapLJII = MobTracker.LJII(aweme, str5, true);
        if (mapLJII != null) {
            for (Map.Entry entry : mapLJII.entrySet()) {
                builderAppendQueryParameter8.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (aweme != null) {
            Long lValueOf = Long.valueOf(aweme.getSeriesCurrentEpisode());
            if (lValueOf != null) {
                builderAppendQueryParameter8.appendQueryParameter("from_order", String.valueOf(lValueOf.longValue()));
            }
            if (aweme != null) {
                SeriesStructV2 seriesStructV22 = aweme.seriesInfo;
                if (seriesStructV22 != null && (seriesStatsStruct2 = seriesStructV22.stats) != null) {
                    builderAppendQueryParameter8.appendQueryParameter("watched_episode", String.valueOf(seriesStatsStruct2.currentEpisode));
                }
                SeriesStructV2 seriesStructV23 = aweme.seriesInfo;
                if (seriesStructV23 != null && (seriesStatsStruct = seriesStructV23.stats) != null) {
                    builderAppendQueryParameter8.appendQueryParameter("total_episode", String.valueOf(seriesStatsStruct.totalEpisode));
                }
                SeriesStructV2 seriesStructV24 = aweme.seriesInfo;
                if (seriesStructV24 != null) {
                    builderAppendQueryParameter8.appendQueryParameter("total_duration", String.valueOf(seriesStructV24.getTotalDuration()));
                }
                String str10 = (String) MobTrackerChain.Companion.LJ(aweme, str).get("ce_content_pany_type");
                if (str10 == null) {
                    str10 = "";
                }
                builderAppendQueryParameter8.appendQueryParameter("ug_pendant_pany_type", str10);
                SeriesPlayDetailInfo seriesPlayDetailInfo = aweme.seriesPlayInfo;
                if (seriesPlayDetailInfo != null) {
                    builderAppendQueryParameter8.appendQueryParameter("series_aweme_index", String.valueOf(seriesPlayDetailInfo.seriesAwemeIndex));
                }
            }
        }
        Integer num = 1;
        num.intValue();
        if (!C1697760uAl.LIZIZ.LIZIZ(aweme) || (string = num.toString()) == null) {
            string = "";
        }
        builderAppendQueryParameter8.appendQueryParameter("hide_panel", string);
        if (c1695010u6K != null && c1695010u6K.a != null) {
            if (c1695010u6K != null && (seriesFlowVM = c1695010u6K.a) != null) {
                strLl1 = seriesFlowVM.Ll1();
            } else {
                strLl1 = null;
            }
            if (aweme != null) {
                seriesId = aweme.getSeriesId();
            } else {
                seriesId = null;
            }
            if (Intrinsics.areEqual(strLl1, seriesId)) {
                SeriesFlowVM seriesFlowVM2 = c1695010u6K.a;
                if (seriesFlowVM2 != null && (str8 = seriesFlowVM2.x) != null) {
                    builderAppendQueryParameter8.appendQueryParameter("recommend_info", str8);
                }
                SeriesFlowVM seriesFlowVM3 = c1695010u6K.a;
                if (seriesFlowVM3 != null && (str7 = seriesFlowVM3.y) != null) {
                    builderAppendQueryParameter8.appendQueryParameter("advertise_param", str7);
                }
                if (Intrinsics.areEqual(str, "homepage_hot")) {
                    SeriesFlowVM seriesFlowVM4 = c1695010u6K.a;
                    if (seriesFlowVM4 != null) {
                        builderAppendQueryParameter8.appendQueryParameter("pre_current_series_material_type", String.valueOf(seriesFlowVM4.G));
                    }
                    SeriesFlowVM seriesFlowVM5 = c1695010u6K.a;
                    if (seriesFlowVM5 != null) {
                        builderAppendQueryParameter8.appendQueryParameter("pre_current_series_aweme_index", String.valueOf(seriesFlowVM5.F));
                    }
                }
            }
        }
        builderAppendQueryParameter8.appendQueryParameter("track_params", LIZIZ(aweme));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZJ(context, str, aweme, c1695010u6K));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        builderAppendQueryParameter8.appendQueryParameter("log_extra", Uri.encode(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
        String string2 = builderAppendQueryParameter8.build().toString();
        if (str == null) {
            str6 = "";
        } else {
            str6 = str;
        }
        if (!TextUtils.equals(str, "homepage_playlet_stream") && !TextUtils.equals(str, "playlet_center_page_stream")) {
            str9 = null;
        }
        String strLJIL = C1697090u9g.LJIL(aweme, string2, str6, str2, str9, null);
        if (strLJIL == null) {
            return "";
        }
        return strLJIL;
    }
}
