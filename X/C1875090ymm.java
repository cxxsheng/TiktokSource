package X;

import Y.ARunnableS168S0200000_37;
import Y.ARunnableS373S0100000_37;
import com.GlobalProxyLancet;
import com.bytedance.creationkit.domainservice.core.NetRequestTask;
import com.bytedance.creationkit.domainservice.core.RecommendSchedulerImpl$extractAssetFeature$2;
import com.bytedance.creationkit.domainservice.extractor.FeatureExtractorConfig;
import com.bytedance.creationkit.domainservice.extractor.FeatureExtractorImpl;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendList;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* renamed from: X.0ymm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875090ymm implements InterfaceC1875170ymu {
    public final C1875180ymv LIZ;
    public final List<C1875110ymo> LIZIZ;
    public final Map<String, Job> LIZJ;
    public final Map<String, InterfaceC1875050ymi> LIZLLL;
    public final Map<C1875110ymo, C1758280vkN> LJ;

    @Override // X.InterfaceC1875170ymu
    public final void cancelAll() {
        C1875470ynO.LIZ().scheduleDirect(new ARunnableS373S0100000_37(this, 1));
    }

    public C1875090ymm(C1875180ymv config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = new CopyOnWriteArrayList();
        this.LIZJ = new ConcurrentHashMap();
        this.LIZLLL = new ConcurrentHashMap();
        this.LJ = new ConcurrentHashMap();
    }

    @Override // X.InterfaceC1875170ymu
    public final void LIZJ(List materials, C1875260yn3 c1875260yn3, final C1875200ymx callback) {
        Intrinsics.checkNotNullParameter(materials, "materials");
        Intrinsics.checkNotNullParameter(callback, "callback");
        new NetRequestTask(this.LIZ, materials, c1875260yn3, new C1875200ymx() { // from class: X.0ymw
            @Override // X.C1875200ymx, X.InterfaceC1875210ymy
            public final void LIZ(CKGenericTemplateRecommendData response) {
                Integer numValueOf;
                CKGenericTemplateRecommendList cKGenericTemplateRecommendList;
                List<CKGenericTemplateModel> template;
                Intrinsics.checkNotNullParameter(response, "response");
                HashMap<String, CKGenericTemplateRecommendList> data_map = response.getData_map();
                if (data_map != null && (cKGenericTemplateRecommendList = data_map.get("effect")) != null && (template = cKGenericTemplateRecommendList.getTemplate()) != null) {
                    numValueOf = Integer.valueOf(template.size());
                } else {
                    numValueOf = null;
                }
                C1874860ymP.LIZ("recommend_scheduler ", Intrinsics.stringPlus("fetch default effect success, size: ", numValueOf));
                callback.LIZ(response);
            }

            @Override // X.C1875200ymx, X.InterfaceC1875150yms
            public final void onError(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetch default effect net error: ");
                sb.append(errorMsg);
                sb.append(" | errorCode | ");
                sb.append(i);
                C1874860ymP.LIZIZ("recommend_scheduler ", StringBuilderCache.release(sb));
                callback.onError(i, errorMsg);
            }
        }).LIZ();
    }

    @Override // X.InterfaceC1875170ymu
    public final InterfaceC1875160ymt LIZ(List<? extends Asset> assets, C1875260yn3 requestModel, final InterfaceC1875150yms featureExtractorCallback) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(featureExtractorCallback, "featureExtractorCallback");
        FeatureExtractorConfig featureExtractorConfig = requestModel.LIZ;
        Intrinsics.checkNotNullParameter(featureExtractorConfig, "<this>");
        if (!featureExtractorConfig.getVeExtractorConfig().getNeedExtract() && !C1874900ymT.LIZ(featureExtractorConfig)) {
            return new InterfaceC1875160ymt() { // from class: X.0ymn
                {
                    C1874860ymP.LIZLLL("recommend_scheduler ", "EmptyTask[] do nothing");
                }
            };
        }
        C1875110ymo c1875110ymo = new C1875110ymo(this, assets, requestModel, new C1875200ymx() { // from class: X.0ymr
            @Override // X.C1875200ymx, X.InterfaceC1875150yms
            public final void LIZIZ() {
                featureExtractorCallback.LIZIZ();
            }

            @Override // X.C1875200ymx, X.InterfaceC1875150yms
            public final void onCancel() {
                featureExtractorCallback.onCancel();
            }

            @Override // X.C1875200ymx, X.InterfaceC1875150yms
            public final void LIZLLL(List<MaterialFeatureBean> featureList) {
                Intrinsics.checkNotNullParameter(featureList, "featureList");
                featureExtractorCallback.LIZLLL(featureList);
            }

            @Override // X.C1875200ymx, X.InterfaceC1875150yms
            public final void LJ(Asset asset, boolean z) {
                Intrinsics.checkNotNullParameter(asset, "asset");
                featureExtractorCallback.LJ(asset, z);
            }

            @Override // X.C1875200ymx, X.InterfaceC1875150yms
            public final void onError(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                featureExtractorCallback.onError(i, errorMsg);
            }
        }, true);
        ((ConcurrentHashMap) this.LJ).put(c1875110ymo, new C1758280vkN(0));
        C1875470ynO.LIZ().scheduleDirect(new ARunnableS168S0200000_37(this, c1875110ymo, 3));
        return c1875110ymo;
    }

    public final void LIZLLL(Asset asset, C1875110ymo c1875110ymo, FeatureExtractorImpl featureExtractorImpl) {
        C1874860ymP.LIZ("recommend_scheduler ", Intrinsics.stringPlus("extractAssetFeature[] path:", asset.getResourcePath()));
        String path = asset.getResourcePath();
        if (!((ConcurrentHashMap) this.LIZJ).containsKey(path)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("submit bim task, ");
            sb.append(asset);
            sb.append(",taskCode:");
            sb.append(hashCode());
            C1874860ymP.LIZJ("recommend_scheduler ", StringBuilderCache.release(sb));
            Map<String, Job> map = this.LIZJ;
            Intrinsics.checkNotNullExpressionValue(path, "path");
            ((ConcurrentHashMap) map).put(path, BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C1875070ymk(CoroutineExceptionHandler.Key, this, path, asset))), null, null, new RecommendSchedulerImpl$extractAssetFeature$2(asset, this, path, featureExtractorImpl, c1875110ymo, null), 3, null));
            return;
        }
        C1874860ymP.LIZJ("recommend_scheduler ", Intrinsics.stringPlus("task already exist, ", asset));
    }

    @Override // X.InterfaceC1875170ymu
    public final InterfaceC1875160ymt LIZIZ(List<? extends Asset> assets, C1875260yn3 requestModel, boolean z, InterfaceC1875220ymz templateCallback) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(templateCallback, "templateCallback");
        C1874860ymP.LIZ("recommend_scheduler ", Intrinsics.stringPlus("pushTask[] requestModel ", requestModel));
        FeatureExtractorConfig featureExtractorConfig = requestModel.LIZ;
        Intrinsics.checkNotNullParameter(featureExtractorConfig, "<this>");
        if (!featureExtractorConfig.getVeExtractorConfig().getNeedExtract() && !C1874900ymT.LIZ(featureExtractorConfig)) {
            NetRequestTask netRequestTask = new NetRequestTask(this.LIZ, assets, requestModel, templateCallback);
            netRequestTask.LIZ();
            return netRequestTask;
        }
        C1875110ymo c1875110ymo = new C1875110ymo(this, assets, requestModel, templateCallback, z);
        ((ConcurrentHashMap) this.LJ).put(c1875110ymo, new C1758280vkN(0));
        C1875470ynO.LIZ().scheduleDirect(new ARunnableS168S0200000_37(this, c1875110ymo, 4));
        return c1875110ymo;
    }
}
