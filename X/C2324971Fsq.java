package X;

import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.data.ChatReceiveFeedbackStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fsq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324971Fsq extends AbstractC2324251Frg {
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final ChatReceiveFeedbackStatus LJIIIZ;
    public final long LJIIJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, Long.valueOf(this.LJIIJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2324971Fsq) {
            return CheckNpe.checkEqual(((C2324971Fsq) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatReceiveFeedbackData:%s,%s,%s,%s,%s", LIZIZ());
    }

    @Override // X.AbstractC2325061Fsz
    public final long LIZ() {
        return this.LJIIJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2324971Fsq(String messageId, String positiveText, String negativeText, ChatReceiveFeedbackStatus clickStatus, long j) {
        super(j);
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(positiveText, "positiveText");
        Intrinsics.checkNotNullParameter(negativeText, "negativeText");
        Intrinsics.checkNotNullParameter(clickStatus, "clickStatus");
        this.LJI = messageId;
        this.LJII = positiveText;
        this.LJIIIIZZ = negativeText;
        this.LJIIIZ = clickStatus;
        this.LJIIJ = j;
    }
}
