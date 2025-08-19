package X;

import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.common.request.ChunkData;
import com.bytedance.locallife.dito.common.request.ChunkHandler;
import com.bytedance.locallife.dito.common.request.DowngradeReason;
import com.bytedance.locallife.dito.exception.NetworkUndefineErrorException;
import com.bytedance.locallife.dito.log.error.API_REQUEST_OTHER_ERROR;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedInput;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jeq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293570jeq implements InterfaceC1293630jew {
    public final TypedInput LIZ;
    public final Map<String, Object> LIZIZ = new LinkedHashMap();
    public boolean LIZJ = true;
    public DowngradeReason LIZLLL = DowngradeReason.DEFAULT;
    public final List<ChunkData> LJ = new ArrayList();

    @Override // X.InterfaceC1293630jew
    public final void enable() {
        this.LIZJ = true;
    }

    @Override // X.InterfaceC1293660jez
    public final Map<String, Object> getExtra() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1293630jew
    public final void LIZIZ(DowngradeReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZJ = false;
        this.LIZLLL = reason;
    }

    public C1293570jeq(TypedInput typedInput) {
        this.LIZ = typedInput;
    }

    @Override // X.InterfaceC1293660jez
    public final void LIZ(final InterfaceC1293610jeu observer) {
        InputStream inputStream;
        int i;
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC1293610jeu interfaceC1293610jeu = new InterfaceC1293610jeu() { // from class: X.0jer
            @Override // X.InterfaceC1293610jeu
            public final void onComplete() {
                observer.onComplete();
            }

            @Override // X.InterfaceC1293610jeu
            public final void LIZIZ(ChunkData chunkData) {
                Intrinsics.checkNotNullParameter(chunkData, "chunkData");
                ((ArrayList) this.LIZ.LJ).add(chunkData);
                observer.LIZIZ(chunkData);
            }

            @Override // X.InterfaceC1293610jeu
            public final void onFailed(Throwable th) {
                C1293570jeq c1293570jeq = this.LIZ;
                Intrinsics.checkNotNullParameter(c1293570jeq, "<this>");
                if (Intrinsics.areEqual(((LinkedHashMap) c1293570jeq.LIZIZ).get("Dito-Use-Chunk"), ProfileManager.VERSION)) {
                    Map<String, Object> extra = this.LIZ.LIZIZ;
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    C1293740jf7.LIZIZ++;
                    String message = th.getMessage();
                    if (message == null) {
                        message = "no detail reason";
                    }
                    extra.put(MiPushCommandMessage.KEY_REASON, message);
                    String stackTraceString = Log.getStackTraceString(th);
                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(throwable)");
                    extra.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, stackTraceString);
                    extra.put("count", Integer.valueOf(C1293740jf7.LIZ + C1293740jf7.LIZIZ));
                    C1293740jf7.LIZIZ(extra);
                }
                observer.onFailed(th);
            }

            @Override // X.InterfaceC1293610jeu
            public final void LIZ(ChunkData chunkData, DowngradeReason downgradeReason) {
                Intrinsics.checkNotNullParameter(chunkData, "chunkData");
                Intrinsics.checkNotNullParameter(downgradeReason, "downgradeReason");
                observer.LIZ(chunkData, downgradeReason);
            }
        };
        if (this.LIZ == null) {
            interfaceC1293610jeu.onFailed(new NetworkUndefineErrorException("type input is null", API_REQUEST_OTHER_ERROR.LIZ));
            return;
        }
        if (this.LIZJ) {
            if (!((ArrayList) this.LJ).isEmpty()) {
                Iterator it = ((ArrayList) this.LJ).iterator();
                while (it.hasNext()) {
                    observer.LIZIZ((ChunkData) it.next());
                }
                return;
            }
            C1291420jbN c1291420jbN = new C1291420jbN(this.LIZ.in());
            String strMimeType = this.LIZ.mimeType();
            Map<String, Object> map = this.LIZIZ;
            try {
                c1291420jbN.LIZ();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.req1.chu1", "sub1", "java/io/IOException", ProfileManager.VERSION);
                interfaceC1293610jeu.onFailed(e);
            }
            if (c1291420jbN.l != 0) {
                interfaceC1293610jeu.onFailed(new IllegalStateException("ChunkedInputStream already been observed!"));
                return;
            }
            c1291420jbN.l = 1;
            System.currentTimeMillis();
            int i2 = 0;
            while (true) {
                try {
                    try {
                        System.currentTimeMillis();
                        int iLJFF = c1291420jbN.LJFF();
                        if (iLJFF < 0) {
                            break;
                        }
                        byte[] bArr = new byte[iLJFF];
                        System.arraycopy(c1291420jbN.d, c1291420jbN.e, bArr, 0, iLJFF);
                        try {
                            ChunkHandler.LIZ.getClass();
                            i = i2 + 1;
                            try {
                                interfaceC1293610jeu.LIZIZ(ChunkHandler.Companion.LIZIZ.getValue().LIZIZ(i2, new ByteArrayInputStream(bArr), strMimeType, map));
                            } catch (Throwable th) {
                                th = th;
                                CatcherTrace.reportThrowable(th, "c.b.lo.dit.com.req1.chu1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                                interfaceC1293610jeu.onFailed(th);
                                i2 = i;
                                c1291420jbN.e += iLJFF;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            i = i2;
                        }
                        i2 = i;
                        c1291420jbN.e += iLJFF;
                    } catch (Throwable th3) {
                        return;
                    }
                } catch (Throwable th4) {
                    try {
                        CatcherTrace.reportThrowable(th4, "c.b.lo.dit.com.req1.chu1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                        interfaceC1293610jeu.onFailed(th4);
                        inputStream = c1291420jbN.a;
                    } catch (Throwable th5) {
                        try {
                            C1291420jbN.LJI(c1291420jbN.a);
                            throw th5;
                        } finally {
                            CatcherTrace.reportThrowable(th3, "c.b.lo.dit.com.req1.chu1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                        }
                    }
                }
            }
            interfaceC1293610jeu.onComplete();
            inputStream = c1291420jbN.a;
            C1291420jbN.LJI(inputStream);
            return;
        }
        try {
            ChunkHandler.LIZ.getClass();
            ChunkHandler value = ChunkHandler.Companion.LIZIZ.getValue();
            InputStream inputStreamIn = this.LIZ.in();
            Intrinsics.checkNotNullExpressionValue(inputStreamIn, "value.`in`()");
            interfaceC1293610jeu.LIZ(value.LIZIZ(0, inputStreamIn, this.LIZ.mimeType(), this.LIZIZ), this.LIZLLL);
        } catch (Throwable th6) {
            CatcherTrace.reportThrowable(th6, "c.b.lo.dit.com.req1.chu2", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
            interfaceC1293610jeu.onFailed(th6);
        }
        interfaceC1293610jeu.onComplete();
    }
}
