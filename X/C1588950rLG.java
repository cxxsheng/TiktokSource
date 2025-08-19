package X;

import android.os.SystemClock;
import android.view.View;
import com.bytedance.android.live.base.model.message.IRoomNoticeMessage;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.pin.PublicScreenPinType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0rLG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588950rLG implements InterfaceC1590650rO0 {
    public final long LIZ;
    public AbstractC1587520rIx<?> LIZIZ;
    public final PublicScreenPinType LIZJ;
    public Long LIZLLL;
    public boolean LJ;

    @Override // X.InterfaceC1590650rO0
    public final void LIZ() {
        this.LJ = true;
    }

    @Override // X.InterfaceC1590650rO0
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC1590650rO0
    public final int getPriority() {
        return 0;
    }

    @Override // X.InterfaceC1590650rO0
    public final boolean LJ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1590650rO0
    public final AbstractC1587520rIx<?> getMessage() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1590650rO0
    public final Long getShowTimestamp() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1590650rO0
    public final PublicScreenPinType getType() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1590650rO0
    public final long LJIIIIZZ() {
        IRoomNoticeMessage iRoomNoticeMessage;
        Long l;
        T t2 = this.LIZIZ.LIZIZ;
        if (t2 instanceof IRoomNoticeMessage) {
            iRoomNoticeMessage = (IRoomNoticeMessage) t2;
        } else {
            iRoomNoticeMessage = null;
        }
        if (iRoomNoticeMessage != null && (l = this.LIZLLL) != null) {
            long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iRoomNoticeMessage.getMillsDuration(), 30000L) - (SystemClock.elapsedRealtime() - l.longValue());
            if (jCoerceAtLeast >= PageSessionHandleDelay.DEFAULT) {
                return jCoerceAtLeast;
            }
        }
        return -1L;
    }

    @Override // X.InterfaceC1590650rO0
    public final void LIZJ(Long l) {
        this.LIZLLL = l;
    }

    @Override // X.InterfaceC1590650rO0
    public final void LJI(AbstractC1587520rIx<?> abstractC1587520rIx) {
        Intrinsics.checkNotNullParameter(abstractC1587520rIx, "<set-?>");
        this.LIZIZ = abstractC1587520rIx;
    }

    @Override // X.InterfaceC1590650rO0
    public final void LIZLLL(C0ZPB unpinContext) {
        Intrinsics.checkNotNullParameter(unpinContext, "unpinContext");
        C1589570rMG.LIZ("RoomNoticePinHandler onUnpin");
    }

    @Override // X.InterfaceC1590650rO0
    public final View LJIIIZ(C1589430rM2 inflater) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i = C1588940rLF.d;
        return inflater.LIZ(R.layout.__res_0x7f0d4126);
    }

    @Override // X.InterfaceC1590650rO0
    public final void LJFF(C1588980rLJ pinContext) {
        IRoomNoticeMessage iRoomNoticeMessage;
        Intrinsics.checkNotNullParameter(pinContext, "pinContext");
        C1589570rMG.LIZ("RoomNoticePinHandler onPin");
        T t2 = this.LIZIZ.LIZIZ;
        if ((t2 instanceof IRoomNoticeMessage) && (iRoomNoticeMessage = (IRoomNoticeMessage) t2) != null) {
            View view = pinContext.LIZIZ;
            boolean zIsMiddlewareAnchor = DataCenterMiddlewareExKt.isMiddlewareAnchor(pinContext.LIZJ, false);
            int i = C1588940rLF.d;
            C1589000rLL.LIZ(iRoomNoticeMessage, view, zIsMiddlewareAnchor, pinContext.LIZLLL, false);
        }
    }

    @Override // X.InterfaceC1590650rO0
    public final long LJII(C1588970rLI updatePinContext) {
        Intrinsics.checkNotNullParameter(updatePinContext, "updatePinContext");
        C1589570rMG.LIZ("RoomNoticePinHandler onUpdate");
        View view = updatePinContext.LIZIZ;
        AbstractC1587520rIx<?> abstractC1587520rIx = updatePinContext.LIZ;
        if (abstractC1587520rIx instanceof C1587740rJJ) {
            boolean zIsMiddlewareAnchor = DataCenterMiddlewareExKt.isMiddlewareAnchor(updatePinContext.LIZJ, false);
            int i = C1588940rLF.d;
            T t2 = abstractC1587520rIx.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(t2, "getMessage(...)");
            C1589000rLL.LIZ((IRoomNoticeMessage) t2, view, zIsMiddlewareAnchor, updatePinContext.LIZLLL, true);
            return RangesKt___RangesKt.coerceAtLeast(((IRoomNoticeMessage) abstractC1587520rIx.LIZIZ).getMillsDuration(), PageSessionHandleDelay.DEFAULT);
        }
        return 0L;
    }

    public C1588950rLG(long j, AbstractC1587520rIx<?> message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = j;
        this.LIZIZ = message;
        this.LIZJ = PublicScreenPinType.ROOM_NOTICE;
    }
}
