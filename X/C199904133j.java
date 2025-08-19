package X;

import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.impl.volume.SmartAudioVolumeAdjusterConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt__RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.133j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199904133j extends SmartService {
    public static final /* synthetic */ int B = 0;
    public final LruCache<String, SmartOutputData> A;
    public boolean e;
    public SmartAudioVolumeAdjusterConfig f;
    public SmartService g;
    public int h;
    public boolean i;
    public long j;
    public float k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public float f4055m;
    public float n;
    public int o;
    public float p;
    public boolean q;
    public boolean r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f4056t;
    public boolean u;
    public float v;
    public float w;
    public String x;
    public boolean y;
    public float z;

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final void LJIIIZ() {
        SmartService smartService = this.g;
        if (smartService != null) {
            smartService.LJIIIZ();
        }
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final SmartOutputData LJII() {
        SmartService smartService;
        if (this.i || (smartService = this.g) == null) {
            return null;
        }
        return smartService.LJII();
    }

    @Override // com.ss.ugc.clientai.core.api.SmartService
    public final boolean enable() {
        SmartAudioVolumeAdjusterConfig smartAudioVolumeAdjusterConfigLIZ = C199906133l.LIZ();
        if (smartAudioVolumeAdjusterConfigLIZ != null && smartAudioVolumeAdjusterConfigLIZ.getFixFirstFeed()) {
            LJIILJJIL();
        }
        SmartService smartService = this.g;
        if (smartService == null) {
            return false;
        }
        return smartService.enable();
    }

    public C199904133j() {
        super("smart_audio_volume_adjuster");
        this.k = -12.0f;
        this.l = -1;
        this.f4055m = -7.0f;
        this.n = -14.0f;
        this.p = -12.0f;
        this.s = -7.0f;
        this.f4056t = -14.0f;
        this.x = "";
        this.A = new LruCache<>(16);
    }

    public final void LJIILJJIL() {
        float defaultLoudness;
        if (this.e) {
            return;
        }
        this.e = true;
        SmartAudioVolumeAdjusterConfig smartAudioVolumeAdjusterConfigLIZ = C199906133l.LIZ();
        if (smartAudioVolumeAdjusterConfigLIZ == null) {
            return;
        }
        this.f = smartAudioVolumeAdjusterConfigLIZ;
        String scene = smartAudioVolumeAdjusterConfigLIZ.getScene();
        if (scene == null) {
            scene = "smart_audio_volume_adjuster";
        }
        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
        if (smartServiceLIZIZ == null) {
            return;
        }
        this.g = smartServiceLIZIZ;
        smartServiceLIZIZ.LJFF(smartAudioVolumeAdjusterConfigLIZ.toSmartServiceConfig(scene));
        if (enable()) {
            this.f4055m = smartAudioVolumeAdjusterConfigLIZ.getMaxLoudness();
            this.n = smartAudioVolumeAdjusterConfigLIZ.getMinLoudness();
            if (smartAudioVolumeAdjusterConfigLIZ.getUseBaselineLoudness()) {
                defaultLoudness = C199939134s.LIZLLL();
            } else {
                defaultLoudness = smartAudioVolumeAdjusterConfigLIZ.getDefaultLoudness();
            }
            this.k = defaultLoudness;
            this.l = smartAudioVolumeAdjusterConfigLIZ.getDefaultDynamic();
            this.p = this.k;
            this.q = smartAudioVolumeAdjusterConfigLIZ.getUseFromCache();
            this.r = smartAudioVolumeAdjusterConfigLIZ.getUseAdMinMaxLoudness();
            this.u = smartAudioVolumeAdjusterConfigLIZ.getUseRandomLoudness();
            this.v = smartAudioVolumeAdjusterConfigLIZ.getRandomLoudnessMaxDiff();
            this.w = smartAudioVolumeAdjusterConfigLIZ.getRandomLoudnessMinDiff();
            String loudnessTaskName = smartAudioVolumeAdjusterConfigLIZ.getLoudnessTaskName();
            if (loudnessTaskName == null) {
                loudnessTaskName = this.x;
            }
            this.x = loudnessTaskName;
            this.y = smartAudioVolumeAdjusterConfigLIZ.getUseModelOutput();
            this.z = smartAudioVolumeAdjusterConfigLIZ.getModelOutputWeight();
            if (this.r) {
                this.s = smartAudioVolumeAdjusterConfigLIZ.getAdMaxLoudness();
                this.f4056t = smartAudioVolumeAdjusterConfigLIZ.getAdMinLoudness();
            }
        }
    }

    public static C199905133k LJIILL(String str) {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"#"}, false, 0, 6, (Object) null);
        int size = listSplit$default.size();
        if (size != 2) {
            if (size != 3) {
                if (size != 4) {
                    return null;
                }
                return new C199905133k((String) listSplit$default.get(0), (String) listSplit$default.get(1), (String) listSplit$default.get(2), (String) listSplit$default.get(3));
            }
            return new C199905133k((String) listSplit$default.get(0), (String) listSplit$default.get(1), (String) listSplit$default.get(2), 8);
        }
        return new C199905133k((String) listSplit$default.get(0), (String) listSplit$default.get(1), (String) null, 12);
    }

    public final Float LJIJJLI(SmartInputData smartInputData) {
        Object obj;
        SmartOutputData smartOutputDataLJII;
        SmartOutputData smartOutputDataLJFF;
        Map<String, Object> map;
        SmartService service = SmartServiceManager.Companion.instance().getService("smart_loudness_predict");
        if (service == null) {
            return null;
        }
        if (service.enable()) {
            if (smartInputData != null && (map = smartInputData.LJ) != null) {
                obj = ((HashMap) map).get("target_aid");
            } else {
                obj = null;
            }
            String str = (String) obj;
            if (str == null || TextUtils.isEmpty(str) || (smartOutputDataLJII = service.LJII()) == null || (smartOutputDataLJFF = smartOutputDataLJII.LJFF(this.x, str)) == null) {
                return null;
            }
            return smartOutputDataLJFF.getValue();
        }
        return Float.valueOf(this.k);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072 A[Catch: all -> 0x0122, TryCatch #0 {all -> 0x0122, blocks: (B:35:0x006e, B:37:0x0072, B:38:0x007b, B:40:0x007f, B:41:0x0087, B:51:0x009a, B:52:0x00a2, B:54:0x00a6, B:55:0x00a8, B:57:0x00ac, B:62:0x00b7, B:65:0x00be, B:66:0x00c0, B:68:0x00c4, B:69:0x00c8, B:71:0x00cc, B:72:0x00d2, B:74:0x00d6, B:76:0x00dc, B:78:0x00e4, B:83:0x00f2, B:85:0x00f8, B:88:0x0118, B:90:0x011c, B:86:0x0103, B:87:0x010e), top: B:97:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007f A[Catch: all -> 0x0122, TryCatch #0 {all -> 0x0122, blocks: (B:35:0x006e, B:37:0x0072, B:38:0x007b, B:40:0x007f, B:41:0x0087, B:51:0x009a, B:52:0x00a2, B:54:0x00a6, B:55:0x00a8, B:57:0x00ac, B:62:0x00b7, B:65:0x00be, B:66:0x00c0, B:68:0x00c4, B:69:0x00c8, B:71:0x00cc, B:72:0x00d2, B:74:0x00d6, B:76:0x00dc, B:78:0x00e4, B:83:0x00f2, B:85:0x00f8, B:88:0x0118, B:90:0x011c, B:86:0x0103, B:87:0x010e), top: B:97:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a6 A[Catch: all -> 0x0122, TryCatch #0 {all -> 0x0122, blocks: (B:35:0x006e, B:37:0x0072, B:38:0x007b, B:40:0x007f, B:41:0x0087, B:51:0x009a, B:52:0x00a2, B:54:0x00a6, B:55:0x00a8, B:57:0x00ac, B:62:0x00b7, B:65:0x00be, B:66:0x00c0, B:68:0x00c4, B:69:0x00c8, B:71:0x00cc, B:72:0x00d2, B:74:0x00d6, B:76:0x00dc, B:78:0x00e4, B:83:0x00f2, B:85:0x00f8, B:88:0x0118, B:90:0x011c, B:86:0x0103, B:87:0x010e), top: B:97:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d2 A[Catch: all -> 0x0122, TryCatch #0 {all -> 0x0122, blocks: (B:35:0x006e, B:37:0x0072, B:38:0x007b, B:40:0x007f, B:41:0x0087, B:51:0x009a, B:52:0x00a2, B:54:0x00a6, B:55:0x00a8, B:57:0x00ac, B:62:0x00b7, B:65:0x00be, B:66:0x00c0, B:68:0x00c4, B:69:0x00c8, B:71:0x00cc, B:72:0x00d2, B:74:0x00d6, B:76:0x00dc, B:78:0x00e4, B:83:0x00f2, B:85:0x00f8, B:88:0x0118, B:90:0x011c, B:86:0x0103, B:87:0x010e), top: B:97:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e4 A[Catch: all -> 0x0122, TryCatch #0 {all -> 0x0122, blocks: (B:35:0x006e, B:37:0x0072, B:38:0x007b, B:40:0x007f, B:41:0x0087, B:51:0x009a, B:52:0x00a2, B:54:0x00a6, B:55:0x00a8, B:57:0x00ac, B:62:0x00b7, B:65:0x00be, B:66:0x00c0, B:68:0x00c4, B:69:0x00c8, B:71:0x00cc, B:72:0x00d2, B:74:0x00d6, B:76:0x00dc, B:78:0x00e4, B:83:0x00f2, B:85:0x00f8, B:88:0x0118, B:90:0x011c, B:86:0x0103, B:87:0x010e), top: B:97:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010e A[Catch: all -> 0x0122, TryCatch #0 {all -> 0x0122, blocks: (B:35:0x006e, B:37:0x0072, B:38:0x007b, B:40:0x007f, B:41:0x0087, B:51:0x009a, B:52:0x00a2, B:54:0x00a6, B:55:0x00a8, B:57:0x00ac, B:62:0x00b7, B:65:0x00be, B:66:0x00c0, B:68:0x00c4, B:69:0x00c8, B:71:0x00cc, B:72:0x00d2, B:74:0x00d6, B:76:0x00dc, B:78:0x00e4, B:83:0x00f2, B:85:0x00f8, B:88:0x0118, B:90:0x011c, B:86:0x0103, B:87:0x010e), top: B:97:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x011c A[Catch: all -> 0x0122, TRY_LEAVE, TryCatch #0 {all -> 0x0122, blocks: (B:35:0x006e, B:37:0x0072, B:38:0x007b, B:40:0x007f, B:41:0x0087, B:51:0x009a, B:52:0x00a2, B:54:0x00a6, B:55:0x00a8, B:57:0x00ac, B:62:0x00b7, B:65:0x00be, B:66:0x00c0, B:68:0x00c4, B:69:0x00c8, B:71:0x00cc, B:72:0x00d2, B:74:0x00d6, B:76:0x00dc, B:78:0x00e4, B:83:0x00f2, B:85:0x00f8, B:88:0x0118, B:90:0x011c, B:86:0x0103, B:87:0x010e), top: B:97:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0132  */
    @Override // com.ss.ugc.clientai.core.api.SmartService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.clientai.core.api.SmartOutputData runSync(com.ss.ugc.clientai.core.api.SmartInputData r14) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199904133j.runSync(com.ss.ugc.clientai.core.api.SmartInputData):com.ss.ugc.clientai.core.api.SmartOutputData");
    }

    /* JADX WARN: Code restructure failed: missing block: B:243:0x0329, code lost:
    
        if (r1.isAd() == false) goto L245;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0132 A[PHI: r1
      0x0132: PHI (r1v41 java.lang.Object) = (r1v40 java.lang.Object), (r1v46 java.lang.Object) binds: [B:99:0x012e, B:31:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0270 A[PHI: r1
      0x0270: PHI (r1v8 java.lang.Object) = (r1v7 java.lang.Object), (r1v14 java.lang.Object) binds: [B:189:0x026c, B:153:0x01e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0338 A[PHI: r2
      0x0338: PHI (r2v12 java.lang.Object) = (r2v11 java.lang.Object), (r2v15 java.lang.Object) binds: [B:250:0x0335, B:234:0x030b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float LJJ(com.ss.ugc.clientai.core.api.SmartInputData r15) {
        /*
            Method dump skipped, instructions count: 1019
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199904133j.LJJ(com.ss.ugc.clientai.core.api.SmartInputData):float");
    }

    public final float LJIIZILJ(SmartAudioVolumeAdjusterConfig.FeedLoudnessConfig feedLoudnessConfig, SmartInputData smartInputData) {
        SmartAudioVolumeAdjusterConfig.MediumLayerConfig mediumLayerConfig;
        float fLJIJJ;
        boolean z;
        SmartAudioVolumeAdjusterConfig.BaseLayerConfig baseLayerConfig = null;
        if (feedLoudnessConfig != null) {
            baseLayerConfig = feedLoudnessConfig.getBaseLayerConfig();
            mediumLayerConfig = feedLoudnessConfig.getMediumLayerConfig();
        } else {
            mediumLayerConfig = null;
        }
        if (baseLayerConfig != null && baseLayerConfig.getEnable()) {
            SmartAudioVolumeAdjusterConfig.ModuleConfig userModuleConfig = baseLayerConfig.getUserModuleConfig();
            SmartAudioVolumeAdjusterConfig.ModuleConfig videoModuleConfig = baseLayerConfig.getVideoModuleConfig();
            SmartAudioVolumeAdjusterConfig.ModuleConfig environmentModuleConfig = baseLayerConfig.getEnvironmentModuleConfig();
            if (userModuleConfig != null && userModuleConfig.getEnable()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                fLJIJJ = LJIJJ(userModuleConfig, smartInputData) + 0.0f;
            } else {
                fLJIJJ = 0.0f;
            }
            if (videoModuleConfig != null && videoModuleConfig.getEnable()) {
                fLJIJJ += LJIJJ(videoModuleConfig, smartInputData);
            }
            if (environmentModuleConfig != null && environmentModuleConfig.getEnable()) {
                fLJIJJ += LJIJJ(environmentModuleConfig, smartInputData);
            }
            if (fLJIJJ >= 0.0f) {
                fLJIJJ = this.k;
            }
        } else {
            fLJIJJ = this.k;
        }
        return LJIJI(mediumLayerConfig, smartInputData, fLJIJJ);
    }

    public final float LJIJJ(SmartAudioVolumeAdjusterConfig.ModuleConfig moduleConfig, SmartInputData smartInputData) {
        C1758040vjz c1758040vjz;
        String group;
        List<Map<String, Float>> strategyBucket;
        Float floatOrNull;
        SmartAudioVolumeAdjusterConfig.LinearConfig strategyLinear;
        Map<String, Float> strategyEnum;
        Map<String, Float> strategyOr;
        float fFloatValue;
        String string;
        Map<String, Float> strategyAnd;
        float fFloatValue2;
        String string2;
        if (moduleConfig == null) {
            return 0.0f;
        }
        float weight = moduleConfig.getWeight();
        if (weight <= 0.0f) {
            return 0.0f;
        }
        List<SmartAudioVolumeAdjusterConfig.FeatureConfig> strategyConfig = moduleConfig.getStrategyConfig();
        if (strategyConfig == null) {
            return this.k * weight;
        }
        if (strategyConfig.isEmpty()) {
            return this.k * weight;
        }
        boolean z = false;
        List<C1758040vjz> listMutableListOf = null;
        float f = 0.0f;
        float f2 = 0.0f;
        boolean z2 = false;
        for (SmartAudioVolumeAdjusterConfig.FeatureConfig featureConfig : strategyConfig) {
            if (featureConfig != null) {
                float weight2 = featureConfig.getWeight();
                String strategyType = featureConfig.getStrategyType();
                if (strategyType == null) {
                    c1758040vjz = new C1758040vjz(this.k, weight2, z);
                } else {
                    char c = '#';
                    String str = "default";
                    String str2 = "";
                    if (Intrinsics.areEqual(strategyType, "and")) {
                        List<String> featureList = featureConfig.getFeatureList();
                        if (featureList == null || (strategyAnd = featureConfig.getStrategyAnd()) == null || featureList.isEmpty()) {
                            c1758040vjz = new C1758040vjz(this.k, weight2, z);
                        } else {
                            Iterator<String> it = featureList.iterator();
                            String strRelease = "";
                            while (it.hasNext()) {
                                C199905133k c199905133kLJIILL = LJIILL(it.next());
                                if (c199905133kLJIILL == null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(strRelease);
                                    sb.append(c);
                                    strRelease = StringBuilderCache.release(sb);
                                } else {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    Object objLJIILLIIL = LJIILLIIL(smartInputData, c199905133kLJIILL.LIZ, c199905133kLJIILL.LIZIZ, c199905133kLJIILL.LIZJ, c199905133kLJIILL.LIZLLL);
                                    if (objLJIILLIIL == null || (string2 = objLJIILLIIL.toString()) == null) {
                                        string2 = "";
                                    }
                                    sb2.append(string2);
                                    sb2.append('#');
                                    String strRelease2 = StringBuilderCache.release(sb2);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(strRelease);
                                    sb3.append(strRelease2);
                                    strRelease = StringBuilderCache.release(sb3);
                                    c = '#';
                                }
                            }
                            Float f3 = strategyAnd.get(strRelease);
                            if (f3 == null) {
                                Float f4 = strategyAnd.get("default");
                                if (f4 != null) {
                                    fFloatValue2 = f4.floatValue();
                                } else {
                                    fFloatValue2 = this.k;
                                }
                                c1758040vjz = new C1758040vjz(fFloatValue2, weight2, true);
                            } else {
                                c1758040vjz = new C1758040vjz(f3.floatValue(), weight2, true);
                            }
                        }
                    } else {
                        boolean z3 = true;
                        if (Intrinsics.areEqual(strategyType, "or")) {
                            List<String> featureList2 = featureConfig.getFeatureList();
                            if (featureList2 == null || (strategyOr = featureConfig.getStrategyOr()) == null || featureList2.isEmpty()) {
                                c1758040vjz = new C1758040vjz(this.k, weight2, false);
                            } else {
                                Iterator<String> it2 = featureList2.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        C199905133k c199905133kLJIILL2 = LJIILL(it2.next());
                                        if (c199905133kLJIILL2 != null) {
                                            Object objLJIILLIIL2 = LJIILLIIL(smartInputData, c199905133kLJIILL2.LIZ, c199905133kLJIILL2.LIZIZ, c199905133kLJIILL2.LIZJ, c199905133kLJIILL2.LIZLLL);
                                            if (objLJIILLIIL2 == null || (string = objLJIILLIIL2.toString()) == null) {
                                                string = "";
                                            }
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append(c199905133kLJIILL2.LIZ);
                                            sb4.append('#');
                                            sb4.append(string);
                                            Float f5 = strategyOr.get(StringBuilderCache.release(sb4));
                                            if (f5 != null) {
                                                c1758040vjz = new C1758040vjz(f5.floatValue(), weight2, true);
                                                break;
                                            }
                                            z3 = true;
                                        }
                                    } else {
                                        Float f6 = strategyOr.get("default");
                                        if (f6 != null) {
                                            fFloatValue = f6.floatValue();
                                        } else {
                                            fFloatValue = this.k;
                                        }
                                        c1758040vjz = new C1758040vjz(fFloatValue, weight2, z3);
                                    }
                                }
                            }
                        } else {
                            String valueType = featureConfig.getValueType();
                            if (valueType != null) {
                                str2 = valueType;
                            }
                            String featureName = featureConfig.getFeatureName();
                            if (featureName == null || (group = featureConfig.getGroup()) == null) {
                                c1758040vjz = new C1758040vjz(this.k, weight2, false);
                            } else {
                                String featureStrategyName = featureConfig.getFeatureStrategyName();
                                if (featureStrategyName != null) {
                                    str = featureStrategyName;
                                }
                                Object objLJIILLIIL3 = LJIILLIIL(smartInputData, featureName, group, str2, str);
                                if (objLJIILLIIL3 == null) {
                                    c1758040vjz = new C1758040vjz(this.k, weight2, false);
                                } else {
                                    int iHashCode = strategyType.hashCode();
                                    if (iHashCode != -1378203158) {
                                        if (iHashCode != -1102672091) {
                                            if (iHashCode != 3118337 || !strategyType.equals("enum") || (strategyEnum = featureConfig.getStrategyEnum()) == null) {
                                                c1758040vjz = new C1758040vjz(this.k, weight2, false);
                                            } else {
                                                Float f7 = strategyEnum.get(objLJIILLIIL3.toString());
                                                if (f7 == null) {
                                                    c1758040vjz = new C1758040vjz(this.k, weight2, true);
                                                } else {
                                                    c1758040vjz = new C1758040vjz(f7.floatValue(), weight2, true);
                                                }
                                            }
                                        } else if (strategyType.equals("linear") && !TextUtils.equals("string", str2) && (strategyLinear = featureConfig.getStrategyLinear()) != null) {
                                            float scale = strategyLinear.getScale();
                                            SmartAudioVolumeAdjusterConfig.LinearConfig strategyLinear2 = featureConfig.getStrategyLinear();
                                            if (strategyLinear2 != null) {
                                                float bias = strategyLinear2.getBias();
                                                Float floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(objLJIILLIIL3.toString());
                                                if (floatOrNull2 == null) {
                                                    c1758040vjz = new C1758040vjz(this.k, weight2, false);
                                                } else {
                                                    c1758040vjz = new C1758040vjz((floatOrNull2.floatValue() * scale) + bias, weight2, true);
                                                }
                                            } else {
                                                c1758040vjz = new C1758040vjz(this.k, weight2, false);
                                            }
                                        } else {
                                            c1758040vjz = new C1758040vjz(this.k, weight2, false);
                                        }
                                    } else if (strategyType.equals("bucket") && !TextUtils.equals("string", str2) && (strategyBucket = featureConfig.getStrategyBucket()) != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(objLJIILLIIL3.toString())) != null && (!strategyBucket.isEmpty())) {
                                        Iterator<Map<String, Float>> it3 = strategyBucket.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                Map<String, Float> next = it3.next();
                                                Float f8 = next.get("start");
                                                if (f8 != null) {
                                                    float fFloatValue3 = f8.floatValue();
                                                    Float f9 = next.get("end");
                                                    if (f9 != null) {
                                                        float fFloatValue4 = f9.floatValue();
                                                        Float f10 = next.get("value");
                                                        if (f10 != null) {
                                                            float fFloatValue5 = f10.floatValue();
                                                            if (RangesKt__RangesKt.rangeTo(fFloatValue3, fFloatValue4).contains(floatOrNull)) {
                                                                c1758040vjz = new C1758040vjz(fFloatValue5, weight2, true);
                                                                break;
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                            } else {
                                                c1758040vjz = new C1758040vjz(this.k, weight2, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        c1758040vjz = new C1758040vjz(this.k, weight2, false);
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                c1758040vjz = new C1758040vjz(this.k, 0.0f, z);
            }
            f2 += c1758040vjz.LIZ * c1758040vjz.LIZIZ;
            if (moduleConfig.getWeightNormalize()) {
                if (c1758040vjz.LIZJ) {
                    f += c1758040vjz.LIZIZ;
                } else {
                    z2 = true;
                }
                if (listMutableListOf == null) {
                    listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c1758040vjz);
                } else {
                    listMutableListOf.add(c1758040vjz);
                }
                z = false;
            } else {
                z = false;
            }
        }
        if (moduleConfig.getWeightNormalize() && listMutableListOf != null && z2) {
            if (f <= 0.0f) {
                return this.k * weight;
            }
            f2 = 0.0f;
            for (C1758040vjz c1758040vjz2 : listMutableListOf) {
                if (c1758040vjz2.LIZJ) {
                    f2 += (c1758040vjz2.LIZ * c1758040vjz2.LIZIZ) / f;
                }
            }
        }
        return f2 * weight;
    }

    public final float LJIJI(SmartAudioVolumeAdjusterConfig.MediumLayerConfig mediumLayerConfig, SmartInputData smartInputData, float f) {
        Object obj;
        float fFloatValue;
        Object obj2;
        Aweme aweme;
        String str;
        Float floatOrNull;
        float coefficientA;
        float coefficientB;
        float coefficientC;
        float offsetRangeLower;
        String str2;
        Float floatOrNull2;
        Map<String, Object> map;
        Map<String, Object> map2;
        if (mediumLayerConfig != null) {
            SmartAudioVolumeAdjusterConfig.VolumeGainConfig volumeGainConfig = mediumLayerConfig.getVolumeGainConfig();
            boolean z = true;
            if (volumeGainConfig != null && volumeGainConfig.getEnable()) {
                if (smartInputData != null && (map2 = smartInputData.LJ) != null) {
                    obj = ((HashMap) map2).get("target_aid");
                } else {
                    obj = null;
                }
                if (volumeGainConfig != null) {
                    fFloatValue = volumeGainConfig.getDefaultSrcLoudness();
                } else {
                    fFloatValue = this.k;
                }
                if (smartInputData != null && (map = smartInputData.LJ) != null) {
                    obj2 = ((HashMap) map).get("target_aweme");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof Aweme) {
                    aweme = (Aweme) obj2;
                } else {
                    aweme = null;
                }
                Aweme awemeLIZ = C19948912ui.LIZ(String.valueOf(obj));
                if (awemeLIZ == null) {
                    if (aweme == null) {
                        return f;
                    }
                } else {
                    aweme = awemeLIZ;
                }
                JSONObject metaJson = aweme.getMetaJson();
                if (metaJson != null) {
                    if (volumeGainConfig == null || !volumeGainConfig.getUseVolumeInfo()) {
                        z = false;
                    }
                    if (z) {
                        Object objOpt = metaJson.opt("loudness");
                        if ((objOpt instanceof String) && (str2 = (String) objOpt) != null && (floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str2)) != null) {
                            fFloatValue = floatOrNull2.floatValue();
                        } else {
                            Float fLIZIZ = C19954512vc.LIZIZ(metaJson);
                            if (fLIZIZ != null) {
                                fFloatValue = fLIZIZ.floatValue();
                            }
                        }
                    } else {
                        Object objOpt2 = metaJson.opt("loudness");
                        if ((objOpt2 instanceof String) && (str = (String) objOpt2) != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str)) != null) {
                            fFloatValue = floatOrNull.floatValue();
                        }
                    }
                    if (volumeGainConfig != null) {
                        coefficientA = volumeGainConfig.getCoefficientA();
                    } else {
                        coefficientA = 1.0f;
                    }
                    float offsetRangeUpper = 0.0f;
                    if (volumeGainConfig != null) {
                        coefficientB = volumeGainConfig.getCoefficientB();
                        coefficientC = volumeGainConfig.getCoefficientC();
                        offsetRangeLower = volumeGainConfig.getOffsetRangeLower();
                        offsetRangeUpper = volumeGainConfig.getOffsetRangeUpper();
                    } else {
                        coefficientB = 0.0f;
                        coefficientC = 0.0f;
                        offsetRangeLower = 0.0f;
                    }
                    return Math.min(Math.max(((f - coefficientC) - (coefficientB * fFloatValue)) / coefficientA, f - offsetRangeLower), f + offsetRangeUpper);
                }
                return f;
            }
            return f;
        }
        return f;
    }

    public final float LJIJ(float f, float f2, float f3, int i) {
        Aweme awemeLIZIZ;
        int i2 = i - 1;
        if (i2 >= 0) {
            MLCommonService.Companion.getClass();
            InterfaceC19890612lJ awemeAdapter = C03W1.LIZ.getAwemeAdapter();
            if (awemeAdapter != null && (awemeLIZIZ = ((C19895012m1) awemeAdapter).LIZIZ(i2)) != null) {
                float f4 = f * f2;
                if (awemeLIZIZ.isLive()) {
                    return f4 + ((1 - f2) * f3);
                }
                return f4 + ((1 - f2) * this.p);
            }
            return f;
        }
        return f;
    }

    public final SmartOutputData LJIL(float f, float f2, float f3, int i) {
        SmartOutputData smartOutputData = new SmartOutputData((Object) null);
        Map<String, Object> mapLIZJ = smartOutputData.LIZJ();
        mapLIZJ.put("success", Boolean.TRUE);
        if (f > f2) {
            f = f2;
        } else if (f < f3) {
            f = f3;
        }
        mapLIZJ.put("lufs", Float.valueOf(f));
        this.p = f;
        mapLIZJ.put("dynamic", Integer.valueOf(i));
        smartOutputData.LJ = 0;
        return smartOutputData;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        if (r2 != null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00af, code lost:
    
        if (r2 != null) goto L57;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007f A[PHI: r3
      0x007f: PHI (r3v7 java.lang.Object) = (r3v6 java.lang.Object), (r3v9 java.lang.Object) binds: [B:39:0x007c, B:24:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011b A[PHI: r3
      0x011b: PHI (r3v2 java.lang.Object) = (r3v1 java.lang.Object), (r3v4 java.lang.Object) binds: [B:83:0x0117, B:49:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILLIIL(com.ss.ugc.clientai.core.api.SmartInputData r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C199904133j.LJIILLIIL(com.ss.ugc.clientai.core.api.SmartInputData, java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.lang.Object");
    }
}
