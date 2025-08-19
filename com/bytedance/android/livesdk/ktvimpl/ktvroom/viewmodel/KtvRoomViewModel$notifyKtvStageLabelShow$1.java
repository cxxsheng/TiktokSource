package com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel;

import X.C307640Bux;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMicLabelAnimData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes51.dex */
public final class KtvRoomViewModel$notifyKtvStageLabelShow$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ boolean $isPreparing;
    public final /* synthetic */ InteractiveSongUserInfo $user;
    public final /* synthetic */ KtvRoomViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvRoomViewModel$notifyKtvStageLabelShow$1(boolean z, KtvRoomViewModel ktvRoomViewModel, InteractiveSongUserInfo interactiveSongUserInfo) {
        super(0);
        this.$isPreparing = z;
        this.this$0 = ktvRoomViewModel;
        this.$user = interactiveSongUserInfo;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        InteractiveSongUserInfo interactiveSongUserInfo;
        if (this.$isPreparing) {
            C307640Bux.LIZIZ(this.this$0.g, AFLambdaS357S0000000_5.get$arr$(110));
        }
        KtvMicLabelAnimData value = this.this$0.g.getValue();
        if (value != null && !value.getHasDisplayLabel() && (interactiveSongUserInfo = this.$user) != null && interactiveSongUserInfo.getHighScoreSongCountFlex() != null) {
            C307640Bux.LIZIZ(this.this$0.g, new ALambdaS889S0100000_5(this.$user, 194));
        }
        return Unit.INSTANCE;
    }
}
