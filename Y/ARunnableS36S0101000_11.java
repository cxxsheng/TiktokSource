package Y;

import X.C0J2C;
import X.C468760IJr;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.TTVideoEngineImpl;

/* loaded from: classes4.dex */
public class ARunnableS36S0101000_11 implements Runnable {
    public final int $t;
    public int i1;
    public Object l0;

    public static final void run$0(ARunnableS36S0101000_11 aRunnableS36S0101000_11) {
        ((ApiPermissionManager) aRunnableS36S0101000_11.l0).lambda$onBackPressed$0(aRunnableS36S0101000_11.i1);
    }

    @Override // java.lang.Runnable
    public final void run() {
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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS36S0101000_11 aRunnableS36S0101000_11) {
        C0J2C c0j2c = (C0J2C) aRunnableS36S0101000_11.l0;
        int i = aRunnableS36S0101000_11.i1;
        c0j2c.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAppFinish exitType: ");
        sb.append(i);
        BdpLogger.i("MiniGameActivityProxy", StringBuilderCache.release(sb));
        c0j2c.LIZ.tryFinishApp(i);
    }

    public static final void run$2(ARunnableS36S0101000_11 aRunnableS36S0101000_11) {
        C468760IJr c468760IJr = (C468760IJr) aRunnableS36S0101000_11.l0;
        int i = aRunnableS36S0101000_11.i1;
        MediaPlayer mediaPlayer = c468760IJr.e;
        if (mediaPlayer != null) {
            long longOption = mediaPlayer.getLongOption(63, 0L);
            int i2 = c468760IJr.m4;
            if ((i2 == 1 || (i2 == 0 && longOption < 0)) && i > 0) {
                c468760IJr.n4.postDelayed(c468760IJr.o4, i);
            }
        }
    }

    public static final void run$3(ARunnableS36S0101000_11 aRunnableS36S0101000_11) {
        TTVideoEngineImpl tTVideoEngineImpl = (TTVideoEngineImpl) aRunnableS36S0101000_11.l0;
        int i = aRunnableS36S0101000_11.i1;
        MediaPlayer mediaPlayer = tTVideoEngineImpl.e;
        if (mediaPlayer != null) {
            long longOption = mediaPlayer.getLongOption(63, 0L);
            int i2 = tTVideoEngineImpl.m4;
            if ((i2 == 1 || (i2 == 0 && longOption < 0)) && i > 0) {
                tTVideoEngineImpl.n4.postDelayed(tTVideoEngineImpl.o4, i);
            }
        }
    }

    public ARunnableS36S0101000_11(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
