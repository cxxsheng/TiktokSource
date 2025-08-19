package com.bytedance.android.live.room.navi.userinfo_p.flipper.business.executor;

import X.AbstractC1612970ry0;
import X.C1637570sbg;
import X.C945080aal;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;

/* loaded from: classes27.dex */
public final class DiggNextTabExecutor extends AbstractC1612970ry0 {
    public Disposable b;
    public Disposable c;
    public Disposable d;

    public final void LJI() {
        Disposable disposable = this.b;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        Disposable disposable2 = this.c;
        if (disposable2 != null && (!disposable2.isDisposed())) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.d;
        if (disposable3 != null && (!disposable3.isDisposed())) {
            disposable3.dispose();
        }
    }

    public final void LJII() {
        ALogger.d("DiggNextTabExecutor", "start next tab task by digg");
        Disposable disposable = this.d;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        Observable observableDelay = Observable.just("").delay(2000L, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.d = observableDelay.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 95), 82));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0055  */
    @Override // X.InterfaceC1613910rzW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.disposables.Disposable execute() {
        /*
            r4 = this;
            r4.LJI()
            r4.LJII()
            java.lang.Class<com.bytedance.android.live.room.api.userinfo.INavigationProxyService> r0 = com.bytedance.android.live.room.api.userinfo.INavigationProxyService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.room.api.userinfo.INavigationProxyService r0 = (com.bytedance.android.live.room.api.userinfo.INavigationProxyService) r0
            if (r0 == 0) goto L55
            X.0rxh r0 = r0.getDiggContext()
            if (r0 == 0) goto L55
            X.04Zt r0 = r0.LIZ()
            if (r0 == 0) goto L55
            io.reactivex.Observable r1 = r0.onValueChanged()
            if (r1 == 0) goto L55
            X.0sbg r0 = com.bytedance.android.live.core.utils.rxutils.RxUtil.LIZ
            X.0aal r0 = new X.0aal
            r0.<init>()
            io.reactivex.Observable r3 = r1.compose(r0)
            if (r3 == 0) goto L55
            kotlin.jvm.internal.ALambdaS916S0100000_32 r2 = new kotlin.jvm.internal.ALambdaS916S0100000_32
            r0 = 94
            r2.<init>(r4, r0)
            Y.AConsumerS119S0100000_32 r1 = new Y.AConsumerS119S0100000_32
            r0 = 82
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r1)
        L41:
            r4.c = r0
            Y.AActionS592S0100000_32 r1 = new Y.AActionS592S0100000_32
            r0 = 5
            r1.<init>(r4, r0)
            io.reactivex.disposables.Disposable r1 = io.reactivex.disposables.Disposables.LIZ(r1)
            java.lang.String r0 = "fromAction(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r4.b = r1
            return r1
        L55:
            r0 = 0
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.navi.userinfo_p.flipper.business.executor.DiggNextTabExecutor.execute():io.reactivex.disposables.Disposable");
    }
}
