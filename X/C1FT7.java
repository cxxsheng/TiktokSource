package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FT7, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FT7 {
    public final ConcurrentHashMap<String, C1FT9> LIZ;
    public final ConcurrentHashMap<String, C1FT9> LIZIZ;
    public final ConcurrentHashMap<String, CopyOnWriteArrayList<C1FTA>> LIZJ;
    public final ConcurrentHashMap<String, String> LIZLLL;
    public final ConcurrentHashMap<String, String> LJ;
    public final CopyOnWriteArrayList<String> LJFF;
    public final ConcurrentHashMap<String, C1758270vkM> LJI;

    public C1FT7() {
        this(null);
    }

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1FT7) {
            return CheckNpe.checkEqual(((C1FT7) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PermissionRecordData:%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final C1FT9 LIZIZ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        return this.LIZIZ.get(creationId);
    }

    public final String LIZLLL(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        return this.LIZLLL.get(creationId);
    }

    public final String LJ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        return this.LJ.get(creationId);
    }

    public C1FT7(Object obj) {
        ConcurrentHashMap<String, C1FT9> concurrentHashMap = new ConcurrentHashMap<>();
        ConcurrentHashMap<String, C1FT9> concurrentHashMap2 = new ConcurrentHashMap<>();
        ConcurrentHashMap<String, CopyOnWriteArrayList<C1FTA>> concurrentHashMap3 = new ConcurrentHashMap<>();
        ConcurrentHashMap<String, String> concurrentHashMap4 = new ConcurrentHashMap<>();
        ConcurrentHashMap<String, String> concurrentHashMap5 = new ConcurrentHashMap<>();
        CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        ConcurrentHashMap<String, C1758270vkM> concurrentHashMap6 = new ConcurrentHashMap<>();
        this.LIZ = concurrentHashMap;
        this.LIZIZ = concurrentHashMap2;
        this.LIZJ = concurrentHashMap3;
        this.LIZLLL = concurrentHashMap4;
        this.LJ = concurrentHashMap5;
        this.LJFF = copyOnWriteArrayList;
        this.LJI = concurrentHashMap6;
    }

    public final void LIZ(String str) {
        if (str == null) {
            Iterator<String> it = this.LJFF.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            if (!it.hasNext() || (str = it.next()) == null) {
                return;
            }
        }
        this.LIZ.remove(str);
        this.LIZIZ.remove(str);
        this.LIZJ.remove(str);
        this.LIZLLL.remove(str);
        this.LJ.remove(str);
        this.LJFF.remove(str);
    }
}
