package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ml.MLMonitor;
import com.ss.android.ml.MLMonitorFactory;
import com.ss.android.ml.Utils;
import com.ss.android.ml.process.bl.MLConfigModel;
import com.ss.android.ml.process.bl.TrainConfig;
import com.ss.android.ugc.aweme.ml.ab.AITrainConfig;
import com.ss.android.ugc.aweme.ml.api.SmartByteNNService;
import com.ss.android.ugc.aweme.ml.infra.MlSdkConfig;
import com.ss.android.ugc.aweme.ml.infra.PitayaConfig;
import com.ss.android.ugc.aweme.ml.infra.PitayaMlConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneMonitorConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSdkConfig;
import com.ss.android.ugc.aweme.ml.infra.runner.SmartPitayaMlEngineRunner;
import com.ss.android.ugc.aweme.ml.infra.runner.SmartPitayaSdkEngineRunner;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import java.io.File;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.132h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199876132h {
    public static final /* synthetic */ int LIZ = 0;

    public static AnonymousClass1328 LIZ(final String name, SmartSdkConfig smartSdkConfig, final SmartSceneConfig config) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(config, "config");
        if (smartSdkConfig != null) {
            PitayaMlConfig pitayaMlConfig = smartSdkConfig.getPitayaMlConfig();
            if (pitayaMlConfig != null) {
                if (pitayaMlConfig.getOutType() == null) {
                    pitayaMlConfig.setOutType(config.outType);
                }
                return new SmartPitayaMlEngineRunner(name, pitayaMlConfig, config);
            }
            final MlSdkConfig mlSdkConfig = smartSdkConfig.getMlSdkConfig();
            if (mlSdkConfig != null) {
                if (mlSdkConfig.getOutType() == null) {
                    mlSdkConfig.setOutType(config.outType);
                }
                return new AnonymousClass1328(name, mlSdkConfig, config) { // from class: X.138y
                    public final AnonymousClass1391 LIZJ;
                    public final C13A1 LIZLLL;
                    public long LJ;
                    public int LJFF;
                    public boolean LJI;

                    @Override // X.C131Z
                    public final boolean LJIIIIZZ() {
                        return true;
                    }

                    @Override // X.C131Z
                    public final boolean LIZIZ() {
                        return this.LIZLLL.LIZJ();
                    }

                    @Override // X.C131Z
                    public final boolean LIZJ() {
                        SmartByteNNService smartByteNNService = AnonymousClass1393.LIZ;
                        return AnonymousClass1393.LIZ.bytennReady();
                    }

                    @Override // X.C131Z
                    public final void LJ() {
                        if (LIZJ()) {
                            this.LIZLLL.LIZLLL();
                        }
                    }

                    @Override // X.C131Z
                    public final void LJFF() {
                        if (LIZJ()) {
                            long j = this.LIZJ.LIZLLL;
                            if (j > 0 && !Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                                this.LIZLLL.LJ(j, true);
                            } else {
                                this.LIZLLL.LIZLLL();
                            }
                        }
                    }

                    @Override // X.C131Z
                    public final boolean LIZLLL() {
                        boolean z;
                        AnonymousClass1392 anonymousClass1392;
                        if (!this.LJI) {
                            boolean z2 = false;
                            if (LIZIZ() && (anonymousClass1392 = this.LIZLLL.LIZJ) != null && ((AbstractC20007813Ab) anonymousClass1392).LJI) {
                                z = true;
                            } else {
                                z = false;
                            }
                            this.LJI = z;
                            if (C20011013Bh.LIZ) {
                                String str = this.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("ml sdk isEnvReady enable:");
                                sb.append(LIZIZ());
                                sb.append(" hasInit:");
                                AnonymousClass1392 anonymousClass13922 = this.LIZLLL.LIZJ;
                                if (anonymousClass13922 != null) {
                                    z2 = ((AbstractC20007813Ab) anonymousClass13922).LJI;
                                }
                                sb.append(z2);
                                C20011013Bh.LIZ(str, StringBuilderCache.release(sb));
                            }
                        }
                        return this.LJI;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:85:0x01e4 A[Catch: Exception -> 0x01e8, all -> 0x0226, TRY_LEAVE, TryCatch #2 {Exception -> 0x01e8, blocks: (B:6:0x0019, B:8:0x0023, B:10:0x0027, B:11:0x002e, B:14:0x0038, B:16:0x0042, B:17:0x0044, B:23:0x005d, B:25:0x0065, B:26:0x006d, B:32:0x007e, B:33:0x007f, B:35:0x0088, B:37:0x008f, B:39:0x0093, B:36:0x008d, B:30:0x007c, B:31:0x007d, B:85:0x01e4, B:40:0x00c4, B:42:0x00cc, B:43:0x00d4, B:50:0x00e2, B:51:0x00e3, B:53:0x00ec, B:55:0x00f2, B:56:0x00fd, B:58:0x0103, B:60:0x011f, B:62:0x0123, B:59:0x011d, B:47:0x00df, B:48:0x00e0, B:63:0x0154, B:65:0x015c, B:66:0x0169, B:72:0x017b, B:73:0x017c, B:75:0x0185, B:77:0x018d, B:79:0x019f, B:80:0x01a3, B:82:0x01a8, B:84:0x01ac, B:81:0x01a6, B:70:0x0179, B:71:0x017a), top: B:93:0x0019, outer: #0 }] */
                    @Override // X.C131Z
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final com.ss.ugc.clientai.core.api.SmartOutputData LJII(com.ss.ugc.clientai.core.api.SmartInputData r19) {
                        /*
                            Method dump skipped, instructions count: 558
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C200049138y.LJII(com.ss.ugc.clientai.core.api.SmartInputData):com.ss.ugc.clientai.core.api.SmartOutputData");
                    }

                    @Override // X.C131Z
                    public final void LJI(SmartInputData inputData, SmartService.Callback callback) {
                        Intrinsics.checkNotNullParameter(inputData, "inputData");
                        callback.onSmartResult(LJII(inputData));
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    @Override // X.AnonymousClass1328, X.C131Z
                    public final C19948512ue LIZ(String method, C19948512ue c19948512ue) throws JSONException {
                        boolean zBooleanValue;
                        Boolean boolLIZLLL;
                        Intrinsics.checkNotNullParameter(method, "method");
                        if (c19948512ue != null && (boolLIZLLL = c19948512ue.LIZLLL("__isMultiRunner")) != null) {
                            zBooleanValue = boolLIZLLL.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        File fileLJFF = null;
                        float[] fArr = null;
                        TrainConfig trainConfig = null;
                        File fileLJFF2 = null;
                        if (zBooleanValue && !Intrinsics.areEqual(method, "fillMonitorData")) {
                            return null;
                        }
                        switch (method.hashCode()) {
                            case -2011060155:
                                if (method.equals("modelFile")) {
                                    C19948512ue c19948512ue2 = new C19948512ue();
                                    String strLJFF = this.LIZLLL.LJFF();
                                    if (strLJFF != null) {
                                        fileLJFF = Utils.LJFF(strLJFF, "data");
                                    }
                                    c19948512ue2.LJIIJJI(fileLJFF, "result");
                                    return c19948512ue2;
                                }
                                return null;
                            case -1892618570:
                                if (method.equals("featureOrderList")) {
                                    C19948512ue c19948512ue3 = new C19948512ue();
                                    c19948512ue3.LJIIJJI(this.LIZLLL.LJ.feature_list, "result");
                                    return c19948512ue3;
                                }
                                return null;
                            case 287643297:
                                if (method.equals("fillMonitorData")) {
                                    super.LIZ(method, c19948512ue);
                                    return null;
                                }
                                return null;
                            case 720368338:
                                if (method.equals("optModelFile")) {
                                    C19948512ue c19948512ue4 = new C19948512ue();
                                    String strLJFF2 = this.LIZLLL.LJFF();
                                    if (strLJFF2 != null) {
                                        fileLJFF2 = Utils.LJFF(strLJFF2, "data_opt2");
                                    }
                                    c19948512ue4.LJIIJJI(fileLJFF2, "result");
                                    return c19948512ue4;
                                }
                                return null;
                            case 1026603882:
                                if (method.equals("trainConfig")) {
                                    C19948512ue c19948512ue5 = new C19948512ue();
                                    MLConfigModel mLConfigModel = this.LIZLLL.LJ;
                                    if (mLConfigModel != null) {
                                        trainConfig = mLConfigModel.train;
                                    }
                                    c19948512ue5.LJIIJJI(trainConfig, "result");
                                    return c19948512ue5;
                                }
                                return null;
                            case 1706477204:
                                if (method.equals("inputData")) {
                                    C19948512ue c19948512ue6 = new C19948512ue();
                                    AnonymousClass1392 anonymousClass1392 = this.LIZLLL.LIZJ;
                                    if (anonymousClass1392 instanceof AbstractC20007813Ab) {
                                        AbstractC20007813Ab abstractC20007813Ab = (AbstractC20007813Ab) anonymousClass1392;
                                        int size = abstractC20007813Ab.LJFF.size();
                                        fArr = new float[size];
                                        for (int i = 0; i < size; i++) {
                                            fArr[i] = abstractC20007813Ab.LJFF.get(i).floatValue();
                                        }
                                    }
                                    c19948512ue6.LJIIJJI(fArr, "result");
                                    return c19948512ue6;
                                }
                                return null;
                            default:
                                return null;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        boolean enabled;
                        MLMonitor mLMonitor;
                        SmartSceneMonitorConfig monitor;
                        super(config, name);
                        Intrinsics.checkNotNullParameter(name, "name");
                        Intrinsics.checkNotNullParameter(mlSdkConfig, "config");
                        Intrinsics.checkNotNullParameter(config, "sceneConfig");
                        AnonymousClass1391 anonymousClass1391 = new AnonymousClass1391(name, mlSdkConfig);
                        this.LIZJ = anonymousClass1391;
                        C13A1 c13a1 = new C13A1(anonymousClass1391);
                        this.LIZLLL = c13a1;
                        String str = this.LIZIZ;
                        c13a1.LJIIIZ = str;
                        AnonymousClass1392 anonymousClass1392 = c13a1.LIZJ;
                        if (anonymousClass1392 != null) {
                            ((AbstractC20007813Ab) anonymousClass1392).LJIIIIZZ = str;
                        }
                        AITrainConfig training = config.getTraining();
                        if (training != null) {
                            enabled = training.getEnabled();
                        } else {
                            enabled = false;
                        }
                        c13a1.LJIIJ = enabled;
                        if (c13a1.LIZJ() && (mLMonitor = MLMonitorFactory.get(name)) != null && (monitor = config.getMonitor()) != null) {
                            mLMonitor.LIZ = monitor.enableUser();
                            mLMonitor.LJIJ = monitor.getReportInputs();
                            mLMonitor.LJIJJ = monitor.getReportInputMap();
                        }
                    }

                    @Override // X.AnonymousClass1328
                    public final void LJIIIZ(int i, JSONObject json, C19948512ue params) throws JSONException {
                        Boolean bool;
                        boolean zBooleanValue;
                        Boolean bool2;
                        HashMap<String, Object> map;
                        float[] fArr;
                        float fLIZIZ;
                        float fLIZIZ2;
                        Intrinsics.checkNotNullParameter(json, "json");
                        Intrinsics.checkNotNullParameter(params, "params");
                        float fLIZIZ3 = 0.0f;
                        if (i != 1) {
                            if (i == 2) {
                                json.putOpt("sdk_duration", Long.valueOf(this.LJ));
                                json.putOpt("sdk_success", Integer.valueOf(this.LJFF));
                                json.putOpt("sdk_type", "mlsdk");
                                MLMonitor mLMonitor = MLMonitorFactory.get(this.LIZ);
                                if (mLMonitor != null) {
                                    C200050138z c200050138z = mLMonitor.LJIIL;
                                    if (c200050138z != null) {
                                        if (c200050138z.LIZIZ() >= 0.0f) {
                                            fLIZIZ2 = c200050138z.LIZIZ();
                                        } else {
                                            fLIZIZ2 = 0.0f;
                                        }
                                        json.putOpt("pre_cost", Float.valueOf(fLIZIZ2));
                                    }
                                    C200050138z c200050138z2 = mLMonitor.LJIILIIL;
                                    if (c200050138z2 != null) {
                                        if (c200050138z2.LIZIZ() >= 0.0f) {
                                            fLIZIZ = c200050138z2.LIZIZ();
                                        } else {
                                            fLIZIZ = 0.0f;
                                        }
                                        json.putOpt("infer_cost", Float.valueOf(fLIZIZ));
                                    }
                                    C200050138z c200050138z3 = mLMonitor.LJIILJJIL;
                                    if (c200050138z3 != null) {
                                        if (c200050138z3.LIZIZ() >= 0.0f) {
                                            fLIZIZ3 = c200050138z3.LIZIZ();
                                        }
                                        json.putOpt("post_cost", Float.valueOf(fLIZIZ3));
                                    }
                                    Object objLIZIZ = params.LIZIZ("reportInputs");
                                    if (objLIZIZ instanceof Boolean) {
                                        bool = (Boolean) objLIZIZ;
                                    } else {
                                        bool = null;
                                    }
                                    if (bool != null) {
                                        zBooleanValue = bool.booleanValue();
                                    } else {
                                        zBooleanValue = false;
                                    }
                                    if (zBooleanValue && (fArr = mLMonitor.LJIJI) != null && fArr.length <= 2048) {
                                        JSONObject jSONObjectOptJSONObject = json.optJSONObject("ext_data");
                                        if (jSONObjectOptJSONObject == null) {
                                            jSONObjectOptJSONObject = new JSONObject();
                                        }
                                        jSONObjectOptJSONObject.putOpt("inputs", JSONObject.wrap(fArr));
                                        json.putOpt("ext_data", jSONObjectOptJSONObject);
                                    }
                                    Object objLIZIZ2 = params.LIZIZ("reportInputMap");
                                    if ((objLIZIZ2 instanceof Boolean) && (bool2 = (Boolean) objLIZIZ2) != null && bool2.booleanValue() && (map = mLMonitor.LJIJJLI) != null) {
                                        JSONObject jSONObjectOptJSONObject2 = json.optJSONObject("ext_data");
                                        if (jSONObjectOptJSONObject2 == null) {
                                            jSONObjectOptJSONObject2 = new JSONObject();
                                        }
                                        jSONObjectOptJSONObject2.putOpt("input_map", JSONObject.wrap(map));
                                        json.putOpt("ext_data", jSONObjectOptJSONObject2);
                                    }
                                    if (mLMonitor.LIZLLL) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(JSONObjectProtectorUtils.getString(json, "model_name"));
                                        sb.append("_opt2");
                                        json.putOpt("model_name", StringBuilderCache.release(sb));
                                    }
                                    mLMonitor.LJFF.LIZ();
                                    mLMonitor.LJI.LIZ();
                                    mLMonitor.LJII.LIZ();
                                    mLMonitor.LJIIIIZZ = false;
                                    mLMonitor.LJIIIZ = false;
                                    mLMonitor.LJIIJ = false;
                                    mLMonitor.LIZ();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        MLMonitor mLMonitor2 = MLMonitorFactory.get(this.LIZ);
                        if (mLMonitor2 == null) {
                            return;
                        }
                        C200050138z c200050138z4 = mLMonitor2.LJI;
                        if (c200050138z4 != null && c200050138z4.LIZIZ() >= 0.0f) {
                            json.putOpt("download_cost", Float.valueOf(c200050138z4.LIZIZ()));
                            c200050138z4.LIZ();
                        }
                        C200050138z c200050138z5 = mLMonitor2.LJII;
                        if (c200050138z5 != null && c200050138z5.LIZIZ() >= 0.0f) {
                            json.putOpt("model_cost", Float.valueOf(c200050138z5.LIZIZ()));
                            c200050138z5.LIZ();
                        }
                        if (!mLMonitor2.LIZLLL) {
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(json.optString("model_name"));
                        sb2.append("_opt");
                        json.putOpt("model_name", StringBuilderCache.release(sb2));
                    }
                };
            }
            PitayaConfig pitayaConfig = smartSdkConfig.getPitayaConfig();
            if (pitayaConfig != null) {
                if (pitayaConfig.getOutType() == null) {
                    pitayaConfig.setOutType(config.outType);
                }
                return new SmartPitayaSdkEngineRunner(name, pitayaConfig, config);
            }
            Boolean emptySdk = smartSdkConfig.getEmptySdk();
            if (emptySdk != null && emptySdk.booleanValue()) {
                return new AnonymousClass1328(config, name) { // from class: X.132Z
                    @Override // X.C131Z
                    public final boolean LIZLLL() {
                        return true;
                    }

                    @Override // X.C131Z
                    public final void LJ() {
                    }

                    @Override // X.C131Z
                    public final void LJFF() {
                    }

                    @Override // X.C131Z
                    public final SmartOutputData LJII(SmartInputData inputData) {
                        Intrinsics.checkNotNullParameter(inputData, "inputData");
                        SmartOutputData smartOutputData = new SmartOutputData(0);
                        smartOutputData.LIZLLL(Boolean.TRUE, "empty_sdk");
                        return smartOutputData;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(config, name);
                        Intrinsics.checkNotNullParameter(name, "name");
                        Intrinsics.checkNotNullParameter(config, "sceneConfig");
                    }

                    @Override // X.C131Z
                    public final void LJI(SmartInputData inputData, SmartService.Callback callback) {
                        Intrinsics.checkNotNullParameter(inputData, "inputData");
                        SmartOutputData smartOutputData = new SmartOutputData(0);
                        smartOutputData.LIZLLL(Boolean.TRUE, "empty_sdk");
                        callback.onSmartResult(smartOutputData);
                    }

                    @Override // X.AnonymousClass1328
                    public final void LJIIIZ(int i, JSONObject json, C19948512ue params) throws JSONException {
                        Intrinsics.checkNotNullParameter(json, "json");
                        Intrinsics.checkNotNullParameter(params, "params");
                        if (i == 2) {
                            json.putOpt("sdk_duration", 0);
                            json.putOpt("sdk_success", 0);
                            json.putOpt("sdk_type", "empty");
                        }
                    }
                };
            }
            return null;
        }
        return null;
    }
}
