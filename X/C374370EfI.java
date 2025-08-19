package X;

import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EfI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374370EfI<T> implements InterfaceC373960Eed {
    public final List<T> a;
    public final EzPagingEvent<T> b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    public final Object[] LIZIZ() {
        return new Object[]{this.a, this.b, Boolean.valueOf(this.c), Boolean.valueOf(this.d), Boolean.valueOf(this.e), Boolean.valueOf(this.f), Boolean.valueOf(this.g)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C374370EfI) {
            return CheckNpe.checkEqual(((C374370EfI) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EzListState:%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C374370EfI(List<? extends T> data, EzPagingEvent<T> event, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(event, "event");
        this.a = data;
        this.b = event;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = z5;
    }

    public static C374370EfI LIZ(C374370EfI c374370EfI, List list, EzPagingEvent ezPagingEvent, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i) {
        boolean z6 = z5;
        boolean z7 = z4;
        boolean z8 = z3;
        boolean z9 = z2;
        boolean z10 = z;
        EzPagingEvent event = ezPagingEvent;
        List data = list;
        if ((i & 1) != 0) {
            data = c374370EfI.a;
        }
        if ((i & 2) != 0) {
            event = c374370EfI.b;
        }
        if ((i & 4) != 0) {
            z10 = c374370EfI.c;
        }
        if ((i & 8) != 0) {
            z9 = c374370EfI.d;
        }
        if ((i & 16) != 0) {
            z8 = c374370EfI.e;
        }
        if ((i & 32) != 0) {
            z7 = c374370EfI.f;
        }
        if ((i & 64) != 0) {
            z6 = c374370EfI.g;
        }
        c374370EfI.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(event, "event");
        return new C374370EfI(data, event, z10, z9, z8, z7, z6);
    }
}
