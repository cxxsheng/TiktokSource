package Y;

import X.C06HS;
import X.C1623106Ha;
import X.C1623206Hb;
import X.C1623306Hc;
import android.view.View;
import com.bytedance.android.live.browser.jsbridge.event.RoomTopRightBannerEvent;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class ARunnableS6S0210000_3 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static final void run$0(ARunnableS6S0210000_3 aRunnableS6S0210000_3) {
        boolean z = aRunnableS6S0210000_3.z2;
        C1623306Hc c1623306Hc = (C1623306Hc) aRunnableS6S0210000_3.l0;
        C06HS c06hs = (C06HS) aRunnableS6S0210000_3.l1;
        if (C1623206Hb.LIZ(z) == 0) {
            RoomTopRightBannerEvent roomTopRightBannerEvent = new RoomTopRightBannerEvent();
            roomTopRightBannerEvent.setStatus(C1623206Hb.LIZ(z));
            roomTopRightBannerEvent.setAnimationTime(250L);
            C1623206Hb.LJ(roomTopRightBannerEvent, c1623306Hc, c06hs, z);
        }
    }

    public static final void run$1(ARunnableS6S0210000_3 aRunnableS6S0210000_3) {
        boolean z = aRunnableS6S0210000_3.z2;
        C1623106Ha c1623106Ha = (C1623106Ha) aRunnableS6S0210000_3.l0;
        C06HS c06hs = (C06HS) aRunnableS6S0210000_3.l1;
        if (C1623206Hb.LIZ(z) == 0) {
            RoomTopRightBannerEvent roomTopRightBannerEvent = new RoomTopRightBannerEvent();
            roomTopRightBannerEvent.setStatus(C1623206Hb.LIZ(z));
            roomTopRightBannerEvent.setAnimationTime(250L);
            View view = c1623106Ha.LIZIZ;
            TimonTransmit.android_view_View_post(view, new ARunnableS9S0310000_3(roomTopRightBannerEvent, view, z, c06hs, 0));
        }
    }

    public ARunnableS6S0210000_3(Object obj, Object obj2, boolean z, int i) {
        this.$t = i;
        this.z2 = z;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
