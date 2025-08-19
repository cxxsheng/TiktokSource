package com.bytedance.android.ad.sdk.impl.gecko;

import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.api.gecko.AdGeckoUtils;
import com.bytedance.android.ad.sdk.impl.gecko.AdGeckoManager;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdGeckoManager {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    public enum UpdateStage {
        DOWNLOAD("download"),
        ACTIVATE("activate");

        public final String desc;

        public final String getDesc() {
            return this.desc;
        }

        UpdateStage(String str) {
            this.desc = str;
        }
    }

    public enum UpdateStatus {
        SUCCESS("success"),
        ERROR("error");

        public final String desc;

        public final String getDesc() {
            return this.desc;
        }

        UpdateStatus(String str) {
            this.desc = str;
        }
    }

    public static void LIZ() {
        AtomicBoolean atomicBoolean = LIZ;
        if (!atomicBoolean.get()) {
            atomicBoolean.set(true);
            GeckoGlobalManager.inst().registerGecko(new AdGeckoRegister());
            GeckoGlobalManager.registerGeckoUpdateListener(new GeckoUpdateListener() { // from class: X.0qcB
                public final String LIZ = AdGeckoUtils.LIZ();

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onLocalNewestVersion(LocalPackageModel localPackageModel) {
                    String accessKey;
                    if (localPackageModel != null) {
                        accessKey = localPackageModel.getAccessKey();
                    } else {
                        accessKey = null;
                    }
                    Intrinsics.areEqual(accessKey, this.LIZ);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onUpdateStart(UpdatePackage updatePackage) {
                    String accessKey;
                    if (updatePackage != null) {
                        accessKey = updatePackage.getAccessKey();
                    } else {
                        accessKey = null;
                    }
                    Intrinsics.areEqual(accessKey, this.LIZ);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onActivateSuccess(UpdatePackage updatePackage) throws JSONException {
                    String accessKey;
                    if (updatePackage != null) {
                        accessKey = updatePackage.getAccessKey();
                    } else {
                        accessKey = null;
                    }
                    if (!Intrinsics.areEqual(accessKey, this.LIZ)) {
                        return;
                    }
                    AdGeckoManager.LIZIZ(updatePackage.getChannel(), AdGeckoManager.UpdateStage.ACTIVATE, AdGeckoManager.UpdateStatus.SUCCESS);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onDownloadSuccess(UpdatePackage updatePackage) throws JSONException {
                    String accessKey;
                    if (updatePackage != null) {
                        accessKey = updatePackage.getAccessKey();
                    } else {
                        accessKey = null;
                    }
                    if (!Intrinsics.areEqual(accessKey, this.LIZ)) {
                        return;
                    }
                    AdGeckoManager.LIZIZ(updatePackage.getChannel(), AdGeckoManager.UpdateStage.DOWNLOAD, AdGeckoManager.UpdateStatus.SUCCESS);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onActivateFail(UpdatePackage updatePackage, Throwable th) throws JSONException {
                    String accessKey;
                    if (updatePackage != null) {
                        accessKey = updatePackage.getAccessKey();
                    } else {
                        accessKey = null;
                    }
                    if (!Intrinsics.areEqual(accessKey, this.LIZ)) {
                        return;
                    }
                    AdGeckoManager.LIZIZ(updatePackage.getChannel(), AdGeckoManager.UpdateStage.ACTIVATE, AdGeckoManager.UpdateStatus.ERROR);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onDownloadFail(UpdatePackage updatePackage, Throwable th) throws JSONException {
                    String accessKey;
                    if (updatePackage != null) {
                        accessKey = updatePackage.getAccessKey();
                    } else {
                        accessKey = null;
                    }
                    if (!Intrinsics.areEqual(accessKey, this.LIZ)) {
                        return;
                    }
                    AdGeckoManager.LIZIZ(updatePackage.getChannel(), AdGeckoManager.UpdateStage.DOWNLOAD, AdGeckoManager.UpdateStatus.ERROR);
                }
            });
        }
    }

    public static void LIZIZ(String str, UpdateStage stage, UpdateStatus status) throws JSONException {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(status, "status");
        BDASdkServiceManager.Companion companion = BDASdkServiceManager.Companion;
        String appId = null;
        IAdEventDepend iAdEventDepend = (IAdEventDepend) companion.getService(IAdEventDepend.class, null);
        if (iAdEventDepend != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("params_for_special", "unify_ad_sdk");
            jSONObject.putOpt("channel", str);
            IAppContextDepend iAppContextDepend = (IAppContextDepend) companion.getService(IAppContextDepend.class, null);
            if (iAppContextDepend != null) {
                appId = iAppContextDepend.getAppId();
            }
            jSONObject.putOpt(Constants.APP_ID, appId);
            jSONObject.putOpt("stage", stage.getDesc());
            jSONObject.putOpt("status", status.getDesc());
            iAdEventDepend.onEventV3("bdad_gecko_resource_action", jSONObject);
        }
    }
}
