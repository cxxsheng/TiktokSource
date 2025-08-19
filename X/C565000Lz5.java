package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Lz5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565000Lz5 {
    public static final List<C565010Lz6> LIZ(List<? extends Aweme> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Aweme aweme : list) {
                C565010Lz6 c565010Lz6 = new C565010Lz6();
                c565010Lz6.b = aweme;
                c565010Lz6.c = 0;
                arrayList.add(c565010Lz6);
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<X.C565010Lz6> LIZJ(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r5) {
        /*
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r3 = 0
            if (r5 == 0) goto L2f
            java.util.Iterator r2 = r5.iterator()
        Lc:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L25
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            X.0Lz6 r0 = new X.0Lz6
            r0.<init>()
            r0.b = r1
            r0.c = r3
            r4.add(r0)
            goto Lc
        L25:
            boolean r0 = r5.isEmpty()
            r1 = 1
            r0 = r0 ^ 1
            if (r0 != r1) goto L2f
            goto L30
        L2f:
            r1 = 0
        L30:
            r2 = 2
            if (r1 == 0) goto L3d
            X.0Lz6 r0 = new X.0Lz6
            r0.<init>()
            r0.c = r2
            r4.add(r0)
        L3d:
            X.0Lz6 r1 = new X.0Lz6
            r1.<init>()
            r0 = 3
            r1.c = r0
            r4.add(r1)
            int r3 = r3 + 1
            if (r3 < r2) goto L3d
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C565000Lz5.LIZJ(java.util.List):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0050 A[LOOP:1: B:18:0x004a->B:20:0x0050, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<X.C565010Lz6> LIZIZ(java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r5, java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r6) {
        /*
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r4 = 0
            if (r5 == 0) goto L25
            java.util.Iterator r2 = r5.iterator()
        Lc:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L25
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            X.0Lz6 r0 = new X.0Lz6
            r0.<init>()
            r0.b = r1
            r0.c = r4
            r3.add(r0)
            goto Lc
        L25:
            r4 = 1
            if (r5 == 0) goto L41
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L41
            if (r6 == 0) goto L63
            boolean r0 = r6.isEmpty()
            if (r0 != 0) goto L43
            X.0Lz6 r1 = new X.0Lz6
            r1.<init>()
            r0 = 2
            r1.c = r0
            r3.add(r1)
        L41:
            if (r6 == 0) goto L63
        L43:
            r6.isEmpty()
            java.util.Iterator r2 = r6.iterator()
        L4a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r1 = r2.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            X.0Lz6 r0 = new X.0Lz6
            r0.<init>()
            r0.b = r1
            r0.c = r4
            r3.add(r0)
            goto L4a
        L63:
            if (r5 == 0) goto L80
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto L80
            if (r6 == 0) goto L80
            boolean r0 = r6.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r4) goto L80
            X.0Lz6 r1 = new X.0Lz6
            r1.<init>()
            r0 = 4
            r1.c = r0
            r3.add(r1)
        L80:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C565000Lz5.LIZIZ(java.util.List, java.util.List):java.util.List");
    }
}
