package X;

import com.bytedance.android.chainlog.ChainLogFormatter;
import com.bytedance.android.chainlog.ChainLogLevel;
import com.bytedance.android.chainlog.ChainLogScopeType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tSX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1670340tSX {
    public final ChainLogLevel LIZ;
    public final String LIZIZ;
    public final ChainLogScopeType LIZJ;
    public final String LIZLLL;
    public final List<String> LJ;
    public final List<String> LJFF;
    public final C2034407rH LJI;
    public final Throwable LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1670340tSX)) {
            return false;
        }
        C1670340tSX c1670340tSX = (C1670340tSX) obj;
        return Intrinsics.areEqual(this.LIZ, c1670340tSX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1670340tSX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1670340tSX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1670340tSX.LIZLLL) && Intrinsics.areEqual(this.LJ, c1670340tSX.LJ) && Intrinsics.areEqual(this.LJFF, c1670340tSX.LJFF) && Intrinsics.areEqual(this.LJI, c1670340tSX.LJI) && Intrinsics.areEqual(this.LJII, c1670340tSX.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1670340tSX.LJIIIIZZ);
    }

    public final int hashCode() {
        ChainLogLevel chainLogLevel = this.LIZ;
        int iHashCode = (chainLogLevel != null ? chainLogLevel.hashCode() : 0) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        ChainLogScopeType chainLogScopeType = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (chainLogScopeType != null ? chainLogScopeType.hashCode() : 0)) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        List<String> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list != null ? list.hashCode() : 0)) * 31;
        List<String> list2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list2 != null ? list2.hashCode() : 0)) * 31;
        C2034407rH c2034407rH = this.LJI;
        int iHashCode7 = (iHashCode6 + (c2034407rH != null ? c2034407rH.hashCode() : 0)) * 31;
        Throwable th = this.LJII;
        int iHashCode8 = (iHashCode7 + (th != null ? th.hashCode() : 0)) * 31;
        String str3 = this.LJIIIIZZ;
        return iHashCode8 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return ChainLogFormatter.LIZ(this);
    }

    public C1670340tSX(ChainLogLevel level, String message, ChainLogScopeType scopeType, String module, List links, List subMsg, C2034407rH chainLogParams, String uuid) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(scopeType, "scopeType");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(links, "links");
        Intrinsics.checkNotNullParameter(subMsg, "subMsg");
        Intrinsics.checkNotNullParameter(chainLogParams, "chainLogParams");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZ = level;
        this.LIZIZ = message;
        this.LIZJ = scopeType;
        this.LIZLLL = module;
        this.LJ = links;
        this.LJFF = subMsg;
        this.LJI = chainLogParams;
        this.LJII = null;
        this.LJIIIIZZ = uuid;
    }
}
