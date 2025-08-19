package X;

import Y.AActionS415S0200000_32;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposables;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1604830rks {
    public static final Single<Unit> LIZ(final IAssetsManager iAssetsManager) {
        Intrinsics.checkNotNullParameter(iAssetsManager, "<this>");
        if (iAssetsManager.aB0() > 0) {
            Single<Unit> singleJust = Single.just(Unit.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
            return singleJust;
        }
        Single<Unit> singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0rj2
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter it) {
                final IAssetsManager iAssetsManager2 = iAssetsManager;
                Intrinsics.checkNotNullParameter(it, "it");
                InterfaceC1640970shA interfaceC1640970shA = new InterfaceC1640970shA() { // from class: X.0rj1
                    @Override // X.InterfaceC1640970shA
                    public final void LIZIZ() {
                        iAssetsManager2.jd(this);
                        it.onError(new Error("failed to sync assets"));
                    }

                    @Override // X.InterfaceC1640970shA
                    public final void LIZ(List<? extends IAssetsModel> assetsModels) {
                        Intrinsics.checkNotNullParameter(assetsModels, "assetsModels");
                        iAssetsManager2.jd(this);
                        it.onSuccess(Unit.INSTANCE);
                    }
                };
                it.setDisposable(Disposables.LIZ(new AActionS415S0200000_32(iAssetsManager2, interfaceC1640970shA, 1)));
                iAssetsManager2.jb(interfaceC1640970shA);
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [X.01wM] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.01kY] */
    public static final void LIZIZ(final IAssetsManager assetManager, final long j, final int i, int i2, final Function2<? super Result<String>, ? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loading asset: assetId=");
        sb.append(j);
        ALogger.i("ProfitAssetUtil", StringBuilderCache.release(sb));
        final ?? r6 = new Function1() { // from class: X.01wM
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                long j2 = j;
                Function2 function2 = callback;
                Throwable t2 = (Throwable) obj;
                Intrinsics.checkNotNullParameter(t2, "t");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("load asset failed: assetId=");
                sb2.append(j2);
                sb2.append(", error=");
                sb2.append(t2);
                ALogger.i("ProfitAssetUtil", StringBuilderCache.release(sb2));
                Object objCreateFailure = ResultKt.createFailure(t2);
                Result.m1866constructorimpl(objCreateFailure);
                function2.invoke(Result.m1865boximpl(objCreateFailure), Boolean.FALSE);
                return Unit.INSTANCE;
            }
        };
        final ?? r8 = new Function2() { // from class: X.01kY
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                long j2 = j;
                Function2 function2 = callback;
                String path = (String) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                Intrinsics.checkNotNullParameter(path, "path");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("load asset succeed: assetId=");
                sb2.append(j2);
                sb2.append(", path=");
                sb2.append(path);
                ALogger.i("ProfitAssetUtil", StringBuilderCache.release(sb2));
                Result.m1866constructorimpl(path);
                function2.invoke(Result.m1865boximpl(path), Boolean.valueOf(zBooleanValue));
                return Unit.INSTANCE;
            }
        };
        if (j <= 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("invalid assetId: assetId=");
            sb2.append(j);
            r6.invoke(new Error(StringBuilderCache.release(sb2)));
            return;
        }
        IAssetsModel iAssetsModelWa = assetManager.Wa(j);
        if (iAssetsModelWa == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("asset not found: assetId=");
            sb3.append(j);
            r6.invoke(new Error(StringBuilderCache.release(sb3)));
            return;
        }
        String strAY0 = assetManager.AY0(j);
        if (strAY0 != null) {
            r8.invoke(strAY0, Boolean.TRUE);
        } else {
            assetManager.Hc0(iAssetsModelWa, new InterfaceC21212917t6() { // from class: X.0rkt
                @Override // X.InterfaceC21212917t6
                public final void LIZJ(boolean z) {
                }

                @Override // X.InterfaceC21212917t6
                public final void LIZ(long j2) {
                    r6.invoke(new Error("download asset cancelled"));
                }

                @Override // X.InterfaceC21212917t6
                public final void onFailed(Throwable t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    r6.invoke(t2);
                }

                @Override // X.InterfaceC21212917t6
                public final void LIZLLL(long j2, String path) {
                    Intrinsics.checkNotNullParameter(path, "path");
                    IAssetsModel iAssetsModelWa2 = assetManager.Wa(j);
                    if (iAssetsModelWa2 == null) {
                        r6.invoke(new UnknownError("asset success callback but still null"));
                    } else if (iAssetsModelWa2.getResourceType() != i) {
                        r6.invoke(new Error("invalid resource type"));
                    } else {
                        r8.invoke(path, Boolean.FALSE);
                    }
                }
            }, i2);
        }
    }
}
