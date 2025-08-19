package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FAg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389870FAg implements InterfaceC389740F9t {
    public final InterfaceC389900FAj LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WrapperKt$unwrapKmp$OnSubscribeChangeObserverInternal:%s", this.LIZ);
    }

    public C389870FAg(InterfaceC389900FAj real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.LIZ = real;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C389870FAg)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C389870FAg) obj).LIZ}, new Object[]{this.LIZ});
    }

    @Override // X.InterfaceC389740F9t
    public final void LIZ(C0F9S info) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(info, "info");
        InterfaceC389900FAj interfaceC389900FAj = this.LIZ;
        String str = info.LIZ;
        Boolean bool = info.LIZIZ;
        Boolean bool2 = info.LIZJ;
        List<C389860FAf> list = info.LIZLLL;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C389860FAf c389860FAf : list) {
                Intrinsics.checkNotNullParameter(c389860FAf, "<this>");
                arrayList.add(new C389890FAi(c389860FAf.LIZ, c389860FAf.LIZIZ, c389860FAf.LIZJ, c389860FAf.LIZLLL));
            }
        } else {
            arrayList = null;
        }
        interfaceC389900FAj.LIZ(new C389880FAh(str, bool, bool2, arrayList));
    }
}
