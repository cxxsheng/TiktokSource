package Y;

import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.sdk.ExcitingVideoFragment;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class ARunnableS2S0111000_44 implements Runnable {
    public final int $t;
    public int i2;
    public Object l0;
    public boolean z1;

    public static final void run$0(ARunnableS2S0111000_44 aRunnableS2S0111000_44) {
        ((ExcitingVideoFragment) aRunnableS2S0111000_44.l0).lambda$setLoadingDesc$2(aRunnableS2S0111000_44.i2, aRunnableS2S0111000_44.z1);
    }

    public static final void run$1(ARunnableS2S0111000_44 aRunnableS2S0111000_44) throws JSONException {
        ExcitingSdkMonitorUtils.monitorLynxTemplateLoadTime((BaseAd) aRunnableS2S0111000_44.l0, aRunnableS2S0111000_44.z1, aRunnableS2S0111000_44.i2);
    }

    public static final void run$2(ARunnableS2S0111000_44 aRunnableS2S0111000_44) throws JSONException {
        ExcitingSdkMonitorUtils.monitorFirstFrame((VideoAd) aRunnableS2S0111000_44.l0, aRunnableS2S0111000_44.z1, aRunnableS2S0111000_44.i2);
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
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS2S0111000_44(Object obj, boolean z, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.z1 = z;
        this.i2 = i;
    }
}
