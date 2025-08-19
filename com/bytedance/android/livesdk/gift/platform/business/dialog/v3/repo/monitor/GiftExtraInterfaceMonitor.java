package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.monitor;

import X.AbstractC21067417Pp;
import X.C07VH;
import X.C0Q65;
import X.C21067617Pr;
import X.InterfaceC1647930ssO;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public final class GiftExtraInterfaceMonitor extends AbstractC21067417Pp implements C07VH, InterfaceC1647930ssO {
    public final INetworkService a;
    public final CompositeDisposable b;
    public int c;
    public int d;
    public final PublishSubject<Integer> e;
    public final PublishSubject<Integer> f;
    public final String g;
    public final String h;
    public final String i;
    public final int j;

    @Override // X.InterfaceC1647930ssO
    public final void LIZ() {
        if (!C0Q65.LIZ()) {
            return;
        }
        this.e.onNext(1);
    }

    @Override // X.InterfaceC1647930ssO
    public final void LIZLLL() {
        if (!C0Q65.LIZ()) {
            return;
        }
        this.f.onNext(1);
    }

    @Override // X.C07VH
    public final void onStart() {
        if (!C0Q65.LIZ()) {
            return;
        }
        RxUtilKt.LIZIZ(this.f.subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 335), 172)), this.b);
        RxUtilKt.LIZIZ(this.e.subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 336), 172)), this.b);
        this.a.LJIJJ(INetworkService.Biz.Revenue, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0045 A[PHI: r11
      0x0045: PHI (r11v1 long) = (r11v0 long), (r11v3 long), (r11v3 long) binds: [B:27:0x0101, B:14:0x003d, B:16:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0105  */
    @Override // X.C07VH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStop() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.monitor.GiftExtraInterfaceMonitor.onStop():void");
    }

    public GiftExtraInterfaceMonitor(INetworkService networkService) {
        Intrinsics.checkNotNullParameter(networkService, "networkService");
        this.a = networkService;
        this.b = new CompositeDisposable();
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.e = publishSubjectCreate;
        PublishSubject<Integer> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.f = publishSubjectCreate2;
        this.g = "gift/extra/";
        this.h = "livesdk_gift_extra_frequency_error";
        this.i = "ttlive_gift_extra_frequency_error";
        this.j = 1;
    }

    @Override // X.AbstractC21067417Pp
    public final C21067617Pr LJIILIIL(String path, C21067617Pr originalRequest) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(originalRequest, "originalRequest");
        if (C0Q65.LIZ() && StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) this.g, false, 2, (Object) null)) {
            this.f.onNext(1);
        }
        return originalRequest;
    }
}
