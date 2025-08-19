package X;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P0f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C642060P0f {
    public final InterfaceC642470P1u LIZ;
    public final List<Object> LIZIZ;

    public ByteBuffer LIZIZ(Object obj) {
        throw null;
    }

    public final ByteBuffer LIZJ() {
        Object objRemove;
        synchronized (this.LIZIZ) {
            if (!((ArrayList) this.LIZIZ).isEmpty()) {
                objRemove = ((ArrayList) this.LIZIZ).remove(0);
            } else {
                objRemove = null;
            }
        }
        return LIZIZ(objRemove);
    }

    public C642060P0f(InterfaceC642470P1u linkService) {
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        this.LIZ = linkService;
        this.LIZIZ = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a A[Catch: all -> 0x0078, TryCatch #0 {, blocks: (B:4:0x0008, B:6:0x000d, B:8:0x001b, B:11:0x0029, B:9:0x0025, B:13:0x0035, B:15:0x0042, B:17:0x0051, B:19:0x0059, B:20:0x005c, B:22:0x0068, B:16:0x004a), top: B:28:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059 A[Catch: all -> 0x0078, TryCatch #0 {, blocks: (B:4:0x0008, B:6:0x000d, B:8:0x001b, B:11:0x0029, B:9:0x0025, B:13:0x0035, B:15:0x0042, B:17:0x0051, B:19:0x0059, B:20:0x005c, B:22:0x0068, B:16:0x004a), top: B:28:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0068 A[Catch: all -> 0x0078, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0008, B:6:0x000d, B:8:0x001b, B:11:0x0029, B:9:0x0025, B:13:0x0035, B:15:0x0042, B:17:0x0051, B:19:0x0059, B:20:0x005c, B:22:0x0068, B:16:0x004a), top: B:28:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.String r0 = "seiData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.List<java.lang.Object> r2 = r6.LIZIZ
            monitor-enter(r2)
            boolean r0 = r7 instanceof java.nio.ByteBuffer     // Catch: java.lang.Throwable -> L78
            r3 = 0
            if (r0 == 0) goto L4a
            r1 = r7
            java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1     // Catch: java.lang.Throwable -> L78
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)     // Catch: java.lang.Throwable -> L78
            boolean r0 = com.ss.avframework.livestreamv2.utils.ZlibCompressUtils.isContourInfo(r1)     // Catch: java.lang.Throwable -> L78
            if (r0 == 0) goto L4a
            java.util.List<java.lang.Object> r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> L78
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L78
            int r5 = r0.size()     // Catch: java.lang.Throwable -> L78
            r4 = 0
            goto L27
        L25:
            int r4 = r4 + 1
        L27:
            if (r4 >= r5) goto L4a
            java.util.List<java.lang.Object> r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> L78
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L78
            java.lang.Object r1 = r0.get(r4)     // Catch: java.lang.Throwable -> L78
            boolean r0 = r1 instanceof java.nio.ByteBuffer     // Catch: java.lang.Throwable -> L78
            if (r0 == 0) goto L25
            java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1     // Catch: java.lang.Throwable -> L78
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)     // Catch: java.lang.Throwable -> L78
            boolean r0 = com.ss.avframework.livestreamv2.utils.ZlibCompressUtils.isContourInfo(r1)     // Catch: java.lang.Throwable -> L78
            if (r0 == 0) goto L25
            java.util.List<java.lang.Object> r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> L78
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L78
            r0.set(r4, r7)     // Catch: java.lang.Throwable -> L78
            goto L51
        L4a:
            java.util.List<java.lang.Object> r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> L78
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L78
            r0.add(r7)     // Catch: java.lang.Throwable -> L78
        L51:
            X.0P1u r0 = r6.LIZ     // Catch: java.lang.Throwable -> L78
            X.0P1M r0 = r0.LIZ()     // Catch: java.lang.Throwable -> L78
            if (r0 == 0) goto L5c
            r0.LIZLLL()     // Catch: java.lang.Throwable -> L78
        L5c:
            java.util.List<java.lang.Object> r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> L78
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L78
            int r1 = r0.size()     // Catch: java.lang.Throwable -> L78
            r0 = 30
            if (r1 <= r0) goto L76
            java.lang.String r1 = "CommonSeiManager"
            java.lang.String r0 = "SEI buffer overflow with drop old sei..."
            X.C0P9S.LIZLLL(r1, r0)     // Catch: java.lang.Throwable -> L78
            java.util.List<java.lang.Object> r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> L78
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> L78
            r0.remove(r3)     // Catch: java.lang.Throwable -> L78
        L76:
            monitor-exit(r2)
            return
        L78:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C642060P0f.LIZ(java.lang.Object):void");
    }
}
