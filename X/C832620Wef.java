package X;

import com.bytedance.bdauditsdkbase.core.problemscan.InfoReason;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832620Wef {
    public static final /* synthetic */ int LJI = 0;
    public final String LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final Long LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C832620Wef) {
            return CheckNpe.checkEqual(((C832620Wef) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AutoStartInfo:%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LJ);
        sb2.append(" ");
        sb.append(StringBuilderCache.release(sb2));
        String str = this.LJ;
        if (!Intrinsics.areEqual(str, InfoReason.ExitFromTaskRemove.name()) && !Intrinsics.areEqual(str, InfoReason.ExitFromApi.name())) {
            if (Intrinsics.areEqual(str, InfoReason.Enter.name())) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(String.valueOf(this.LIZIZ));
                sb3.append(" ");
                sb.append(StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(String.valueOf(this.LIZLLL));
                sb4.append(" ");
                sb.append(StringBuilderCache.release(sb4));
            }
        } else {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("null");
            sb5.append(" ");
            sb.append(StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(String.valueOf(this.LIZJ));
            sb6.append(" ");
            sb.append(StringBuilderCache.release(sb6));
        }
        sb.append(this.LJFF);
        sb.append("\n");
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "infoBuilder.toString()");
        return string;
    }

    public C832620Wef(Long l, Long l2, Long l3, String str, String str2, String str3, int i) {
        l = (i & 2) != 0 ? null : l;
        l2 = (i & 4) != 0 ? null : l2;
        l3 = (i & 8) != 0 ? null : l3;
        str3 = (i & 32) != 0 ? "" : str3;
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = l2;
        this.LIZLLL = l3;
        this.LJ = str2;
        this.LJFF = str3;
    }
}
