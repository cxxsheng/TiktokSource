package X;

import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AYr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268820AYr {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public Integer LJ;
    public ArrayList<Function3<C268840AYt, Integer, String, Unit>> LJFF;

    public /* synthetic */ C268820AYr() {
        throw null;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        Long l = this.LIZLLL;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.LJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SongMvParam(songId=");
        sb.append(this.LIZ);
        sb.append(", songName=");
        sb.append(this.LIZIZ);
        sb.append(", orderUidString=");
        sb.append(this.LIZJ);
        sb.append(", songOffset=");
        sb.append(this.LIZLLL);
        sb.append(", fetchType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C268820AYr) {
            C268820AYr c268820AYr = (C268820AYr) obj;
            if (c268820AYr.LIZ == this.LIZ && Intrinsics.areEqual(this.LIZJ, c268820AYr.LIZJ)) {
                return true;
            }
            return false;
        }
        return super.equals(obj);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C268820AYr(KtvMusic music, Integer num) {
        this(music.LJIILIIL(), music.LJIJJ(), music.LJJIFFI(), null, num, 8);
        Intrinsics.checkNotNullParameter(music, "music");
    }

    public C268820AYr(long j, String str, String orderUidString, Long l, Integer num) {
        Intrinsics.checkNotNullParameter(orderUidString, "orderUidString");
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = orderUidString;
        this.LIZLLL = l;
        this.LJ = num;
    }

    public /* synthetic */ C268820AYr(long j, String str, String str2, Long l, Integer num, int i) {
        this(j, (i & 2) != 0 ? null : str, str2, (i & 8) != 0 ? null : l, (i & 16) == 0 ? num : null);
    }
}
