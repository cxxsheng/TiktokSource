package com.bytedance.android.ec.hybrid.data.entity;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridConfigDTO implements Serializable {

    @SerializedName("api_config")
    public ECHybridApiConfigDTO apiConfig;

    @SerializedName("bundle_version")
    public String bundleVersion;

    @SerializedName("category_api_config")
    public ECHybridApiConfigDTO categoryApiConfig;

    @SerializedName("experiment_config")
    public ECExperimentConfigDTO experimentConfig;

    @SerializedName("min_support_app_version")
    public String minSupportAppVersion;

    @SerializedName("native_templates")
    public List<NativeTemplateItem> nativeTemplates;

    @SerializedName("prefetch_images")
    public List<ECImageDTO> prefetchImages;

    @SerializedName("preload_tmp_config_v2")
    public ECPreloadConfigDTO preloadTemplateConfig;

    @SerializedName("preload_tmp_config_v3")
    public List<ECPreloadConfigItemV3> preloadTemplateConfigV3;
    public Map<String, Integer> schemaMap;
    public final Lazy preloadExtraList$delegate = LazyKt__LazyJVMKt.lazy((ECHybridConfigDTO$preloadExtraList$2) new Function0<List<ECPreloadConfigItemV3>>() { // from class: com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO$preloadExtraList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<ECPreloadConfigItemV3> invoke() {
            return new ArrayList();
        }
    });
    public final int OS_ANDROID = 1;
    public final int OS_IOS = 2;

    public final ECHybridApiConfigDTO getApiConfig() {
        return this.apiConfig;
    }

    public final String getBundleVersion() {
        return this.bundleVersion;
    }

    public final ECHybridApiConfigDTO getCategoryApiConfig() {
        return this.categoryApiConfig;
    }

    public final ECExperimentConfigDTO getExperimentConfig() {
        return this.experimentConfig;
    }

    public final String getMinSupportAppVersion() {
        return this.minSupportAppVersion;
    }

    public final List<NativeTemplateItem> getNativeTemplates() {
        return this.nativeTemplates;
    }

    public final int getOS_ANDROID() {
        return this.OS_ANDROID;
    }

    public final int getOS_IOS() {
        return this.OS_IOS;
    }

    public final List<ECImageDTO> getPrefetchImages() {
        return this.prefetchImages;
    }

    public final ECPreloadConfigDTO getPreloadTemplateConfig() {
        return this.preloadTemplateConfig;
    }

    public final List<ECPreloadConfigItemV3> getPreloadTemplateConfigV3() {
        return this.preloadTemplateConfigV3;
    }

    public final Map<String, Integer> getSchemaMap() {
        return this.schemaMap;
    }

    public final List<ECPreloadConfigItemV3> getPreloadExtraMap() {
        return getPreloadExtraList();
    }

    public final List<ECPreloadConfigItemV3> getPreloadExtraList() {
        return (List) this.preloadExtraList$delegate.getValue();
    }

    public final void setApiConfig(ECHybridApiConfigDTO eCHybridApiConfigDTO) {
        this.apiConfig = eCHybridApiConfigDTO;
    }

    public final void setBundleVersion(String str) {
        this.bundleVersion = str;
    }

    public final void setCategoryApiConfig(ECHybridApiConfigDTO eCHybridApiConfigDTO) {
        this.categoryApiConfig = eCHybridApiConfigDTO;
    }

    public final void setExperimentConfig(ECExperimentConfigDTO eCExperimentConfigDTO) {
        this.experimentConfig = eCExperimentConfigDTO;
    }

    public final void setMinSupportAppVersion(String str) {
        this.minSupportAppVersion = str;
    }

    public final void setNativeTemplates(List<NativeTemplateItem> list) {
        this.nativeTemplates = list;
    }

    public final void setPrefetchImages(List<ECImageDTO> list) {
        this.prefetchImages = list;
    }

    public final void setPreloadTemplateConfig(ECPreloadConfigDTO eCPreloadConfigDTO) {
        this.preloadTemplateConfig = eCPreloadConfigDTO;
    }

    public final void setPreloadTemplateConfigV3(List<ECPreloadConfigItemV3> list) {
        this.preloadTemplateConfigV3 = list;
    }

    public final void setSchemaMap(Map<String, Integer> map) {
        this.schemaMap = map;
    }

    public final String getTopBarSchema(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        List<ECPreloadConfigItemV3> list = this.preloadTemplateConfigV3;
        if (list != null) {
            for (ECPreloadConfigItemV3 eCPreloadConfigItemV3 : list) {
                if (eCPreloadConfigItemV3.getSchema() != null && Intrinsics.areEqual(eCPreloadConfigItemV3.getSchemaType(), type)) {
                    return eCPreloadConfigItemV3.getSchema();
                }
            }
            return null;
        }
        return null;
    }

    public final Map<String, Integer> getPreloadSchemaMap(String str) {
        Object objCreateFailure;
        Map<String, Integer> androidPreloadMap;
        Map<String, Integer> map = this.schemaMap;
        if (map != null) {
            return map;
        }
        if (str != null) {
            try {
                objCreateFailure = Double.valueOf(Double.parseDouble(str));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.hy.dat.ent1.ech24", "gprescma", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1872isFailureimpl(objCreateFailure);
        }
        if (this.preloadTemplateConfigV3 != null) {
            this.schemaMap = new LinkedHashMap();
            List<ECPreloadConfigItemV3> list = this.preloadTemplateConfigV3;
            Intrinsics.checkNotNull(list);
            for (ECPreloadConfigItemV3 eCPreloadConfigItemV3 : list) {
                Map<String, Integer> map2 = this.schemaMap;
                Intrinsics.checkNotNull(map2);
                String schema = eCPreloadConfigItemV3.getSchema();
                Intrinsics.checkNotNull(schema);
                Integer preloadNum = eCPreloadConfigItemV3.getPreloadNum();
                Intrinsics.checkNotNull(preloadNum);
                map2.put(schema, preloadNum);
                getPreloadExtraList().add(eCPreloadConfigItemV3);
            }
            return this.schemaMap;
        }
        ECPreloadConfigDTO eCPreloadConfigDTO = this.preloadTemplateConfig;
        if (eCPreloadConfigDTO == null || (androidPreloadMap = eCPreloadConfigDTO.getAndroidPreloadMap()) == null) {
            return null;
        }
        Map<String, Integer> mutableMap = MapsKt__MapsKt.toMutableMap(androidPreloadMap);
        this.schemaMap = mutableMap;
        return mutableMap;
    }
}
