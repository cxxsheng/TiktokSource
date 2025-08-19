package com.bytedance.android.blender.base.core.hybrid.prefetch;

import X.C02GU;
import X.C02GV;
import X.InterfaceC335820CzJ;
import android.net.Uri;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ECShopPrefetchStarter implements InterfaceC335820CzJ {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ECShopPrefetchStarter$openPrefetch$2) new Function0<Boolean>() { // from class: com.bytedance.android.blender.base.core.hybrid.prefetch.ECShopPrefetchStarter$openPrefetch$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zLIZ;
            C02GV c02gv = C02GU.LIZ;
            C02GV c02gv2 = C02GU.LIZ;
            if (c02gv2 == null) {
                zLIZ = false;
            } else {
                zLIZ = c02gv2.LIZ();
            }
            return Boolean.valueOf(zLIZ);
        }
    });

    @Override // X.InterfaceC335820CzJ
    public final void LIZ(final Uri uri) {
        if (((Boolean) this.LIZ.getValue()).booleanValue() && uri != null) {
            Single singleSubscribeOn = Single.fromCallable(new Callable() { // from class: X.023M
                /* JADX WARN: Removed duplicated region for block: B:43:0x017b  */
                @Override // java.util.concurrent.Callable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object call() {
                    /*
                        Method dump skipped, instructions count: 387
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C023M.call():java.lang.Object");
                }
            }).subscribeOn(Schedulers.io());
            final ECShopPrefetchStarter$startPrefetch$2 eCShopPrefetchStarter$startPrefetch$2 = (ECShopPrefetchStarter$startPrefetch$2) new Function1<Unit, Unit>() { // from class: com.bytedance.android.blender.base.core.hybrid.prefetch.ECShopPrefetchStarter$startPrefetch$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Unit unit) {
                    return Unit.INSTANCE;
                }
            };
            Consumer consumer = new Consumer(eCShopPrefetchStarter$startPrefetch$2) { // from class: X.02GS
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(eCShopPrefetchStarter$startPrefetch$2, "function");
                    this.a = eCShopPrefetchStarter$startPrefetch$2;
                }

                @Override // io.reactivex.functions.Consumer
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            };
            final ECShopPrefetchStarter$startPrefetch$3 eCShopPrefetchStarter$startPrefetch$3 = (ECShopPrefetchStarter$startPrefetch$3) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.blender.base.core.hybrid.prefetch.ECShopPrefetchStarter$startPrefetch$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    return Unit.INSTANCE;
                }
            };
            singleSubscribeOn.subscribe(consumer, new Consumer(eCShopPrefetchStarter$startPrefetch$3) { // from class: X.02GS
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(eCShopPrefetchStarter$startPrefetch$3, "function");
                    this.a = eCShopPrefetchStarter$startPrefetch$3;
                }

                @Override // io.reactivex.functions.Consumer
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0089 A[PHI: r5
      0x0089: PHI (r5v1 java.util.ArrayList) = (r5v0 java.util.ArrayList), (r5v0 java.util.ArrayList), (r5v3 java.util.ArrayList) binds: [B:9:0x0048, B:11:0x0059, B:20:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C023R LIZIZ(org.json.JSONObject r16, org.json.JSONObject r17) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.blender.base.core.hybrid.prefetch.ECShopPrefetchStarter.LIZIZ(org.json.JSONObject, org.json.JSONObject):X.023R");
    }
}
