package cn.everphoto.core.cvinfo.cache;

import X.C1876530yp6;
import X.InterfaceC1876540yp7;
import X.InterfaceC1876660ypJ;
import X.InterfaceC1876700ypN;
import Y.ACallableS424S0100000_37;
import Y.AConsumerS124S0100000_37;
import Y.ARunnableS373S0100000_37;
import cn.everphoto.core.localmedia.Asset;
import cn.everphoto.model.AssetCVBean;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class AssetCVInfoRepositoryImpl implements InterfaceC1876700ypN {
    public final AppDatabase LIZ;
    public final InterfaceC1876660ypJ LIZIZ;
    public final boolean LIZJ;
    public final BehaviorSubject<Map<String, DbAssetCVInfo>> LIZLLL;
    public final Lazy LJ;
    public volatile boolean LJFF;
    public boolean LJI;
    public final Object LJII;

    public final Map<String, DbAssetCVInfo> LIZJ() {
        return this.LIZLLL.blockingFirst();
    }

    @Override // X.InterfaceC1876700ypN
    public final void init() {
        if (this.LIZJ) {
            if (!this.LJI) {
                synchronized (this.LJII) {
                    if (!this.LJI) {
                        this.LJI = true;
                        LIZLLL();
                    }
                }
                return;
            }
            return;
        }
        if (!this.LJFF) {
            synchronized (Boolean.valueOf(this.LJFF)) {
                if (!this.LJFF) {
                    this.LJFF = true;
                    LIZLLL();
                }
            }
        }
    }

    public final void LIZLLL() {
        Observable.fromCallable(new ACallableS424S0100000_37(this, 0)).subscribeOn(Schedulers.io()).retry(3L).subscribe(new AConsumerS124S0100000_37((Function1) AFLambdaS395S0000000_37.get$arr$(0), 1), new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 0), 1));
        ((InterfaceC1876660ypJ) this.LJ.getValue()).LIZIZ().observeOn(Schedulers.io()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 1), 1));
    }

    @Override // X.InterfaceC1876700ypN
    public final AssetCVBean LIZIZ(Asset asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        DbAssetCVInfo dbAssetCVInfo = LIZJ().get(asset.getLocalId());
        if (dbAssetCVInfo != null) {
            return new AssetCVBean(asset, dbAssetCVInfo);
        }
        return null;
    }

    @Override // X.InterfaceC1876700ypN
    public final void LIZ(final List<AssetCVBean> infos) {
        Intrinsics.checkNotNullParameter(infos, "infos");
        if (!infos.isEmpty()) {
            for (AssetCVBean assetCVBean : infos) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insertOrUpdate ");
                sb.append(assetCVBean.getAsset().getLocalId());
                String strRelease = StringBuilderCache.release(sb);
                InterfaceC1876540yp7 interfaceC1876540yp7 = C1876530yp6.LIZ;
                if (interfaceC1876540yp7 != null) {
                    if (strRelease == null) {
                        strRelease = "";
                    }
                    interfaceC1876540yp7.i("AssetCVInfoRepository", strRelease);
                }
                Map<String, DbAssetCVInfo> mapLIZJ = LIZJ();
                Intrinsics.checkNotNullExpressionValue(mapLIZJ, "<get-assetCVInfos>(...)");
                mapLIZJ.put(assetCVBean.getAsset().getLocalId(), assetCVBean.getCvInfo());
            }
            Schedulers.io().scheduleDirect(new ARunnableS373S0100000_37(new Runnable() { // from class: X.0ypV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1876790ypW interfaceC1876790ypWLIZJ = this.a.LIZ.LIZJ();
                    List<AssetCVBean> list = infos;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((AssetCVBean) it.next()).getCvInfo());
                    }
                    interfaceC1876790ypWLIZJ.LIZ(arrayList);
                }
            }, 13));
        }
    }

    public AssetCVInfoRepositoryImpl(AppDatabase db, InterfaceC1876660ypJ __localMediaRepository, boolean z) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(__localMediaRepository, "__localMediaRepository");
        this.LIZ = db;
        this.LIZIZ = __localMediaRepository;
        this.LIZJ = z;
        BehaviorSubject<Map<String, DbAssetCVInfo>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LIZLLL = behaviorSubjectCreate;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 0));
        this.LJII = new Object();
    }
}
