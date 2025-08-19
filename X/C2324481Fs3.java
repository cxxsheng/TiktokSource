package X;

import android.text.SpannableStringBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fs3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324481Fs3 extends AbstractC2324341Frp {
    public final SpannableStringBuilder LJFF;
    public final List<C21292518Ee> LJI;
    public final SpannableStringBuilder LJII;
    public final long LJIIIIZZ;
    public String LJIIIZ;
    public int LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2324481Fs3)) {
            return false;
        }
        C2324481Fs3 c2324481Fs3 = (C2324481Fs3) obj;
        return Intrinsics.areEqual(this.LJFF, c2324481Fs3.LJFF) && Intrinsics.areEqual(this.LJI, c2324481Fs3.LJI) && Intrinsics.areEqual(this.LJII, c2324481Fs3.LJII) && this.LJIIIIZZ == c2324481Fs3.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LJFF.hashCode() * 31) + this.LJI.hashCode()) * 31;
        SpannableStringBuilder spannableStringBuilder = this.LJII;
        int iHashCode2 = spannableStringBuilder == null ? 0 : spannableStringBuilder.hashCode();
        long j = this.LJIIIIZZ;
        return ((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReceiveBottomSugListData(title=");
        sb.append((Object) this.LJFF);
        sb.append(", sugList=");
        sb.append(this.LJI);
        sb.append(", bottomText=");
        sb.append((Object) this.LJII);
        sb.append(", id=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC2325061Fsz
    public final long LIZ() {
        return this.LJIIIIZZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2324481Fs3(SpannableStringBuilder title, List<C21292518Ee> sugList, SpannableStringBuilder spannableStringBuilder, long j) {
        super(j);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sugList, "sugList");
        this.LJFF = title;
        this.LJI = sugList;
        this.LJII = spannableStringBuilder;
        this.LJIIIIZZ = j;
    }
}
