package com.bytedance.android.ad.sdk.pitaya;

import X.C21449418q9;
import X.C475110IdO;
import X.C778940UaH;
import X.C912990Zl0;
import X.InterfaceC21432918nU;
import X.InterfaceC21449618qB;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.api.pitaya.IAdPitayaDepend;
import com.bytedance.android.ad.sdk.api.pitaya.proxy.PitayaLynxModuleProxy;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYPackageCallback;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYRequestConfig;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.pitaya.lynx.PitayaLynxModule;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AdPitayaDependImpl implements IAdPitayaDepend {
    public static final C21449418q9 Companion = new C21449418q9();
    public IPitayaCore core;

    @Override // com.bytedance.android.ad.sdk.api.pitaya.IAdPitayaDepend
    public boolean isReady() {
        IPitayaCore core = getCore();
        if (core == null || !core.isReady()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ad.sdk.api.pitaya.IAdPitayaDepend
    public PitayaLynxModuleProxy providePitayaLynxModule() {
        String hostAppId = getHostAppId();
        if (hostAppId != null) {
            return new PitayaLynxModuleProxy(PitayaLynxModule.class, hostAppId);
        }
        return null;
    }

    private final String getHostAppId() {
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDASdkServiceManager.Companion.getService(IAppContextDepend.class, null);
        if (iAppContextDepend == null) {
            return null;
        }
        return iAppContextDepend.getAppId();
    }

    public final IPitayaCore getCore() {
        IPitayaCore core;
        if (this.core == null) {
            String hostAppId = getHostAppId();
            if (hostAppId != null) {
                core = PitayaCoreFactory.getCore(hostAppId);
            } else {
                core = null;
            }
            this.core = core;
        }
        return this.core;
    }

    @Override // com.bytedance.android.ad.sdk.api.pitaya.IAdPitayaDepend
    public void downloadBusinessPackage(final String businessName) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        IPitayaCore core = getCore();
        if (core != null) {
            core.downloadPackage(businessName, new PTYPackageCallback() { // from class: com.bytedance.android.ad.sdk.pitaya.AdPitayaDependImpl.downloadBusinessPackage.1
                @Override // com.bytedance.pitaya.api.PTYPackageCallback
                public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) {
                }
            });
        }
    }

    @Override // com.bytedance.android.ad.sdk.api.pitaya.IAdPitayaDepend
    public void registerOnSetupCallback(final InterfaceC21449618qB callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        HostSetupWatcher hostSetupWatcher = HostSetupWatcher.INSTANCE;
        if (hostSetupWatcher.isHostSetup()) {
            callback.LIZ();
        } else {
            hostSetupWatcher.registerHostSetupListener(new HostSetupListener() { // from class: com.bytedance.android.ad.sdk.pitaya.AdPitayaDependImpl.registerOnSetupCallback.1
                @Override // com.bytedance.pitaya.api.mutilinstance.HostSetupListener
                public void onHostSetup(boolean z) {
                    if (z) {
                        callback.LIZ();
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.ad.sdk.api.pitaya.IAdPitayaDepend
    public void updateBusinessPackage(String businessName, boolean z) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        IPitayaCore core = getCore();
        if (core != null) {
            IPitayaCore.DefaultImpls.requestUpdate$default(core, businessName, new PTYRequestConfig(z, null), null, 4, null);
        }
    }

    @Override // com.bytedance.android.ad.sdk.api.pitaya.IAdPitayaDepend
    public void inference(final String businessName, final C912990Zl0 taskConfig, final InterfaceC21432918nU interfaceC21432918nU, final JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        IPitayaCore core = getCore();
        if (core != null) {
            core.queryPackage(businessName, new PTYPackageCallback() { // from class: com.bytedance.android.ad.sdk.pitaya.AdPitayaDependImpl.inference.1
                @Override // com.bytedance.pitaya.api.PTYPackageCallback
                public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) {
                    C475110IdO c475110IdOLIZ;
                    if (z) {
                        IPitayaCore core2 = AdPitayaDependImpl.this.getCore();
                        if (core2 != null) {
                            String str = businessName;
                            PTYTaskData pTYTaskData = new PTYTaskData(jSONObject);
                            C912990Zl0 c912990Zl0 = taskConfig;
                            PTYTaskConfig pTYTaskConfig = new PTYTaskConfig(c912990Zl0.LIZ, c912990Zl0.LIZIZ, c912990Zl0.LIZJ);
                            final InterfaceC21432918nU interfaceC21432918nU2 = interfaceC21432918nU;
                            core2.runTask(str, pTYTaskData, pTYTaskConfig, new PTYTaskResultCallback() { // from class: com.bytedance.android.ad.sdk.pitaya.AdPitayaDependImpl$inference$1$onResult$1
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r4v0 */
                                /* JADX WARN: Type inference failed for: r4v2, types: [X.0UaH] */
                                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                                public void onResult(boolean z2, PTYError pTYError2, PTYTaskData pTYTaskData2, PTYPackageInfo pTYPackageInfo2) {
                                    C475110IdO c475110IdOLIZ2;
                                    JSONObject params;
                                    InterfaceC21432918nU interfaceC21432918nU3 = interfaceC21432918nU2;
                                    if (interfaceC21432918nU3 != null) {
                                        C778940UaH c778940UaH = 0;
                                        if (pTYError2 != null) {
                                            AdPitayaDependImpl.Companion.getClass();
                                            c475110IdOLIZ2 = C21449418q9.LIZ(pTYError2);
                                        } else {
                                            c475110IdOLIZ2 = null;
                                        }
                                        if (pTYTaskData2 != null) {
                                            params = pTYTaskData2.getParams();
                                        } else {
                                            params = null;
                                        }
                                        if (pTYPackageInfo2 != null) {
                                            AdPitayaDependImpl.Companion.getClass();
                                            c778940UaH = new Object(Integer.valueOf(pTYPackageInfo2.getTaskType()), Integer.valueOf(pTYPackageInfo2.getFrom()), pTYPackageInfo2.getName(), pTYPackageInfo2.getVersion(), pTYPackageInfo2.getDeployment(), pTYPackageInfo2.getBuildTime()) { // from class: X.0UaH
                                                public final String LIZ;
                                                public final String LIZIZ;
                                                public final String LIZJ;
                                                public final Integer LIZLLL;
                                                public final Integer LJ;
                                                public final String LJFF;

                                                public final boolean equals(Object obj) {
                                                    if (this == obj) {
                                                        return true;
                                                    }
                                                    if (!(obj instanceof C778940UaH)) {
                                                        return false;
                                                    }
                                                    C778940UaH c778940UaH2 = (C778940UaH) obj;
                                                    return Intrinsics.areEqual(this.LIZ, c778940UaH2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c778940UaH2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c778940UaH2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c778940UaH2.LIZLLL) && Intrinsics.areEqual(this.LJ, c778940UaH2.LJ) && Intrinsics.areEqual(this.LJFF, c778940UaH2.LJFF);
                                                }

                                                public final int hashCode() {
                                                    String str2 = this.LIZ;
                                                    int iHashCode = (str2 == null ? 0 : str2.hashCode()) * 31;
                                                    String str3 = this.LIZIZ;
                                                    int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
                                                    String str4 = this.LIZJ;
                                                    int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
                                                    Integer num = this.LIZLLL;
                                                    int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
                                                    Integer num2 = this.LJ;
                                                    int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
                                                    String str5 = this.LJFF;
                                                    return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
                                                }

                                                public final String toString() {
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("PitayaPackageInfoProxy(name=");
                                                    sb.append(this.LIZ);
                                                    sb.append(", version=");
                                                    sb.append(this.LIZIZ);
                                                    sb.append(", deployment=");
                                                    sb.append(this.LIZJ);
                                                    sb.append(", taskType=");
                                                    sb.append(this.LIZLLL);
                                                    sb.append(", from=");
                                                    sb.append(this.LJ);
                                                    sb.append(", buildTime=");
                                                    sb.append(this.LJFF);
                                                    sb.append(')');
                                                    return StringBuilderCache.release(sb);
                                                }

                                                {
                                                    this.LIZ = str;
                                                    this.LIZIZ = str;
                                                    this.LIZJ = str;
                                                    this.LIZLLL = num;
                                                    this.LJ = num;
                                                    this.LJFF = str;
                                                }
                                            };
                                        }
                                        interfaceC21432918nU3.LIZ(z2, c475110IdOLIZ2, params, c778940UaH);
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    InterfaceC21432918nU interfaceC21432918nU3 = interfaceC21432918nU;
                    if (interfaceC21432918nU3 != null) {
                        if (pTYError != null) {
                            AdPitayaDependImpl.Companion.getClass();
                            c475110IdOLIZ = C21449418q9.LIZ(pTYError);
                        } else {
                            c475110IdOLIZ = null;
                        }
                        interfaceC21432918nU3.LIZ(false, c475110IdOLIZ, null, null);
                    }
                    AdPitayaDependImpl.this.downloadBusinessPackage(businessName);
                }
            });
        }
    }
}
