package X;

import android.content.Context;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710770uVk {
    public final ConcurrentHashMap<Class<?>, C1710740uVh> LIZ;
    public final ConcurrentHashMap<Integer, C1710740uVh> LIZIZ;
    public final ConcurrentHashMap<Integer, List<Class<?>>> LIZJ;
    public final LinkedBlockingQueue<Function1<Context, Unit>> LIZLLL;
    public final LinkedBlockingQueue<Function1<Context, Unit>> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1710770uVk) {
            return CheckNpe.checkEqual(((C1710770uVk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CellHolderMap:%s,%s,%s,%s,%s", LIZ());
    }

    public C1710770uVk(ConcurrentHashMap<Class<?>, C1710740uVh> cellHolderMap, ConcurrentHashMap<Integer, C1710740uVh> cellContainerMap, ConcurrentHashMap<Integer, List<Class<?>>> idToTypeMap, LinkedBlockingQueue<Function1<Context, Unit>> highTask, LinkedBlockingQueue<Function1<Context, Unit>> lowTask) {
        Intrinsics.checkNotNullParameter(cellHolderMap, "cellHolderMap");
        Intrinsics.checkNotNullParameter(cellContainerMap, "cellContainerMap");
        Intrinsics.checkNotNullParameter(idToTypeMap, "idToTypeMap");
        Intrinsics.checkNotNullParameter(highTask, "highTask");
        Intrinsics.checkNotNullParameter(lowTask, "lowTask");
        this.LIZ = cellHolderMap;
        this.LIZIZ = cellContainerMap;
        this.LIZJ = idToTypeMap;
        this.LIZLLL = highTask;
        this.LJ = lowTask;
    }
}
