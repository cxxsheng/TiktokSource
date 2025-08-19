package X;

import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.utils.AVLog;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;

/* renamed from: X.0Oy2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class RunnableC640790Oy2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ C641090OyW b;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        boolean z;
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("begin release [");
        sb.append(this);
        sb.append("]");
        AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
        C640610Oxk c640610Oxk = this.b.LJII;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(this);
        sb2.append(" ,TimeStamp:");
        sb2.append(System.currentTimeMillis());
        c640610Oxk.LJI("stop", StringBuilderCache.release(sb2));
        C641090OyW c641090OyW = this.b;
        if (!c641090OyW.LJJIZ) {
            AVLog.iow("ClientImpl", "client already stopped stop again, why?");
            return;
        }
        c641090OyW.LJJIZ = false;
        LiveCore liveCoreLIZ = c641090OyW.LIZ.LIZ();
        if (liveCoreLIZ != null && liveCoreLIZ.getBuilder() != null) {
            C640670Oxq c640670Oxq = this.b.LIZIZ;
            int videoWidth = liveCoreLIZ.getBuilder().getVideoWidth();
            int videoHeight = liveCoreLIZ.getBuilder().getVideoHeight();
            LiveCore liveCoreLIZ2 = c640670Oxq.LIZIZ.LIZ();
            if (liveCoreLIZ2 != null) {
                liveCoreLIZ2.adaptedVideoResolution(videoWidth, videoHeight);
            }
        }
        C641660OzR c641660OzRLIZIZ = this.b.LJIIIIZZ.LIZIZ();
        if (c641660OzRLIZIZ != null && c641660OzRLIZIZ.LIZLLL == 0) {
            c641660OzRLIZIZ.LIZLLL = System.currentTimeMillis();
        }
        this.b.getClass();
        C641090OyW.LJ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("optimize open: ");
        sb3.append(this.b.LJIIJJI.LJL);
        sb3.append(" mixStreamType: ");
        Config.MixStreamType mixStreamType = this.b.LIZ.LIZJ;
        Config.MixStreamType mixStreamType2 = Config.MixStreamType.SERVER_MIX;
        if (mixStreamType == mixStreamType2) {
            z = true;
        } else {
            z = false;
        }
        sb3.append(z);
        sb3.append(" isAnchor : ");
        Config.Character character = this.b.LJIIJJI.LJIIJJI;
        Config.Character character2 = Config.Character.ANCHOR;
        if (character == character2) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb3.append(z2);
        AVLog.iow("ClientImpl", StringBuilderCache.release(sb3));
        C641090OyW c641090OyW2 = this.b;
        C641020OyP c641020OyP = c641090OyW2.LJIIJJI;
        if (c641020OyP.LJL && c641090OyW2.LIZ.LIZJ == mixStreamType2 && c641020OyP.LJIIJJI == character2) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("stop interact with optimize, ts:");
            sb4.append(System.currentTimeMillis());
            AVLog.iod("ClientImpl", StringBuilderCache.release(sb4));
            C641090OyW c641090OyW3 = this.b;
            c641090OyW3.LIZIZ.LJIILIIL(c641090OyW3, c641090OyW3.LJIIJJI, new RunnableC640850Oy8(this));
        } else {
            c641090OyW2.LJJIIZ(this.a);
            C641090OyW c641090OyW4 = this.b;
            c641090OyW4.LIZIZ.LJIILIIL(c641090OyW4, c641090OyW4.LJIIJJI, null);
        }
        C641090OyW c641090OyW5 = this.b;
        RunnableC641160Oyd runnableC641160Oyd = c641090OyW5.LJIILIIL;
        if (runnableC641160Oyd != null) {
            AVLog.debugTrace(runnableC641160Oyd, Boolean.valueOf(runnableC641160Oyd.a));
            if (runnableC641160Oyd.a) {
                runnableC641160Oyd.a = false;
                if (runnableC641160Oyd.b.LJIIJJI.LIZ != null) {
                    synchronized (C640690Oxs.class) {
                        if (C640690Oxs.LIZ != null) {
                            QmiHandler.removeCallbacks2(C640690Oxs.LIZJ, runnableC641160Oyd);
                        }
                    }
                }
            }
        }
        c641090OyW5.LJIILIIL = null;
        ((CopyOnWriteArrayList) this.b.LJLLI).clear();
    }

    public RunnableC640790Oy2(C641090OyW c641090OyW, boolean z) {
        this.b = c641090OyW;
        this.a = z;
    }
}
