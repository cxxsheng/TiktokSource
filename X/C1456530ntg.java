package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageCountDownTimer;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ntg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456530ntg extends AbstractC1456330ntM {
    public final MessageSource LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final Function0<Unit> LJI;
    public MessageCountDownTimer LJII;
    public boolean LJIIIIZZ;

    public final Object[] LJII() {
        return new Object[]{this.LIZJ, this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF), this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1456530ntg) {
            return CheckNpe.checkEqual(((C1456530ntg) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FloatSuggestionMessage:%s,%s,%s,%s,%s", LJII());
    }

    @Override // X.AbstractC1456330ntM
    public final MessageSource LJFF() {
        return this.LIZJ;
    }

    @Override // X.AbstractC1456330ntM, X.AbstractC1456340ntN
    public final void LIZIZ() {
        super.LIZIZ();
        MessageCountDownTimer messageCountDownTimer = this.LJII;
        if (messageCountDownTimer != null) {
            messageCountDownTimer.LIZJ();
        }
    }

    @Override // X.AbstractC1456330ntM, X.AbstractC1456340ntN
    public final void LIZJ() {
        super.LIZJ();
        if (this.LJII == null) {
            MessageCountDownTimer messageCountDownTimerLIZ = C1457090nua.LIZ(this.LJFF, new AbstractC1457100nub() { // from class: X.0ntj
                @Override // X.AbstractC1457100nub
                public final void LIZ() {
                    C1456530ntg c1456530ntg = this.LIZ;
                    if (!c1456530ntg.LJIIIIZZ) {
                        C1452940nnt.LIZIZ(c1456530ntg.LIZJ);
                    }
                }
            });
            this.LJII = messageCountDownTimerLIZ;
            if (messageCountDownTimerLIZ != null) {
                messageCountDownTimerLIZ.LIZIZ();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1456530ntg(MessageSource source, String content, int i, Function0 handle) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(handle, "handle");
        this.LIZJ = source;
        this.LIZLLL = content;
        this.LJ = "";
        this.LJFF = i;
        this.LJI = handle;
    }
}
