package X;

import Y.ARunnableS351S0100000_15;
import android.os.Handler;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.avframework.livestreamv2.LiveStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0OZK, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OZK {
    public static final String LJIIIZ = C0OZK.class.getSimpleName();
    public final WeakReference<LiveStream> LIZ;
    public final Handler LIZIZ;
    public final ARunnableS351S0100000_15 LJFF;
    public final C0OZP LJI;
    public int LJII;
    public final ArrayList<Double> LIZJ = new ArrayList<>();
    public final ArrayList<C0OZN> LIZLLL = new ArrayList<>();
    public final ArrayList<C0OZO> LJ = new ArrayList<>();
    public final StringBuilder LJIIIIZZ = new StringBuilder();

    public final void LIZ(C0OZO c0ozo) {
        synchronized (this.LJ) {
            Iterator<C0OZO> it = this.LJ.iterator();
            while (it.hasNext()) {
                if (it.next() == c0ozo) {
                    return;
                }
            }
            this.LJ.add(c0ozo);
        }
    }

    public final void LIZIZ(C0OZO c0ozo) {
        synchronized (this.LJ) {
            Iterator<C0OZO> it = this.LJ.iterator();
            while (it.hasNext()) {
                C0OZO next = it.next();
                if (next == c0ozo) {
                    this.LJ.remove(next);
                    return;
                }
            }
        }
    }

    public C0OZK(LiveStream liveStream, Handler handler) {
        this.LIZ = new WeakReference<>(liveStream);
        this.LJI = liveStream.getLiveStreamBuilder().getPushBase();
        this.LIZIZ = handler;
        ARunnableS351S0100000_15 aRunnableS351S0100000_15 = new ARunnableS351S0100000_15(this, 15);
        this.LJFF = aRunnableS351S0100000_15;
        handler.postDelayed(aRunnableS351S0100000_15, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }
}
