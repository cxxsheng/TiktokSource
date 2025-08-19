package X;

import android.text.SpannableStringBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fs4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324491Fs4 extends AbstractC2324341Frp {
    public final SpannableStringBuilder LJFF;
    public final List<C21292518Ee> LJI;
    public final SpannableStringBuilder LJII;
    public final Map<String, C2324531Fs8> LJIIIIZZ;
    public final long LJIIIZ;
    public String LJIIJ;
    public int LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2324491Fs4)) {
            return false;
        }
        C2324491Fs4 c2324491Fs4 = (C2324491Fs4) obj;
        return Intrinsics.areEqual(this.LJFF, c2324491Fs4.LJFF) && Intrinsics.areEqual(this.LJI, c2324491Fs4.LJI) && Intrinsics.areEqual(this.LJII, c2324491Fs4.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2324491Fs4.LJIIIIZZ) && this.LJIIIZ == c2324491Fs4.LJIIIZ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LJFF.hashCode() * 31) + this.LJI.hashCode()) * 31;
        SpannableStringBuilder spannableStringBuilder = this.LJII;
        int iHashCode2 = (iHashCode + (spannableStringBuilder == null ? 0 : spannableStringBuilder.hashCode())) * 31;
        Map<String, C2324531Fs8> map = this.LJIIIIZZ;
        int iHashCode3 = (iHashCode2 + (map != null ? map.hashCode() : 0)) * 31;
        long j = this.LJIIIZ;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReceiveBottomTryAskingData(title=");
        sb.append((Object) this.LJFF);
        sb.append(", sugList=");
        sb.append(this.LJI);
        sb.append(", bottomText=");
        sb.append((Object) this.LJII);
        sb.append(", uiConfig=");
        sb.append(this.LJIIIIZZ);
        sb.append(", id=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC2325061Fsz
    public final long LIZ() {
        return this.LJIIIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2324491Fs4(SpannableStringBuilder title, List<C21292518Ee> sugList, SpannableStringBuilder spannableStringBuilder, Map<String, C2324531Fs8> map, long j) {
        super(j);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(sugList, "sugList");
        this.LJFF = title;
        this.LJI = sugList;
        this.LJII = spannableStringBuilder;
        this.LJIIIIZZ = map;
        this.LJIIIZ = j;
    }
}
