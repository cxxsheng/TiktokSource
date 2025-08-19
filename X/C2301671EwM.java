package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EwM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301671EwM extends AbstractC2324251Frg {
    public final String LJI;
    public final String LJII;
    public final long LJIIIIZZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LJI, this.LJII, Long.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301671EwM) {
            return CheckNpe.checkEqual(((C2301671EwM) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatReceiveMoreCardData:%s,%s,%s", LIZIZ());
    }

    @Override // X.AbstractC2325061Fsz
    public final long LIZ() {
        return this.LJIIIIZZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2301671EwM(String goSearchText, String searchWord, long j) {
        super(j);
        Intrinsics.checkNotNullParameter(goSearchText, "goSearchText");
        Intrinsics.checkNotNullParameter(searchWord, "searchWord");
        this.LJI = goSearchText;
        this.LJII = searchWord;
        this.LJIIIIZZ = j;
    }
}
