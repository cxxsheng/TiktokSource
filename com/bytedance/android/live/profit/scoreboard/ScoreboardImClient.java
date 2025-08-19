package com.bytedance.android.live.profit.scoreboard;

import X.C07VH;
import X.C17Y0;
import X.C17Y2;
import X.C17Y6;
import X.C2481609hD;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.scoreboard.dto.IGameToolRoundMessage;
import com.bytedance.android.livesdk.message.model.IGameEntranceInfo;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public final class ScoreboardImClient implements C07VH {
    public final C17Y0 a;
    public final InterfaceC1641580si9 b;
    public final InterfaceC1642330sjM c;
    public final CompositeDisposable d;

    @Override // X.C07VH
    public final void onStop() {
        this.d.dispose();
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1641580si9 interfaceC1641580si9 = this.b;
        C2481609hD.LIZIZ.getClass();
        RxUtilKt.LIZIZ(interfaceC1641580si9.i91(C2481609hD.LJJJ, false, null).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 245), 137)), this.d);
        RxUtilKt.LIZIZ(this.b.i91(C2481609hD.LJJJI, false, null).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS889S0100000_5(this, 77), 137)), this.d);
    }

    public static C17Y2 LIZ(IGameToolRoundMessage iGameToolRoundMessage) {
        C17Y6 c17y6;
        String miniAppId = iGameToolRoundMessage.getMiniAppId();
        long roundId = iGameToolRoundMessage.getRoundId();
        IGameEntranceInfo entrance = iGameToolRoundMessage.getEntrance();
        String creatorId = iGameToolRoundMessage.getCreatorId();
        String extra = iGameToolRoundMessage.getExtra();
        if (!(!StringsKt__StringsKt.isBlank(extra)) || extra == null || (c17y6 = (C17Y6) GsonProtectorUtils.fromJson(GsonHelper.get(), extra, C17Y6.class)) == null) {
            c17y6 = new C17Y6(false, 0L, 0L);
        }
        return new C17Y2(miniAppId, roundId, entrance, creatorId, c17y6);
    }

    public ScoreboardImClient(C17Y0 repository, InterfaceC1641580si9 roomMessageService, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(roomMessageService, "roomMessageService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = repository;
        this.b = roomMessageService;
        this.c = roomDataService;
        this.d = new CompositeDisposable();
    }
}
