package com.bytedance.android.live.room.api.screenrotation.entrance.checker;

import X.InterfaceC1903107Qs;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService;
import com.bytedance.android.live.room.api.screenrotation.entrance.EntranceChecker;
import com.bytedance.android.live.room.api.screenrotation.entrance.judge.JudgeInit;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;

/* loaded from: classes34.dex */
public final class LandscapeEntranceChecker extends EntranceChecker {
    @Override // com.bytedance.android.live.room.api.screenrotation.entrance.EntranceChecker
    public final void LJFF() {
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.entrance.EntranceChecker
    public final List<InterfaceC1903107Qs> LJI() {
        return JudgeInit.LIZ(this.LIZ, this.LIZIZ);
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.entrance.EntranceChecker
    public final void LJ() {
        RxUtilKt.LIZIZ(((IScreenRotateService) ServiceManager.LJIIJ(IScreenRotateService.class)).entranceVisibleNotify().LIZIZ().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 100), 48)), this.LJ);
    }

    public LandscapeEntranceChecker(RoomContext roomContext, DataCenter dataCenter) {
        super(roomContext, dataCenter);
    }
}
