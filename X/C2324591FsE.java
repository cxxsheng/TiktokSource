package X;

import android.text.SpannableStringBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FsE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324591FsE extends AbstractC2324341Frp {
    public final String LJFF;
    public final SpannableStringBuilder LJI;
    public final List<C1919580zwX> LJII;
    public final String LJIIIIZZ;
    public final List<C2324761FsV> LJIIIZ;
    public final boolean LJIIJ;
    public final long LJIIJJI;
    public String LJIIL;
    public int LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2324591FsE)) {
            return false;
        }
        C2324591FsE c2324591FsE = (C2324591FsE) obj;
        return Intrinsics.areEqual(this.LJFF, c2324591FsE.LJFF) && Intrinsics.areEqual(this.LJI, c2324591FsE.LJI) && Intrinsics.areEqual(this.LJII, c2324591FsE.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2324591FsE.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2324591FsE.LJIIIZ) && this.LJIIJ == c2324591FsE.LJIIJ && this.LJIIJJI == c2324591FsE.LJIIJJI;
    }

    public final int hashCode() {
        int iHashCode = ((this.LJFF.hashCode() * 31) + this.LJI.hashCode()) * 31;
        List<C1919580zwX> list = this.LJII;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        List<C2324761FsV> list2 = this.LJIIIZ;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        int i = this.LJIIJ ? 1231 : 1237;
        long j = this.LJIIJJI;
        return ((iHashCode3 + i) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReceiveSugListData(messageId=");
        sb.append(this.LJFF);
        sb.append(", title=");
        sb.append((Object) this.LJI);
        sb.append(", sugList=");
        sb.append(this.LJII);
        sb.append(", moduleType=");
        sb.append(this.LJIIIIZZ);
        sb.append(", welcomeInfo=");
        sb.append(this.LJIIIZ);
        sb.append(", showAgreeGuide=");
        sb.append(this.LJIIJ);
        sb.append(", id=");
        sb.append(this.LJIIJJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC2325061Fsz
    public final long LIZ() {
        return this.LJIIJJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2324591FsE(String messageId, SpannableStringBuilder title, List<C1919580zwX> list, String moduleType, List<C2324761FsV> list2, boolean z, long j) {
        super(j);
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(moduleType, "moduleType");
        this.LJFF = messageId;
        this.LJI = title;
        this.LJII = list;
        this.LJIIIIZZ = moduleType;
        this.LJIIIZ = list2;
        this.LJIIJ = z;
        this.LJIIJJI = j;
    }
}
