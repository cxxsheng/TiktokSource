package X;

import Y.AConsumerS115S0100000_28;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.param.FollowShotDetailParam;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.dsp.DspApiHelper;
import com.ss.android.ugc.aweme.experiment.VideoDetailNitaPreloadV4;
import com.ss.android.ugc.aweme.feed.adapter.NitaOptInflate;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.AwemeMaterialUtil;
import com.ss.android.ugc.aweme.music.mob.MusicDetailFeedMobExtension;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDetailAwemeModel;
import com.ss.android.ugc.aweme.music.model.OriginalMaterial;
import com.ss.android.ugc.aweme.music.model.template.AwemeTemplate;
import com.ss.android.ugc.aweme.music.model.template.LvTemplateAweme;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.pagedata.TrackParams;
import com.ss.android.ugc.aweme.music.utils.MusicPageReqUtils;
import com.ss.android.ugc.aweme.music.v2.MusicDetailFeedParam;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.util.MusicCoverUnavailableReason;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.AwemeAigcStruct;
import com.ss.ugc.aweme.UnifiedMusicGroupStruct;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0kmZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336800kmZ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJIIIIZZ() {
        return ((Boolean) IPadCommonServiceDelegate.INSTANCE.LJJIIJ(AFLambdaS326S0000000_28.get$arr$(421), AFLambdaS326S0000000_28.get$arr$(422))).booleanValue();
    }

    public static String LIZIZ(MusicDetailFragmentData pageData) {
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        String musicUnavailableReason = pageData.getMusicUnavailableReason();
        if (musicUnavailableReason != null && musicUnavailableReason.length() != 0 && !Intrinsics.areEqual(musicUnavailableReason, "enable")) {
            return "single_song_not_availabel_music";
        }
        return "single_song";
    }

    public static String LJFF(Aweme aweme) {
        Boolean boolValueOf;
        UnifiedMusicGroupStruct unifiedMusicGroupStruct;
        if (aweme != null && (unifiedMusicGroupStruct = aweme.unifiedMusicGroup) != null) {
            boolValueOf = Boolean.valueOf(TrendsDetailMobUtils.LJIIIIZZ(unifiedMusicGroupStruct));
        } else {
            boolValueOf = null;
        }
        if (C0G0D.LIZLLL(boolValueOf)) {
            return "ugid";
        }
        return "music_id";
    }

    public static boolean LJI(MusicDetailFragmentData pageData) {
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        String musicUnavailableReason = pageData.getMusicUnavailableReason();
        if (musicUnavailableReason == null) {
            return true;
        }
        return Intrinsics.areEqual(MusicCoverUnavailableReason.ENABLE.getReason(), musicUnavailableReason);
    }

    public static ArrayList LIZ(String str) {
        if (str != null) {
            if (str.length() != 0) {
                ArrayList arrayList = new ArrayList();
                for (String str2 : (String[]) StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).toArray(new String[0])) {
                    if (!arrayList.contains(str2)) {
                        arrayList.add(str2);
                    }
                }
                return arrayList;
            }
        }
        return new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0004  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJII(com.ss.android.ugc.aweme.musicdsp.MDMusic r6) {
        /*
            r5 = 0
            if (r6 == 0) goto L4
            goto L6
        L4:
            r1 = r5
            goto L1b
        L6:
            java.lang.String r0 = r6.getExtra()     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L4
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L1f
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L1f
            java.lang.String r0 = "is_high_follow_user"
            boolean r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getBoolean(r1, r0)     // Catch: java.lang.Throwable -> L1f
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L1f
        L1b:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L1f
            goto L32
        L1f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.mu.ut.mus7"
            java.lang.String r2 = "ishigfolus"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L32:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L39
            r5 = r1
        L39:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            if (r5 == 0) goto L42
            boolean r0 = r5.booleanValue()
            return r0
        L42:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1336800kmZ.LJII(com.ss.android.ugc.aweme.musicdsp.MDMusic):boolean");
    }

    public static String LIZLLL(Aweme aweme) {
        String extra;
        String str;
        List listSplit$default;
        Object next;
        String str2;
        if (aweme == null) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        String stickerIDs = aweme.getStickerIDs();
        boolean z = true;
        Integer numValueOf = null;
        if (stickerIDs != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stickerIDs, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            Iterator it = listSplit$default.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    AwemeAigcStruct awemeAigcStruct = aweme.aigcInfo;
                    if (awemeAigcStruct != null) {
                        str2 = awemeAigcStruct.aigcStickerId;
                    } else {
                        str2 = null;
                    }
                    if (!Intrinsics.areEqual(next, str2)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            String str3 = (String) next;
            if (str3 != null) {
                arrayList.add(new OriginalMaterial(str3, 1, null, null, null));
            }
        }
        AwemeAigcStruct awemeAigcStruct2 = aweme.aigcInfo;
        if (awemeAigcStruct2 == null) {
            z = false;
        }
        if (z) {
            if (awemeAigcStruct2 != null) {
                str = awemeAigcStruct2.aigcStickerId;
            } else {
                str = null;
            }
            String strValueOf = String.valueOf(str);
            AwemeAigcStruct awemeAigcStruct3 = aweme.aigcInfo;
            if (awemeAigcStruct3 != null) {
                numValueOf = Integer.valueOf(awemeAigcStruct3.aigcType);
            }
            arrayList.add(new OriginalMaterial(strValueOf, 2, null, numValueOf, null));
        }
        if (StringExtKt.isNotNullOrEmpty(aweme.duetOriginItemId)) {
            arrayList.add(new OriginalMaterial(String.valueOf(aweme.duetOriginItemId), 3, null, null, null));
        }
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null && (extra = anchorInfo.getExtra()) != null) {
            try {
                JSONObject jSONObject = new JSONObject(extra);
                String strOptString = jSONObject.optString("mv_id");
                int iOptInt = jSONObject.optInt("mv_type");
                if (StringExtKt.isNotNullOrEmpty(strOptString)) {
                    arrayList.add(new OriginalMaterial(strOptString, 4, Integer.valueOf(iOptInt), null, null));
                } else if (StringExtKt.isNotNullOrEmpty(aweme.getUploadMiscInfoStruct().mvThemeId)) {
                    arrayList.add(new OriginalMaterial(aweme.getUploadMiscInfoStruct().mvThemeId, 4, Integer.valueOf(aweme.getUploadMiscInfoStruct().mvType), null, null));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.ut.mus7", "gori1mat5", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return FormatExtensionKtKt.toJSONString(arrayList);
    }

    @JvmStatic
    public static final String LIZJ(MusicDetailFragmentData pageData, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String enterMethod = pageData.getEnterMethod();
        String str = "";
        if (enterMethod == null) {
            enterMethod = "";
        }
        linkedHashMap.put("enter_method", enterMethod);
        String toolTrackParams = pageData.getToolTrackParams();
        String trendsPassThroughJson = null;
        if (toolTrackParams != null) {
            CommonUtilsKt.LJ(CollectionsKt__CollectionsJVMKt.listOf("trends_page_music_type"), CommonUtilsKt.LJJIIJZLJL(toolTrackParams), linkedHashMap, null);
        }
        FollowShotDetailParam followShotDetailParamLIZ = C1336170klY.LIZ(pageData);
        if (followShotDetailParamLIZ != null) {
            trendsPassThroughJson = followShotDetailParamLIZ.getTrendsPassThroughJson();
        }
        CommonUtilsKt.LIZ(linkedHashMap, trendsPassThroughJson);
        Aweme aweme = pageData.getAweme();
        String previousPage = pageData.getPreviousPage();
        Object obj = linkedHashMap.get("enter_method");
        if (obj == null) {
            obj = "";
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(linkedHashMap);
        linkedHashMap2.put("enter_from", "single_song");
        linkedHashMap2.put("shoot_enter_from", "single_song");
        linkedHashMap2.put("shoot_way", "single_song");
        if (aweme != null) {
            linkedHashMap2.put("group_id", String.valueOf(aweme.getAid()));
            if (StringExtKt.isNotNullOrEmpty(aweme.duetOriginItemId)) {
                linkedHashMap2.put("duet_group_id", String.valueOf(aweme.getAid()));
                linkedHashMap2.put("duet_original_group_id", String.valueOf(aweme.duetOriginItemId));
            }
            if (!Intrinsics.areEqual(obj, "click_trends_page_music")) {
                String strLIZIZ = AwemeMaterialUtil.LIZIZ(aweme);
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                linkedHashMap2.put("item_sucai_type", strLIZIZ);
            }
        }
        linkedHashMap2.put("shoot_enter_method", "click_music_publish");
        if (!TextUtils.isEmpty(previousPage)) {
            if (previousPage != null) {
                str = previousPage;
            }
            linkedHashMap2.put("previous_page", str);
        }
        if (aweme != null) {
            String strLIZJ = AwemeUtilKt.LIZJ(aweme);
            if (strLIZJ != null) {
                linkedHashMap2.put("mv_id", strLIZJ);
            }
            String strLJ = AwemeUtilKt.LJ(aweme);
            if (strLJ != null) {
                linkedHashMap2.put("mv_type", strLJ);
            }
            String strLIZLLL = AwemeUtilKt.LIZLLL(aweme);
            if (strLIZLLL != null) {
                linkedHashMap2.put("mv_provider", strLIZLLL);
            }
            String strLIZIZ2 = AwemeUtilKt.LIZIZ(aweme);
            if (strLIZIZ2 != null) {
                linkedHashMap2.put("mv_ability", strLIZIZ2);
            }
        }
        linkedHashMap2.put("trends_type", LJFF(aweme));
        if (map != null) {
            linkedHashMap2.putAll(map);
        }
        return FormatExtensionKtKt.toJSONString(linkedHashMap2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, io.reactivex.disposables.Disposable] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.03Uw, androidx.lifecycle.LifecycleObserver] */
    @JvmStatic
    public static final void LJ(FragmentActivity fragmentActivity, Long l, Function1 function1, final Function1 function12) {
        final FragmentActivity fragmentActivity2;
        Lifecycle lifecycle;
        if (l == null) {
            function12.invoke(new Throwable("no luna song id"));
            return;
        }
        String simpleName = null;
        if (fragmentActivity instanceof LifecycleOwner) {
            fragmentActivity2 = fragmentActivity;
        } else {
            fragmentActivity2 = null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final ?? r5 = new ByteXGenericLifecycleObserver() { // from class: X.03Uw
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                Disposable disposable = objectRef.element;
                if (disposable != null) {
                    disposable.dispose();
                }
            }
        };
        objectRef.element = DspApiHelper.createIDspApiHelperbyMonsterPlugin(false).LJII(l.toString()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS501S0200000_28(function1, (Function1<? super String, Unit>) function12, (Function1<? super Throwable, Unit>) 51), 70), new AConsumerS115S0100000_28((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.music.utils.MusicDetailUtils$getShareIdForCompose$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Function1<Throwable, Unit> function13 = function12;
                if (function13 != null) {
                    Intrinsics.checkNotNull(th2);
                    function13.invoke(th2);
                }
                return Unit.INSTANCE;
            }
        }, 70), new Action() { // from class: X.04A6
            @Override // io.reactivex.functions.Action
            public final void run() {
                Lifecycle lifecycle2;
                LifecycleOwner lifecycleOwner = fragmentActivity2;
                if (lifecycleOwner != null && (lifecycle2 = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle2.removeObserver(r5);
                }
            }
        });
        if (fragmentActivity2 != null && (lifecycle = fragmentActivity2.getLifecycle()) != 0) {
            lifecycle.addObserver(r5);
        }
        if (fragmentActivity != null) {
            simpleName = fragmentActivity.getClass().getSimpleName();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("issue_name", "anchor_scene_issue");
        if (simpleName == null) {
            simpleName = "no activity";
        }
        eventMapBuilderNewBuilder.appendParam("issue_message", simpleName);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("open_anchor_issue", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.utils.MusicDetailEventLogger", "com.ss.android.ugc.aweme.music.utils.MusicDetailEventLogger", "logAnchorSceneIssue", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v49, types: [T, java.lang.Boolean] */
    public static void LJIIIZ(Context context, MusicDetailAwemeModel musicDetailAwemeModel, Music music, MusicDetailFragmentData pageData, AbstractC1023460cdB model, List list, String enterFrom, String enterFromFeed, String from, Function1 routerProcessor) {
        Aweme awemeLIZ;
        Long lValueOf;
        String mid;
        String str;
        String string;
        String string2;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterFromFeed, "enterFromFeed");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(routerProcessor, "routerProcessor");
        if (musicDetailAwemeModel != null && (awemeLIZ = musicDetailAwemeModel.LIZ()) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            eventMapBuilderNewBuilder.appendParam("from_group_id", pageData.getAwemeId());
            eventMapBuilderNewBuilder.appendParam("group_id", awemeLIZ.getAid());
            eventMapBuilderNewBuilder.appendParam("enter_method", "song");
            Music music2 = awemeLIZ.getMusic();
            Bundle originBundle = null;
            if (music2 != null) {
                lValueOf = Long.valueOf(music2.getId());
            } else {
                lValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("music_id", lValueOf);
            eventMapBuilderNewBuilder.appendParam("is_trends_page", "0");
            eventMapBuilderNewBuilder.appendParam("process_id", pageData.getProcessId());
            CommonUtilsKt.LIZIZ(eventMapBuilderNewBuilder, musicDetailAwemeModel.LIZIZ());
            eventMapBuilderNewBuilder.appendParam("recall_source", awemeLIZ.musicDetailMoreItemRecallSource);
            eventMapBuilderNewBuilder.appendParam("not_available_reason", pageData.getMusicUnavailableReason());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_enter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.utils.MusicDetailUtils", "com.ss.android.ugc.aweme.music.utils.MusicDetailUtils", "nav2Detail", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/music/model/MusicDetailAwemeModel;Lcom/ss/android/ugc/aweme/music/model/Music;Lcom/ss/android/ugc/aweme/music/pagedata/MusicDetailFragmentData;Lcom/ss/android/ugc/aweme/common/presenter/BaseListModel;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "0");
            C20123413hl.LJ("single_song");
            MusicDetailFeedParam musicDetailFeedParam = new MusicDetailFeedParam();
            musicDetailFeedParam.setAid(awemeLIZ.getAid());
            if (music != null) {
                mid = music.getMid();
            } else {
                mid = null;
            }
            musicDetailFeedParam.setMusicId(mid);
            musicDetailFeedParam.setEventType(enterFromFeed);
            musicDetailFeedParam.setFrom(from);
            musicDetailFeedParam.setFromGroupId(pageData.getAwemeId());
            musicDetailFeedParam.setVideoType(0);
            musicDetailFeedParam.setProcessId(pageData.getProcessId());
            if (awemeLIZ instanceof AwemeTemplate) {
                str = "mv_try";
            } else if (awemeLIZ instanceof LvTemplateAweme) {
                str = "jianying_mv_try";
            } else {
                str = "music_feed";
            }
            musicDetailFeedParam.setMusicFeedEnterFrom(str);
            if (StringsKt__StringsJVMKt.equals$default(pageData.getFrom(), "coin_task", false, 2, null)) {
                musicDetailFeedParam.setPreviousPage(pageData.getFrom());
            }
            musicDetailFeedParam.setPreviousPage(pageData.getFrom());
            HashMap<String, String> map = musicDetailFeedParam.logExtra;
            Boolean boolIsPromote = pageData.isPromote();
            if (boolIsPromote != null) {
                string = Integer.valueOf(ObjectExtKt.toInt(boolIsPromote.booleanValue())).toString();
            } else {
                string = null;
            }
            map.put("is_promote", string);
            Boolean boolIsHighFollow = pageData.isHighFollow();
            if (boolIsHighFollow != null) {
                string2 = Integer.valueOf(ObjectExtKt.toInt(boolIsHighFollow.booleanValue())).toString();
            } else {
                string2 = null;
            }
            map.put("is_high_follow", string2);
            String enterMethod = pageData.getEnterMethod();
            if (enterMethod == null) {
                enterMethod = "";
            }
            map.put("shoot_enter_music_detail_method", enterMethod);
            map.put("trends_type", LJFF(awemeLIZ));
            map.put("recall_source", awemeLIZ.musicDetailMoreItemRecallSource);
            map.put("not_available_reason", pageData.getMusicUnavailableReason());
            Map<String, Object> mapLJ = MusicPageReqUtils.LIZIZ(pageData).LJ();
            Intrinsics.checkNotNullParameter(mapLJ, "<this>");
            musicDetailFeedParam.setQueryMap((HashMap) mapLJ);
            musicDetailFeedParam.setMusicUnavailableReason(pageData.getMusicUnavailableReason());
            musicDetailFeedParam.setRhapRetrieverNames(pageData.getRhapRetrieverNames());
            musicDetailFeedParam.setMultiDetail(pageData.isMultiDetail());
            DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
            detailFeedRouterBuildRoute.feedParam(musicDetailFeedParam);
            detailFeedRouterBuildRoute.mobExtension(MusicDetailFeedMobExtension.class);
            if (music != null) {
                detailFeedRouterBuildRoute.withParam("feed_data_music", (Serializable) music);
            }
            detailFeedRouterBuildRoute.withParam("feed_data_is_ad", awemeLIZ.isAd());
            detailFeedRouterBuildRoute.withParam("feed_data_author_id", awemeLIZ.getAuthorUid());
            detailFeedRouterBuildRoute.withParam("id", awemeLIZ.getAid());
            detailFeedRouterBuildRoute.withParam("aweme_id", awemeLIZ.getAid());
            detailFeedRouterBuildRoute.withParam("aweme_type", Integer.valueOf(pageData.getAwemeType()));
            TrackParams trackingParams = pageData.getTrackingParams();
            if (trackingParams != null) {
                originBundle = trackingParams.getOriginBundle();
            }
            detailFeedRouterBuildRoute.withParam("track_params", C544300LGf.LIZLLL(originBundle));
            detailFeedRouterBuildRoute.withParam("previous_page", pageData.getFrom());
            detailFeedRouterBuildRoute.withParam("origin_aweme_music_start_time", Integer.valueOf(pageData.getMusicStart()));
            detailFeedRouterBuildRoute.withParam("ticker_icon_type", pageData.getTickerIconType());
            detailFeedRouterBuildRoute.withParam("search_params", pageData.getSearchParams());
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            if (((Boolean) callScope.getCallResult().value).booleanValue() && list != null) {
                Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list);
                if ((objFirstOrNull instanceof Aweme) && (aweme = (Aweme) objFirstOrNull) != null && aweme.getAwemeType() == 7600) {
                    detailFeedRouterBuildRoute.withUrl("aweme://detail/music_detail_template");
                    detailFeedRouterBuildRoute.withParam("from_template_detail", true);
                }
            }
            routerProcessor.invoke(detailFeedRouterBuildRoute);
            if (VideoDetailNitaPreloadV4.LIZ()) {
                NitaOptInflate.LJFF(false);
            }
            C562600LvD.LIZ = model;
            detailFeedRouterBuildRoute.open(10086);
            VideoPreLoadHelper.LIZ(awemeLIZ);
            C19893212lj.LJI("single_song");
        }
    }
}
