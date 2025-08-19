package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.facebook.imagepipeline.core.PriorityThreadFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Executor;

/* renamed from: X.0z3W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885470z3W {
    public static final int DEFAULT_MAX_NUM_THREADS = Runtime.getRuntime().availableProcessors();
    public static Executor LIZ;
    public static String LIZIZ;
    public static String mGlobalVvicMetaData;
    public InterfaceC1885460z3V mBlurDecodeCallBack;
    public String mBlurHash;
    public String mMetaData;
    public InterfaceC465350I6o mPreviewDealFailCallBack;
    public C1885490z3Y mPreviewHashConfig;

    public static void setGlobalMetaData(String str) {
        LIZIZ = str;
    }

    public C1885470z3W(String str, C1885490z3Y c1885490z3Y, InterfaceC1885460z3V interfaceC1885460z3V) {
        this(str, LIZIZ, c1885490z3Y, interfaceC1885460z3V);
    }

    public C1885470z3W(String str, String str2, C1885490z3Y c1885490z3Y, InterfaceC1885460z3V interfaceC1885460z3V) {
        this(str, str2, c1885490z3Y, interfaceC1885460z3V, null);
    }

    public C1885470z3W(String str, C1885490z3Y c1885490z3Y, InterfaceC1885460z3V interfaceC1885460z3V, InterfaceC465350I6o interfaceC465350I6o) {
        this(str, LIZIZ, c1885490z3Y, interfaceC1885460z3V, interfaceC465350I6o);
    }

    public C1885470z3W(String str, String str2, C1885490z3Y c1885490z3Y, InterfaceC1885460z3V interfaceC1885460z3V, InterfaceC465350I6o interfaceC465350I6o) {
        Runnable runnable = new Runnable() { // from class: X.0z3X
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Bitmap blurhashBitmap;
                String str3;
                C1885470z3W c1885470z3W = this.a;
                C1885490z3Y c1885490z3Y2 = c1885470z3W.mPreviewHashConfig;
                if (c1885490z3Y2 != null) {
                    boolean zIsOptVvic = c1885490z3Y2.isOptVvic();
                    C1885470z3W c1885470z3W2 = this.a;
                    String str4 = c1885470z3W2.mBlurHash;
                    if (c1885470z3W2.mPreviewHashConfig.isOptVvic()) {
                        str3 = C1885470z3W.mGlobalVvicMetaData;
                    } else {
                        str3 = this.a.mMetaData;
                    }
                    blurhashBitmap = C465340I6n.getBlurhashBitmap(zIsOptVvic, str4, str3, this.a.mPreviewHashConfig.getIterations(), this.a.mPreviewHashConfig.getBlurRadius(), this.a.mPreviewDealFailCallBack);
                } else {
                    blurhashBitmap = C465340I6n.getBlurhashBitmap(false, c1885470z3W.mBlurHash, c1885470z3W.mMetaData, 1, 1, c1885470z3W.mPreviewDealFailCallBack);
                }
                InterfaceC1885460z3V interfaceC1885460z3V2 = this.a.mBlurDecodeCallBack;
                if (interfaceC1885460z3V2 != null) {
                    interfaceC1885460z3V2.decodeResult(blurhashBitmap);
                }
            }
        };
        if (LIZ == null) {
            LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(DEFAULT_MAX_NUM_THREADS, new PriorityThreadFactory(10, "BlurDecodeExecutor", true));
        }
        this.mBlurHash = str;
        this.mMetaData = str2;
        this.mPreviewHashConfig = c1885490z3Y;
        this.mBlurDecodeCallBack = interfaceC1885460z3V;
        this.mPreviewDealFailCallBack = interfaceC465350I6o;
        LIZ.execute(runnable);
    }
}
