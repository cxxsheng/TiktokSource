package Y;

import X.C13ZI;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ARunnableS10S1201000_40 implements Runnable {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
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

    public static final void run$0(ARunnableS10S1201000_40 aRunnableS10S1201000_40) {
        C13ZI c13zi = (C13ZI) aRunnableS10S1201000_40.l1;
        c13zi.LIZ.C.onVideoBitrateChanged(aRunnableS10S1201000_40.s0, (IResolution) aRunnableS10S1201000_40.l2, aRunnableS10S1201000_40.i3);
    }

    public static final void run$1(ARunnableS10S1201000_40 aRunnableS10S1201000_40) {
        C13ZI c13zi = (C13ZI) aRunnableS10S1201000_40.l1;
        c13zi.LIZ.C.onManualResolutionChanged(aRunnableS10S1201000_40.s0, (ManualResolution) aRunnableS10S1201000_40.l2, aRunnableS10S1201000_40.i3);
    }

    public static final void run$2(ARunnableS10S1201000_40 aRunnableS10S1201000_40) {
        C13ZI c13zi = (C13ZI) aRunnableS10S1201000_40.l1;
        c13zi.LIZ.C.onPlayerInternalEvent(aRunnableS10S1201000_40.s0, aRunnableS10S1201000_40.i3, (JSONObject) aRunnableS10S1201000_40.l2);
    }

    public ARunnableS10S1201000_40(Object obj, String str, int i, Object obj2, int i2) {
        this.$t = i2;
        this.l1 = obj;
        this.s0 = str;
        this.i3 = i;
        this.l2 = obj2;
    }
}
