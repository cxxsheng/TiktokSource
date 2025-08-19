package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EwN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384960EwN {
    public final String LIZ;
    public final C384970EwO LIZIZ;
    public final String LIZJ;
    public final C0F0M LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final Map<String, String> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C384960EwN)) {
            return false;
        }
        C384960EwN c384960EwN = (C384960EwN) obj;
        return Intrinsics.areEqual(this.LIZ, c384960EwN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c384960EwN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c384960EwN.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c384960EwN.LIZLLL) && Intrinsics.areEqual(this.LJ, c384960EwN.LJ) && this.LJFF == c384960EwN.LJFF && Intrinsics.areEqual(this.LJI, c384960EwN.LJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C384970EwO c384970EwO = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (c384970EwO == null ? 0 : c384970EwO.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        C0F0M c0f0m = this.LIZLLL;
        int iHashCode3 = (((((iHashCode2 + (c0f0m == null ? 0 : c0f0m.hashCode())) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        Map<String, String> map = this.LJI;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NormalOperationCardInfo(uniqueKey=");
        sb.append(this.LIZ);
        sb.append(", titleConfig=");
        sb.append(this.LIZIZ);
        sb.append(", roomConver=");
        sb.append(this.LIZJ);
        sb.append(", bottomConfig=");
        sb.append(this.LIZLLL);
        sb.append(", schema=");
        sb.append(this.LJ);
        sb.append(", priorityDisplay=");
        sb.append(this.LJFF);
        sb.append(", logParams=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C384960EwN() {
        this("", null, "", null, "", false, null);
    }

    public C384960EwN(String uniqueKey, C384970EwO c384970EwO, String roomConver, C0F0M c0f0m, String schema, boolean z, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(roomConver, "roomConver");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = uniqueKey;
        this.LIZIZ = c384970EwO;
        this.LIZJ = roomConver;
        this.LIZLLL = c0f0m;
        this.LJ = schema;
        this.LJFF = z;
        this.LJI = map;
    }
}
