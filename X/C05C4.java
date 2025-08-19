package X;

import com.ss.android.ugc.aweme.feed.danmaku.blocking.ShieldPosition;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05C4, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05C4 implements InterfaceC1245804nN {
    public final String LIZ;
    public final ShieldPosition LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final Function1<String, Unit> LJ;
    public final Function1<String, Unit> LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C05C4) {
            return CheckNpe.checkEqual(((C05C4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShieldWordModel:%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C05C4(String word, ShieldPosition position, boolean z, boolean z2, Function1<? super String, Unit> click, Function1<? super String, Unit> remove) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(click, "click");
        Intrinsics.checkNotNullParameter(remove, "remove");
        this.LIZ = word;
        this.LIZIZ = position;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = click;
        this.LJFF = remove;
    }
}
