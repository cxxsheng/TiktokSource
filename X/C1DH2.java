package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.EC3SpecificBox;
import com.ss.ugc.live.sdk.message.compress.ZstdDepend;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import com.ss.ugc.live.sdk.platform.network.ws.compress.ZstdDecompressException;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DH2, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DH2 implements C1DH4 {
    public boolean LIZ;
    public final C1DH3 LIZIZ;
    public final C1DH4 LIZJ;
    public final Function1<String, Unit> LIZLLL;

    @Override // X.C1DH4
    public final Map<String, String> LIZIZ() {
        if (!this.LIZ) {
            return this.LIZJ.LIZIZ();
        }
        return this.LIZIZ.LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1DH5] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit>, kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit>] */
    public C1DH2(Function1<? super String, Unit> wsClientDisconnetCallback) {
        final byte[] bArrZstdDict;
        Intrinsics.checkNotNullParameter(wsClientDisconnetCallback, "wsClientDisconnetCallback");
        this.LIZLLL = wsClientDisconnetCallback;
        final C1DH3 c1dh3 = new C1DH3();
        this.LIZIZ = c1dh3;
        MessagePlatform.LJIIJ.getClass();
        ZstdDepend zstdDepend = MessagePlatform.LJII;
        if (zstdDepend != null && (bArrZstdDict = zstdDepend.zstdDict()) != null && zstdDepend.zstdSupport()) {
            final int iZstdVersion = zstdDepend.zstdVersion();
            c1dh3 = new C1DH4(bArrZstdDict, iZstdVersion, c1dh3) { // from class: X.1DH5
                public final byte[] LIZ;
                public final int LIZIZ;
                public final C1DH4 LIZJ;

                @Override // X.C1DH4
                public final Map<String, String> LIZIZ() {
                    return MapsKt__MapsKt.hashMapOf(TuplesKt.to("compress", "zstd_dict"), TuplesKt.to("zstd_dict_version", String.valueOf(this.LIZIZ)));
                }

                /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
                @Override // X.C1DH4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final byte[] LIZ(com.ss.ugc.live.sdk.message.data.PayloadItem r11) {
                    /*
                        r10 = this;
                        java.lang.String r0 = "payloadItem"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                        java.lang.String r1 = X.C1DFK.LIZ(r11)
                        java.lang.String r0 = "zstd_dict"
                        boolean r0 = android.text.TextUtils.equals(r1, r0)
                        java.lang.String r7 = "1"
                        java.lang.String r6 = "java/lang/Throwable"
                        java.lang.String r5 = "dec3"
                        java.lang.String r4 = "c.s.u.l.sd.pla.n.ws.com11.zst1"
                        r3 = 0
                        if (r0 == 0) goto L81
                        byte[] r2 = r11.getPayload()     // Catch: java.lang.Throwable -> L75
                        byte[] r1 = r10.LIZ     // Catch: java.lang.Throwable -> L75
                        java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L75
                        r0.<init>(r2)     // Catch: java.lang.Throwable -> L75
                        com.bytedance.zoin.zstd.ZstdInputStream r9 = new com.bytedance.zoin.zstd.ZstdInputStream     // Catch: java.lang.Throwable -> L75
                        r9.<init>(r0)     // Catch: java.lang.Throwable -> L75
                        r9.setDict(r1)     // Catch: java.lang.Throwable -> L75
                        java.io.ByteArrayOutputStream r8 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L75
                        r8.<init>()     // Catch: java.lang.Throwable -> L75
                        r0 = 4096(0x1000, float:5.74E-42)
                        byte[] r2 = new byte[r0]     // Catch: java.lang.Throwable -> L75
                    L36:
                        int r1 = r9.read(r2)     // Catch: java.lang.Throwable -> L75
                        r0 = -1
                        if (r1 != r0) goto L49
                        byte[] r0 = r8.toByteArray()     // Catch: java.lang.Throwable -> L75
                        boolean r1 = X.C1DH6.LIZ     // Catch: java.lang.Throwable -> L75
                        if (r1 == 0) goto L4d
                        r9.close()     // Catch: java.lang.Throwable -> L75
                        goto L4d
                    L49:
                        r8.write(r2, r3, r1)     // Catch: java.lang.Throwable -> L75
                        goto L36
                    L4d:
                        r2 = 1
                        if (r0 == 0) goto L56
                        int r1 = r0.length
                        if (r1 != 0) goto L6d
                        r1 = 1
                    L54:
                        if (r1 == 0) goto L6f
                    L56:
                        byte[] r1 = r11.getPayload()
                        if (r1 == 0) goto L6f
                        int r1 = r1.length
                        if (r1 != 0) goto L60
                        r3 = 1
                    L60:
                        r1 = r3 ^ 1
                        if (r1 != r2) goto L6f
                        com.ss.ugc.live.sdk.platform.network.ws.compress.ZstdDecompressException r2 = new com.ss.ugc.live.sdk.platform.network.ws.compress.ZstdDecompressException
                        r1 = 0
                        java.lang.String r0 = "decompress empty"
                        r2.<init>(r0, r1)
                        throw r2
                    L6d:
                        r1 = 0
                        goto L54
                    L6f:
                        java.lang.String r1 = "decompress"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
                        return r0
                    L75:
                        r2 = move-exception
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r5, r6, r7)
                        com.ss.ugc.live.sdk.platform.network.ws.compress.ZstdDecompressException r1 = new com.ss.ugc.live.sdk.platform.network.ws.compress.ZstdDecompressException
                        java.lang.String r0 = "decompress exception"
                        r1.<init>(r0, r2)
                        throw r1
                    L81:
                        X.1DH4 r0 = r10.LIZJ     // Catch: java.lang.Throwable -> L88
                        byte[] r0 = r0.LIZ(r11)     // Catch: java.lang.Throwable -> L88
                        return r0
                    L88:
                        r0 = move-exception
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
                        byte[] r0 = new byte[r3]
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1DH5.LIZ(com.ss.ugc.live.sdk.message.data.PayloadItem):byte[]");
                }

                {
                    Intrinsics.checkNotNullParameter(bArrZstdDict, "zstdDict");
                    Intrinsics.checkNotNullParameter(c1dh3, "gzip");
                    this.LIZ = bArrZstdDict;
                    this.LIZIZ = iZstdVersion;
                    this.LIZJ = c1dh3;
                }
            };
        }
        this.LIZJ = c1dh3;
    }

    @Override // X.C1DH4
    public final byte[] LIZ(PayloadItem payloadItem) {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        if (!this.LIZ) {
            try {
                return this.LIZJ.LIZ(payloadItem);
            } catch (ZstdDecompressException e) {
                CatcherTrace.reportThrowable(e, "c.s.u.l.sd.pla.n.ws.com11.mes13", EC3SpecificBox.TYPE, "com/ss/ugc/live/sdk/platform/network/ws/compress/ZstdDecompressException", ProfileManager.VERSION);
                C2257081DFv.LIZ("zstd decompress failed, fallback");
                this.LIZ = true;
                this.LIZLLL.invoke("zstd decompress failed");
                return new byte[0];
            }
        }
        try {
            return this.LIZIZ.LIZ(payloadItem);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.l.sd.pla.n.ws.com11.mes13", EC3SpecificBox.TYPE, "java/lang/Throwable", ProfileManager.VERSION);
            return new byte[0];
        }
    }
}
