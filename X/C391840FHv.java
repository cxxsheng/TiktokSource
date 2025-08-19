package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0FHv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391840FHv {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new C391850FHw("");
    }

    public static final List LIZ(int i, int i2, List list) {
        if (i <= i2) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                Object obj = list.get(i3);
                C391860FHx c391860FHx = (C391860FHx) obj;
                if (LIZIZ(i, i2, c391860FHx.LIZIZ, c391860FHx.LIZJ)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i4 = 0; i4 < size2; i4++) {
                C391860FHx c391860FHx2 = (C391860FHx) arrayList.get(i4);
                arrayList2.add(new C391860FHx(Math.max(i, c391860FHx2.LIZIZ) - i, Math.min(i2, c391860FHx2.LIZJ) - i, c391860FHx2.LIZLLL, c391860FHx2.LIZ));
            }
            if (arrayList2.isEmpty()) {
                return null;
            }
            return arrayList2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start (");
        sb.append(i);
        sb.append(") should be less than or equal to end (");
        sb.append(i2);
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZIZ(int r3, int r4, int r5, int r6) {
        /*
            int r1 = java.lang.Math.max(r3, r5)
            int r0 = java.lang.Math.min(r4, r6)
            r2 = 1
            if (r1 < r0) goto L19
            if (r3 > r5) goto L1e
            if (r6 > r4) goto L1e
            if (r4 != r6) goto L19
            if (r5 != r6) goto L1c
            r1 = 1
        L14:
            if (r3 != r4) goto L1a
            r0 = 1
        L17:
            if (r1 != r0) goto L1e
        L19:
            return r2
        L1a:
            r0 = 0
            goto L17
        L1c:
            r1 = 0
            goto L14
        L1e:
            if (r5 > r3) goto L31
            if (r4 > r6) goto L31
            if (r6 != r4) goto L19
            if (r3 != r4) goto L2f
            r1 = 1
        L27:
            if (r5 != r6) goto L2d
            r0 = 1
        L2a:
            if (r1 != r0) goto L31
            return r2
        L2d:
            r0 = 0
            goto L2a
        L2f:
            r1 = 0
            goto L27
        L31:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C391840FHv.LIZIZ(int, int, int, int):boolean");
    }
}
