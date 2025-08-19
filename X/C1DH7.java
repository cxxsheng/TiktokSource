package X;

import com.bytedance.android.livesdk.config.message.LiveMessageMemOptConfig;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DH7, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DH7 implements C1DH4, C1DHA {
    public final byte[] LIZ;
    public final int LIZIZ;
    public final C1DH4 LIZJ;
    public final boolean LIZLLL;
    public final C1777800wFr LJ;

    @Override // X.C1DHA
    public final List<C1602920rhn> getInfo() {
        if (this.LIZLLL) {
            return CollectionsKt__CollectionsJVMKt.listOf(this.LJ.LIZJ());
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C1DH4
    public final Map<String, String> LIZIZ() {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to("compress", "zstd_dict"), TuplesKt.to("zstd_dict_version", String.valueOf(this.LIZIZ)));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    @Override // X.C1DH4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] LIZ(com.ss.ugc.live.sdk.message.data.PayloadItem r12) throws org.json.JSONException {
        /*
            r11 = this;
            java.lang.String r4 = "zstd"
            java.lang.String r0 = "payloadItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r1 = X.C1611380rvR.LIZLLL(r12)
            java.lang.String r0 = "zstd_dict"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            java.lang.String r10 = "1"
            java.lang.String r9 = "java/lang/Throwable"
            java.lang.String r8 = "dec3"
            java.lang.String r7 = "c.b.a.li.mes.con1.dep.zst1"
            java.lang.String r6 = "decompress exception"
            r3 = 0
            if (r0 == 0) goto La2
            boolean r0 = r11.LIZLLL     // Catch: java.lang.Throwable -> L95
            if (r0 == 0) goto L41
            com.bytedance.zoin.zstd.ZstdInputStream r2 = new com.bytedance.zoin.zstd.ZstdInputStream     // Catch: java.lang.Throwable -> L95
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L95
            byte[] r0 = r12.getPayload()     // Catch: java.lang.Throwable -> L95
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L95
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L95
            byte[] r0 = r11.LIZ     // Catch: java.lang.Throwable -> L95
            r2.setDict(r0)     // Catch: java.lang.Throwable -> L95
            X.0wFr r1 = r11.LJ     // Catch: java.lang.Throwable -> L95
            byte[] r0 = r12.getPayload()     // Catch: java.lang.Throwable -> L95
            int r0 = r0.length     // Catch: java.lang.Throwable -> L95
            byte[] r0 = r1.LIZIZ(r2, r0)     // Catch: java.lang.Throwable -> L95
            goto L67
        L41:
            byte[] r1 = r12.getPayload()     // Catch: java.lang.Throwable -> L95
            byte[] r2 = r11.LIZ     // Catch: java.lang.Throwable -> L95
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L95
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L95
            com.bytedance.zoin.zstd.ZstdInputStream r1 = new com.bytedance.zoin.zstd.ZstdInputStream     // Catch: java.lang.Throwable -> L95
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L95
            r1.setDict(r2)     // Catch: java.lang.Throwable -> L95
            byte[] r0 = com.bytedance.android.live.core.utils.IOUtils.toByteArray(r1)     // Catch: java.lang.Throwable -> L95
            r1.close()     // Catch: java.lang.Throwable -> L5c
            goto L67
        L5c:
            r5 = move-exception
            java.lang.String r2 = "c.b.a.l.co.ut.IOUtils"
            java.lang.String r1 = "clo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r2, r1, r9, r10)     // Catch: java.lang.Throwable -> L95
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5)     // Catch: java.lang.Throwable -> L95
        L67:
            r2 = 1
            if (r0 == 0) goto L70
            int r1 = r0.length
            if (r1 != 0) goto L8f
            r1 = 1
        L6e:
            if (r1 == 0) goto L91
        L70:
            byte[] r1 = r12.getPayload()
            if (r1 == 0) goto L7f
            int r1 = r1.length
            if (r1 != 0) goto L8d
            r1 = 1
        L7a:
            r1 = r1 ^ 1
            if (r1 != r2) goto L7f
            r3 = 1
        L7f:
            if (r3 == 0) goto L91
            java.lang.String r2 = "decompress empty"
            r1 = 0
            X.C1DHB.LIZIZ(r4, r2, r1)
            com.bytedance.android.livesdk.message.config.depend.ZstdDecompressException r0 = new com.bytedance.android.livesdk.message.config.depend.ZstdDecompressException
            r0.<init>(r2, r1)
            throw r0
        L8d:
            r1 = 0
            goto L7a
        L8f:
            r1 = 0
            goto L6e
        L91:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
        L95:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r7, r8, r9, r10)
            X.C1DHB.LIZIZ(r4, r6, r1)
            com.bytedance.android.livesdk.message.config.depend.ZstdDecompressException r0 = new com.bytedance.android.livesdk.message.config.depend.ZstdDecompressException
            r0.<init>(r6, r1)
            throw r0
        La2:
            X.1DH4 r0 = r11.LIZJ     // Catch: java.lang.Throwable -> La9
            byte[] r0 = r0.LIZ(r12)     // Catch: java.lang.Throwable -> La9
            return r0
        La9:
            r1 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r7, r8, r9, r10)
            java.lang.String r0 = "gzip"
            X.C1DHB.LIZIZ(r0, r6, r1)
            byte[] r0 = new byte[r3]
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DH7.LIZ(com.ss.ugc.live.sdk.message.data.PayloadItem):byte[]");
    }

    public C1DH7(byte[] zstdDict, int i, C1DH4 gzip) {
        Intrinsics.checkNotNullParameter(zstdDict, "zstdDict");
        Intrinsics.checkNotNullParameter(gzip, "gzip");
        this.LIZ = zstdDict;
        this.LIZIZ = i;
        this.LIZJ = gzip;
        this.LIZLLL = LiveMessageMemOptConfig.Companion.get().getDecodeOpt();
        this.LJ = new C1777800wFr("zstd");
    }
}
