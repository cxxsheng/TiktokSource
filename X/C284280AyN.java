package X;

import Y.AConsumerS94S0100000_6;
import com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS60S0201000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AyN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284280AyN extends AbsLiveRoomLoggerEvent {
    public final long LIZLLL;
    public Disposable LJ;
    public final Long[] LJFF;

    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
    public final void LJIIJJI() {
        Disposable disposable;
        Disposable disposable2 = this.LJ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJ) != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent.AbsLiveRoomLoggerEvent
    public final void LJIIJ() {
        Disposable disposable;
        Disposable disposable2 = this.LJ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJ) != null) {
            disposable.dispose();
        }
        this.LJ = Observable.interval(this.LIZLLL, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS60S0201000_6(new AtomicInteger(0), this.LJFF.length, this, 4), 310), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(194), 310));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C284280AyN(C920930Zxo liveRoomLoggerV2, RoomSession session) {
        super(liveRoomLoggerV2, session);
        Intrinsics.checkNotNullParameter(liveRoomLoggerV2, "liveRoomLoggerV2");
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZLLL = 1L;
        this.LJFF = new Long[]{10L};
    }
}
