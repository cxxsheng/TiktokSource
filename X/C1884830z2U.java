package X;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.logging.FLog;
import com.facebook.imagepipeline.core.PriorityThreadFactory;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.Executor;

/* renamed from: X.0z2U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884830z2U {
    public static final int DEFAULT_MAX_NUM_THREADS = Runtime.getRuntime().availableProcessors();
    public static Executor LIZ;
    public InterfaceC1884840z2V mBlurDecodeCallBack;
    public String mBlurHash;
    public C1884810z2S mBlurHashConfig;

    public C1884830z2U(String str, C1884810z2S c1884810z2S, InterfaceC1884840z2V interfaceC1884840z2V) {
        Runnable runnable = new Runnable() { // from class: X.0z2T
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Bitmap bitmapDecode;
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (this.a.mBlurHashConfig != null) {
                    C672190QIc c672190QIc = new C672190QIc();
                    C1884830z2U c1884830z2U = this.a;
                    bitmapDecode = c672190QIc.decode(c1884830z2U.mBlurHash, c1884830z2U.mBlurHashConfig.getWidth(), this.a.mBlurHashConfig.getHeight(), this.a.mBlurHashConfig.getPunch(), this.a.mBlurHashConfig.isUseCache());
                } else {
                    bitmapDecode = new C672190QIc().decode(this.a.mBlurHash, CameraPositionSearchWaitTime.DEFAULT, 120, 1.0f, true);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setBlurHashImage: decode blurHash cost time is ");
                sb.append(SystemClock.uptimeMillis() - jUptimeMillis);
                FLog.d("SimpleDraweeView", StringBuilderCache.release(sb));
                InterfaceC1884840z2V interfaceC1884840z2V2 = this.a.mBlurDecodeCallBack;
                if (interfaceC1884840z2V2 != null) {
                    interfaceC1884840z2V2.decodeResult(bitmapDecode);
                }
            }
        };
        if (LIZ == null) {
            LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(DEFAULT_MAX_NUM_THREADS, new PriorityThreadFactory(10, "BlurDecodeExecutor", true));
        }
        this.mBlurHash = str;
        this.mBlurHashConfig = c1884810z2S;
        this.mBlurDecodeCallBack = interfaceC1884840z2V;
        LIZ.execute(runnable);
    }
}
