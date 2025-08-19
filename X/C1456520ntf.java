package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageCountDownTimer;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Arrays;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ntf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456520ntf extends AbstractC1456330ntM {
    public final MessageSource LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final C775890UOy LJFF;
    public final Function0<Unit> LJI;
    public String LJII;
    public MessageCountDownTimer LJIIIIZZ;

    public final Object[] LJII() {
        return new Object[]{this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1456520ntf) {
            return CheckNpe.checkEqual(((C1456520ntf) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FloatErrorMessage:%s,%s,%s,%s,%s", LJII());
    }

    @Override // X.AbstractC1456330ntM
    public final MessageSource LJFF() {
        return this.LIZJ;
    }

    @Override // X.AbstractC1456330ntM, X.AbstractC1456340ntN
    public final void LIZIZ() {
        super.LIZIZ();
        MessageCountDownTimer messageCountDownTimer = this.LJIIIIZZ;
        if (messageCountDownTimer != null) {
            messageCountDownTimer.LIZJ();
        }
    }

    @Override // X.AbstractC1456330ntM, X.AbstractC1456340ntN
    public final void LIZJ() {
        super.LIZJ();
        if (this.LJIIIIZZ == null) {
            MessageCountDownTimer messageCountDownTimerLIZ = C1457090nua.LIZ(this.LJFF.LIZ, new AbstractC1457100nub() { // from class: X.0nth
                @Override // X.AbstractC1457100nub
                public final void LIZ() {
                    C1452940nnt.LIZIZ(this.LIZ.LIZJ);
                }

                @Override // X.AbstractC1457100nub
                public final void LIZIZ(String time) {
                    Intrinsics.checkNotNullParameter(time, "time");
                    C1456520ntf c1456520ntf = this.LIZ;
                    String str = String.format(c1456520ntf.LIZLLL, Arrays.copyOf(new Object[]{time}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    c1456520ntf.LJII = str;
                    this.LIZ.LIZLLL();
                }
            });
            this.LJIIIIZZ = messageCountDownTimerLIZ;
            if (messageCountDownTimerLIZ != null) {
                messageCountDownTimerLIZ.LIZ(this.LJFF.LIZIZ);
            }
            MessageCountDownTimer messageCountDownTimer = this.LJIIIIZZ;
            if (messageCountDownTimer != null) {
                messageCountDownTimer.LIZIZ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1456520ntf(MessageSource source, String content, String action, C775890UOy timer, Function0<Unit> handle) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(timer, "timer");
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.LIZJ = source;
        this.LIZLLL = content;
        this.LJ = action;
        this.LJFF = timer;
        this.LJI = handle;
        this.LJII = content;
    }
}
