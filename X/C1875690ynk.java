package X;

import Y.ACallableS424S0100000_37;
import Y.AConsumerS124S0100000_37;
import Y.ARunnableS168S0200000_37;
import Y.ARunnableS343S0100000_4;
import com.bytedance.creationkit.domainservice.cache.AppDatabase;
import com.bytedance.creationkit.domainservice.model.FeatureInfo;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ynk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875690ynk implements InterfaceC1874890ymS {
    public final AppDatabase LIZ;
    public final BehaviorSubject<Map<String, FeatureInfo>> LIZIZ;
    public volatile boolean LIZJ;
    public final Object LIZLLL;
    public Disposable LJ;

    @Override // X.InterfaceC1874890ymS
    public final void init() {
        C1874860ymP.LIZ("asset_feature_info_repository ", "init");
        if (!this.LIZJ) {
            synchronized (this.LIZLLL) {
                if (!this.LIZJ) {
                    this.LIZJ = true;
                    this.LJ = Observable.fromCallable(new ACallableS424S0100000_37(this, 6)).subscribeOn(C1875470ynO.LIZ()).retry(3L).subscribe(new Consumer() { // from class: X.0ynm
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                        }
                    }, new AConsumerS124S0100000_37(this, 55));
                }
            }
        }
    }

    public C1875690ynk(AppDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        this.LIZ = db;
        BehaviorSubject<Map<String, FeatureInfo>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create()");
        this.LIZIZ = behaviorSubjectCreate;
        this.LIZLLL = new Object();
    }

    @Override // X.InterfaceC1874890ymS
    public final FeatureInfo LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        FeatureInfo featureInfo = this.LIZIZ.blockingFirst().get(key);
        C1874860ymP.LIZ("asset_feature_info_repository ", Intrinsics.stringPlus("getByAsset, featureInfo = ", featureInfo));
        return featureInfo;
    }

    @Override // X.InterfaceC1874890ymS
    public final void LIZ(List<? extends FeatureInfo> featureInfos) {
        Intrinsics.checkNotNullParameter(featureInfos, "featureInfos");
        C1874860ymP.LIZ("asset_feature_info_repository ", "insertOrUpdate");
        if (featureInfos.isEmpty()) {
            return;
        }
        for (FeatureInfo featureInfo : CollectionsKt___CollectionsKt.filterNotNull(featureInfos)) {
            Map<String, FeatureInfo> assetFeatureInfo = this.LIZIZ.blockingFirst();
            Intrinsics.checkNotNullExpressionValue(assetFeatureInfo, "assetFeatureInfo");
            String str = featureInfo.assetId;
            Intrinsics.checkNotNullExpressionValue(str, "it.assetId");
            assetFeatureInfo.put(str, featureInfo);
        }
        C1874860ymP.LIZ("asset_feature_info_repository ", Intrinsics.stringPlus("insertOrUpdate to assetFeatureInfo: size = ", Integer.valueOf(this.LIZIZ.blockingFirst().size())));
        C1875470ynO.LIZ().scheduleDirect(new ARunnableS343S0100000_4(new ARunnableS168S0200000_37(featureInfos, this, 12), 14));
    }
}
