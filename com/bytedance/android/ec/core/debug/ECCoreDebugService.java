package com.bytedance.android.ec.core.debug;

import android.content.Context;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.address.AddressSDK;
import com.bytedance.android.ec.core.address.FindAddressRecord;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.IMonitorService;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.ec.core.vmsdk.IVmSdkService;
import com.bytedance.android.ec.core.vmsdk.JsWorkerWrapper;
import com.bytedance.android.ec.core.vmsdk.VmSdkConfig;
import com.bytedance.android.ec.core.vmsdk.VmSdkSetting;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.host.api.location.ECLocation;
import com.bytedance.android.ec.local.api.IAddressSDKProxy;
import com.bytedance.android.ec.local.api.IECCoreDebugService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS225S1100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECCoreDebugService implements IECCoreDebugService {
    @Override // com.bytedance.android.ec.local.api.IECCoreDebugService
    public IAddressSDKProxy getAddressSDKProxy() {
        return new IAddressSDKProxy() { // from class: X.1GbF
            @Override // com.bytedance.android.ec.local.api.IAddressSDKProxy
            public final boolean isEnableSDK() {
                AddressSDK addressSDK = AddressSDK.LIZ;
                return AddressSDK.LJ;
            }

            @Override // com.bytedance.android.ec.local.api.IAddressSDKProxy
            public final void clearRecord() {
                ((LinkedList) FindAddressRecord.LIZ.getValue()).clear();
            }

            @Override // com.bytedance.android.ec.local.api.IAddressSDKProxy
            public final void clearSession() {
                AddressSDK addressSDK = AddressSDK.LIZ;
                AddressSDK.LIZIZ.LIZLLL.LIZ();
            }

            @Override // com.bytedance.android.ec.local.api.IAddressSDKProxy
            public final void forceActiveAddressExpired() {
                AddressSDK.LIZIZ.LIZIZ.LIZ = C2339531GbE.LJIIIZ() - 1;
            }

            @Override // com.bytedance.android.ec.local.api.IAddressSDKProxy
            public final boolean isSettingAvailable() {
                AddressSDK addressSDK = AddressSDK.LIZ;
                return !AddressSDK.LIZIZ.LJI.LIZ;
            }

            @Override // com.bytedance.android.ec.local.api.IAddressSDKProxy
            public final void startUpdateCycle() {
                AddressSDK addressSDK = AddressSDK.LIZ;
                ThreadUtilKt.LIZ(new ALambdaS225S1100000_51((String) null, (String) null, (Function1<? super ECLocation, Unit>) 0));
            }

            @Override // com.bytedance.android.ec.local.api.IAddressSDKProxy
            public final JSONObject getAddressState() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                AddressSDK addressSDK = AddressSDK.LIZ;
                C2339441Gb5 c2339441Gb5 = AddressSDK.LIZIZ;
                jSONObject.put("active", c2339441Gb5.LIZIZ.LIZIZ());
                jSONObject.put("latest", c2339441Gb5.LIZJ.LIZIZ());
                jSONObject.put("session", c2339441Gb5.LIZLLL.LIZIZ());
                jSONObject.put("show_dialog_times", c2339441Gb5.LJ);
                return jSONObject;
            }

            @Override // com.bytedance.android.ec.local.api.IAddressSDKProxy
            public final List<JSONObject> getFindAddressRecord() throws JSONException {
                JSONObject jSONObjectAnyToJSONObject;
                Lazy lazy = FindAddressRecord.LIZ;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((AbstractSequentialList) FindAddressRecord.LIZ.getValue()).iterator();
                while (it.hasNext()) {
                    C2339581GbJ c2339581GbJ = (C2339581GbJ) it.next();
                    c2339581GbJ.getClass();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("timestamp", c2339581GbJ.LIZ);
                    jSONObject.put("cur_btm", c2339581GbJ.LIZIZ);
                    C1F71 c1f71 = c2339581GbJ.LIZJ;
                    JSONObject jSONObjectAnyToJSONObject2 = null;
                    if (c1f71 != null) {
                        jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(GsonUtil.LIZ(), c1f71);
                    } else {
                        jSONObjectAnyToJSONObject = null;
                    }
                    jSONObject.put("cur_item", jSONObjectAnyToJSONObject);
                    C1F71 c1f712 = c2339581GbJ.LIZLLL;
                    if (c1f712 != null) {
                        jSONObjectAnyToJSONObject2 = FastJSONObject.anyToJSONObject(GsonUtil.LIZ(), c1f712);
                    }
                    jSONObject.put("pre_main_item", jSONObjectAnyToJSONObject2);
                    jSONObject.put("expect_address_type", c2339581GbJ.LJ);
                    jSONObject.put("actual_address_type", c2339581GbJ.LJFF);
                    jSONObject.put("actual_address", c2339581GbJ.LJI);
                    arrayList.add(jSONObject);
                }
                return arrayList;
            }
        };
    }

    @Override // com.bytedance.android.ec.local.api.IECCoreDebugService
    public String getExperimentsClassName() {
        return ECExperiments.class.getCanonicalName();
    }

    @Override // com.bytedance.android.ec.local.api.IECCoreDebugService
    public String getSettingClassName() {
        return ECSettingKeys.class.getCanonicalName();
    }

    @Override // com.bytedance.android.ec.local.api.IECCoreDebugService
    public Object getVmSdkResourcesConfig() {
        return VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG();
    }

    @Override // com.bytedance.android.ec.local.api.IECCoreDebugService
    public void openSchema(Context context, String schema) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        ECLiveHybridUtil.LIZLLL(context, schema, null, false, false);
    }

    @Override // com.bytedance.android.ec.local.api.IECCoreDebugService
    public void registerJsEventSubscriber(String key, Object subscriber) {
        IECJsEventSubscriber iECJsEventSubscriber;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        if ((subscriber instanceof IECJsEventSubscriber) && (iECJsEventSubscriber = (IECJsEventSubscriber) subscriber) != null) {
            ECLiveHybridUtil.registerJsEventSubscriber(key, iECJsEventSubscriber);
        }
    }

    @Override // com.bytedance.android.ec.local.api.IECCoreDebugService
    public void unregisterJsEventSubscriber(String key, Object subscriber) {
        IECJsEventSubscriber iECJsEventSubscriber;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        if ((subscriber instanceof IECJsEventSubscriber) && (iECJsEventSubscriber = (IECJsEventSubscriber) subscriber) != null) {
            ECLiveHybridUtil.unregisterJsEventSubscriber(key, iECJsEventSubscriber);
        }
    }

    @Override // com.bytedance.android.ec.local.api.IECCoreDebugService
    public void monitor(Context context, String scene, String params, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(params, "params");
        IMonitorService iMonitorService = (IMonitorService) ECSdk.INSTANCE.getService(IMonitorService.class);
        if (iMonitorService != null) {
            iMonitorService.monitor(context, scene, params, str, str2);
        }
    }

    @Override // com.bytedance.android.ec.local.api.IECCoreDebugService
    public void executeJsFunction(Context context, String script, String workerName, String funcName, String... params) {
        JsWorkerWrapper jsWorker;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(script, "script");
        Intrinsics.checkNotNullParameter(workerName, "workerName");
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            IVmSdkService iVmSdkService = (IVmSdkService) ECSdk.INSTANCE.getService(IVmSdkService.class);
            if (iVmSdkService != null && (jsWorker = iVmSdkService.getJsWorker(context, new VmSdkConfig(script, workerName, false, null, null, 508))) != null) {
                jsWorker.executeJsFunction(funcName, (String[]) Arrays.copyOf(params, params.length));
            } else {
                jsWorker = null;
            }
            Result.m1866constructorimpl(jsWorker);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.deb.ecc11", "exejsfun1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
