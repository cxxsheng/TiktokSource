package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageCountDownTimer;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.bytedance.android.livesdkapi.depend.model.gamecp.AnchorFloatBallGamePromoteNoticeData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nte, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456510nte extends AbstractC1456330ntM {
    public final MessageSource LIZJ;
    public final AnchorFloatBallGamePromoteNoticeData LIZLLL;
    public String LJ;
    public boolean LJFF;
    public final int LJI;
    public final long LJII;
    public final Function1<C1456510nte, Unit> LJIIIIZZ;
    public MessageCountDownTimer LJIIIZ;
    public boolean LJIIJ;

    public final Object[] LJII() {
        return new Object[]{this.LIZJ, this.LIZLLL, this.LJ, Boolean.valueOf(this.LJFF), Integer.valueOf(this.LJI), Long.valueOf(this.LJII), this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1456510nte) {
            return CheckNpe.checkEqual(((C1456510nte) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FloatGamePromoteMessage:%s,%s,%s,%s,%s,%s,%s", LJII());
    }

    @Override // X.AbstractC1456330ntM
    public final MessageSource LJFF() {
        return this.LIZJ;
    }

    @Override // X.AbstractC1456330ntM, X.AbstractC1456340ntN
    public final void LIZIZ() {
        super.LIZIZ();
        MessageCountDownTimer messageCountDownTimer = this.LJIIIZ;
        if (messageCountDownTimer != null) {
            messageCountDownTimer.LIZJ();
        }
    }

    @Override // X.AbstractC1456330ntM, X.AbstractC1456340ntN
    public final void LIZJ() {
        super.LIZJ();
        if (this.LJIIIZ == null) {
            MessageCountDownTimer messageCountDownTimerLIZ = C1457090nua.LIZ(this.LJI, new AbstractC1457100nub() { // from class: X.0nti
                @Override // X.AbstractC1457100nub
                public final void LIZ() {
                    C1456510nte c1456510nte = this.LIZ;
                    if (!c1456510nte.LJIIJ) {
                        C1452940nnt.LIZIZ(c1456510nte.LIZJ);
                    }
                }
            });
            this.LJIIIZ = messageCountDownTimerLIZ;
            if (messageCountDownTimerLIZ != null) {
                messageCountDownTimerLIZ.LIZ(this.LJII);
            }
            MessageCountDownTimer messageCountDownTimer = this.LJIIIZ;
            if (messageCountDownTimer != null) {
                messageCountDownTimer.LIZIZ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1456510nte(MessageSource source, AnchorFloatBallGamePromoteNoticeData data, String action, long j, Function1 handle) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.LIZJ = source;
        this.LIZLLL = data;
        this.LJ = action;
        this.LJFF = false;
        this.LJI = 3;
        this.LJII = j;
        this.LJIIIIZZ = handle;
    }
}
