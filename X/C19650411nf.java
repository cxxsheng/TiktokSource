package X;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11nf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19650411nf {
    public static final void LIZ(C19699211vX c19699211vX, ArrayList<C0AED> arrayList) {
        String str;
        String str2 = "";
        if (c19699211vX != null) {
            c19699211vX.r = "";
            c19699211vX.s = "";
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            if (arrayList.size() == 1) {
                if (c19699211vX != null) {
                    String str3 = arrayList.get(0).c;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    c19699211vX.r = str2;
                    return;
                }
                return;
            }
            Iterator<C0AED> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C0AED next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C0AED c0aed = next;
                if (c0aed.k) {
                    if (c19699211vX == null) {
                        return;
                    }
                    String str4 = c0aed.c;
                    if (str4 != null) {
                        str2 = str4;
                    }
                    c19699211vX.r = str2;
                    return;
                }
            }
            if (c19699211vX == null) {
                return;
            }
            C0AED c0aedLJ = C19650211nd.LJ(arrayList);
            if (c0aedLJ != null && (str = c0aedLJ.c) != null) {
                str2 = str;
            }
            c19699211vX.r = str2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(X.C19699211vX r9, com.bytedance.android.gamecp.live_impl.RoomContext r10) {
        /*
            if (r9 == 0) goto L7
            boolean r0 = r9.u
            if (r0 == 0) goto L7
            return
        L7:
            r7 = 0
            if (r9 == 0) goto L28
            java.lang.String r1 = r9.r
        Lc:
            if (r10 == 0) goto L26
            X.04Zt r0 = r10.cl1()
            if (r0 == 0) goto L26
            java.lang.Object r0 = r0.getValue()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
        L1a:
            X.0AED r6 = X.C19650211nd.LIZIZ(r1, r0)
            int r1 = X.C19650211nd.LJI(r6)
            r0 = 2
            if (r1 == r0) goto L2a
            return
        L26:
            r0 = r7
            goto L1a
        L28:
            r1 = r7
            goto Lc
        L2a:
            r5 = 1
            java.lang.String r8 = ""
            if (r9 == 0) goto L63
            if (r6 == 0) goto L60
            java.lang.String r2 = r6.i
            int r0 = r2.length()
            if (r0 <= 0) goto L60
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L4a
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r0 = "open_schema"
            java.lang.String r1 = r1.optString(r0, r8)     // Catch: java.lang.Throwable -> L4a
            java.lang.String r0 = "optString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L4a
            goto L61
        L4a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.g.liv8.ut.gam29"
            java.lang.String r0 = "gmigaopsc"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            kotlin.Result.m1865boximpl(r0)
        L60:
            r1 = r8
        L61:
            r9.s = r1
        L63:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "preload mini game: "
            r1.append(r0)
            if (r9 == 0) goto L70
            java.lang.String r7 = r9.s
        L70:
            r1.append(r7)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 4
            java.lang.String r0 = "MiniGame"
            X.C1EWE.LIZIZ(r1, r0, r2)
            X.0ofQ r0 = X.C1606010rmm.LIZIZ
            com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform r1 = r0.LJIJJ()
            if (r1 == 0) goto L8f
            if (r9 == 0) goto L8c
            java.lang.String r0 = r9.s
            if (r0 == 0) goto L8c
            r8 = r0
        L8c:
            r1.preloadMiniApp(r8)
        L8f:
            java.lang.String r0 = "mp_show"
            X.C19605411gP.LIZ(r0, r6)
            if (r9 == 0) goto L98
            r9.u = r5
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19650411nf.LIZIZ(X.11vX, com.bytedance.android.gamecp.live_impl.RoomContext):void");
    }
}
