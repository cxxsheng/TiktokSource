package X;

import android.text.SpannableStringBuilder;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fu6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325751Fu6 extends AbstractC2324251Frg {
    public SpannableStringBuilder LJI;
    public final long LJII;
    public final String LJIIIIZZ;
    public final StringBuilder LJIIIZ;
    public int LJIIJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LJI, Long.valueOf(this.LJII), this.LJIIIIZZ, this.LJIIIZ, Integer.valueOf(this.LJIIJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2325751Fu6) {
            return CheckNpe.checkEqual(((C2325751Fu6) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatReceiveTextData:%s,%s,%s,%s,%s", LIZIZ());
    }

    @Override // X.AbstractC2325061Fsz
    public final long LIZ() {
        return this.LJII;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2325751Fu6(SpannableStringBuilder text, long j, String cardId, StringBuilder originText, int i) {
        super(j);
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Intrinsics.checkNotNullParameter(originText, "originText");
        this.LJI = text;
        this.LJII = j;
        this.LJIIIIZZ = cardId;
        this.LJIIIZ = originText;
        this.LJIIJ = i;
    }
}
