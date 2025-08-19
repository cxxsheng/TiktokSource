package X;

import Y.ARunnableS381S0100000_45;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import androidx.core.provider.FontRequest;
import androidx.core.provider.FontsContractCompat;
import androidx.core.util.Preconditions;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1A25, reason: invalid class name */
/* loaded from: classes41.dex */
public class C1A25 implements C1A2C {
    public final Context LIZ;
    public final FontRequest LIZIZ;
    public final C441260HBx LIZJ;
    public final Object LIZLLL;
    public Handler LJ;
    public Executor LJFF;
    public TransmitThreadPoolExecutor LJI;
    public C1A29 LJII;

    public final void LIZIZ() {
        synchronized (this.LIZLLL) {
            this.LJII = null;
            Handler handler = this.LJ;
            if (handler != null) {
                QmiHandler.removeCallbacks2(handler, null);
            }
            this.LJ = null;
            TransmitThreadPoolExecutor transmitThreadPoolExecutor = this.LJI;
            if (transmitThreadPoolExecutor != null) {
                transmitThreadPoolExecutor.shutdown();
            }
            this.LJFF = null;
            this.LJI = null;
        }
    }

    public final void LIZJ() {
        synchronized (this.LIZLLL) {
            if (this.LJII == null) {
                return;
            }
            if (this.LJFF == null) {
                TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC435720Gw3("emojiCompat"));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, true);
                this.LJI = transmitThreadPoolExecutor;
                this.LJFF = transmitThreadPoolExecutor;
            }
            this.LJFF.execute(new ARunnableS381S0100000_45(this, 4));
        }
    }

    public final FontsContractCompat.FontInfo LIZLLL() {
        try {
            C441260HBx c441260HBx = this.LIZJ;
            Context context = this.LIZ;
            FontRequest fontRequest = this.LIZIZ;
            c441260HBx.getClass();
            FontsContractCompat.FontFamilyResult fontFamilyResultFetchFonts = FontsContractCompat.fetchFonts(context, null, fontRequest);
            if (fontFamilyResultFetchFonts.getStatusCode() == 0) {
                FontsContractCompat.FontInfo[] fonts = fontFamilyResultFetchFonts.getFonts();
                if (fonts != null && fonts.length != 0) {
                    return fonts[0];
                }
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchFonts failed (");
            sb.append(fontFamilyResultFetchFonts.getStatusCode());
            sb.append(")");
            throw new RuntimeException(StringBuilderCache.release(sb));
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException("provider not found", e);
        }
    }

    @Override // X.C1A2C
    public final void LIZ(C1A29 c1a29) {
        Preconditions.checkNotNull(c1a29, "LoaderCallback cannot be null");
        synchronized (this.LIZLLL) {
            this.LJII = c1a29;
        }
        LIZJ();
    }

    public C1A25(Context context, FontRequest fontRequest) {
        C441260HBx c441260HBx = C1A27.LIZLLL;
        this.LIZLLL = new Object();
        Preconditions.checkNotNull(context, "Context cannot be null");
        Preconditions.checkNotNull(fontRequest, "FontRequest cannot be null");
        this.LIZ = context.getApplicationContext();
        this.LIZIZ = fontRequest;
        this.LIZJ = c441260HBx;
    }
}
