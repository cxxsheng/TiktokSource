package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0yIt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856560yIt implements InterfaceC1856650yJ2 {
    public final Map<String, InterfaceC1856640yJ1> LIZ = new LinkedHashMap();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
    @Override // X.InterfaceC1856650yJ2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.lang.String r5, java.util.List r6, int r7, java.util.List r8, kotlin.coroutines.jvm.internal.ContinuationImpl r9) {
        /*
            r4 = this;
            java.util.Map<java.lang.String, X.0yJ1> r0 = r4.LIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r1 = r0.get(r5)
            X.0yJ1 r1 = (X.InterfaceC1856640yJ1) r1
            if (r1 != 0) goto Lc1
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r0 = r5.hashCode()
            switch(r0) {
                case -2023242052: goto L81;
                case -1729209648: goto L73;
                case -753746082: goto L65;
                case -262471713: goto L57;
                case 157123451: goto L49;
                case 313327189: goto L3b;
                case 1863111560: goto L2c;
                default: goto L18;
            }
        L18:
            X.0yIq r0 = X.C1856490yIm.LIZ(r5)
            r3 = 0
            if (r0 != 0) goto L26
            r1 = r3
        L20:
            if (r1 != 0) goto Lbc
            com.ss.android.ugc.aweme.im.share.sharelist.data.ExternalDataSourceManager r2 = com.ss.android.ugc.aweme.im.share.sharelist.data.ExternalDataSourceManager.LIZ
            monitor-enter(r2)
            goto L8f
        L26:
            X.0yIu r1 = new X.0yIu
            r1.<init>(r0)
            goto L20
        L2c:
            java.lang.String r0 = "single_follow"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L18
            X.0xvg r1 = new X.0xvg
            r1.<init>()
            goto Lbc
        L3b:
            java.lang.String r0 = "affinity_sort"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L18
            X.0yIw r1 = new X.0yIw
            r1.<init>()
            goto Lbc
        L49:
            java.lang.String r0 = "aggregate_recent_share"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L18
            X.0yIs r1 = new X.0yIs
            r1.<init>()
            goto Lbc
        L57:
            java.lang.String r0 = "double_follow"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L18
            X.0y0k r1 = new X.0y0k
            r1.<init>()
            goto Lbc
        L65:
            java.lang.String r0 = "pet_elf_list"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L18
            X.0yIx r1 = new X.0yIx
            r1.<init>()
            goto Lbc
        L73:
            java.lang.String r0 = "consecutive_chat_list"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L18
            X.0yIy r1 = new X.0yIy
            r1.<init>()
            goto Lbc
        L81:
            java.lang.String r0 = "recent_chat"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L18
            X.0yIv r1 = new X.0yIv
            r1.<init>()
            goto Lbc
        L8f:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0FEu> r0 = com.ss.android.ugc.aweme.im.share.sharelist.data.ExternalDataSourceManager.LIZIZ     // Catch: java.lang.Throwable -> La9
            java.lang.Object r1 = r0.get(r5)     // Catch: java.lang.Throwable -> La9
            X.0FEu r1 = (X.AbstractC391050FEu) r1     // Catch: java.lang.Throwable -> La9
            if (r1 == 0) goto Lac
            r0 = 0
            java.util.List r1 = r1.LIZ(r0)     // Catch: java.lang.Throwable -> La9
            if (r1 == 0) goto Lac
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> La9
            r0.<init>()     // Catch: java.lang.Throwable -> La9
            r0.addAll(r1)     // Catch: java.lang.Throwable -> La9
            goto Lad
        La9:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        Lac:
            r0 = r3
        Lad:
            monitor-exit(r2)
            if (r0 == 0) goto Lb5
            X.0yJ3 r3 = new X.0yJ3
            r3.<init>(r0)
        Lb5:
            if (r3 != 0) goto Lc6
            X.0yIz r1 = new X.0yIz
            r1.<init>()
        Lbc:
            java.util.Map<java.lang.String, X.0yJ1> r0 = r4.LIZ
            r0.put(r5, r1)
        Lc1:
            java.lang.Object r0 = r1.LIZ(r7, r6, r8, r9)
            return r0
        Lc6:
            r1 = r3
            goto Lbc
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1856560yIt.LIZ(java.lang.String, java.util.List, int, java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
