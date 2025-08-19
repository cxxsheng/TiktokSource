package Y;

import X.C04L0;
import X.C1114904Ho;
import X.C1435805cv;
import X.C1740710vI2;
import X.C442650HHg;
import X.InterfaceC1122804Kp;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes23.dex */
public class ARunnableS341S0100000_2 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$0(ARunnableS341S0100000_2 aRunnableS341S0100000_2) {
        ((LivePlayFragment) aRunnableS341S0100000_2.l0).lambda$addLinkMaskBgView$41();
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

    public static final void run$2(ARunnableS341S0100000_2 aRunnableS341S0100000_2) {
        ((ImageView) aRunnableS341S0100000_2.l0).requestLayout();
    }

    public static final void run$1(ARunnableS341S0100000_2 aRunnableS341S0100000_2) {
        ListView listView = (ListView) aRunnableS341S0100000_2.l0;
        int childCount = listView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(listView, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TextView) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).getText());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
                C1435805cv.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, StringBuilderCache.release(sb));
            }
        }
    }

    public static final void run$3(ARunnableS341S0100000_2 aRunnableS341S0100000_2) {
        C1114904Ho c1114904Ho = (C1114904Ho) aRunnableS341S0100000_2.l0;
        if (((InterfaceC1122804Kp) c1114904Ho.o.LIZ(InterfaceC1122804Kp.class)).Rp0()) {
            ((C04L0) c1114904Ho.a).LIZJ = LayoutInflater.from(C442650HHg.LIZ()).inflate(R.layout.__res_0x7f0d37b0, (ViewGroup) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((C04L0) c1114904Ho.a).LIZJ, new ViewGroup.LayoutParams(-1, -1));
            c1114904Ho.p.LIZJ.getPlayerView().addView(((C04L0) c1114904Ho.a).LIZJ);
            ((C04L0) c1114904Ho.a).LIZJ.setVisibility(8);
        }
    }

    public ARunnableS341S0100000_2(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
