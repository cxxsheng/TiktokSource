package com.bytedance.android.live.profit.scoreboard;

import X.C07VH;
import X.C1759010vlY;
import X.C17Y0;
import X.InterfaceC1642330sjM;
import X.InterfaceC1759020vlZ;
import X.InterfaceC21066517Pg;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ScoreboardSeiClient implements C07VH {
    public static final C1759010vlY e = new C1759010vlY();
    public final C17Y0 a;
    public final InterfaceC21066517Pg b;
    public final InterfaceC1642330sjM c;
    public final CompositeDisposable d;

    @Override // X.C07VH
    public final void onStop() {
        this.d.dispose();
    }

    @Override // X.C07VH
    public final void onStart() {
        if (this.c.isAnchor()) {
            InterfaceC1759020vlZ interfaceC1759020vlZNq = this.b.nq();
            RxUtilKt.LIZIZ(this.a.LJIIIZ().throttleWithTimeout(500L, TimeUnit.MILLISECONDS, AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(interfaceC1759020vlZNq, this, 54), 140)), this.d);
            RxUtilKt.LIZIZ(this.a.LJIIIIZZ().distinctUntilChanged().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(this, interfaceC1759020vlZNq, 55), 140)), this.d);
            return;
        }
        RxUtilKt.LIZIZ(this.b.Ox("scoreboard_pos").subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 255), 140)), this.d);
    }

    public ScoreboardSeiClient(C17Y0 repository, InterfaceC21066517Pg seiService, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(seiService, "seiService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = repository;
        this.b = seiService;
        this.c = roomDataService;
        this.d = new CompositeDisposable();
    }
}
