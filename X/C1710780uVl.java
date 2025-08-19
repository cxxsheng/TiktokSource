package X;

import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uVl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710780uVl {
    public final ViewGroup LIZ;
    public final C1710650uVY LIZIZ;
    public final List<InterfaceC1710670uVa<?>> LIZJ;
    public final List<InterfaceC1710680uVb> LIZLLL;
    public final LinkedBlockingQueue<Function1<Context, Unit>> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1710780uVl) {
            return CheckNpe.checkEqual(((C1710780uVl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HolderCache2:%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1710780uVl(ViewGroup parent, C1710650uVY rootProvider, List<? extends InterfaceC1710670uVa<?>> cellUIS, List<? extends InterfaceC1710680uVb> containerHolders, LinkedBlockingQueue<Function1<Context, Unit>> taskList) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(rootProvider, "rootProvider");
        Intrinsics.checkNotNullParameter(cellUIS, "cellUIS");
        Intrinsics.checkNotNullParameter(containerHolders, "containerHolders");
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        this.LIZ = parent;
        this.LIZIZ = rootProvider;
        this.LIZJ = cellUIS;
        this.LIZLLL = containerHolders;
        this.LJ = taskList;
    }
}
