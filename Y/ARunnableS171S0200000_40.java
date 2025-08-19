package Y;

import X.C112J;
import X.C13MF;
import X.C13UT;
import X.C19889412l7;
import X.C20053713Rs;
import X.C20059413Tx;
import X.C20072813Zb;
import X.C20086513bo;
import X.C20229213yp;
import X.C20230213yz;
import X.InterfaceC20053613Rr;
import X.InterfaceC20091613cd;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.controller.FeedPrerenderControl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.goldbooster_api.popup.VideoPlayTrigger;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import com.ss.ttvideoengine.DataLoaderHelper;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ARunnableS171S0200000_40 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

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
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS171S0200000_40 aRunnableS171S0200000_40) {
        IBaseListFragmentPanel iBaseListFragmentPanel = (IBaseListFragmentPanel) aRunnableS171S0200000_40.l0;
        Aweme aweme = (Aweme) aRunnableS171S0200000_40.l1;
        Lazy lazy = FeedPrerenderControl.LIZ;
        FeedPrerenderControl.LIZIZ(iBaseListFragmentPanel, aweme, iBaseListFragmentPanel.getNextAweme(aweme), new AObjectS750S0100000_40(iBaseListFragmentPanel, 0));
    }

    public static final void run$0(ARunnableS171S0200000_40 aRunnableS171S0200000_40) {
        IBaseListFragmentPanel iBaseListFragmentPanelLJIJJLI;
        C19889412l7 c19889412l7 = (C19889412l7) aRunnableS171S0200000_40.l0;
        if (((Aweme) aRunnableS171S0200000_40.l1) != null) {
            if (c19889412l7.LJIILIIL() != null && (iBaseListFragmentPanelLJIJJLI = c19889412l7.LJIJJLI()) != null) {
                PopViewManager.LJIIJJI(C112J.LIZIZ(c19889412l7.LJIILIIL(), iBaseListFragmentPanelLJIJJLI.getFragment()), VideoPlayTrigger.LIZ);
                return;
            }
            return;
        }
        c19889412l7.getClass();
    }

    public static final void run$2(ARunnableS171S0200000_40 aRunnableS171S0200000_40) {
        C20086513bo c20086513bo = (C20086513bo) aRunnableS171S0200000_40.l0;
        InterfaceC20091613cd interfaceC20091613cd = (InterfaceC20091613cd) aRunnableS171S0200000_40.l1;
        C20072813Zb c20072813Zb = c20086513bo.LIZIZ;
        c20072813Zb.LJIIIZ = false;
        c20072813Zb.LJIIJ = true;
        c20072813Zb.LJIIJJI.onPlayRelease(c20072813Zb.LIZ);
        C20072813Zb c20072813Zb2 = c20086513bo.LIZIZ;
        OnUIPlayListener onUIPlayListener = OnUIPlayListener.Empty;
        c20072813Zb2.LJIIJJI = onUIPlayListener;
        c20072813Zb2.LJIIL.onPlayRelease(c20072813Zb2.LIZ);
        C20072813Zb c20072813Zb3 = c20086513bo.LIZIZ;
        c20072813Zb3.LJIIL = onUIPlayListener;
        if (interfaceC20091613cd != null) {
            interfaceC20091613cd.LJI(c20072813Zb3, c20072813Zb3.LIZLLL);
        }
    }

    public static final void run$3(ARunnableS171S0200000_40 aRunnableS171S0200000_40) {
        C20053713Rs c20053713Rs = (C20053713Rs) aRunnableS171S0200000_40.l0;
        DataLoaderHelper.DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo = (DataLoaderHelper.DataLoaderTaskProgressInfo) aRunnableS171S0200000_40.l1;
        Iterator it = ((CopyOnWriteArrayList) c20053713Rs.LIZ.LJ).iterator();
        while (it.hasNext()) {
            InterfaceC20053613Rr interfaceC20053613Rr = (InterfaceC20053613Rr) ((Reference) it.next()).get();
            if (interfaceC20053613Rr != null) {
                interfaceC20053613Rr.onDownloadProgress(dataLoaderTaskProgressInfo.mKey, dataLoaderTaskProgressInfo.mMediaSize, dataLoaderTaskProgressInfo.mCacheSizeFromZero);
            }
        }
    }

    public static final void run$4(ARunnableS171S0200000_40 aRunnableS171S0200000_40) {
        C13UT c13ut = (C13UT) aRunnableS171S0200000_40.l0;
        JSONObject jSONObject = (JSONObject) aRunnableS171S0200000_40.l1;
        c13ut.getClass();
        try {
            C20059413Tx.LJII().monitorCommonLog("aweme_play_416", c13ut.LIZ.LJ.getPlayerCommonParamManager().LIZIZ(jSONObject));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.pre1.VideoCachePreloader$11", "lambda$on416$0", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final void run$5(ARunnableS171S0200000_40 aRunnableS171S0200000_40) {
        C20229213yp c20229213yp = (C20229213yp) aRunnableS171S0200000_40.l0;
        ArrayList arrayList = (ArrayList) aRunnableS171S0200000_40.l1;
        if (c20229213yp.k.computeVerticalScrollRange() >= c20229213yp.k.getHeight()) {
            arrayList.add(new C20230213yz(3, null));
            c20229213yp.c.setData(c20229213yp.d.d, arrayList);
        }
    }

    public static final void run$6(ARunnableS171S0200000_40 aRunnableS171S0200000_40) {
        VideoBrightHelper videoBrightHelper = (VideoBrightHelper) aRunnableS171S0200000_40.l0;
        Activity activity = (Activity) aRunnableS171S0200000_40.l1;
        videoBrightHelper.LJJI = videoBrightHelper.LJJ;
        boolean z = true;
        videoBrightHelper.LJJII = true;
        if (activity != null) {
            String string = activity.toString();
            VideoBrightHelper.LJIIIIZZ();
            float fLIZJ = C13MF.LIZJ();
            int iLIZIZ = C13MF.LIZIZ();
            if (C13MF.LIZ() != 1) {
                z = false;
            }
            videoBrightHelper.LJIJ = z;
            if (((HashMap) videoBrightHelper.LJIIIZ).containsKey(string)) {
                ((HashMap) videoBrightHelper.LJIIIZ).remove(string);
            }
            if (((HashMap) videoBrightHelper.LJIIIIZZ).containsKey(string)) {
                ((HashMap) videoBrightHelper.LJIIIIZZ).remove(string);
            }
            ((HashMap) videoBrightHelper.LJIIIZ).put(string, Float.valueOf(fLIZJ));
            ((HashMap) videoBrightHelper.LJIIIIZZ).put(string, Integer.valueOf(iLIZIZ));
            ValueAnimator valueAnimator = videoBrightHelper.LJIIZILJ;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                videoBrightHelper.LJIIZILJ.cancel();
                videoBrightHelper.LJIIZILJ = null;
            }
            Window window = activity.getWindow();
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes.screenBrightness != -1.0f) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("recover system adjust activity hashcode = ");
                sb.append(activity.hashCode());
                StringBuilderCache.release(sb);
                VideoBrightHelper.LJIIIIZZ();
                videoBrightHelper.LJIIL(window, attributes, -1.0f);
            }
        }
    }

    public ARunnableS171S0200000_40(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
