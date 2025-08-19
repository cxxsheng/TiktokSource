package X;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.aweme.im.platform.host.basic.performance.log.IMTaskLog;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14ub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20457814ub {
    public static final C1860410yP6 LIZ;
    public static final ArrayList<InterfaceC1863740yUT> LIZIZ;
    public static final SparseArray<AbstractC20457614uZ> LIZJ;

    static {
        C1860410yP6 c1860410yP6 = new C1860410yP6();
        LIZ = c1860410yP6;
        ArrayList<InterfaceC1863740yUT> arrayList = new ArrayList<>(2);
        LIZIZ = arrayList;
        LIZJ = new SparseArray<>(50);
        arrayList.add(c1860410yP6);
        arrayList.add(new InterfaceC1863740yUT() { // from class: X.14uc
            @Override // X.InterfaceC1863740yUT
            public final AbstractC20457614uZ LIZ(int i) {
                int i2;
                int i3;
                SparseIntArray sparseIntArray = C20458114ue.LIZ;
                if ((sparseIntArray.get(i) & 1073741824) != 0 && -1 != (i2 = sparseIntArray.get(i, -1)) && (i3 = i2 & 1073741823) != 0) {
                    if (IMTaskLog.LIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("create delegate task: ");
                        sb.append(C11HF.LIZ(i));
                        sb.append(", type = ");
                        sb.append(i3);
                        IMTaskLog.LIZ(StringBuilderCache.release(sb));
                    }
                    return new AbstractC20457614uZ(i3, C20457814ub.LIZ.LIZ(i)) { // from class: X.14ua
                        public final AbstractC20457614uZ LIZIZ;
                        public final int LIZJ;

                        @Override // X.AbstractC20457614uZ
                        public final int LIZJ() {
                            return this.LIZJ;
                        }

                        @Override // X.InterfaceC1114010ezE
                        public final int LIZ() {
                            return this.LIZIZ.LIZ();
                        }

                        @Override // X.InterfaceC1114010ezE
                        public final void doWork() {
                            this.LIZIZ.doWork();
                        }

                        {
                            Intrinsics.checkNotNullParameter(delegate, "delegate");
                            this.LIZIZ = delegate;
                            this.LIZJ = i3;
                        }
                    };
                }
                return null;
            }
        });
    }

    @JvmStatic
    public static final AbstractC20457614uZ LIZ(int i) {
        SparseArray<AbstractC20457614uZ> sparseArray = LIZJ;
        AbstractC20457614uZ abstractC20457614uZ = sparseArray.get(i);
        if (abstractC20457614uZ == null) {
            synchronized (sparseArray) {
                abstractC20457614uZ = sparseArray.get(i);
                if (abstractC20457614uZ == null) {
                    for (int size = LIZIZ.size() - 1; -1 < size; size--) {
                        AbstractC20457614uZ abstractC20457614uZLIZ = LIZIZ.get(size).LIZ(i);
                        if (abstractC20457614uZLIZ != null) {
                            LIZJ.put(i, abstractC20457614uZLIZ);
                            return abstractC20457614uZLIZ;
                        }
                    }
                }
                if (abstractC20457614uZ == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown task index: ");
                    sb.append(C11HF.LIZ(i));
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            }
        }
        return abstractC20457614uZ;
    }
}
