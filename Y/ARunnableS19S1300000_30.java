package Y;

import X.C1434660nKP;
import X.C1435500nLl;
import X.InterfaceC1435540nLp;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes25.dex */
public class ARunnableS19S1300000_30 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS19S1300000_30 aRunnableS19S1300000_30) {
        ((InterfaceC1435540nLp) aRunnableS19S1300000_30.l1).LJJLIIIJILLIZJL(aRunnableS19S1300000_30.s0, (Sticker) aRunnableS19S1300000_30.l2, (ExceptionResult) aRunnableS19S1300000_30.l3);
    }

    public static final void run$2(ARunnableS19S1300000_30 aRunnableS19S1300000_30) {
        ((InterfaceC1435540nLp) aRunnableS19S1300000_30.l1).LJJLIIIJILLIZJL(aRunnableS19S1300000_30.s0, (Sticker) aRunnableS19S1300000_30.l2, (ExceptionResult) aRunnableS19S1300000_30.l3);
    }

    public static final void run$0(ARunnableS19S1300000_30 aRunnableS19S1300000_30) {
        C1435500nLl c1435500nLl = (C1435500nLl) aRunnableS19S1300000_30.l1;
        Effect effect = (Effect) aRunnableS19S1300000_30.l2;
        String str = aRunnableS19S1300000_30.s0;
        InterfaceC1435540nLp interfaceC1435540nLp = (InterfaceC1435540nLp) aRunnableS19S1300000_30.l3;
        c1435500nLl.getClass();
        Sticker stickerLIZIZ = C1434660nKP.LIZIZ(effect);
        stickerLIZIZ.setDownloading(false);
        stickerLIZIZ.setDownloaded(true);
        Iterator it = ((ArrayList) c1435500nLl.LIZJ.LIZIZ).iterator();
        while (it.hasNext()) {
            AndroidSchedulers.mainThread().scheduleDirect(new ARunnableS39S1200000_30((InterfaceC1435540nLp) it.next(), stickerLIZIZ, str, 0));
        }
        if (interfaceC1435540nLp != null) {
            AndroidSchedulers.mainThread().scheduleDirect(new ARunnableS39S1200000_30(interfaceC1435540nLp, stickerLIZIZ, str, 1));
        }
    }

    public ARunnableS19S1300000_30(Object obj, String str, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
        this.l3 = obj3;
    }
}
