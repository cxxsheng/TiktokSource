package com.bytedance.android.livedress.impl;

import X.AbstractC21097717aW;
import X.AbstractC21098317ac;
import X.AbstractC21098417ad;
import X.C0PWU;
import X.C1604830rks;
import X.C1605960rmh;
import X.C21097817aX;
import X.C21097917aY;
import X.C21098017aZ;
import X.C21098117aa;
import X.C21098617af;
import X.C21098817ah;
import X.C21197517qc;
import X.C956860atl;
import Y.AObjectS82S1200000_43;
import com.bytedance.android.live.profit.dress.IDressModel;
import com.bytedance.android.live.profit.dress.config.IProfileSkinConfig;
import com.bytedance.android.live.profit.dress.config.ResourceLoadErrorType;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes39.dex */
public /* synthetic */ class DressResourceManager$loaders$1 extends FunctionReferenceImpl implements Function3<DressResourceManager, String, IDressModel, Observable<AbstractC21098417ad<? super AbstractC21097717aW>>> {
    public static final DressResourceManager$loaders$1 INSTANCE = new DressResourceManager$loaders$1();

    public DressResourceManager$loaders$1() {
        super(3, C21098817ah.class, "loadProfileDressResource", "loadProfileDressResource(Lcom/bytedance/android/livedress/impl/DressResourceManager;Ljava/lang/String;Lcom/bytedance/android/live/profit/dress/IDressModel;)Lio/reactivex/Observable;", 1);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Observable<AbstractC21098417ad<AbstractC21097717aW>> invoke(DressResourceManager p0, String p1, IDressModel p2) {
        C956860atl c956860atl;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        C0PWU c0pwuLIZ = C21197517qc.LIZ(p2);
        if (c0pwuLIZ instanceof C956860atl) {
            c956860atl = (C956860atl) c0pwuLIZ;
        } else {
            c956860atl = null;
        }
        if (c956860atl == null) {
            Observable<AbstractC21098417ad<AbstractC21097717aW>> observableJust = Observable.just(new C21097917aY(p1, ResourceLoadErrorType.DressConfigNotFound, "profile config not found"));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
            return observableJust;
        }
        AbstractC21097717aW abstractC21097717aW = (AbstractC21097717aW) ((LinkedHashMap) p0.f).get(p1);
        if (abstractC21097717aW != null) {
            if (!(abstractC21097717aW instanceof C21097817aX)) {
                ResourceLoadErrorType resourceLoadErrorType = ResourceLoadErrorType.ExistedTypeMismatch;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("existed resource with id ");
                sb.append(p1);
                sb.append(" is not a ");
                sb.append(Reflection.getOrCreateKotlinClass(IProfileSkinConfig.class));
                Observable<AbstractC21098417ad<AbstractC21097717aW>> observableJust2 = Observable.just(new C21097917aY(p1, resourceLoadErrorType, StringBuilderCache.release(sb)));
                Intrinsics.checkNotNullExpressionValue(observableJust2, "just(t)");
                return observableJust2;
            }
            if (abstractC21097717aW.LIZIZ()) {
                Observable<AbstractC21098417ad<AbstractC21097717aW>> observableJust3 = Observable.just(new C21098017aZ(p1, abstractC21097717aW));
                Intrinsics.checkNotNullExpressionValue(observableJust3, "just(t)");
                return observableJust3;
            }
            return abstractC21097717aW.LIZIZ;
        }
        C21097817aX c21097817aX = new C21097817aX(c956860atl);
        p0.f.put(p1, c21097817aX);
        BehaviorSubject<AbstractC21098417ad<AbstractC21097717aW>> behaviorSubject = c21097817aX.LIZIZ;
        C21098617af c21098617af = new AbstractC21098317ac() { // from class: X.17af
        };
        c21097817aX.LJI(c21098617af);
        c21097817aX.LIZLLL(c21098617af);
        c21097817aX.LIZLLL(c21098617af);
        c21097817aX.LJFF(c21098617af);
        behaviorSubject.onNext(new C21098117aa(p1, c21097817aX));
        behaviorSubject.onNext(new C21098017aZ(p1, c21097817aX));
        long j = c956860atl.LIZ;
        AObjectS82S1200000_43 aObjectS82S1200000_43 = new AObjectS82S1200000_43(p0, c21097817aX, behaviorSubject, p1, 0);
        Lazy lazy = C1605960rmh.LIZ;
        Lazy lazy2 = C1605960rmh.LIZ;
        IAssetsManager iAssetsManager = (IAssetsManager) lazy2.getValue();
        Intrinsics.checkNotNullExpressionValue(iAssetsManager, "<get-assetManager>(...)");
        C1604830rks.LIZIZ(iAssetsManager, j, 13, 1001, aObjectS82S1200000_43);
        long j2 = c956860atl.LIZIZ;
        AObjectS82S1200000_43 aObjectS82S1200000_432 = new AObjectS82S1200000_43(p0, c21097817aX, behaviorSubject, p1, 1);
        IAssetsManager iAssetsManager2 = (IAssetsManager) lazy2.getValue();
        Intrinsics.checkNotNullExpressionValue(iAssetsManager2, "<get-assetManager>(...)");
        C1604830rks.LIZIZ(iAssetsManager2, j2, 14, 1001, aObjectS82S1200000_432);
        return behaviorSubject;
    }
}
