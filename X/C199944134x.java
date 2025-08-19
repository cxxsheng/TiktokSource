package X;

import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.impl.llm_bussiness.SmartLLMUserInterestConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.ugc.aweme.VideoTagStruct;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.134x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199944134x extends C19968312xq {
    public static final /* synthetic */ int D = 0;
    public final Map<String, String> A;
    public final Map<String, String> B;
    public final Map<String, String> C;
    public SmartLLMUserInterestConfig l;

    /* renamed from: m, reason: collision with root package name */
    public long f4067m;
    public int n;
    public int o;
    public int p;
    public List<String> q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f4068t;
    public Map<String, String> u;
    public LruCache<String, String> v;
    public SmartService w;
    public Aweme x;
    public SmartOutputData y;
    public final C199943134w z;

    @Override // X.C19968312xq, com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        return this.y;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.134w] */
    public C199944134x() {
        super("smart_llm_user_interest");
        this.p = 12;
        this.z = new InterfaceC19936012sd() { // from class: X.134w
            @Override // X.InterfaceC19936012sd
            public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
                String strLJIIIZ;
                LruCache<String, String> lruCache;
                String shareDesc;
                String shareTitle;
                String str;
                Object objOpt;
                List<String> list;
                Intrinsics.checkNotNullParameter(event, "event");
                String strRelease = null;
                if (c19948512ue != null && (strLJIIIZ = c19948512ue.LJIIIZ("enterType")) != null && strLJIIIZ.length() != 0) {
                    List<String> list2 = this.a.q;
                    if ((list2 != null && !list2.contains("all") && (list = this.a.q) != null && !list.contains(strLJIIIZ)) || !Intrinsics.areEqual(event, "play_first_frame")) {
                        return;
                    }
                    C199944134x c199944134x = this.a;
                    Aweme aweme = c199944134x.x;
                    if (aweme != null) {
                        AbstractC19939512tC abstractC19939512tCLJ = C19939612tD.LJ(aweme.getAid());
                        if (abstractC19939512tCLJ != null) {
                            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                            String desc = aweme.getDesc();
                            if (desc == null) {
                                desc = "";
                            }
                            concurrentHashMap.put("视频描述", desc);
                            String title = aweme.getTitle();
                            if (title == null) {
                                title = "";
                            }
                            concurrentHashMap.put("视频标题", title);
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
                            List<VideoTagStruct> list3 = aweme.videoTag;
                            if (list3 != null) {
                                for (VideoTagStruct videoTagStruct : list3) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("视频标签v1版");
                                    sb.append(videoTagStruct.level);
                                    String strRelease2 = StringBuilderCache.release(sb);
                                    String str3 = videoTagStruct.tagName;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    concurrentHashMap.put(strRelease2, str3);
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
                                    String strRelease3 = StringBuilderCache.release(sb3);
                                    String str6 = ((TextExtraStruct) obj).hashtagname;
                                    if (str6 == null) {
                                        str6 = "";
                                    }
                                    concurrentHashMap.put(strRelease3, str6);
                                    i = i2;
                                }
                            }
                            String str7 = aweme.itemTitle;
                            if (str7 == null) {
                                str7 = "";
                            }
                            concurrentHashMap.put("视频元素标题", str7);
                            String strRelease4 = "视频属性:\n";
                            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                                String str8 = (String) entry.getKey();
                                Object value = entry.getValue();
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(strRelease4);
                                sb4.append(str8);
                                sb4.append(':');
                                sb4.append(value);
                                sb4.append((char) 12290);
                                strRelease4 = StringBuilderCache.release(sb4);
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(strRelease4);
                            sb5.append('\n');
                            String strRelease5 = StringBuilderCache.release(sb5);
                            for (Map.Entry<String, String> entry2 : c199944134x.A.entrySet()) {
                                String key = entry2.getKey();
                                String value2 = entry2.getValue();
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("");
                                sb6.append(key);
                                sb6.append(':');
                                String strRelease6 = StringBuilderCache.release(sb6);
                                if (C19948712ug.LIZJ(abstractC19939512tCLJ, value2, 0.0f) > 0.0f) {
                                    str = "是";
                                } else {
                                    str = "否";
                                }
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append(strRelease6);
                                sb7.append(str);
                                sb7.append((char) 12290);
                                String strRelease7 = StringBuilderCache.release(sb7);
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append(strRelease5);
                                sb8.append(strRelease7);
                                strRelease5 = StringBuilderCache.release(sb8);
                            }
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append(strRelease5);
                            sb9.append('\n');
                            String strRelease8 = StringBuilderCache.release(sb9);
                            for (Map.Entry<String, String> entry3 : c199944134x.B.entrySet()) {
                                String key2 = entry3.getKey();
                                String value3 = entry3.getValue();
                                StringBuilder sb10 = StringBuilderCache.get();
                                sb10.append("");
                                sb10.append(key2);
                                sb10.append(':');
                                String strRelease9 = StringBuilderCache.release(sb10);
                                long jLJIIIIZZ = C19948712ug.LJIIIIZZ(abstractC19939512tCLJ, value3, 0L);
                                StringBuilder sb11 = StringBuilderCache.get();
                                sb11.append(strRelease9);
                                sb11.append(jLJIIIIZZ);
                                sb11.append((char) 12290);
                                String strRelease10 = StringBuilderCache.release(sb11);
                                StringBuilder sb12 = StringBuilderCache.get();
                                sb12.append(strRelease8);
                                sb12.append(strRelease10);
                                strRelease8 = StringBuilderCache.release(sb12);
                            }
                            StringBuilder sb13 = StringBuilderCache.get();
                            sb13.append(strRelease8);
                            sb13.append('\n');
                            String strRelease11 = StringBuilderCache.release(sb13);
                            StringBuilder sb14 = StringBuilderCache.get();
                            sb14.append(strRelease11);
                            sb14.append("用户交互:\n");
                            String strRelease12 = StringBuilderCache.release(sb14);
                            for (Map.Entry<String, String> entry4 : c199944134x.C.entrySet()) {
                                String key3 = entry4.getKey();
                                String value4 = entry4.getValue();
                                StringBuilder sb15 = StringBuilderCache.get();
                                sb15.append("");
                                sb15.append(key3);
                                sb15.append(" 次数:");
                                String strRelease13 = StringBuilderCache.release(sb15);
                                int iLJ = C19948712ug.LJ(abstractC19939512tCLJ, value4, 0);
                                StringBuilder sb16 = StringBuilderCache.get();
                                sb16.append(strRelease13);
                                sb16.append(iLJ);
                                sb16.append((char) 12290);
                                String strRelease14 = StringBuilderCache.release(sb16);
                                StringBuilder sb17 = StringBuilderCache.get();
                                sb17.append(strRelease12);
                                sb17.append(strRelease14);
                                strRelease12 = StringBuilderCache.release(sb17);
                            }
                            StringBuilder sb18 = StringBuilderCache.get();
                            sb18.append(strRelease12);
                            sb18.append('\n');
                            strRelease = StringBuilderCache.release(sb18);
                        }
                        String aid = aweme.getAid();
                        if (AwemeRawAdExtensions.LJIIZILJ(strRelease) && AwemeRawAdExtensions.LJIIZILJ(aid) && (lruCache = c199944134x.v) != null) {
                            lruCache.put(aid, strRelease);
                        }
                    }
                    this.a.x = C19948912ui.LJ();
                    C199944134x c199944134x2 = this.a;
                    int i3 = c199944134x2.o + 1;
                    c199944134x2.o = i3;
                    if (i3 < c199944134x2.n) {
                        return;
                    }
                    c199944134x2.o = 0;
                    SmartInputData smartInputDataLJFF = C199875132g.LJFF(C19947612uV.LIZ(c19948512ue), c19948512ue.LJIIIZ("enterType"));
                    SmartLLMUserInterestConfig smartLLMUserInterestConfig = this.a.l;
                    if (smartLLMUserInterestConfig != null && smartLLMUserInterestConfig.getRunSync()) {
                        SmartOutputData smartOutputDataRunSync = this.a.runSync(smartInputDataLJFF);
                        StringBuilder sb19 = StringBuilderCache.get();
                        sb19.append("runSync result:");
                        sb19.append(smartOutputDataRunSync);
                        StringBuilderCache.release(sb19);
                        return;
                    }
                    C199944134x c199944134x3 = this.a;
                    c199944134x3.LJIIJJI(c199944134x3.f4067m, smartInputDataLJFF, new SmartService.Callback() { // from class: X.1352
                        @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                        public final void onSmartResult(SmartOutputData smartOutputData) {
                        }
                    });
                }
            }
        };
        this.A = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("是否是广告视频", "type_ad"));
        this.B = MapsKt__MapsKt.mapOf(TuplesKt.to("视频时长（单位毫秒）", "duration"), TuplesKt.to("视频点赞数（单位次）", "all_like"));
        this.C = MapsKt__MapsKt.mapOf(TuplesKt.to("播放时长", "playtime"), TuplesKt.to("点赞", "like"));
    }

    @Override // X.C19968312xq
    public final SmartSceneConfig LJIJI() {
        if (!AnonymousClass1351.LIZIZ) {
            AnonymousClass1351.LIZ = (SmartLLMUserInterestConfig) ABManager.getInstance().getValueSafely(true, "smart_llm_user_interest", 31744, SmartLLMUserInterestConfig.class, null);
            AnonymousClass1351.LIZIZ = true;
        }
        SmartLLMUserInterestConfig smartLLMUserInterestConfig = AnonymousClass1351.LIZ;
        if (smartLLMUserInterestConfig == null) {
            return null;
        }
        this.l = smartLLMUserInterestConfig;
        this.f4067m = smartLLMUserInterestConfig.runDelay;
        this.n = smartLLMUserInterestConfig.getRunCountVVGap();
        this.p = smartLLMUserInterestConfig.getMaxCacheVVNum();
        this.q = smartLLMUserInterestConfig.getTriggerEventType();
        this.r = smartLLMUserInterestConfig.getSceneModel();
        this.s = smartLLMUserInterestConfig.getSystemPrompt();
        this.f4068t = smartLLMUserInterestConfig.getUserPrompt();
        this.u = smartLLMUserInterestConfig.getInferenceParams();
        this.v = new LruCache<>(this.p);
        return smartLLMUserInterestConfig;
    }

    @Override // X.C19968312xq, com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData runSync(SmartInputData smartInputData) throws JSONException {
        long timeoutMs;
        SmartOutputData smartOutputDataRunSync;
        String str = null;
        if (smartInputData == null || LJIJ(smartInputData)) {
            return null;
        }
        if (C20011013Bh.LIZ) {
            System.currentTimeMillis();
        }
        if (this.w == null) {
            this.w = SmartServiceManager.Companion.instance().getService("smart_client_llm");
        }
        SmartInputData smartInputData2 = new SmartInputData(0, 1, null);
        LruCache<String, String> lruCache = this.v;
        String strRelease = "";
        if (lruCache != null) {
            int i = 0;
            for (String str2 : lruCache.snapshot().values()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append("视频");
                sb.append(i);
                sb.append("：\n{\n");
                String strRelease2 = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease2);
                sb2.append(str2);
                sb2.append('}');
                strRelease = StringBuilderCache.release(sb2);
                i++;
            }
        }
        smartInputData2.importantMap().put("message", strRelease);
        smartInputData2.importantMap().put("system_prompt", this.s);
        smartInputData2.importantMap().put("user_prompt", this.f4068t);
        smartInputData2.importantMap().put("scene_model", this.r);
        smartInputData2.importantMap().put("task_group_name", "user_interest");
        smartInputData2.importantMap().put("inference_params", this.u);
        Map<String, Object> mapImportantMap = smartInputData2.importantMap();
        SmartLLMUserInterestConfig smartLLMUserInterestConfig = this.l;
        if (smartLLMUserInterestConfig != null) {
            timeoutMs = smartLLMUserInterestConfig.getTimeoutMs();
        } else {
            timeoutMs = -1;
        }
        mapImportantMap.put("timeout_ms", Long.valueOf(timeoutMs));
        smartInputData2.importantMap().put("task_group_name", "user_interest");
        SmartService smartService = this.w;
        if (smartService != null) {
            smartOutputDataRunSync = smartService.runSync(smartInputData2);
        } else {
            smartOutputDataRunSync = null;
        }
        this.y = smartOutputDataRunSync;
        if (smartOutputDataRunSync != null && smartOutputDataRunSync.success()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.r);
            sb3.append("_output");
            Object extData = smartOutputDataRunSync.getExtData(StringBuilderCache.release(sb3));
            if (extData instanceof String) {
                str = (String) extData;
            }
        }
        SmartLLMUserInterestConfig smartLLMUserInterestConfig2 = this.l;
        if (smartLLMUserInterestConfig2 != null && smartLLMUserInterestConfig2.enableMonitor()) {
            LJIJJ(strRelease, str);
        }
        return smartOutputDataRunSync;
    }

    @Override // X.C19968312xq
    public final void LJIIZILJ(SmartSceneConfig sceneConfig, String serviceName) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        C199943134w c199943134w = this.z;
        c199943134w.getClass();
        MLCommonService.Companion.getClass();
        C03W1.LIZ.addCommonEventListener("play_first_frame", c199943134w);
        C131T c131tLIZ = C19951012v3.LIZ(serviceName);
        if (c131tLIZ != null) {
            this.h = c131tLIZ;
            c131tLIZ.LJIIIIZZ(sceneConfig, this);
        }
    }

    public final void LJIJJ(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("message_list", str);
        jSONObject.put("result_string", str2);
        jSONObject.put("scene_model", this.r);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(Scene.SCENE_SERVICE, "smart_llm_user_interest");
        jSONObject2.put("ext_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_scene_run", jSONObject2, "com.ss.android.ugc.aweme.ml.impl.llm_bussiness.SmartLLMUserInterestServiceImpl", "com.ss.android.ugc.aweme.ml.impl.llm_bussiness.SmartLLMUserInterestServiceImpl", "reportData", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.lang.String] */
    @Override // X.C19968312xq, com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIJJI(long j, SmartInputData smartInputData, SmartService.Callback callback) {
        boolean z;
        long timeoutMs;
        if (smartInputData != null && !LJIJ(smartInputData)) {
            if (C20011013Bh.LIZ) {
                System.currentTimeMillis();
            }
            if (this.w == null) {
                this.w = SmartServiceManager.Companion.instance().getService("smart_client_llm");
            }
            int i = 0;
            SmartInputData smartInputData2 = new SmartInputData(0, 1, null);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            SmartLLMUserInterestConfig smartLLMUserInterestConfig = this.l;
            if (smartLLMUserInterestConfig != null && smartLLMUserInterestConfig.getUsePromptList()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ArrayList arrayList = new ArrayList();
                LruCache<String, String> lruCache = this.v;
                if (lruCache != null) {
                    for (String str : lruCache.snapshot().values()) {
                        Intrinsics.checkNotNull(str);
                        arrayList.add(str);
                    }
                }
                smartInputData2.importantMap().put("message_list", arrayList);
            } else {
                SmartLLMUserInterestConfig smartLLMUserInterestConfig2 = this.l;
                if (smartLLMUserInterestConfig2 != null && smartLLMUserInterestConfig2.getUsePromptMap()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LruCache<String, String> lruCache2 = this.v;
                    if (lruCache2 != null) {
                        for (Object obj : lruCache2.snapshot().values()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(UGCMonitor.TYPE_VIDEO);
                            sb.append(i);
                            linkedHashMap.put(StringBuilderCache.release(sb), obj);
                            i++;
                        }
                    }
                    smartInputData2.importantMap().put("message_map", linkedHashMap);
                } else {
                    LruCache<String, String> lruCache3 = this.v;
                    if (lruCache3 != null) {
                        for (String str2 : lruCache3.snapshot().values()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append((String) objectRef.element);
                            sb2.append("视频");
                            sb2.append(i);
                            sb2.append("：\n{\n");
                            objectRef.element = StringBuilderCache.release(sb2);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append((String) objectRef.element);
                            sb3.append(str2);
                            sb3.append('}');
                            objectRef.element = StringBuilderCache.release(sb3);
                            i++;
                        }
                    }
                    smartInputData2.importantMap().put("message", objectRef.element);
                }
            }
            smartInputData2.importantMap().put("message", objectRef.element);
            smartInputData2.importantMap().put("system_prompt", this.s);
            smartInputData2.importantMap().put("user_prompt", this.f4068t);
            smartInputData2.importantMap().put("scene_model", this.r);
            smartInputData2.importantMap().put("task_group_name", "user_interest");
            smartInputData2.importantMap().put("inference_params", this.u);
            Map<String, Object> mapImportantMap = smartInputData2.importantMap();
            SmartLLMUserInterestConfig smartLLMUserInterestConfig3 = this.l;
            if (smartLLMUserInterestConfig3 != null) {
                timeoutMs = smartLLMUserInterestConfig3.getTimeoutMs();
            } else {
                timeoutMs = -1;
            }
            mapImportantMap.put("timeout_ms", Long.valueOf(timeoutMs));
            smartInputData2.importantMap().put("task_group_name", "user_interest");
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            SmartService smartService = this.w;
            if (smartService != null) {
                smartService.LJIIJJI(0L, smartInputData2, new SmartService.Callback() { // from class: X.134z
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) throws JSONException {
                        this.LIZ.y = smartOutputData;
                        if (smartOutputData != null && smartOutputData.success()) {
                            Ref.ObjectRef<String> objectRef3 = objectRef2;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(this.LIZ.r);
                            sb4.append("_output");
                            Object extData = smartOutputData.getExtData(StringBuilderCache.release(sb4));
                            boolean z2 = extData instanceof String;
                            T t2 = extData;
                            if (!z2) {
                                t2 = 0;
                            }
                            objectRef3.element = t2;
                        }
                        SmartLLMUserInterestConfig smartLLMUserInterestConfig4 = this.LIZ.l;
                        if (smartLLMUserInterestConfig4 != null && smartLLMUserInterestConfig4.enableMonitor()) {
                            this.LIZ.LJIJJ(objectRef.element, objectRef2.element);
                        }
                    }
                });
                return;
            }
            return;
        }
        if (callback != null) {
            callback.onSmartResult(null);
        }
    }
}
