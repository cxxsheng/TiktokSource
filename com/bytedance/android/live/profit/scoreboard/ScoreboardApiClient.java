package com.bytedance.android.live.profit.scoreboard;

import X.C07VH;
import X.InterfaceC1642330sjM;
import X.InterfaceC21088717Xu;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ScoreboardApiClient implements C07VH {
    public final InterfaceC1642330sjM a;
    public final InterfaceC21088717Xu b;
    public final Lazy c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final ScoreboardApi LIZ() {
        return (ScoreboardApi) this.c.getValue();
    }

    public ScoreboardApiClient(InterfaceC1642330sjM roomDataService, InterfaceC21088717Xu gameService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(gameService, "gameService");
        this.a = roomDataService;
        this.b = gameService;
        this.c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new ALambdaS874S0100000_43(this, 45));
    }
}
