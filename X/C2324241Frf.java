package X;

import android.text.SpannableStringBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Frf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324241Frf extends AbstractC2324341Frp {
    public final String LJFF;
    public final SpannableStringBuilder LJI;
    public final AbstractC2301711EwQ LJII;
    public final String LJIIIIZZ;
    public final boolean LJIIIZ;
    public final long LJIIJ;
    public String LJIIJJI;
    public int LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2324241Frf)) {
            return false;
        }
        C2324241Frf c2324241Frf = (C2324241Frf) obj;
        return Intrinsics.areEqual(this.LJFF, c2324241Frf.LJFF) && Intrinsics.areEqual(this.LJI, c2324241Frf.LJI) && Intrinsics.areEqual(this.LJII, c2324241Frf.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2324241Frf.LJIIIIZZ) && this.LJIIIZ == c2324241Frf.LJIIIZ && this.LJIIJ == c2324241Frf.LJIIJ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LJFF.hashCode() * 31) + this.LJI.hashCode()) * 31;
        AbstractC2301711EwQ abstractC2301711EwQ = this.LJII;
        int iHashCode2 = (((iHashCode + (abstractC2301711EwQ == null ? 0 : abstractC2301711EwQ.hashCode())) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        int i = this.LJIIIZ ? 1231 : 1237;
        long j = this.LJIIJ;
        return ((iHashCode2 + i) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReceiveWelcomeData(messageId=");
        sb.append(this.LJFF);
        sb.append(", title=");
        sb.append((Object) this.LJI);
        sb.append(", chatCardData=");
        sb.append(this.LJII);
        sb.append(", moduleType=");
        sb.append(this.LJIIIIZZ);
        sb.append(", showAgreeGuide=");
        sb.append(this.LJIIIZ);
        sb.append(", id=");
        sb.append(this.LJIIJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC2325061Fsz
    public final long LIZ() {
        return this.LJIIJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2324241Frf(String messageId, SpannableStringBuilder title, AbstractC2301711EwQ abstractC2301711EwQ, String moduleType, boolean z, long j) {
        super(j);
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(moduleType, "moduleType");
        this.LJFF = messageId;
        this.LJI = title;
        this.LJII = abstractC2301711EwQ;
        this.LJIIIIZZ = moduleType;
        this.LJIIIZ = z;
        this.LJIIJ = j;
    }
}
