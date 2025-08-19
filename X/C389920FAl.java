package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FAl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389920FAl implements InterfaceC390180FBl {
    public final InterfaceC389900FAj LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WrapperKt$unwrap$OnSubscribeChangeObserverInternal:%s", this.LIZ);
    }

    public C389920FAl(InterfaceC389900FAj real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.LIZ = real;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C389920FAl)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C389920FAl) obj).LIZ}, new Object[]{this.LIZ});
    }

    @Override // X.InterfaceC390180FBl
    public final void LIZ(C389910FAk info) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(info, "info");
        InterfaceC389900FAj interfaceC389900FAj = this.LIZ;
        String str = info.LIZ;
        Boolean bool = info.LIZIZ;
        Boolean bool2 = info.LIZJ;
        List<C389930FAm> list = info.LIZLLL;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (C389930FAm c389930FAm : list) {
                Intrinsics.checkNotNullParameter(c389930FAm, "<this>");
                arrayList.add(new C389890FAi(c389930FAm.LIZ, c389930FAm.LIZIZ, c389930FAm.LIZJ, c389930FAm.LIZLLL));
            }
        } else {
            arrayList = null;
        }
        interfaceC389900FAj.LIZ(new C389880FAh(str, bool, bool2, arrayList));
    }
}
