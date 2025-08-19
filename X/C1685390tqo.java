package X;

import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tqo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1685390tqo {
    public final int LIZ;
    public final DPlayerScene LIZIZ;
    public final Function1<C1683830toI, Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1685390tqo) {
            return CheckNpe.checkEqual(((C1685390tqo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ClientConfig:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1685390tqo(int i, DPlayerScene scene, Function1<? super C1683830toI, Unit> config) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = i;
        this.LIZIZ = scene;
        this.LIZJ = config;
    }
}
