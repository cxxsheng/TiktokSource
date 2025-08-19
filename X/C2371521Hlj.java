package X;

import com.android.dx.dex.code.LocalList;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hlj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2371521Hlj implements Comparable<C2371521Hlj> {
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Integer.toHexString(0));
        sb.append(" ");
        sb.append((Object) null);
        sb.append(" ");
        sb.append((Object) null);
        return StringBuilderCache.release(sb);
    }

    @Override // java.lang.Comparable
    public final int compareTo(C2371521Hlj c2371521Hlj) {
        c2371521Hlj.getClass();
        LocalList.Disposition disposition = LocalList.Disposition.START;
        throw null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2371521Hlj)) {
            return false;
        }
        obj.getClass();
        LocalList.Disposition disposition = LocalList.Disposition.START;
        throw null;
    }

    public C2371521Hlj(int i, LocalList.Disposition disposition, C2372881Hnv c2372881Hnv) {
        if (i >= 0) {
            if (disposition != null) {
                try {
                    c2372881Hnv.getClass();
                    throw new NullPointerException("spec.getLocalItem() == null");
                } catch (NullPointerException unused) {
                    throw new NullPointerException("spec == null");
                }
            }
            throw new NullPointerException("disposition == null");
        }
        throw new IllegalArgumentException("address < 0");
    }
}
