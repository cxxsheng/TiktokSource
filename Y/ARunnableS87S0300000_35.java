package Y;

import X.C1789370wYW;
import X.C550990LcU;
import android.content.Intent;
import androidx.sqlite.db.SupportSQLiteQuery;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.ss.android.ugc.aweme.miniapp.ad.AdHostIpcProvider;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ARunnableS87S0300000_35 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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
            case 4:
                run$4(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$3(ARunnableS87S0300000_35 aRunnableS87S0300000_35) {
        ((BdpActivityResultRequest) aRunnableS87S0300000_35.l0).startForResult((Intent) aRunnableS87S0300000_35.l1, (BdpActivityResultRequest.Callback) aRunnableS87S0300000_35.l2);
    }

    public static final void run$4(ARunnableS87S0300000_35 aRunnableS87S0300000_35) {
        ((BdpActivityResultRequest) aRunnableS87S0300000_35.l0).startForResult((Intent) aRunnableS87S0300000_35.l1, (BdpActivityResultRequest.Callback) aRunnableS87S0300000_35.l2);
    }

    public static final void run$0(ARunnableS87S0300000_35 aRunnableS87S0300000_35) {
        ((C1789370wYW) aRunnableS87S0300000_35.l0).b.LIZ(((SupportSQLiteQuery) aRunnableS87S0300000_35.l1).getSql(), ((C550990LcU) aRunnableS87S0300000_35.l2).a);
    }

    public static final void run$1(ARunnableS87S0300000_35 aRunnableS87S0300000_35) {
        ((C1789370wYW) aRunnableS87S0300000_35.l0).b.LIZ(((SupportSQLiteQuery) aRunnableS87S0300000_35.l1).getSql(), ((C550990LcU) aRunnableS87S0300000_35.l2).a);
    }

    public static final void run$2(ARunnableS87S0300000_35 aRunnableS87S0300000_35) {
        Long l = (Long) aRunnableS87S0300000_35.l0;
        Long l2 = (Long) aRunnableS87S0300000_35.l1;
        ((AdHostIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AdHostIpcProvider.class)).onAdEvent("applet_ad", "stay_page", l.longValue(), l2.longValue(), (JSONObject) aRunnableS87S0300000_35.l2, null);
    }

    public ARunnableS87S0300000_35(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
