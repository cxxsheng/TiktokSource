package Y;

import X.AbstractC484000Irj;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.minigame.merge.appbase.core.GameAppInfo;
import com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper;
import com.tt.miniapp.container.LaunchData;

/* loaded from: classes4.dex */
public class ARunnableS78S0300000_11 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final void run$0(ARunnableS78S0300000_11 aRunnableS78S0300000_11) {
        ((AbstractC484000Irj) aRunnableS78S0300000_11.l0).lambda$onResume$0((MetaInfo) aRunnableS78S0300000_11.l1, (GameAppInfo) aRunnableS78S0300000_11.l2);
    }

    public static final void run$1(ARunnableS78S0300000_11 aRunnableS78S0300000_11) {
        ((MiniGameActivityProxyHelper) aRunnableS78S0300000_11.l0).lambda$checkMetaAndLaunch$0((SchemaInfo) aRunnableS78S0300000_11.l1, (LaunchData) aRunnableS78S0300000_11.l2);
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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS78S0300000_11(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
