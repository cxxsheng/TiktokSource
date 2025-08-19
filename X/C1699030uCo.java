package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.router.SmartRoute;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdAppendLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOpt;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOptConfigExp;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayDiskCacheExp;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayTimeMobExp;
import com.ss.android.ugc.aweme.continueplay.OptAllSceneStrategy;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import com.ss.android.ugc.aweme.mix.MixEventExportExtensionKt;
import com.ss.android.ugc.aweme.mix.model.MixPageConfig;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.refactor.extension.CompilationInnerComponentExtension;
import com.ss.android.ugc.aweme.mix.refactor.extension.CompilationInnerMobExtension;
import com.ss.android.ugc.aweme.mix.refactor.extension.CompilationInnerOfflineDataExtension;
import com.ss.android.ugc.aweme.mix.refactor.extension.CompilationInnerUIExtension;
import com.ss.android.ugc.aweme.mix.refactor.inner.CompilationInnerActivity;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0uCo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699030uCo {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v0, types: [com.ss.android.ugc.aweme.commercialize.log.IAdLogService] */
    /* JADX WARN: Type inference failed for: r30v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r33v0, types: [java.lang.Object, java.util.Map, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r3v61, types: [com.ss.android.ugc.aweme.profile.model.User] */
    /* JADX WARN: Type inference failed for: r3v67 */
    /* JADX WARN: Type inference failed for: r3v68 */
    /* JADX WARN: Type inference failed for: r3v69 */
    public static final void LIZ(Context context, final MixVideoParam mixVideoParam, Aweme aweme, List<? extends Aweme> list, MixPageConfig mixPageConfig, Map<String, String> logExtra) {
        String mixId;
        String str;
        String strOptString;
        Integer numValueOf;
        String string;
        String string2;
        MixStruct mixStruct;
        MixStruct mixInfo;
        String strOptString2;
        String aid;
        int i;
        HashMap<String, String> map;
        String searchId;
        MixVideoParam mixParam;
        MixStruct mixInfo2;
        String str2;
        Aweme fromAweme;
        Object objValueOf;
        MixStatisStruct mixStatisStruct;
        Integer numValueOf2;
        Long lValueOf;
        MixStatisStruct mixStatisStruct2;
        User user;
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        if (context != null && (mixId = mixVideoParam.getMixId()) != null && mixId.length() > 0) {
            MixStruct mixInfo3 = mixVideoParam.getMixInfo();
            if (mixInfo3 == null) {
                if (aweme != null) {
                    mixInfo3 = aweme.getMixInfo();
                } else {
                    mixInfo3 = null;
                }
            }
            if (Intrinsics.areEqual(mixVideoParam.getPreviousPage(), "general_search")) {
                logExtra.put("search_result_id", mixVideoParam.getSearchResultId());
                logExtra.put("search_id", mixVideoParam.getSearchId());
                logExtra.put("list_item_id", mixVideoParam.getAid());
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("search_result_id", mixVideoParam.getSearchResultId());
                jSONObject.put("search_id", mixVideoParam.getSearchId());
                jSONObject.put("list_item_id", mixVideoParam.getAid());
                logExtra.put("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                logExtra.put("dcm", mixVideoParam.logExtraMap.get("dcm"));
                logExtra.put("btm", mixVideoParam.logExtraMap.get("btm"));
            }
            HashMap<String, String> logExtraMap = mixVideoParam.logExtraMap;
            Intrinsics.checkNotNullExpressionValue(logExtraMap, "logExtraMap");
            logExtraMap.put("origin_compilation_entrance", mixVideoParam.originCompilationEntrance);
            String str3 = (String) logExtra.get("log_extra");
            if (str3 == null || str3.length() == 0) {
                AhaUtil.Companion.getClass();
                Json json = Json.INSTANCE;
                MixStruct mixInfo4 = mixVideoParam.getMixInfo();
                if (mixInfo4 != null) {
                    str = mixInfo4.extra;
                } else {
                    str = null;
                }
                JSONObject jSONObjectString2JSONObject = json.string2JSONObject(str);
                if (jSONObjectString2JSONObject != null) {
                    strOptString = jSONObjectString2JSONObject.optString("log_extra");
                } else {
                    strOptString = null;
                }
                logExtra.put("log_extra", strOptString);
            }
            logExtra.put("if_hint", String.valueOf(mixVideoParam.getIfHint()));
            HashMap<String, String> logExtraMap2 = mixVideoParam.logExtraMap;
            Intrinsics.checkNotNullExpressionValue(logExtraMap2, "logExtraMap");
            logExtra.putAll(logExtraMap2);
            String strLIZIZ = C1699130uCy.LIZIZ(mixInfo3);
            String previousPage = mixVideoParam.getPreviousPage();
            String str4 = mixVideoParam.enterMethod;
            String aid2 = mixVideoParam.getAid();
            if (aid2 == null) {
                if (aweme != null) {
                    aid2 = aweme.getAid();
                } else {
                    aid2 = null;
                }
            }
            String userId = mixVideoParam.getUserId();
            if (userId == null && (mixInfo3 == null || (user = mixInfo3.author) == null || (userId = user.getUid()) == null)) {
                if (aweme != null) {
                    userId = aweme.getAuthorUid();
                } else {
                    userId = null;
                }
            }
            if (mixInfo3 != null) {
                numValueOf = Integer.valueOf(mixInfo3.mixType);
            } else {
                numValueOf = null;
            }
            Long lValueOf2 = Long.valueOf(mixVideoParam.enterEpisode);
            String str5 = mixVideoParam.preMixId;
            String str6 = mixVideoParam.compilationEnterMethod;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Pair[] pairArr = new Pair[10];
            pairArr[0] = TuplesKt.to("enter_from", strLIZIZ);
            pairArr[1] = TuplesKt.to("compilation_id", mixId);
            pairArr[2] = TuplesKt.to("group_id", aid2);
            pairArr[3] = TuplesKt.to("author_id", userId);
            pairArr[4] = TuplesKt.to("previous_page", previousPage);
            pairArr[5] = TuplesKt.to("enter_method", str4);
            if (numValueOf != null) {
                string = numValueOf.toString();
            } else {
                string = null;
            }
            pairArr[6] = TuplesKt.to("mix_type", string);
            if (lValueOf2 != null) {
                string2 = lValueOf2.toString();
            } else {
                string2 = null;
            }
            pairArr[7] = TuplesKt.to("compilation_order", string2);
            pairArr[8] = TuplesKt.to("pre_compilation_id", str5);
            pairArr[9] = TuplesKt.to("compilation_enter_method", str6);
            eventMapBuilderNewBuilder.appendParam(MapsKt__MapsKt.hashMapOf(pairArr));
            if (aweme != null) {
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                mixStruct = null;
                MixEventExportExtensionKt.LIZ(eventMapBuilderNewBuilder, aweme, null, 2);
                eventMapBuilderNewBuilder.appendParam("impr_type", C16EO.LJIIJ(aweme));
                C1028470clG.LIZ(eventMapBuilderNewBuilder, aweme, "enter_compilation_play", previousPage, true);
                eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
                MixStruct mixInfo5 = aweme.getMixInfo();
                if (mixInfo5 != null) {
                    numValueOf2 = Integer.valueOf(mixInfo5.mixPicType);
                } else {
                    numValueOf2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("mix_pic_type", C1699330uDI.LIZ(numValueOf2));
                MixStruct mixInfo6 = aweme.getMixInfo();
                if (mixInfo6 != null && (mixStatisStruct2 = mixInfo6.statis) != null) {
                    lValueOf = Long.valueOf(mixStatisStruct2.currentEpisode);
                } else {
                    lValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("compilation_order", lValueOf);
            } else {
                mixStruct = null;
            }
            String str7 = "";
            if (aweme != null && (fromAweme = aweme.getFromAweme()) != null) {
                String aid3 = fromAweme.getAid();
                if (aid3 == null) {
                    aid3 = "";
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid3);
                MixStruct mixInfo7 = fromAweme.getMixInfo();
                if (mixInfo7 == null || (mixStatisStruct = mixInfo7.statis) == null) {
                    objValueOf = "";
                } else {
                    objValueOf = Long.valueOf(mixStatisStruct.currentEpisode);
                }
                eventMapBuilderNewBuilder.appendParam("compilation_order", objValueOf);
            }
            String str8 = "0";
            if (aweme != null && (mixInfo2 = aweme.getMixInfo()) != null) {
                if (C1694890u68.LIZJ(mixInfo2)) {
                    eventMapBuilderNewBuilder.appendParam("mix_id", mixInfo2.mixId);
                    eventMapBuilderNewBuilder.appendParam("mix_category", "compilation");
                    eventMapBuilderNewBuilder.appendParam("mix_name", mixInfo2.mixName);
                    eventMapBuilderNewBuilder.appendParam("payment_status", aweme.getSeriesPaidStatus());
                }
                if (!C1699130uCy.LJFF(mixInfo2)) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                eventMapBuilderNewBuilder.appendParam("is_contain_vipvideo", str2);
            }
            for (Map.Entry entry : logExtra.entrySet()) {
                if (entry.getValue() != null) {
                    eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
                    if (TextUtils.equals((CharSequence) entry.getKey(), "log_extra")) {
                        IAdAppendLogService iAdAppendLogServiceLJIIIIZZ = AdAppendLogUtils.LJIIIIZZ();
                        AhaUtil.Companion.getClass();
                        JSONObject jSONObjectString2JSONObject2 = Json.INSTANCE.string2JSONObject(String.valueOf(entry.getValue()));
                        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                        iAdAppendLogServiceLJIIIIZZ.LJ(eventMapBuilderNewBuilder, jSONObjectString2JSONObject2);
                    }
                }
            }
            if (aweme != null) {
                mixInfo = aweme.getMixInfo();
            } else {
                mixInfo = mixStruct;
            }
            eventMapBuilderNewBuilder.appendParam("is_playlet_compilation", C1699130uCy.LJIJ(mixInfo) ? 1 : 0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_compilation_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.ext.MixEventExtensionKt", "com.ss.android.ugc.aweme.mix.ext.MixEventExtensionKt", "enterCompilationPlayEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", ProfileManager.VERSION);
            AhaUtil.Companion.getClass();
            JSONObject jSONObjectString2JSONObject3 = Json.INSTANCE.string2JSONObject(String.valueOf(logExtra.get("log_extra")));
            ?? LJI = AdLogService.LJI();
            if (jSONObjectString2JSONObject3 == null || (strOptString2 = jSONObjectString2JSONObject3.optString("creative_id")) == null) {
                strOptString2 = "";
            }
            C19818112Zc c19818112ZcLIZ = LJI.LIZ("playlet", "enter_playlet_page", strOptString2, String.valueOf(jSONObjectString2JSONObject3), "", mixStruct);
            c19818112ZcLIZ.LIZJ(String.valueOf(System.currentTimeMillis()), "timestamp");
            c19818112ZcLIZ.LIZJ("compilation", "page");
            c19818112ZcLIZ.LJIIIZ();
            String jSONString = FormatExtensionKtKt.toJSONString(logExtra);
            Bundle bundle = new Bundle();
            bundle.putString("mix_param_to_feed_param_extra", jSONString);
            mixVideoParam.extra = bundle;
            CompilationPageParam compilationPageParam = new CompilationPageParam();
            compilationPageParam.setMixParam(mixVideoParam);
            compilationPageParam.setEventType(C1699130uCy.LIZIZ(mixVideoParam.getMixInfo()));
            if (mixVideoParam.getMixInfo().author == null && (mixParam = compilationPageParam.getMixParam()) != null) {
                MixStruct mixInfo8 = mixParam.getMixInfo();
                ?? author = mixStruct;
                if (mixInfo8 != null) {
                    if (list != null) {
                        Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                        author = mixStruct;
                        if (aweme2 != null) {
                            author = aweme2.getAuthor();
                        }
                    }
                    mixInfo8.author = author;
                }
            }
            if (mixVideoParam.isFeedMixBar()) {
                compilationPageParam.setEnterBarFrom(BottomBarName.COMPILATION_DETAIL.getNameValue());
            }
            if (mixVideoParam.compensateVideoPlayEvent) {
                if (C1699130uCy.LJIJJ(mixVideoParam.getMixInfo())) {
                    String searchId2 = mixVideoParam.getSearchId();
                    if (searchId2 != null && searchId2.length() != 0) {
                        searchId = mixVideoParam.getSearchId();
                    } else {
                        searchId = C1IUN.LIZJ.getSearchId("");
                    }
                    Aweme awemeById = AwemeService.LJIJI().getAwemeById(mixVideoParam.getAid());
                    if (awemeById != null) {
                        VideoPlayEvent videoPlayEvent = new VideoPlayEvent();
                        videoPlayEvent.LJJJJJ(awemeById);
                        videoPlayEvent.LJLJJI = mixVideoParam.feedAid;
                        videoPlayEvent.LJLIIIL = mixVideoParam.feedAuthorId;
                        videoPlayEvent.LIZJ = C1699130uCy.LIZIZ(mixVideoParam.getMixInfo());
                        videoPlayEvent.LJJLIIIJJIZ = mixVideoParam.getPreviousPage();
                        videoPlayEvent.LJL = "default";
                        String str9 = mixVideoParam.compilationEnterMethod;
                        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                        videoPlayEvent.LJ("compilation_enter_method", str9, c8398039t);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("pipeline_version", ProfileManager.VERSION);
                        jSONObject2.put("search_id", searchId);
                        jSONObject2.put("search_result_id", mixVideoParam.getAid());
                        jSONObject2.put("search_special_video", ProfileManager.VERSION);
                        jSONObject2.put("list_item_id", mixVideoParam.getAid());
                        videoPlayEvent.LJ("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), c8398039t);
                        C1699000uCl.LIZ(videoPlayEvent);
                        MixStruct mixInfo9 = awemeById.getMixInfo();
                        if (mixInfo9 != null) {
                            if (C1699130uCy.LJIJ(mixInfo9)) {
                                str8 = ProfileManager.VERSION;
                            }
                            videoPlayEvent.LIZLLL("is_playlet_compilation", str8);
                        }
                        videoPlayEvent.post();
                    }
                } else {
                    final Aweme awemeById2 = AwemeService.LJIJI().getAwemeById(mixVideoParam.getAid());
                    final long currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
                    if (awemeById2 != null) {
                        Task.callInBackground(new Callable() { // from class: X.0uCf
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                int i2;
                                String str10;
                                String gameContentCollectionId;
                                PlayProgressStruct playProgressStruct;
                                String string3;
                                String str11;
                                MixStruct mixInfo10;
                                VideoPlayEvent videoPlayEvent2 = new VideoPlayEvent();
                                videoPlayEvent2.LJJJJJ(awemeById2);
                                MixVideoParam mixVideoParam2 = mixVideoParam;
                                videoPlayEvent2.LJLJJI = mixVideoParam2.feedAid;
                                videoPlayEvent2.LJLIIIL = mixVideoParam2.feedAuthorId;
                                videoPlayEvent2.LIZJ = C1699130uCy.LIZIZ(mixVideoParam2.getMixInfo());
                                MixVideoParam mixVideoParam3 = mixVideoParam;
                                videoPlayEvent2.LJJLJ = mixVideoParam3.enterMethod;
                                videoPlayEvent2.LJJLIIIJJIZ = mixVideoParam3.getPreviousPage();
                                videoPlayEvent2.LJL = "default";
                                MixVideoParam mixVideoParam4 = mixVideoParam;
                                String string4 = null;
                                if (mixVideoParam4 != null && (mixInfo10 = mixVideoParam4.getMixInfo()) != null) {
                                    i2 = mixInfo10.mixPicType;
                                } else {
                                    i2 = -1;
                                }
                                String str12 = "";
                                if (i2 != 0) {
                                    if (i2 != 1) {
                                        if (i2 != 2) {
                                            str10 = "";
                                        } else {
                                            str10 = "picture";
                                        }
                                    } else {
                                        str10 = "video_pic_mix";
                                    }
                                } else {
                                    str10 = UGCMonitor.TYPE_VIDEO;
                                }
                                C8398039t c8398039t2 = InterfaceC1992507kW.LIZ;
                                videoPlayEvent2.LJ("mix_pic_type", str10, c8398039t2);
                                videoPlayEvent2.LJ("compilation_enter_method", mixVideoParam.compilationEnterMethod, c8398039t2);
                                videoPlayEvent2.LJ("playlist_id", awemeById2.getMixId(), c8398039t2);
                                videoPlayEvent2.LJ("log_pb", C1972707hK.LIZ.LIZIZ(awemeById2.getRequestId()), c8398039t2);
                                MixStruct mixInfo11 = awemeById2.getMixInfo();
                                if (mixInfo11 != null) {
                                    gameContentCollectionId = mixInfo11.getGameContentCollectionId();
                                } else {
                                    gameContentCollectionId = null;
                                }
                                videoPlayEvent2.LJ("game_content_collection_id", gameContentCollectionId, c8398039t2);
                                Aweme aweme3 = awemeById2;
                                MixVideoParam mixVideoParam5 = mixVideoParam;
                                long j = currentPosition;
                                Aweme aweme4 = awemeById2;
                                MixStruct mixInfo12 = aweme3.getMixInfo();
                                if (mixInfo12 != null) {
                                    if (C1694890u68.LIZJ(mixInfo12)) {
                                        videoPlayEvent2.LIZLLL("mix_id", aweme3.getMixId());
                                        videoPlayEvent2.LIZLLL("mix_category", "compilation");
                                        videoPlayEvent2.LIZLLL("mix_name", mixInfo12.mixName);
                                        videoPlayEvent2.LIZLLL("payment_status", String.valueOf(aweme3.getSeriesPaidStatus()));
                                    }
                                    boolean zLJFF = C1699130uCy.LJFF(mixInfo12);
                                    String str13 = ProfileManager.VERSION;
                                    if (!zLJFF) {
                                        str11 = "0";
                                    } else {
                                        str11 = ProfileManager.VERSION;
                                    }
                                    videoPlayEvent2.LIZLLL("is_contain_vipvideo", str11);
                                    videoPlayEvent2.LIZLLL("resume_episode", String.valueOf(mixInfo12.watchedEpisode));
                                    if (!C1699130uCy.LJIJ(mixInfo12)) {
                                        str13 = "0";
                                    }
                                    videoPlayEvent2.LIZLLL("is_playlet_compilation", str13);
                                }
                                String trackParamsExtra = mixVideoParam5.getTrackParamsExtra();
                                if (trackParamsExtra != null) {
                                    AhaUtil.Companion.getClass();
                                    JSONObject jSONObjectString2JSONObject4 = Json.INSTANCE.string2JSONObject(trackParamsExtra);
                                    if (jSONObjectString2JSONObject4 != null) {
                                        videoPlayEvent2.LIZLLL("play_video_type", jSONObjectString2JSONObject4.optString("play_video_type"));
                                        videoPlayEvent2.LIZLLL("feed_group_id", jSONObjectString2JSONObject4.optString("feed_group_id"));
                                    }
                                }
                                videoPlayEvent2.appendExtraParams(mixVideoParam5.logExtraMap);
                                videoPlayEvent2.LIZLLL("search_id", mixVideoParam5.getSearchId());
                                videoPlayEvent2.LIZLLL("search_result_id", mixVideoParam5.getSearchResultId());
                                videoPlayEvent2.LIZLLL("pre_compilation_id", mixVideoParam5.preMixId);
                                if (ContinuePlayTimeMobExp.LIZ()) {
                                    videoPlayEvent2.LIZLLL("start_moment", String.valueOf(j));
                                    if (aweme4 != null && (playProgressStruct = aweme4.playProgress) != null && (string3 = Long.valueOf(playProgressStruct.playProgress).toString()) != null) {
                                        str12 = string3;
                                    }
                                    videoPlayEvent2.LIZLLL("server_progress_moment", str12);
                                    if (ContinuePlayConditionOpt.LIZ()) {
                                        OptAllSceneStrategy.LIZ.getClass();
                                        if (OptAllSceneStrategy.LIZ(aweme4)) {
                                            videoPlayEvent2.LIZLLL("relay_strategy", String.valueOf(ContinuePlayConditionOptConfigExp.LIZ().LIZJ));
                                            videoPlayEvent2.LIZLLL("relay_local_record", String.valueOf(ContinuePlayDiskCacheExp.LIZIZ().LIZ()));
                                        }
                                    }
                                }
                                if (Intrinsics.areEqual(mixVideoParam5.compilationPageType, "compilation_immersion_page")) {
                                    AhaUtil.Companion.getClass();
                                    Json json2 = Json.INSTANCE;
                                    Bundle bundle2 = mixVideoParam5.extra;
                                    if (bundle2 != null) {
                                        string4 = bundle2.getString("mix_param_to_feed_param_extra");
                                    }
                                    JSONObject jSONObjectString2JSONObject5 = json2.string2JSONObject(string4);
                                    if (jSONObjectString2JSONObject5 != null) {
                                        videoPlayEvent2.LIZLLL("compilation_more_rank", jSONObjectString2JSONObject5.optString("compilation_more_rank"));
                                        videoPlayEvent2.LIZLLL("compilation_more_reason", jSONObjectString2JSONObject5.optString("compilation_more_reason"));
                                    }
                                }
                                C1699000uCl.LIZ(videoPlayEvent2);
                                videoPlayEvent2.post();
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }
            } else {
                compilationPageParam.setMixCompilationPlayMethod("default");
            }
            compilationPageParam.setFrom("from_mix_video");
            compilationPageParam.setAid(mixVideoParam.getAid());
            compilationPageParam.setPreviousPage(mixVideoParam.getPreviousPage());
            compilationPageParam.setFromGroupId(mixVideoParam.getMixFromGroupId());
            compilationPageParam.setSearchResultId(mixVideoParam.getSearchResultId());
            compilationPageParam.setListItemId(mixVideoParam.getListItemId());
            compilationPageParam.setSearchId(mixVideoParam.getSearchId());
            compilationPageParam.setSearchKeyword(mixVideoParam.getSearchKeyword());
            compilationPageParam.setSearchListId(mixVideoParam.getSearchListId());
            String eventType = compilationPageParam.getEventType();
            String previousPage2 = mixVideoParam.getPreviousPage();
            if (Intrinsics.areEqual("compilation_play", eventType) && (Intrinsics.areEqual(previousPage2, "search_result") || Intrinsics.areEqual(previousPage2, "general_search") || Intrinsics.areEqual(previousPage2, "search_result_lifeservice_video"))) {
                aid = mixVideoParam.getSearchResultId();
            } else {
                aid = mixVideoParam.getAid();
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("pipeline_version", ProfileManager.VERSION);
            jSONObject3.put("search_id", compilationPageParam.getSearchId());
            jSONObject3.put("search_result_id", aid);
            jSONObject3.put("search_special_video", ProfileManager.VERSION);
            compilationPageParam.setSearchParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
            HashMap<String, String> map2 = compilationPageParam.logExtra;
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("list_item_id", "aweme_id");
            map2.put("search_track_map", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
            compilationPageParam.setPreCompilationId(mixVideoParam.preMixId);
            HashMap<String, String> map3 = compilationPageParam.logExtra;
            if (map3 != null) {
                String trackParamsExtra = mixVideoParam.getTrackParamsExtra();
                if (trackParamsExtra == null) {
                    trackParamsExtra = "";
                }
                map3.put("track_params", trackParamsExtra);
            }
            HashMap<String, String> map4 = compilationPageParam.logExtra;
            if (map4 != null) {
                String logExtra2 = mixVideoParam.getLogExtra();
                if (logExtra2 != null) {
                    str7 = logExtra2;
                }
                map4.put("log_extra", str7);
            }
            HashMap<String, String> map5 = mixVideoParam.logExtraMap;
            if (map5 != null && (map = compilationPageParam.logExtra) != null) {
                map.putAll(map5);
            }
            compilationPageParam.setSourceBtmToken(mixVideoParam.getSourceBtmToken());
            DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
            detailFeedRouterBuildRoute.uiExtension(CompilationInnerUIExtension.class);
            detailFeedRouterBuildRoute.componentExtension(CompilationInnerComponentExtension.class);
            detailFeedRouterBuildRoute.mobExtension(CompilationInnerMobExtension.class);
            detailFeedRouterBuildRoute.feedParam(compilationPageParam);
            detailFeedRouterBuildRoute.withUrl("//mix_video/inner");
            detailFeedRouterBuildRoute.withParam(Uri.parse("//mix_video/inner"));
            C0M2K.LIZJ(detailFeedRouterBuildRoute, "mix_video_list_params", mixVideoParam);
            if (list != null) {
                C0M2K.LIZJ(detailFeedRouterBuildRoute, "compilation_inner_init_data", list);
            }
            detailFeedRouterBuildRoute.withParam("override_enter_transition", R.anim.__res_0x7f0100e7);
            detailFeedRouterBuildRoute.withParam("override_exit_transition", R.anim.__res_0x7f0100e8);
            detailFeedRouterBuildRoute.withParam("override_close_enter_transition", R.anim.__res_0x7f0100e7);
            detailFeedRouterBuildRoute.withParam("override_close_exit_transition", R.anim.__res_0x7f0100e8);
            if (mixPageConfig != null) {
                Function1<SmartRoute, Unit> function1 = mixPageConfig.LIZ;
                if (function1 != null) {
                    function1.invoke(detailFeedRouterBuildRoute);
                }
                if (mixPageConfig.LIZIZ) {
                    detailFeedRouterBuildRoute.continuePlay(C1690690tzM.LIZJ(), -1L);
                }
            }
            if (C554210Lhg.LIZ && (context instanceof Activity)) {
                DetailFeedManager.LIZJ((Activity) context);
            }
            C20123413hl.LJ(compilationPageParam.getEventType());
            if (mixVideoParam.getOfflineType() > 0) {
                detailFeedRouterBuildRoute.dataExtension(CompilationInnerOfflineDataExtension.class, list);
            }
            if (mixPageConfig != null && (i = mixPageConfig.LIZJ) != Integer.MIN_VALUE) {
                detailFeedRouterBuildRoute.openForResult(i, CompilationInnerActivity.class, null);
            } else {
                detailFeedRouterBuildRoute.open(CompilationInnerActivity.class);
            }
        }
    }
}
