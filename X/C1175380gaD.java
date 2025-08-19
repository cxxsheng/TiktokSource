package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.model.SearchConfig;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gaD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175380gaD {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static ECSearchParam LIZ(String param) {
        Object objCreateFailure;
        JSONObject jSONObject;
        String strOptString;
        Intrinsics.checkNotNullParameter(param, "param");
        ECSearchParam.Builder builder = new ECSearchParam.Builder();
        JSONObject jSONObject2 = new JSONObject(param);
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        String adId = ecommerceServiceLIZIZ != null ? ecommerceServiceLIZIZ.getAdId() : null;
        EcommerceService ecommerceServiceLIZIZ2 = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ2 != null) {
            ecommerceServiceLIZIZ2.setAdId(null);
        }
        Iterator<String> itKeys = jSONObject2.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next != null) {
                switch (next.hashCode()) {
                    case -2135058808:
                        if (next.equals("search_passthrough_params")) {
                            String strOptString2 = jSONObject2.optString(next);
                            if (strOptString2 == null) {
                                break;
                            } else {
                                builder.setPassThroughParams(strOptString2);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -2130235764:
                        if (next.equals("entrance_tab")) {
                            String strOptString3 = jSONObject2.optString(next);
                            if (strOptString3 == null) {
                                break;
                            } else {
                                builder.setEntranceTab(strOptString3);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -2051025175:
                        if (next.equals("show_keyboard")) {
                            String strOptString4 = jSONObject2.optString(next);
                            if (strOptString4 == null) {
                                break;
                            } else {
                                try {
                                    builder.setShowKeyboard(Integer.parseInt(strOptString4));
                                    break;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ab.ecs6", "pa", "java/lang/Exception", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(e, "saas_search_parse_schema");
                                    break;
                                }
                            }
                        } else {
                            continue;
                        }
                    case -2013051485:
                        if (next.equals("last_scene")) {
                            String strOptString5 = jSONObject2.optString(next);
                            if (strOptString5 == null) {
                                break;
                            } else {
                                builder.setLastScene(strOptString5);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1947702144:
                        if (next.equals("non_full_config")) {
                            String strOptString6 = jSONObject2.optString(next);
                            if (strOptString6 == null) {
                                break;
                            } else {
                                builder.setNonFullConfig(strOptString6);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1936786367:
                        if (next.equals("sug_hint")) {
                            String strOptString7 = jSONObject2.optString(next);
                            if (strOptString7 == null) {
                                break;
                            } else {
                                builder.setSugHint(strOptString7);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1901827785:
                        if (next.equals("show_content")) {
                            String strOptString8 = jSONObject2.optString(next);
                            if (strOptString8 == null) {
                                break;
                            } else {
                                builder.setShowContent(strOptString8);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1773577784:
                        if (next.equals("hide_sug")) {
                            String strOptString9 = jSONObject2.optString(next);
                            if (strOptString9 == null) {
                                break;
                            } else {
                                builder.setHideSug(Integer.parseInt(strOptString9));
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1696874790:
                        if (next.equals("trending_words_from")) {
                            String strOptString10 = jSONObject2.optString(next);
                            if (strOptString10 == null) {
                                break;
                            } else {
                                builder.setTrendingWordsFrom(strOptString10);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1572211365:
                        if (next.equals("need_send_close_extra")) {
                            String strOptString11 = jSONObject2.optString(next);
                            if (strOptString11 == null) {
                                break;
                            } else {
                                builder.setNeedSendCloseExtra(strOptString11);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1501985745:
                        if (next.equals("enter_from_method")) {
                            String strOptString12 = jSONObject2.optString(next);
                            if (strOptString12 == null) {
                                break;
                            } else {
                                builder.setEnterFromMethod(strOptString12);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1390435021:
                        if (next.equals("icon_text")) {
                            String strOptString13 = jSONObject2.optString(next);
                            if (strOptString13 == null) {
                                break;
                            } else {
                                builder.setHintIconText(strOptString13);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1330710590:
                        if (next.equals("enter_from_second")) {
                            String strOptString14 = jSONObject2.optString(next);
                            if (strOptString14 == null) {
                                break;
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(strOptString14);
                                sb.append("__mallpage_search");
                                builder.setEnterFromSecond(StringBuilderCache.release(sb));
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1298782681:
                        if (next.equals("keywordList")) {
                            String strOptString15 = jSONObject2.optString(next);
                            if (strOptString15 == null) {
                                break;
                            } else {
                                try {
                                    Type type = new TypeToken<List<? extends String>>() { // from class: X.088q
                                    }.getType();
                                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                                    List<String> list = (List) C898070Z4w.LIZ.fromJson(strOptString15, type);
                                    Intrinsics.checkNotNull(list);
                                    builder.setKeywordList(list);
                                    objCreateFailure = Unit.INSTANCE;
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ab.ecs6", "pa", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                Result.m1865boximpl(objCreateFailure);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1272274258:
                        if (next.equals("picture_url")) {
                            String strOptString16 = jSONObject2.optString(next);
                            if (strOptString16 == null) {
                                break;
                            } else {
                                builder.setPictureUrl(strOptString16);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1244335699:
                        if (next.equals("from_gid")) {
                            String strOptString17 = jSONObject2.optString(next);
                            if (strOptString17 == null) {
                                break;
                            } else {
                                builder.setFromGid(strOptString17);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1160605116:
                        if (next.equals("hide_keyboard")) {
                            String strOptString18 = jSONObject2.optString(next);
                            if (strOptString18 == null) {
                                break;
                            } else {
                                builder.setShowKeyboard(Integer.parseInt(strOptString18) ^ 1);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1147692044:
                        if (next.equals("address")) {
                            String strOptString19 = jSONObject2.optString(next);
                            if (strOptString19 == null) {
                                break;
                            } else {
                                builder.setEcomMarketAddress(strOptString19);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1101383022:
                        if (next.equals("need_send_close_message")) {
                            String strOptString20 = jSONObject2.optString(next);
                            if (strOptString20 == null) {
                                break;
                            } else {
                                builder.setNeedSendCloseMessage(Intrinsics.areEqual(ProfileManager.VERSION, strOptString20));
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1076964254:
                        if (next.equals("enter_group_id")) {
                            String strOptString21 = jSONObject2.optString(next);
                            if (strOptString21 == null) {
                                break;
                            } else {
                                builder.setEnterGroupId(strOptString21);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1046993439:
                        if (next.equals("sec_author_id")) {
                            String strOptString22 = jSONObject2.optString(next);
                            if (strOptString22 == null) {
                                break;
                            } else {
                                builder.setSecAuthorId(strOptString22);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -992137736:
                        if (!next.equals("should_shield_commodity_toolbar_function")) {
                            break;
                        } else {
                            break;
                        }
                    case -934964668:
                        if (next.equals(MiPushCommandMessage.KEY_REASON)) {
                            String strOptString23 = jSONObject2.optString(next);
                            if (strOptString23 == null) {
                                break;
                            } else {
                                builder.setReason(strOptString23);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -818786127:
                        if (next.equals("enter_from")) {
                            String strOptString24 = jSONObject2.optString(next);
                            if (strOptString24 == null) {
                                break;
                            } else {
                                builder.setEnterFrom(strOptString24);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -814408215:
                        if (next.equals("keyword")) {
                            String strOptString25 = jSONObject2.optString(next);
                            if (strOptString25 == null) {
                                break;
                            } else {
                                builder.setKeyword(strOptString25);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -763807553:
                        if (next.equals("tag_type")) {
                            String strOptString26 = jSONObject2.optString(next);
                            if (strOptString26 == null) {
                                break;
                            } else {
                                builder.setHintIconTagType(strOptString26);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -685906904:
                        if (next.equals("enter_method")) {
                            String strOptString27 = jSONObject2.optString(next);
                            if (strOptString27 == null) {
                                break;
                            } else {
                                builder.setEnterMethod(strOptString27);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -657183940:
                        if (next.equals("should_keep_one_commodity_tab")) {
                            String strOptString28 = jSONObject2.optString(next);
                            if (strOptString28 == null) {
                                break;
                            } else {
                                builder.setShouldKeepOneCommodityTab(Integer.valueOf(Integer.parseInt(strOptString28)));
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -539642911:
                        if (next.equals("search_from")) {
                            String strOptString29 = jSONObject2.optString(next);
                            if (strOptString29 == null) {
                                break;
                            } else {
                                builder.setSearchFrom(strOptString29);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -329995663:
                        if (next.equals("words_source")) {
                            String strOptString30 = jSONObject2.optString(next);
                            if (strOptString30 == null) {
                                break;
                            } else {
                                builder.setWordSource(strOptString30);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -297525420:
                        if (next.equals("is_search_button")) {
                            String strOptString31 = jSONObject2.optString(next);
                            if (strOptString31 == null) {
                                break;
                            } else {
                                try {
                                    builder.setSearchButton(Integer.parseInt(strOptString31));
                                    break;
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com.ab.ecs6", "pa", "java/lang/Exception", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(e2, "saas_search_parse_schema");
                                    break;
                                }
                            }
                        } else {
                            continue;
                        }
                    case -266558761:
                        if (next.equals("previous_page")) {
                            String strOptString32 = jSONObject2.optString(next);
                            if (strOptString32 == null) {
                                break;
                            } else {
                                builder.setPreviousPage(strOptString32);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -196353205:
                        if (next.equals("show_sug_page")) {
                            String strOptString33 = jSONObject2.optString(next);
                            if (strOptString33 == null) {
                                break;
                            } else {
                                builder.setShowSugPage(Intrinsics.areEqual(ProfileManager.VERSION, strOptString33));
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -190092677:
                        if (next.equals("base_keyword")) {
                            String strOptString34 = jSONObject2.optString(next);
                            if (strOptString34 == null) {
                                break;
                            } else {
                                builder.setBaseKeyword(strOptString34);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -46719451:
                        if (next.equals("mall_extra")) {
                            String strOptString35 = jSONObject2.optString(next);
                            if (strOptString35 == null) {
                                break;
                            } else {
                                builder.setMallExtra(strOptString35);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 3575610:
                        if (next.equals("type")) {
                            String strOptString36 = jSONObject2.optString(next);
                            if (strOptString36 == null) {
                                break;
                            } else {
                                builder.setTargetTabName(strOptString36);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 64698861:
                        if (next.equals("middleInfoExtra")) {
                            String strOptString37 = jSONObject2.optString(next);
                            if (strOptString37 == null) {
                                break;
                            } else {
                                builder.setMiddlePageParams(strOptString37);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 86846870:
                        if (next.equals("sug_extra")) {
                            String strOptString38 = jSONObject2.optString(next);
                            if (strOptString38 == null) {
                                break;
                            } else {
                                builder.setSugExtra(strOptString38);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 96965648:
                        if (next.equals(MiPushMessage.KEY_EXTRA)) {
                            String strOptString39 = jSONObject2.optString(next);
                            if (strOptString39 != null) {
                                if (adId != null) {
                                    try {
                                        if (adId.length() != 0 && strOptString39.length() > 0 && (strOptString = (jSONObject = new JSONObject(strOptString39)).optString("log_info")) != null && strOptString.length() != 0) {
                                            JSONObject jSONObject3 = new JSONObject(strOptString);
                                            jSONObject3.putOpt("ecom_search_ad_id", adId);
                                            jSONObject.putOpt("log_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                            strOptString39 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                        }
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.com.ab.ecs6", "pa", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                                builder.setExtra(strOptString39);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 139937063:
                        if (next.equals("tag_icon_trans")) {
                            String strOptString40 = jSONObject2.optString(next);
                            if (strOptString40 == null) {
                                break;
                            } else {
                                builder.setSearchHintIcon(strOptString40);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 166131389:
                        if (next.equals("group_result_id")) {
                            String strOptString41 = jSONObject2.optString(next);
                            if (strOptString41 == null) {
                                break;
                            } else {
                                builder.setGroupResultId(strOptString41);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 191213151:
                        if (next.equals("search_entrance_style")) {
                            String strOptString42 = jSONObject2.optString(next);
                            if (strOptString42 == null) {
                                break;
                            } else {
                                builder.setSearchEntranceStyle(strOptString42);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 248581099:
                        if (next.equals("search_hint_word")) {
                            String strOptString43 = jSONObject2.optString(next);
                            if (strOptString43 == null) {
                                break;
                            } else {
                                builder.setSearchHint(strOptString43);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 271909869:
                        if (!next.equals("should_hide_toolbar_function")) {
                            break;
                        } else {
                            break;
                        }
                    case 463013978:
                        if (next.equals("search_style")) {
                            String strOptString44 = jSONObject2.optString(next);
                            if (strOptString44 == null) {
                                break;
                            } else {
                                builder.setSearchStyle(strOptString44);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 495151089:
                        if (next.equals("source_btm_token")) {
                            String strOptString45 = jSONObject2.optString(next);
                            if (strOptString45 == null) {
                                break;
                            } else {
                                builder.setSourceBtmToken(strOptString45);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 499389714:
                        if (next.equals("gd_label")) {
                            String strOptString46 = jSONObject2.optString(next);
                            if (strOptString46 == null) {
                                break;
                            } else {
                                builder.setGdLabel(strOptString46);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 506361563:
                        if (next.equals("group_id")) {
                            String strOptString47 = jSONObject2.optString(next);
                            if (strOptString47 == null) {
                                break;
                            } else {
                                builder.setGroupId(strOptString47);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 532906889:
                        if (next.equals("pendant_params")) {
                            String strOptString48 = jSONObject2.optString(next);
                            if (strOptString48 == null) {
                                break;
                            } else {
                                try {
                                    builder.setPendantParams((Map) GsonUtil.getGson().fromJson(strOptString48, (Type) Map.class));
                                    break;
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.com.ab.ecs6", "pa", "java/lang/Exception", ProfileManager.VERSION);
                                    e3.toString();
                                    break;
                                }
                            }
                        } else {
                            continue;
                        }
                    case 700130234:
                        if (next.equals("extraLogParams")) {
                            String strOptString49 = jSONObject2.optString(next);
                            if (strOptString49 == null) {
                                break;
                            } else {
                                try {
                                    String strOptString50 = new JSONObject(strOptString49).optString("word_reason");
                                    if (strOptString50 == null) {
                                        strOptString50 = "";
                                    }
                                    builder.setWordReason(strOptString50);
                                    break;
                                } catch (Exception e4) {
                                    CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sea.com.ab.ecs6", "pa", "java/lang/Exception", ProfileManager.VERSION);
                                    break;
                                }
                            }
                        } else {
                            continue;
                        }
                    case 858923796:
                        if (next.equals("trans_event_extra")) {
                            String strOptString51 = jSONObject2.optString(next);
                            if (strOptString51 == null) {
                                break;
                            } else {
                                builder.setTransEventExtra(strOptString51);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 883692091:
                        if (next.equals("page_name")) {
                            String strOptString52 = jSONObject2.optString(next);
                            if (strOptString52 == null) {
                                break;
                            } else {
                                builder.setPageName(strOptString52);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 883893994:
                        if (next.equals("page_type")) {
                            String strOptString53 = jSONObject2.optString(next);
                            if (strOptString53 == null) {
                                break;
                            } else {
                                builder.setPageType(Integer.parseInt(strOptString53));
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 894001516:
                        if (next.equals("search_channel")) {
                            String strOptString54 = jSONObject2.optString(next);
                            if (strOptString54 == null) {
                                break;
                            } else {
                                builder.setSearchChannel(strOptString54);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 955996655:
                        if (next.equals("search_hint_word_id")) {
                            String strOptString55 = jSONObject2.optString(next);
                            if (strOptString55 == null) {
                                break;
                            } else {
                                builder.setSearchHintWordId(strOptString55);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1005514169:
                        if (next.equals("search_config")) {
                            String strOptString56 = jSONObject2.optString(next);
                            if (strOptString56 == null) {
                                break;
                            } else {
                                try {
                                    builder.setSearchConfig((SearchConfig) GsonUtil.fromJson(strOptString56, SearchConfig.class));
                                    break;
                                } catch (Exception e5) {
                                    CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.sea.com.ab.ecs6", "pa", "java/lang/Exception", ProfileManager.VERSION);
                                    break;
                                }
                            }
                        } else {
                            continue;
                        }
                    case 1018731210:
                        if (next.equals("search_hint_word_log_id")) {
                            String strOptString57 = jSONObject2.optString(next);
                            if (strOptString57 == null) {
                                break;
                            } else {
                                builder.setSearchHintWordLogId(strOptString57);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1216475079:
                        if (next.equals("client_engine_extra")) {
                            String strOptString58 = jSONObject2.optString(next);
                            if (strOptString58 == null) {
                                break;
                            } else {
                                builder.setClientEngineExtra(strOptString58);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1379892991:
                        if (next.equals("room_id")) {
                            String strOptString59 = jSONObject2.optString(next);
                            if (strOptString59 == null) {
                                break;
                            } else {
                                builder.setRoomId(strOptString59);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1416723757:
                        if (next.equals("video_ph_word")) {
                            String strOptString60 = jSONObject2.optString(next);
                            if (strOptString60 == null) {
                                break;
                            } else {
                                builder.setVideoPhWord(strOptString60);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1463800466:
                        if (next.equals("search_source")) {
                            String strOptString61 = jSONObject2.optString(next);
                            if (strOptString61 == null) {
                                break;
                            } else {
                                builder.setSearchSource(strOptString61);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1475600463:
                        if (next.equals("author_id")) {
                            String strOptString62 = jSONObject2.optString(next);
                            if (strOptString62 == null) {
                                break;
                            } else {
                                builder.setAuthorId(strOptString62);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1477847209:
                        if (next.equals("common_search_params")) {
                            String strOptString63 = jSONObject2.optString(next);
                            if (strOptString63 == null) {
                                break;
                            } else {
                                builder.setCommonSearchInfo(strOptString63);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1610110710:
                        if (next.equals("mob_params_extra")) {
                            String strOptString64 = jSONObject2.optString(next);
                            if (strOptString64 != null) {
                                if (adId != null) {
                                    try {
                                        if (adId.length() != 0 && strOptString64.length() > 0) {
                                            JSONObject jSONObject4 = new JSONObject(strOptString64);
                                            jSONObject4.putOpt("ecom_search_ad_id", adId);
                                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
                                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                                            strOptString64 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
                                        }
                                    } catch (Throwable th3) {
                                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.sea.com.ab.ecs6", "pa", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                                builder.setMobParamsExtra(strOptString64);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            continue;
                        }
                        break;
                    case 1614915556:
                        if (next.equals("display_hint")) {
                            String strOptString65 = jSONObject2.optString(next);
                            if (strOptString65 == null) {
                                break;
                            } else {
                                builder.setDisplayHint(strOptString65);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1631163343:
                        if (next.equals("pass_through_marketing_info")) {
                            String strOptString66 = jSONObject2.optString(next);
                            if (strOptString66 == null) {
                                break;
                            } else {
                                builder.setPassThroughMarketingInfo(strOptString66);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1642811807:
                        if (next.equals("is_hit_ab_page_animation_crowd")) {
                            String strOptString67 = jSONObject2.optString(next);
                            if (strOptString67 == null) {
                                break;
                            } else {
                                builder.setHitABPageAnimationCrowd(Intrinsics.areEqual(strOptString67, "true"));
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1736160442:
                        if (next.equals("show_content_gid")) {
                            String strOptString68 = jSONObject2.optString(next);
                            if (strOptString68 == null) {
                                break;
                            } else {
                                builder.setShowContentGid(strOptString68);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1781166887:
                        if (next.equals("recommend_reason")) {
                            String strOptString69 = jSONObject2.optString(next);
                            if (strOptString69 == null) {
                                break;
                            } else {
                                builder.setHintIconRecommendReason(strOptString69);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1781191808:
                        if (next.equals("video_ph_word_info")) {
                            String strOptString70 = jSONObject2.optString(next);
                            if (strOptString70 == null) {
                                break;
                            } else {
                                builder.setVideoPhWordInfo(strOptString70);
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 1786457275:
                        if (next.equals("needBack2Origin")) {
                            String strOptString71 = jSONObject2.optString(next);
                            if (strOptString71 == null) {
                                break;
                            } else {
                                builder.setNeedBack2Origin(Intrinsics.areEqual(ProfileManager.VERSION, strOptString71));
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 2020047791:
                        if (next.equals("float_screen")) {
                            String strOptString72 = jSONObject2.optString(next);
                            if (strOptString72 == null) {
                                break;
                            } else {
                                try {
                                    builder.setFloatScreen(Float.parseFloat(strOptString72));
                                    break;
                                } catch (Exception e6) {
                                    CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.sea.com.ab.ecs6", "pa", "java/lang/Exception", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(e6, "saas_search_parse_schema");
                                    break;
                                }
                            }
                        } else {
                            continue;
                        }
                    case 2041397228:
                        if (next.equals("hide_keyword")) {
                            String strOptString73 = jSONObject2.optString(next);
                            if (strOptString73 == null) {
                                break;
                            } else {
                                builder.setHideKeyboard(Integer.parseInt(strOptString73));
                                break;
                            }
                        } else {
                            continue;
                        }
                    case 2097110929:
                        if (next.equals("ecom_scene_id")) {
                            String strOptString74 = jSONObject2.optString(next);
                            if (strOptString74 == null) {
                                break;
                            } else {
                                builder.setEcomSceneId(strOptString74);
                                break;
                            }
                        } else {
                            continue;
                        }
                }
                String strOptString75 = jSONObject2.optString(next);
                if (strOptString75 != null) {
                    builder.setShouldHideToolbarFunction(Integer.parseInt(strOptString75));
                }
            }
        }
        return builder.build();
    }
}
