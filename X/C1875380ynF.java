package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.utils.AppEventUtils;
import com.bytedance.creationkit.jni.NPGenericTemplateService;
import com.bytedance.creationkit.jni.NPRecommendAlgorithmFetchCallback;
import com.bytedance.creationkit.jni.ResourceError;
import com.bytedance.ies.ckresource_combined_impl.gson.GsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.effectmanager.IFetchModelListener;
import com.ss.ugc.android.davinciresource.jni.DAVResource;
import com.ss.ugc.android.davinciresource.jni.DavResourceExtraData;
import com.ss.ugc.android.davinciresource.jni.MapStringString;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ynF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875380ynF implements InterfaceC1875320yn9 {
    @Override // X.InterfaceC1875320yn9
    public final boolean LJ(ArrayList<String> requirements) {
        Intrinsics.checkNotNullParameter(requirements, "requirements");
        return NPGenericTemplateService.isRecommendAlgorithmReady(new ArrayList(requirements));
    }

    @Override // X.InterfaceC1875320yn9
    public final void LJFF(final String[] requirements, final C1875310yn8 listener) {
        Intrinsics.checkNotNullParameter(requirements, "requirements");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        NPRecommendAlgorithmFetchCallback nPRecommendAlgorithmFetchCallback = new NPRecommendAlgorithmFetchCallback() { // from class: X.0yni
            public int LIZ;
            public int LIZIZ;
            public int LIZJ;
            public final List<Integer> LIZLLL = new ArrayList();
            public final List<String> LJ = new ArrayList();
            public long LJFF;
            public long LJI;

            public final void LIZ() {
                String str;
                int i = this.LIZ;
                int i2 = this.LIZIZ;
                int i3 = i + i2;
                String[] strArr = requirements;
                if (i3 == strArr.length) {
                    if (i2 == 0) {
                        listener.onSuccess(strArr);
                    } else {
                        IFetchModelListener iFetchModelListener = listener;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fetch algorithm model failed! Total model count is ");
                        sb.append(requirements.length);
                        sb.append(", success count ");
                        sb.append(this.LIZ);
                        sb.append(", failed count ");
                        sb.append(this.LIZIZ);
                        iFetchModelListener.onFailed(new Exception(StringBuilderCache.release(sb)));
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    long j = jCurrentTimeMillis;
                    String[] strArr2 = requirements;
                    linkedHashMap.put("total_duration", String.valueOf(System.currentTimeMillis() - j));
                    linkedHashMap.put("total_resources_count", String.valueOf(strArr2.length));
                    linkedHashMap.put("hit_cache_count", String.valueOf(this.LIZJ));
                    linkedHashMap.put("success_download_count", String.valueOf(this.LIZ));
                    linkedHashMap.put("total_file_size", String.valueOf(this.LJI));
                    linkedHashMap.put("total_download_duration", String.valueOf(this.LJFF));
                    if (this.LIZIZ == 0) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    linkedHashMap.put("success", str);
                    GsonUtils gsonUtils = GsonUtils.LIZIZ;
                    String json = GsonProtectorUtils.toJson(gsonUtils.getINSTANCE(), this.LIZLLL);
                    Intrinsics.checkNotNullExpressionValue(json, "GsonUtils.INSTANCE.toJson(errCodeList)");
                    linkedHashMap.put("error_code", json);
                    String json2 = GsonProtectorUtils.toJson(gsonUtils.getINSTANCE(), this.LJ);
                    Intrinsics.checkNotNullExpressionValue(json2, "GsonUtils.INSTANCE.toJson(errMsgList)");
                    linkedHashMap.put("error_msg", json2);
                    AppEventUtils.LIZ("prefetch_recommend_algorithm", linkedHashMap);
                }
            }

            @Override // com.bytedance.creationkit.jni.NPRecommendAlgorithmFetchCallback
            public final void onFailure(ResourceError resourceError) {
                String resourceId;
                DAVResource davResource;
                DAVResource davResource2;
                String resourceId2;
                synchronized (this) {
                    this.LIZIZ++;
                    if (resourceError != null && (davResource2 = resourceError.getDavResource()) != null && (resourceId2 = davResource2.getResourceId()) != null) {
                    }
                    StringBuilder sb = new StringBuilder("download Algorithm Model failed, resourceId:");
                    String errMsg = null;
                    if (resourceError == null || (davResource = resourceError.getDavResource()) == null) {
                        resourceId = null;
                    } else {
                        resourceId = davResource.getResourceId();
                    }
                    sb.append((Object) resourceId);
                    sb.append(", errorMsg:");
                    if (resourceError != null) {
                        errMsg = resourceError.getErrMsg();
                    }
                    sb.append((Object) errMsg);
                    C1874860ymP.LIZ("default_ep_effect_platform_fetch_model ", sb.toString());
                    if (resourceError != null) {
                        ((ArrayList) this.LIZLLL).add(Integer.valueOf(resourceError.getErrCode()));
                        List<String> list = this.LJ;
                        String errMsg2 = resourceError.getErrMsg();
                        Intrinsics.checkNotNullExpressionValue(errMsg2, "error.errMsg");
                        ((ArrayList) list).add(errMsg2);
                    }
                    LIZ();
                }
            }

            @Override // com.bytedance.creationkit.jni.NPRecommendAlgorithmFetchCallback
            public final void onSuccess(DAVResource dAVResource) {
                long j;
                DavResourceExtraData extraData;
                MapStringString extraMap;
                String str;
                DavResourceExtraData extraData2;
                MapStringString extraMap2;
                String str2;
                synchronized (this) {
                    this.LIZ++;
                    if (dAVResource != null) {
                        String resourceId = dAVResource.getResourceId();
                        if (resourceId != null) {
                        }
                        if (dAVResource != null && dAVResource.getFromCacheFlag()) {
                            this.LIZJ++;
                        }
                    }
                    long j2 = 0;
                    if (dAVResource == null || (extraData2 = dAVResource.getExtraData()) == null || (extraMap2 = extraData2.getExtraMap()) == null || (str2 = (String) extraMap2.get("download_duration")) == null) {
                        j = 0;
                    } else {
                        j = Long.parseLong(str2);
                    }
                    this.LJFF += j;
                    if (dAVResource != null && (extraData = dAVResource.getExtraData()) != null && (extraMap = extraData.getExtraMap()) != null && (str = (String) extraMap.get("file_size")) != null) {
                        j2 = Long.parseLong(str);
                    }
                    this.LJI += j2;
                    LIZ();
                }
            }
        };
        NPGenericTemplateService.fetchRecommendAlgorithm(new ArrayList(ArraysKt___ArraysKt.toList(requirements)), nPRecommendAlgorithmFetchCallback);
        nPRecommendAlgorithmFetchCallback.delete();
    }
}
