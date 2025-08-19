package Y;

import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class ARunnableS0S1202000_44 implements Runnable {
    public final int $t;
    public int i3;
    public int i4;
    public Object l1;
    public Object l2;
    public String s0;

    public static final void run$0(ARunnableS0S1202000_44 aRunnableS0S1202000_44) throws JSONException {
        ExcitingSdkMonitorUtils.monitorLynxJsBridgeError((BaseAd) aRunnableS0S1202000_44.l1, aRunnableS0S1202000_44.i3, aRunnableS0S1202000_44.s0, (Throwable) aRunnableS0S1202000_44.l2, aRunnableS0S1202000_44.i4);
    }

    public static final void run$1(ARunnableS0S1202000_44 aRunnableS0S1202000_44) throws JSONException {
        ExcitingSdkMonitorUtils.monitorLogInfo((BaseAd) aRunnableS0S1202000_44.l1, aRunnableS0S1202000_44.i3, aRunnableS0S1202000_44.s0, (Throwable) aRunnableS0S1202000_44.l2, aRunnableS0S1202000_44.i4);
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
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

    public ARunnableS0S1202000_44(BaseAd baseAd, int i, String str, Throwable th, int i2, int i3) {
        this.$t = i3;
        this.l1 = baseAd;
        this.i3 = i;
        this.s0 = str;
        this.l2 = th;
        this.i4 = i2;
    }
}
