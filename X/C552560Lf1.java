package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lf1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552560Lf1 {
    public static final C552560Lf1 LIZ = new C552560Lf1();

    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean LIZ(java.lang.String r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            java.lang.String r0 = "mediaId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)     // Catch: java.lang.Throwable -> L20
            boolean r0 = X.C399130Fe8.LIZ()     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L1d
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion     // Catch: java.lang.Throwable -> L20
            r0.getClass()     // Catch: java.lang.Throwable -> L20
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()     // Catch: java.lang.Throwable -> L20
            boolean r0 = r0.isSharedAlbumMediaDelete(r2)     // Catch: java.lang.Throwable -> L20
            if (r0 != 0) goto L1d
            r0 = 0
            goto L1e
        L1d:
            r0 = 1
        L1e:
            monitor-exit(r1)
            return r0
        L20:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C552560Lf1.LIZ(java.lang.String):boolean");
    }

    public final synchronized void LIZIZ(String mediaId, C556930Lm4 c556930Lm4) {
        Intrinsics.checkNotNullParameter(mediaId, "mediaId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c556930Lm4 == null) {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().markSharedAlbumMediaDelete(mediaId, true);
            C1750190vXK.LIZ().eraseSharedAlbumMediaStruct(mediaId);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SharedAlbumMediaCardManager markMediaDelete ");
            sb.append(mediaId);
            sb.append("  cost: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            C556850Llw.LIZIZ(StringBuilderCache.release(sb));
        } else {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().markSharedAlbumMediaDelete(mediaId, false);
            C1750190vXK.LIZ().saveSharedAlbumMediaStruct(mediaId, c556930Lm4);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SharedAlbumMediaCardManager saveMedia ");
            sb2.append(mediaId);
            sb2.append("  cost: ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            C556850Llw.LIZIZ(StringBuilderCache.release(sb2));
        }
    }
}
