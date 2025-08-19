package X;

import bytekn.foundation.concurrent.lock.AtomicBoolean;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.bridge.network.NetResponse;
import com.ss.ugc.effectplatform.model.TagInfo;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import com.ss.ugc.effectplatform.model.net.DownloadableModelResponse;
import com.ss.ugc.effectplatform.task.BaseTask;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fe4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315811Fe4 extends BaseTask {
    public final EffectConfig LJIIIZ;
    public final C2315271FdC LJIIJ;
    public final int LJIIJJI;
    public final InterfaceC2315951FeI LJIIL;
    public final AtomicBoolean LJIILIIL;

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LIZLLL() {
        NetResponse netResponseFetchFromNetwork;
        ByteReadStream byteReadStream;
        String strLIZ;
        C2314461Fbt.LIZ();
        try {
            if (this.LIZLLL) {
                return;
            }
            NetRequest netRequestLJIIIZ = LJIIIZ();
            INetworkClient iNetworkClient = this.LJIIIZ.LJIL.LIZ;
            String str = null;
            if (iNetworkClient == null) {
                netResponseFetchFromNetwork = null;
            } else {
                netResponseFetchFromNetwork = iNetworkClient.fetchFromNetwork(netRequestLJIIIZ);
                if (netResponseFetchFromNetwork != null && (byteReadStream = netResponseFetchFromNetwork.LIZIZ) != null && (strLIZ = C2315881FeB.LIZ(byteReadStream)) != null) {
                    if (!C1020003s3.LIZIZ(strLIZ)) {
                        C2315631Fdm c2315631FdmLJIIJ = LJIIJ(strLIZ);
                        if (c2315631FdmLJIIJ != null) {
                            InterfaceC2315951FeI interfaceC2315951FeI = this.LJIIL;
                            if (interfaceC2315951FeI != null) {
                                interfaceC2315951FeI.LIZ(c2315631FdmLJIIJ);
                            }
                            this.LJIIIZ.getClass();
                            return;
                        }
                        InterfaceC2315951FeI interfaceC2315951FeI2 = this.LJIIL;
                        if (interfaceC2315951FeI2 != null) {
                            interfaceC2315951FeI2.onFail(new RuntimeException("result return null when parseResponse"));
                            return;
                        }
                        return;
                    }
                    InterfaceC2315951FeI interfaceC2315951FeI3 = this.LJIIL;
                    if (interfaceC2315951FeI3 != null) {
                        if (netResponseFetchFromNetwork != null) {
                            str = netResponseFetchFromNetwork.LIZLLL;
                        }
                        interfaceC2315951FeI3.onFail(new RuntimeException(Intrinsics.stringPlus("responseString is empty when convertToString, errorMsg: ", str)));
                        return;
                    }
                    return;
                }
            }
            InterfaceC2315951FeI interfaceC2315951FeI4 = this.LJIIL;
            if (interfaceC2315951FeI4 != null) {
                if (netResponseFetchFromNetwork != null) {
                    str = netResponseFetchFromNetwork.LIZLLL;
                }
                interfaceC2315951FeI4.onFail(new RuntimeException(Intrinsics.stringPlus("responseString return null when convertToString, errorMsg: ", str)));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.eff1.ta.FetchModelListTask", "exe", "java/lang/Exception", ProfileManager.VERSION);
            this.LJIIIZ.getClass();
            InterfaceC2315951FeI interfaceC2315951FeI5 = this.LJIIL;
            if (interfaceC2315951FeI5 != null) {
                interfaceC2315951FeI5.onFail(e);
            }
        }
    }

    public final NetRequest LJIIIZ() {
        String str;
        Object objCreateFailure;
        Object objCreateFailure2;
        HashMap map = new HashMap();
        String str2 = this.LJIIIZ.LIZJ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        map.put("sdk_version", str2);
        String str4 = this.LJIIIZ.LJII;
        if (str4 != null) {
            str3 = str4;
        }
        map.put("device_type", str3);
        if (this.LJIIIZ.LJJJJZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("model_mapping", str);
        EffectConfig.ModelFileEnv modelFileEnv = this.LJIIIZ.LJJIJL;
        if (modelFileEnv == null) {
            modelFileEnv = EffectConfig.ModelFileEnv.ONLINE;
        }
        map.put("status", String.valueOf(modelFileEnv.ordinal()));
        int i = this.LJIIJJI;
        if (i > 0) {
            map.put("busi_id", String.valueOf(i));
        }
        try {
            objCreateFailure = this.LJIIJ.LJFF("model/effect_local_config.json");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.eff1.ta.FetchModelListTask", "bure", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Object obj = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str5 = (String) objCreateFailure;
        if (str5 != null) {
            try {
                IJsonConverter iJsonConverter = this.LJIIIZ.LJIJJLI;
                if (iJsonConverter == null) {
                    objCreateFailure2 = null;
                } else {
                    objCreateFailure2 = (TagInfo) iJsonConverter.LIZ.convertJsonToObj(str5, TagInfo.class);
                }
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.u.eff1.ta.FetchModelListTask", "bure", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                obj = objCreateFailure2;
            }
            TagInfo tagInfo = (TagInfo) obj;
            if (tagInfo != null) {
                map.put("tag", tagInfo.getTag());
            }
        }
        EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
        EffectConfig effectConfig = this.LJIIIZ;
        effectRequestUtil.getClass();
        map.putAll(EffectRequestUtil.LIZ(effectConfig, false, true));
        return new NetRequest(C423000GbX.LIZ(map, Intrinsics.stringPlus(this.LJIIIZ.LJJIIZI, "/model/api/arithmetics")), null, HTTPMethod.GET, null, null, null, null, 250);
    }

    public final C2315631Fdm LJIIJ(String str) {
        DownloadableModelResponse downloadableModelResponse;
        Map<String, List<ModelInfo>> arithmetics;
        IJsonConverter iJsonConverter = this.LJIIIZ.LJIJJLI;
        if (iJsonConverter == null || (downloadableModelResponse = (DownloadableModelResponse) iJsonConverter.LIZ.convertJsonToObj(str, DownloadableModelResponse.class)) == null) {
            return null;
        }
        C2315331FdI c2315331FdI = new C2315331FdI();
        int status_code = downloadableModelResponse.getStatus_code();
        if (status_code == 0) {
            DownloadableModelResponse.Data data = downloadableModelResponse.getData();
            if (data != null && (arithmetics = data.getArithmetics()) != null) {
                for (Map.Entry<String, List<ModelInfo>> entry : arithmetics.entrySet()) {
                    String key = entry.getKey();
                    entry.getValue();
                    List<ModelInfo> list = arithmetics.get(key);
                    if (list != null) {
                        Iterator<ModelInfo> it = list.iterator();
                        while (it.hasNext()) {
                            c2315331FdI.LIZ(key, it.next());
                        }
                    } else {
                        "modelInfo list is null".toString();
                        throw new IllegalStateException("modelInfo list is null");
                    }
                }
                return new C2315631Fdm(c2315331FdI);
            }
            throw new IllegalStateException("status_code == 0 but data == null, indicates there may be an internal server error");
        }
        throw new IllegalStateException("status code == " + status_code + " , indicates there is no model config from server, sdk version is " + ((Object) this.LJIIIZ.LIZJ));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2315811Fe4(EffectConfig config, C2315271FdC buildInAssetsManager, int i, C2315091Fcu c2315091Fcu) {
        super(null, null);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(buildInAssetsManager, "buildInAssetsManager");
        this.LJIIIZ = config;
        this.LJIIJ = buildInAssetsManager;
        this.LJIIJJI = i;
        this.LJIIL = c2315091Fcu;
        this.LJIILIIL = new AtomicBoolean(false);
    }
}
