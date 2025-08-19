package com.bytedance.android.livedress.impl;

import X.AbstractC21097717aW;
import X.AbstractC21098417ad;
import X.C0PWU;
import X.C17S4;
import X.C17SG;
import X.C21097917aY;
import X.C21098017aZ;
import X.C21098117aa;
import X.C21098917ai;
import X.C21197517qc;
import com.bytedance.android.live.profit.dress.IDressModel;
import com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin;
import com.bytedance.android.live.profit.dress.config.ResourceLoadErrorType;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes39.dex */
public /* synthetic */ class DressResourceManager$loaders$2 extends FunctionReferenceImpl implements Function3<DressResourceManager, String, IDressModel, Observable<AbstractC21098417ad<? super AbstractC21097717aW>>> {
    public static final DressResourceManager$loaders$2 INSTANCE = new DressResourceManager$loaders$2();

    public DressResourceManager$loaders$2() {
        super(3, C21098917ai.class, "loadRedPacketDressResource", "loadRedPacketDressResource(Lcom/bytedance/android/livedress/impl/DressResourceManager;Ljava/lang/String;Lcom/bytedance/android/live/profit/dress/IDressModel;)Lio/reactivex/Observable;", 1);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Observable<AbstractC21098417ad<AbstractC21097717aW>> invoke(DressResourceManager p0, String p1, IDressModel p2) {
        C17S4 c17s4;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        C0PWU c0pwuLIZ = C21197517qc.LIZ(p2);
        if (c0pwuLIZ instanceof C17S4) {
            c17s4 = (C17S4) c0pwuLIZ;
        } else {
            c17s4 = null;
        }
        if (c17s4 == null) {
            Observable<AbstractC21098417ad<AbstractC21097717aW>> observableJust = Observable.just(new C21097917aY(p1, ResourceLoadErrorType.DressConfigNotFound, "profile config not found"));
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(t)");
            return observableJust;
        }
        AbstractC21097717aW abstractC21097717aW = (AbstractC21097717aW) ((LinkedHashMap) p0.f).get(p1);
        if (abstractC21097717aW != null) {
            if (!(abstractC21097717aW instanceof C17SG)) {
                ResourceLoadErrorType resourceLoadErrorType = ResourceLoadErrorType.ExistedTypeMismatch;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("existed resource with id ");
                sb.append(p1);
                sb.append(" is not a ");
                sb.append(Reflection.getOrCreateKotlinClass(IRedEnvelopeSkin.class));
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
        C17SG c17sg = new C17SG(c17s4);
        p0.f.put(p1, c17sg);
        BehaviorSubject<AbstractC21098417ad<AbstractC21097717aW>> behaviorSubject = c17sg.LIZIZ;
        behaviorSubject.onNext(new C21098117aa(p1, c17sg));
        behaviorSubject.onNext(new C21098017aZ(p1, c17sg));
        behaviorSubject.onComplete();
        return behaviorSubject;
    }
}
