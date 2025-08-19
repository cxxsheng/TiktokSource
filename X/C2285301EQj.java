package X;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EQj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2285301EQj implements InterfaceC2285361EQp {
    public final SparseArray<C2285291EQi> LIZ = new SparseArray<>();
    public int LIZIZ;

    @Override // X.InterfaceC2285361EQp
    public final InterfaceC2285371EQq LIZIZ(final C2285291EQi wrapper) {
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        return new InterfaceC2285371EQq(this, wrapper) { // from class: X.1EQk
            public final C2285291EQi LIZ;
            public final SparseIntArray LIZIZ;
            public final SparseIntArray LIZJ;
            public final /* synthetic */ C2285301EQj LIZLLL;

            @Override // X.InterfaceC2285371EQq
            public final void dispose() {
                C2285301EQj c2285301EQj = this.LIZLLL;
                C2285291EQi wrapper2 = this.LIZ;
                c2285301EQj.getClass();
                Intrinsics.checkNotNullParameter(wrapper2, "wrapper");
                for (int size = c2285301EQj.LIZ.size() - 1; -1 < size; size--) {
                    if (c2285301EQj.LIZ.valueAt(size) == wrapper2) {
                        c2285301EQj.LIZ.removeAt(size);
                    }
                }
            }

            @Override // X.InterfaceC2285371EQq
            public final int LIZ(int i) {
                int iIndexOfKey = this.LIZIZ.indexOfKey(i);
                if (iIndexOfKey > -1) {
                    return this.LIZIZ.valueAt(iIndexOfKey);
                }
                C2285301EQj c2285301EQj = this.LIZLLL;
                C2285291EQi wrapper2 = this.LIZ;
                c2285301EQj.getClass();
                Intrinsics.checkNotNullParameter(wrapper2, "wrapper");
                int i2 = c2285301EQj.LIZIZ;
                c2285301EQj.LIZIZ = i2 + 1;
                c2285301EQj.LIZ.put(i2, wrapper2);
                this.LIZIZ.put(i, i2);
                this.LIZJ.put(i2, i);
                return i2;
            }

            @Override // X.InterfaceC2285371EQq
            public final int LIZIZ(int i) {
                int iIndexOfKey = this.LIZJ.indexOfKey(i);
                if (iIndexOfKey >= 0) {
                    return this.LIZJ.valueAt(iIndexOfKey);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requested global type ");
                sb.append(i);
                sb.append(" does not belong to the adapter:");
                sb.append(this.LIZ.LIZ);
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }

            {
                Intrinsics.checkNotNullParameter(wrapper, "mWrapper");
                this.LIZLLL = this;
                this.LIZ = wrapper;
                this.LIZIZ = new SparseIntArray(1);
                this.LIZJ = new SparseIntArray(1);
            }
        };
    }

    @Override // X.InterfaceC2285361EQp
    public final C2285291EQi LIZ(int i) {
        C2285291EQi c2285291EQi = this.LIZ.get(i);
        if (c2285291EQi != null) {
            return c2285291EQi;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot find the wrapper for global view type ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
