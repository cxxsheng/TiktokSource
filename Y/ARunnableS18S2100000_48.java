package Y;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.view.BdpTransferActivity;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public class ARunnableS18S2100000_48 implements Runnable {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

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

    public static final void run$0(ARunnableS18S2100000_48 aRunnableS18S2100000_48) {
        ((BdpTransferActivity) aRunnableS18S2100000_48.l2).W3(aRunnableS18S2100000_48.s0, aRunnableS18S2100000_48.s1);
    }

    public static final void run$1(ARunnableS18S2100000_48 aRunnableS18S2100000_48) {
        BdpTransferActivity bdpTransferActivity = (BdpTransferActivity) aRunnableS18S2100000_48.l2;
        TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(bdpTransferActivity.getWindow()), new ARunnableS18S2100000_48(bdpTransferActivity, aRunnableS18S2100000_48.s0, aRunnableS18S2100000_48.s1, 0));
    }

    public ARunnableS18S2100000_48(BdpTransferActivity bdpTransferActivity, String str, String str2, int i) {
        this.$t = i;
        this.l2 = bdpTransferActivity;
        this.s0 = str;
        this.s1 = str2;
    }
}
