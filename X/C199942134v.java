package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.impl.llm_bussiness.SmartLLMFeedDislikeConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.music.model.MatchedPGCSoundInfo;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.ugc.aweme.VideoTagStruct;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.134v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199942134v extends C19968312xq {
    public static final /* synthetic */ int x = 0;
    public SmartLLMFeedDislikeConfig l;

    /* renamed from: m, reason: collision with root package name */
    public long f4065m;
    public List<String> n;
    public String o;
    public String p;
    public String q;
    public Map<String, String> r;
    public SmartService s;

    /* renamed from: t, reason: collision with root package name */
    public SmartOutputData f4066t;
    public final C199896133b u;
    public final Map<String, String> v;
    public final Map<String, String> w;

    @Override // X.C19968312xq, com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        return this.f4066t;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.133b] */
    public C199942134v() {
        super("smart_llm_feed_dislike");
        this.u = new InterfaceC19936012sd() { // from class: X.133b
            @Override // X.InterfaceC19936012sd
            public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
                String strLJIIIZ;
                String strLJIJJ;
                List<String> list;
                Intrinsics.checkNotNullParameter(event, "event");
                if (c19948512ue != null && (strLJIIIZ = c19948512ue.LJIIIZ("enterType")) != null && strLJIIIZ.length() != 0) {
                    List<String> list2 = this.a.n;
                    if ((list2 != null && !list2.contains("all") && (list = this.a.n) != null && !list.contains(strLJIIIZ)) || Intrinsics.areEqual(event, "play_first_frame") || !Intrinsics.areEqual(event, "play_dislike")) {
                        return;
                    }
                    C199942134v c199942134v = this.a;
                    c199942134v.getClass();
                    ArrayList arrayList = new ArrayList();
                    Aweme awemeLJ = C19948912ui.LJ();
                    if (awemeLJ != null && (strLJIJJ = c199942134v.LJIJJ(awemeLJ)) != null) {
                        arrayList.add(strLJIJJ);
                        List listLJIIJJI = C19948912ui.LJIIJJI(strLJIIIZ, false);
                        if (listLJIIJJI != null && !listLJIIJJI.isEmpty()) {
                            Iterator it = listLJIIJJI.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String strLJIJJ2 = c199942134v.LJIJJ((Aweme) it.next());
                                if (strLJIJJ2 != null) {
                                    arrayList.add(strLJIJJ2);
                                    break;
                                }
                            }
                            if (!(!arrayList.isEmpty())) {
                                return;
                            }
                            SmartInputData smartInputDataLJFF = C199875132g.LJFF(C19947612uV.LIZ(c19948512ue), c19948512ue.LJIIIZ("enterType"));
                            smartInputDataLJFF.importantMap().put("message_list", arrayList);
                            SmartLLMFeedDislikeConfig smartLLMFeedDislikeConfig = this.a.l;
                            if (smartLLMFeedDislikeConfig != null && smartLLMFeedDislikeConfig.getRunSync()) {
                                SmartOutputData smartOutputDataRunSync = this.a.runSync(smartInputDataLJFF);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("runSync result:");
                                sb.append(smartOutputDataRunSync);
                                StringBuilderCache.release(sb);
                                return;
                            }
                            C199942134v c199942134v2 = this.a;
                            c199942134v2.LJIIJJI(c199942134v2.f4065m, smartInputDataLJFF, new SmartService.Callback() { // from class: X.133c
                                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                                public final void onSmartResult(SmartOutputData smartOutputData) {
                                }
                            });
                        }
                    }
                }
            }
        };
        this.v = MapsKt__MapsKt.mapOf(TuplesKt.to("是否是广告视频", "type_ad"), TuplesKt.to("是否是图集", "type_photos"));
        this.w = MapsKt__MapsKt.mapOf(TuplesKt.to("视频时长（单位毫秒）", "duration"), TuplesKt.to("视频点赞数（单位次）", "all_like"), TuplesKt.to("视频评论数（单位条）", "all_comment"));
    }

    @Override // X.C19968312xq
    public final SmartSceneConfig LJIJI() {
        if (!AnonymousClass1350.LIZIZ) {
            AnonymousClass1350.LIZ = (SmartLLMFeedDislikeConfig) ABManager.getInstance().getValueSafely(true, "smart_llm_feed_dislike", 31744, SmartLLMFeedDislikeConfig.class, null);
            AnonymousClass1350.LIZIZ = true;
        }
        SmartLLMFeedDislikeConfig smartLLMFeedDislikeConfig = AnonymousClass1350.LIZ;
        if (smartLLMFeedDislikeConfig == null) {
            return null;
        }
        this.l = smartLLMFeedDislikeConfig;
        this.f4065m = smartLLMFeedDislikeConfig.runDelay;
        this.n = smartLLMFeedDislikeConfig.getTriggerEventType();
        this.o = smartLLMFeedDislikeConfig.getSceneModel();
        this.p = smartLLMFeedDislikeConfig.getSystemPrompt();
        this.q = smartLLMFeedDislikeConfig.getUserPrompt();
        this.r = smartLLMFeedDislikeConfig.getInferenceParams();
        return smartLLMFeedDislikeConfig;
    }

    @Override // X.C19968312xq, com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData runSync(SmartInputData smartInputData) throws JSONException {
        List<String> list;
        SmartOutputData smartOutputDataRunSync;
        String str = null;
        if (smartInputData == null || LJIJ(smartInputData)) {
            return null;
        }
        if (C20011013Bh.LIZ) {
            System.currentTimeMillis();
        }
        if (this.s == null) {
            this.s = SmartServiceManager.Companion.instance().getService("smart_client_llm");
        }
        SmartInputData smartInputData2 = new SmartInputData(0, 1, null);
        Object obj = smartInputData.importantMap().get("message_list");
        if ((obj instanceof List) && (list = (List) obj) != null && !list.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("点击不喜欢的视频:\n{\n");
            sb.append((String) list.get(0));
            sb.append('}');
            String strRelease = StringBuilderCache.release(sb);
            int i = 0;
            for (String str2 : list) {
                int i2 = i + 1;
                if (i != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append("未消费的视频");
                    sb2.append(i);
                    sb2.append(":\n{\n");
                    sb2.append(str2);
                    sb2.append('}');
                    strRelease = StringBuilderCache.release(sb2);
                }
                i = i2;
            }
            smartInputData2.importantMap().put("message", strRelease);
            smartInputData2.importantMap().put("system_prompt", this.p);
            smartInputData2.importantMap().put("user_prompt", this.q);
            smartInputData2.importantMap().put("scene_model", this.o);
            smartInputData2.importantMap().put("task_group_name", "dislike");
            smartInputData2.importantMap().put("inference_params", this.r);
            SmartService smartService = this.s;
            if (smartService != null) {
                smartOutputDataRunSync = smartService.runSync(smartInputData2);
            } else {
                smartOutputDataRunSync = null;
            }
            this.f4066t = smartOutputDataRunSync;
            if (smartOutputDataRunSync != null && smartOutputDataRunSync.success()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.o);
                sb3.append("_output");
                Object extData = smartOutputDataRunSync.getExtData(StringBuilderCache.release(sb3));
                if (extData instanceof String) {
                    str = (String) extData;
                }
            }
            SmartLLMFeedDislikeConfig smartLLMFeedDislikeConfig = this.l;
            if (smartLLMFeedDislikeConfig != null && smartLLMFeedDislikeConfig.enableMonitor()) {
                LJIJJLI(strRelease, str);
            }
            return smartOutputDataRunSync;
        }
        this.f4066t = null;
        return null;
    }

    public final String LJIJJ(Aweme aweme) {
        AbstractC19939512tC abstractC19939512tCLJ;
        String title;
        String shareDesc;
        String shareTitle;
        String str;
        Object objOpt;
        MatchedPGCSoundInfo matchedPGCSoundInfo;
        if (aweme == null || (abstractC19939512tCLJ = C19939612tD.LJ(aweme.getAid())) == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        String desc = aweme.getDesc();
        if (desc == null) {
            desc = "";
        }
        concurrentHashMap.put("视频描述", desc);
        String title2 = aweme.getTitle();
        if (title2 == null) {
            title2 = "";
        }
        concurrentHashMap.put("视频标题", title2);
        String videoFeedTag = aweme.getVideoFeedTag();
        if (videoFeedTag == null) {
            videoFeedTag = "";
        }
        concurrentHashMap.put("视频标记", videoFeedTag);
        Music music = aweme.getMusic();
        if (music == null || (matchedPGCSoundInfo = music.getMatchedPGCSoundInfo()) == null || (title = matchedPGCSoundInfo.getTitle()) == null) {
            title = "";
        }
        concurrentHashMap.put("视频音乐风格", title);
        ShareInfo shareInfo = aweme.getShareInfo();
        if (shareInfo == null || (shareDesc = shareInfo.getShareDesc()) == null) {
            shareDesc = "";
        }
        concurrentHashMap.put("视频分享描述", shareDesc);
        ShareInfo shareInfo2 = aweme.getShareInfo();
        if (shareInfo2 == null || (shareTitle = shareInfo2.getShareTitle()) == null) {
            shareTitle = "";
        }
        concurrentHashMap.put("视频分享标题", shareTitle);
        String str2 = aweme.previewTitle;
        if (str2 == null) {
            str2 = "";
        }
        concurrentHashMap.put("视频预览标题", str2);
        List<VideoTagStruct> list = aweme.videoTag;
        if (list != null) {
            for (VideoTagStruct videoTagStruct : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("视频标签v1版");
                sb.append(videoTagStruct.level);
                String strRelease = StringBuilderCache.release(sb);
                String str3 = videoTagStruct.tagName;
                if (str3 == null) {
                    str3 = "";
                }
                concurrentHashMap.put(strRelease, str3);
            }
        }
        JSONObject videoTagsV2Json = aweme.getVideoTagsV2Json();
        if (videoTagsV2Json != null) {
            Iterator<String> itKeys = videoTagsV2Json.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject = videoTagsV2Json.optJSONObject(next);
                if (jSONObjectOptJSONObject != null && (objOpt = jSONObjectOptJSONObject.opt("tag_name")) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("视频标签v2版");
                    sb2.append(next);
                    concurrentHashMap.put(StringBuilderCache.release(sb2), objOpt);
                }
            }
        }
        String str4 = aweme.ecomVideoSampleInfo;
        if (str4 == null) {
            str4 = "";
        }
        concurrentHashMap.put("视频电商信息", str4);
        String str5 = aweme.caption;
        if (str5 == null) {
            str5 = "";
        }
        concurrentHashMap.put("视频高光", str5);
        List<TextExtraStruct> textExtra = aweme.getTextExtra();
        if (textExtra != null) {
            int i = 0;
            for (Object obj : textExtra) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("视频话题信息");
                sb3.append(i);
                String strRelease2 = StringBuilderCache.release(sb3);
                String str6 = ((TextExtraStruct) obj).hashtagname;
                if (str6 == null) {
                    str6 = "";
                }
                concurrentHashMap.put(strRelease2, str6);
                i = i2;
            }
        }
        String str7 = aweme.itemTitle;
        if (str7 == null) {
            str7 = "";
        }
        concurrentHashMap.put("视频元素标题", str7);
        String strRelease3 = "视频属性:\n";
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            String str8 = (String) entry.getKey();
            Object value = entry.getValue();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease3);
            sb4.append(str8);
            sb4.append(':');
            sb4.append(value);
            sb4.append((char) 12290);
            strRelease3 = StringBuilderCache.release(sb4);
        }
        for (Map.Entry<String, String> entry2 : this.v.entrySet()) {
            String key = entry2.getKey();
            String value2 = entry2.getValue();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("");
            sb5.append(key);
            sb5.append(':');
            String strRelease4 = StringBuilderCache.release(sb5);
            if (C19948712ug.LIZJ(abstractC19939512tCLJ, value2, 0.0f) > 0.0f) {
                str = "是";
            } else {
                str = "否";
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(strRelease4);
            sb6.append(str);
            sb6.append((char) 12290);
            String strRelease5 = StringBuilderCache.release(sb6);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(strRelease3);
            sb7.append(strRelease5);
            strRelease3 = StringBuilderCache.release(sb7);
        }
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(strRelease3);
        sb8.append('\n');
        String strRelease6 = StringBuilderCache.release(sb8);
        for (Map.Entry<String, String> entry3 : this.w.entrySet()) {
            String key2 = entry3.getKey();
            String value3 = entry3.getValue();
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("");
            sb9.append(key2);
            sb9.append(':');
            String strRelease7 = StringBuilderCache.release(sb9);
            long jLJIIIIZZ = C19948712ug.LJIIIIZZ(abstractC19939512tCLJ, value3, 0L);
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(strRelease7);
            sb10.append(jLJIIIIZZ);
            sb10.append((char) 12290);
            String strRelease8 = StringBuilderCache.release(sb10);
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append(strRelease6);
            sb11.append(strRelease8);
            strRelease6 = StringBuilderCache.release(sb11);
        }
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append(strRelease6);
        sb12.append('\n');
        return StringBuilderCache.release(sb12);
    }

    @Override // X.C19968312xq
    public final void LJIIZILJ(SmartSceneConfig sceneConfig, String serviceName) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        C199896133b c199896133b = this.u;
        c199896133b.getClass();
        MLCommonService.Companion.getClass();
        IMLCommonService iMLCommonService = C03W1.LIZ;
        iMLCommonService.addCommonEventListener("play_first_frame", c199896133b);
        iMLCommonService.addCommonEventListener("play_dislike", c199896133b);
        C131T c131tLIZ = C19951012v3.LIZ(serviceName);
        if (c131tLIZ != null) {
            this.h = c131tLIZ;
            c131tLIZ.LJIIIIZZ(sceneConfig, this);
        }
    }

    public final void LJIJJLI(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("message_list", str);
        jSONObject.put("result_string", str2);
        jSONObject.put("scene_model", this.o);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(Scene.SCENE_SERVICE, "smart_llm_feed_dislike");
        jSONObject2.put("ext_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_scene_run", jSONObject2, "com.ss.android.ugc.aweme.ml.impl.llm_bussiness.SmartLLMFeedDislikeServiceImpl", "com.ss.android.ugc.aweme.ml.impl.llm_bussiness.SmartLLMFeedDislikeServiceImpl", "reportData", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.String] */
    @Override // X.C19968312xq, com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, SmartInputData smartInputData, SmartService.Callback callback) {
        List<String> list;
        if (smartInputData != null && !LJIJ(smartInputData)) {
            if (C20011013Bh.LIZ) {
                System.currentTimeMillis();
            }
            if (this.s == null) {
                this.s = SmartServiceManager.Companion.instance().getService("smart_client_llm");
            }
            int i = 0;
            SmartInputData smartInputData2 = new SmartInputData(0, 1, null);
            Object obj = smartInputData.importantMap().get("message_list");
            if ((obj instanceof List) && (list = (List) obj) != null && !list.isEmpty()) {
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("点击不喜欢的视频:\n{\n");
                sb.append((String) list.get(0));
                sb.append('}');
                objectRef.element = StringBuilderCache.release(sb);
                for (String str : list) {
                    int i2 = i + 1;
                    if (i != 0) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append((String) objectRef.element);
                        sb2.append("未消费的视频");
                        sb2.append(i);
                        sb2.append(":\n{\n");
                        sb2.append(str);
                        sb2.append('}');
                        objectRef.element = StringBuilderCache.release(sb2);
                    }
                    i = i2;
                }
                smartInputData2.importantMap().put("message", objectRef.element);
                smartInputData2.importantMap().put("system_prompt", this.p);
                smartInputData2.importantMap().put("user_prompt", this.q);
                smartInputData2.importantMap().put("scene_model", this.o);
                smartInputData2.importantMap().put("task_group_name", "dislike");
                smartInputData2.importantMap().put("inference_params", this.r);
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                SmartService smartService = this.s;
                if (smartService != null) {
                    smartService.LJIIJJI(0L, smartInputData2, new SmartService.Callback() { // from class: X.134y
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                        public final void onSmartResult(SmartOutputData smartOutputData) throws JSONException {
                            this.LIZ.f4066t = smartOutputData;
                            if (smartOutputData != null && smartOutputData.success()) {
                                Ref.ObjectRef<String> objectRef3 = objectRef2;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(this.LIZ.o);
                                sb3.append("_output");
                                Object extData = smartOutputData.getExtData(StringBuilderCache.release(sb3));
                                boolean z = extData instanceof String;
                                T t2 = extData;
                                if (!z) {
                                    t2 = 0;
                                }
                                objectRef3.element = t2;
                            }
                            SmartLLMFeedDislikeConfig smartLLMFeedDislikeConfig = this.LIZ.l;
                            if (smartLLMFeedDislikeConfig != null && smartLLMFeedDislikeConfig.enableMonitor()) {
                                this.LIZ.LJIJJLI(objectRef.element, objectRef2.element);
                            }
                        }
                    });
                    return;
                }
                return;
            }
            this.f4066t = null;
            if (callback != null) {
                callback.onSmartResult(null);
                return;
            }
            return;
        }
        if (callback != null) {
            callback.onSmartResult(null);
        }
    }
}
