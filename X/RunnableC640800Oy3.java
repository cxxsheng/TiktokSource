package X;

import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.utils.PrivacyCertManager;
import com.ss.avframework.utils.AVLog;
import org.json.JSONException;

/* renamed from: X.0Oy3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class RunnableC640800Oy3 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C641090OyW a;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        boolean z;
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start()");
        sb.append(this);
        AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
        C640610Oxk c640610Oxk = this.a.LJII;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(this);
        sb2.append(" ,TimeStamp:");
        sb2.append(System.currentTimeMillis());
        c640610Oxk.LJI("start", StringBuilderCache.release(sb2));
        C641090OyW c641090OyW = this.a;
        if (c641090OyW.LJJIZ) {
            AVLog.iow("ClientImpl", "client already started start again, why?");
            return;
        }
        c641090OyW.LJJIZ = true;
        C641660OzR c641660OzRLIZIZ = c641090OyW.LJIIIIZZ.LIZIZ();
        if (c641660OzRLIZIZ != null && c641660OzRLIZIZ.LIZ == 0) {
            c641660OzRLIZIZ.LIZ = System.currentTimeMillis();
        }
        this.a.LJJJLZIJ = false;
        C641090OyW.LJ();
        C640610Oxk c640610Oxk2 = this.a.LJII;
        c640610Oxk2.getClass();
        C640690Oxs.LJ(new RunnableC636930Oro(c640610Oxk2, System.currentTimeMillis()));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("optimize open: ");
        sb3.append(this.a.LJIIJJI.LJL);
        sb3.append(" mixStreamType: ");
        Config.MixStreamType mixStreamType = this.a.LIZ.LIZJ;
        Config.MixStreamType mixStreamType2 = Config.MixStreamType.SERVER_MIX;
        if (mixStreamType == mixStreamType2) {
            z = true;
        } else {
            z = false;
        }
        sb3.append(z);
        sb3.append(" isAnchor: ");
        Config.Character character = this.a.LJIIJJI.LJIIJJI;
        Config.Character character2 = Config.Character.ANCHOR;
        if (character == character2) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb3.append(z2);
        AVLog.iow("ClientImpl", StringBuilderCache.release(sb3));
        C641090OyW c641090OyW2 = this.a;
        C641020OyP c641020OyP = c641090OyW2.LJIIJJI;
        if (c641020OyP.LJL && c641090OyW2.LIZ.LIZJ == mixStreamType2 && c641020OyP.LJIIJJI == character2) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("start interact with optimize, ts: ");
            sb4.append(System.currentTimeMillis());
            AVLog.iow("ClientImpl", StringBuilderCache.release(sb4));
            this.a.LJJJIL = new PrivacyCertManager.RunnableWithCert(new Runnable() { // from class: X.0Oy6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C641090OyW c641090OyW3 = this.a.a;
                    c641090OyW3.LIZIZ.LJIIJJI(c641090OyW3);
                }
            }, new int[]{1});
            C641090OyW c641090OyW3 = this.a;
            c641090OyW3.LJIIL.LJI = c641090OyW3.LJJJIL;
            c641090OyW3.LJJIIJZLJL();
            return;
        }
        AVLog.iod("ClientImpl", "start interact without optimize");
        C641090OyW c641090OyW4 = this.a;
        c641090OyW4.LIZIZ.LJIIJJI(c641090OyW4);
        this.a.LJJIIJZLJL();
    }

    public RunnableC640800Oy3(C641090OyW c641090OyW) {
        this.a = c641090OyW;
    }
}
