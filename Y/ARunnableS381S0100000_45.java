package Y;

import X.C1A25;
import X.C1A29;
import X.C1A2E;
import X.C21680319mI;
import X.C21686319nG;
import X.C21761219zL;
import X.C21761519zO;
import X.C21762119zU;
import X.C2176791A1a;
import X.C2297251EpE;
import X.C441260HBx;
import X.RunnableC21680219mH;
import android.content.Context;
import android.graphics.Typeface;
import androidx.core.os.TraceCompat;
import androidx.core.provider.FontsContractCompat;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.store.LocationCache;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes41.dex */
public class ARunnableS381S0100000_45 implements Runnable {
    public final int $t;
    public Object l0;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS381S0100000_45 aRunnableS381S0100000_45) {
        Function0 f = (Function0) aRunnableS381S0100000_45.l0;
        Intrinsics.checkNotNullParameter(f, "$f");
        f.invoke();
    }

    public static final void run$1(ARunnableS381S0100000_45 aRunnableS381S0100000_45) {
        Function0 f = (Function0) aRunnableS381S0100000_45.l0;
        Intrinsics.checkNotNullParameter(f, "$f");
        f.invoke();
    }

    public static final void run$3(ARunnableS381S0100000_45 aRunnableS381S0100000_45) {
        RunnableC21680219mH this$0 = (RunnableC21680219mH) aRunnableS381S0100000_45.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.run();
    }

    public static final void run$7(ARunnableS381S0100000_45 aRunnableS381S0100000_45) {
        LocationCache.getInstance().performLocationChangeNotificationIfNeed((BDLocation) aRunnableS381S0100000_45.l0);
    }

    public static final void run$9(ARunnableS381S0100000_45 aRunnableS381S0100000_45) {
        LocationUtil.startGetDimLocation(((C21762119zU) aRunnableS381S0100000_45.l0).LIZ.LIZIZ);
    }

    public static final void run$2(ARunnableS381S0100000_45 aRunnableS381S0100000_45) {
        C21680319mI this$0 = (C21680319mI) aRunnableS381S0100000_45.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Runnable runnable = this$0.LIZIZ;
        if (runnable != null) {
            runnable.run();
        }
    }

    public static final void run$5(ARunnableS381S0100000_45 aRunnableS381S0100000_45) {
        C21686319nG c21686319nG = (C21686319nG) aRunnableS381S0100000_45.l0;
        Queue<Runnable> queue = c21686319nG.LIZIZ;
        while (!c21686319nG.LIZJ && !queue.isEmpty()) {
            Runnable runnable = (Runnable) ((LinkedBlockingQueue) queue).poll();
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public static final void run$8(ARunnableS381S0100000_45 aRunnableS381S0100000_45) {
        ((C21761519zO) aRunnableS381S0100000_45.l0).LIZ();
        Logger.i("outerBackgroundTask upload info");
        LocationUtil.uploadDeviceStatus("bdlocation_background_switch", 0);
    }

    public static final void run$6(ARunnableS381S0100000_45 aRunnableS381S0100000_45) throws JSONException {
        BDLocation sysLocation;
        C21761219zL c21761219zL = (C21761219zL) aRunnableS381S0100000_45.l0;
        if (c21761219zL.LIZJ.getSysLocation() == null) {
            sysLocation = c21761219zL.LIZJ.getGpsLocation();
        } else {
            sysLocation = c21761219zL.LIZJ.getSysLocation();
        }
        if (sysLocation != null) {
            c21761219zL.LJII(sysLocation);
        } else {
            c21761219zL.onError(new BDLocationException("ByteLocationDownGradeLocationError", "Android", "138"));
        }
    }

    public static final void run$4(ARunnableS381S0100000_45 aRunnableS381S0100000_45) {
        C1A25 c1a25 = (C1A25) aRunnableS381S0100000_45.l0;
        synchronized (c1a25.LIZLLL) {
            if (c1a25.LJII == null) {
                return;
            }
            try {
                FontsContractCompat.FontInfo fontInfoLIZLLL = c1a25.LIZLLL();
                int resultCode = fontInfoLIZLLL.getResultCode();
                if (resultCode == 2) {
                    synchronized (c1a25.LIZLLL) {
                    }
                } else if (resultCode == 0) {
                    try {
                        TraceCompat.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        C441260HBx c441260HBx = c1a25.LIZJ;
                        Context context = c1a25.LIZ;
                        c441260HBx.getClass();
                        Typeface typefaceBuildTypeface = FontsContractCompat.buildTypeface(context, null, new FontsContractCompat.FontInfo[]{fontInfoLIZLLL});
                        ByteBuffer byteBufferLJ = C2176791A1a.LJ(c1a25.LIZ, null, fontInfoLIZLLL.getUri());
                        if (byteBufferLJ != null && typefaceBuildTypeface != null) {
                            try {
                                TraceCompat.beginSection("EmojiCompat.MetadataRepo.create");
                                C2297251EpE c2297251EpE = new C2297251EpE(typefaceBuildTypeface, C1A2E.LIZ(byteBufferLJ));
                                TraceCompat.endSection();
                                synchronized (c1a25.LIZLLL) {
                                    C1A29 c1a29 = c1a25.LJII;
                                    if (c1a29 != null) {
                                        c1a29.LIZIZ(c2297251EpE);
                                    }
                                }
                                c1a25.LIZIZ();
                                return;
                            } finally {
                                TraceCompat.endSection();
                            }
                        }
                        throw new RuntimeException("Unable to open file.");
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetchFonts result is not OK. (");
                sb.append(resultCode);
                sb.append(")");
                throw new RuntimeException(StringBuilderCache.release(sb));
            } catch (Throwable th2) {
                synchronized (c1a25.LIZLLL) {
                    C1A29 c1a292 = c1a25.LJII;
                    if (c1a292 != null) {
                        c1a292.LIZ(th2);
                    }
                    c1a25.LIZIZ();
                }
            }
        }
    }

    public ARunnableS381S0100000_45(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
