package com.bytedance.android.livesdk.ktvimpl.base.controlnode;

import X.AbstractC19783912Ly;
import X.C1637570sbg;
import X.C652370Pbc;
import X.C652410Pbg;
import X.C945080aal;
import X.InterfaceC652430Pbi;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.ktvimpl.base.api.KtvRoomApi;
import com.bytedance.android.livesdk.message.model.MusicActionType;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.ModeType;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS43S0100100_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class PauseMusicControlNode extends C652370Pbc {
    @Override // X.C652370Pbc
    public final void LJ() {
        MusicActionType musicActionType;
        if (this.LJII == null) {
            InterfaceC652430Pbi interfaceC652430Pbi = this.LJ;
            if (interfaceC652430Pbi != null) {
                interfaceC652430Pbi.LIZJ(new C652410Pbg(this.LJI, this.LIZ), this);
                return;
            }
            return;
        }
        if (this.LJFF) {
            musicActionType = MusicActionType.PAUSE;
        } else {
            musicActionType = MusicActionType.RESUME;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        KtvRoomApi ktvRoomApi = (KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class);
        long jLJIILIIL = this.LIZ.getMusic().LJIILIIL();
        int iOrdinal = musicActionType.ordinal();
        IRoom iRoom = this.LJII;
        Intrinsics.checkNotNull(iRoom);
        Observable<AbstractC19783912Ly> observablePausePlayMusic = ktvRoomApi.pausePlayMusic(jLJIILIIL, iOrdinal, iRoom.getId(), this.LIZ.getMusic().LJJIIJZLJL(), KtExtFunsKt.parseLong(this.LIZ.getMusic().LJJIFFI()), this.LIZ.getMusic().LJJIFFI());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observablePausePlayMusic.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS43S0100100_15(jCurrentTimeMillis, this, 13), 181), new AConsumerS102S0100000_15((Function1) new ALambdaS43S0100100_15(jCurrentTimeMillis, this, 14), 181)), this.LIZJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PauseMusicControlNode(MusicPanel musicPanel, boolean z, ModeType modeType) {
        super(musicPanel, z, modeType);
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(modeType, "modeType");
    }
}
