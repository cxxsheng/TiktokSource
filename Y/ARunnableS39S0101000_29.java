package Y;

import X.C1363160lT5;
import X.C1367070lZO;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow;

/* loaded from: classes24.dex */
public class ARunnableS39S0101000_29 implements Runnable {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static final void run$1(ARunnableS39S0101000_29 aRunnableS39S0101000_29) {
        C1367070lZO c1367070lZO = (C1367070lZO) aRunnableS39S0101000_29.l0;
        int i = aRunnableS39S0101000_29.i1;
        RecyclerView recyclerView = c1367070lZO.r;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(i);
        }
    }

    public static final void run$0(ARunnableS39S0101000_29 aRunnableS39S0101000_29) {
        AppbrandLiveWindow appbrandLiveWindow = (AppbrandLiveWindow) aRunnableS39S0101000_29.l0;
        switch (aRunnableS39S0101000_29.i1) {
            case 1:
            case 4:
            case 6:
                appbrandLiveWindow.LIZIZ(false);
                break;
            case 2:
                appbrandLiveWindow.LIZIZ(true);
                break;
            case 3:
                appbrandLiveWindow.LJIIIIZZ(3, "福袋已开奖待查看", true);
                break;
            case 5:
                appbrandLiveWindow.LJIIIIZZ(5, "本轮福袋已结束", true);
                break;
        }
        appbrandLiveWindow.getClass();
        appbrandLiveWindow.LJFF(new C1363160lT5(appbrandLiveWindow));
    }

    public ARunnableS39S0101000_29(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
