package X;

import Y.AConsumerS119S0100000_32;
import Y.AObjectS323S0100000_32;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetDownloadPriority;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sh1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640880sh1 {
    public static void LIZ(final IAssetsManager assetsManager, List assetsIds, InterfaceC1640890sh2 callback, final int i, final AssetDownloadPriority priority) {
        Intrinsics.checkNotNullParameter(assetsManager, "assetsManager");
        Intrinsics.checkNotNullParameter(assetsIds, "assetsIds");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(priority, "priority");
        ArrayList arrayList = new ArrayList();
        Iterator it = assetsIds.iterator();
        while (it.hasNext()) {
            final long jLongValue = ((Number) it.next()).longValue();
            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0sg5
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter it2) {
                    final InterfaceC1641570si8 interfaceC1641570si8 = assetsManager;
                    long j = jLongValue;
                    int i2 = i;
                    AssetDownloadPriority assetDownloadPriority = priority;
                    Intrinsics.checkNotNullParameter(it2, "it");
                    interfaceC1641570si8.W3(j, new InterfaceC21212917t6() { // from class: X.0sg4
                        public boolean LIZ;

                        @Override // X.InterfaceC21212917t6
                        public final void LIZJ(boolean z) {
                            this.LIZ = z;
                        }

                        @Override // X.InterfaceC21212917t6
                        public final void onFailed(Throwable t2) {
                            Intrinsics.checkNotNullParameter(t2, "t");
                            it2.onError(t2);
                        }

                        @Override // X.InterfaceC21212917t6
                        public final void LIZ(long j2) {
                            int resourceType;
                            ObservableEmitter<C1640270sg2> observableEmitter = it2;
                            IAssetsModel iAssetsModelWa = interfaceC1641570si8.Wa(j2);
                            if (iAssetsModelWa != null) {
                                resourceType = iAssetsModelWa.getResourceType();
                            } else {
                                resourceType = 0;
                            }
                            observableEmitter.onNext(new C1640270sg2(-1, j2, resourceType, null, false, 18));
                            it2.onComplete();
                        }

                        @Override // X.InterfaceC21212917t6
                        public final void LIZLLL(long j2, String path) {
                            int resourceType;
                            Intrinsics.checkNotNullParameter(path, "path");
                            ObservableEmitter<C1640270sg2> observableEmitter = it2;
                            IAssetsModel iAssetsModelWa = interfaceC1641570si8.Wa(j2);
                            if (iAssetsModelWa != null) {
                                resourceType = iAssetsModelWa.getResourceType();
                            } else {
                                resourceType = 0;
                            }
                            observableEmitter.onNext(new C1640270sg2(0, j2, resourceType, path, this.LIZ, 4));
                            it2.onComplete();
                        }
                    }, i2, assetDownloadPriority);
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            arrayList.add(observableCreate);
        }
        Intrinsics.checkNotNullExpressionValue(Observable.merge(arrayList).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).toList().subscribe(new AConsumerS119S0100000_32((Object) new AObjectS323S0100000_32(callback, 43), 452), new AConsumerS119S0100000_32((Object) new AObjectS323S0100000_32(callback, 44), 453)), "subscribe(...)");
    }
}
