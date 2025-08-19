package Y;

import X.C1077540e2P;
import X.C21472018tn;
import X.C21607219aV;
import X.C2253651D2q;
import X.C779860Ubl;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.button.ButtonAdBottomLabelView;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeNativeGoldTaskManagerImpl;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class ARunnableS47S0101000_44 implements Runnable {
    public final int $t;
    public int i1;
    public Object l0;

    public static final void run$4(ARunnableS47S0101000_44 aRunnableS47S0101000_44) throws JSONException {
        ExcitingSdkMonitorUtils.monitorLynxRenderTime((BaseAd) aRunnableS47S0101000_44.l0, aRunnableS47S0101000_44.i1);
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
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS47S0101000_44 aRunnableS47S0101000_44) {
        ((ButtonAdBottomLabelView) aRunnableS47S0101000_44.l0).LJIJI(1.0f, aRunnableS47S0101000_44.i1, 300);
    }

    public static final void run$1(ARunnableS47S0101000_44 aRunnableS47S0101000_44) {
        C2253651D2q c2253651D2q = (C2253651D2q) aRunnableS47S0101000_44.l0;
        c2253651D2q.c.setVisibility(aRunnableS47S0101000_44.i1);
    }

    public static final void run$3(ARunnableS47S0101000_44 aRunnableS47S0101000_44) {
        C2253651D2q c2253651D2q = (C2253651D2q) aRunnableS47S0101000_44.l0;
        int i = aRunnableS47S0101000_44.i1;
        c2253651D2q.getClass();
        QExecutor.INSTANCE.main().post(new ARunnableS47S0101000_44(c2253651D2q, i, 1));
    }

    public static final void run$2(ARunnableS47S0101000_44 aRunnableS47S0101000_44) {
        C21607219aV c21607219aV = (C21607219aV) aRunnableS47S0101000_44.l0;
        int i = aRunnableS47S0101000_44.i1;
        C1077540e2P c1077540e2P = c21607219aV.N;
        if (c1077540e2P != null) {
            Boolean value = c1077540e2P.c.getValue();
            if (value != null && value.booleanValue()) {
                c21607219aV.z = false;
                C779860Ubl.LIZJ("FeedSharePresenter", "showShareGuideAnimation -- has shown comment guide");
                return;
            }
            c21607219aV.N.d.setValue(Boolean.TRUE);
        }
        DowngradeNativeGoldTaskManagerImpl.LIZ().otherBusinessShareTaskStart(c21607219aV.h);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c21607219aV.c, R.id.share_container);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().scaleX(0.0f).scaleY(0.0f).setDuration(300L).withEndAction(new ARunnableS42S0201000_44(c21607219aV, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, i, 0)).start();
    }

    public static final void run$5(ARunnableS47S0101000_44 aRunnableS47S0101000_44) throws JSONException {
        BaseAd baseAd = (BaseAd) aRunnableS47S0101000_44.l0;
        int i = aRunnableS47S0101000_44.i1;
        try {
            C21472018tn.LIZIZ(baseAd);
            if (baseAd != null) {
                if (baseAd.getNativeSiteConfig() != null && baseAd.getNativeSiteConfig().getGeckoChannel() != null) {
                    C21472018tn.LIZ(baseAd, baseAd.getNativeSiteConfig().getGeckoChannel(), "type_native_site");
                }
                if (!TextUtils.isEmpty(baseAd.getOpenId())) {
                    C21472018tn.LIZ(baseAd, Collections.singletonList(baseAd.getOpenId()), "type_im");
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.ut.res27", "lambda$tryPreloadAll$0", "java/lang/Exception", ProfileManager.VERSION);
            ExcitingSdkMonitorUtils.monitorLogInfo(baseAd, 1, e.toString(), e, i);
        }
    }

    public ARunnableS47S0101000_44(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
