package X;

import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterMapKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FOL, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FOL<T> {
    public final MutableScatterMap<Object, Object> LIZ = ScatterMapKt.mutableScatterMapOf();

    public final boolean LIZIZ(Object obj) {
        return this.LIZ.containsKey(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(T r27) {
        /*
            Method dump skipped, instructions count: 198
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FOL.LIZLLL(java.lang.Object):void");
    }

    public final boolean LIZJ(Object obj, T t2) {
        Object obj2 = this.LIZ.get(obj);
        if (obj2 == null) {
            return false;
        }
        if (obj2 instanceof MutableScatterSet) {
            MutableScatterSet mutableScatterSet = (MutableScatterSet) obj2;
            boolean zRemove = mutableScatterSet.remove(t2);
            if (zRemove && mutableScatterSet.isEmpty()) {
                this.LIZ.remove(obj);
            }
            return zRemove;
        }
        if (!Intrinsics.areEqual(obj2, t2)) {
            return false;
        }
        this.LIZ.remove(obj);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.collection.MutableScatterSet] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object] */
    public final void LIZ(Object obj, T t2) {
        MutableScatterMap<Object, Object> mutableScatterMap = this.LIZ;
        int iFindInsertIndex = mutableScatterMap.findInsertIndex(obj);
        if (iFindInsertIndex >= 0 && 0 == 0) {
            ?? r2 = mutableScatterMap.values[iFindInsertIndex];
            if (r2 != 0) {
                if (r2 instanceof MutableScatterSet) {
                    Intrinsics.checkNotNull(r2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<T of androidx.compose.runtime.collection.ScopeMap.add$lambda$0>");
                    ((MutableScatterSet) r2).add(t2);
                } else if (r2 != t2) {
                    ?? mutableScatterSet = new MutableScatterSet(6);
                    Intrinsics.checkNotNull(r2, "null cannot be cast to non-null type T of androidx.compose.runtime.collection.ScopeMap.add$lambda$0");
                    mutableScatterSet.add(r2);
                    mutableScatterSet.add(t2);
                    t2 = mutableScatterSet;
                }
                t2 = r2;
            }
            if (0 == 0) {
                mutableScatterMap.values[iFindInsertIndex] = t2;
                return;
            }
        }
        int i = ~iFindInsertIndex;
        mutableScatterMap.keys[i] = obj;
        mutableScatterMap.values[i] = t2;
    }
}
