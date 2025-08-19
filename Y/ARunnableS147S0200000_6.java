package Y;

import X.AbstractC293330BUy;
import X.C0B2H;
import X.C0BW2;
import X.C0BW9;
import X.C1161304Zk;
import X.C1181120gjT;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C1EMY;
import X.C1EMZ;
import X.C2219001BmJ;
import X.C2284171EMa;
import X.C271570Ads;
import X.C271670Ae2;
import X.C271800AeF;
import X.C271890AeO;
import X.C275340Ajx;
import X.C291750BOw;
import X.C945080aal;
import X.InterfaceC272500AfN;
import X.InterfaceC918970Zue;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.LinkDialog;
import com.bytedance.android.live.liveinteract.linkpanel.dialog.LinkPanelManageDialog;
import com.bytedance.android.live.livepkaudience.dialog.RevLinkDialog;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.MediaLinkDialog;
import com.bytedance.android.livesdkapi.feed.LoadMoreTrigger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: classes52.dex */
public class ARunnableS147S0200000_6 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$1(ARunnableS147S0200000_6 aRunnableS147S0200000_6) {
        ((LinkPanelManageDialog) aRunnableS147S0200000_6.l0).lambda$goToFragment$4((C0BW2) aRunnableS147S0200000_6.l1);
    }

    public static final void run$11(ARunnableS147S0200000_6 aRunnableS147S0200000_6) {
        ((LinkDialog) aRunnableS147S0200000_6.l0).lambda$goToFragment$4((C0BW2) aRunnableS147S0200000_6.l1);
    }

    public static final void run$12(ARunnableS147S0200000_6 aRunnableS147S0200000_6) {
        ((LinkDialog) aRunnableS147S0200000_6.l0).lambda$updateFragment$7((C0BW2) aRunnableS147S0200000_6.l1);
    }

    public static final void run$2(ARunnableS147S0200000_6 aRunnableS147S0200000_6) {
        ((LinkPanelManageDialog) aRunnableS147S0200000_6.l0).lambda$updateFragment$7((C0BW2) aRunnableS147S0200000_6.l1);
    }

    public static final void run$3(ARunnableS147S0200000_6 aRunnableS147S0200000_6) {
        ((RevLinkDialog) aRunnableS147S0200000_6.l0).lambda$updateFragment$7((AbstractC293330BUy) aRunnableS147S0200000_6.l1);
    }

    public static final void run$4(ARunnableS147S0200000_6 aRunnableS147S0200000_6) {
        ((RevLinkDialog) aRunnableS147S0200000_6.l0).lambda$goToFragment$4((AbstractC293330BUy) aRunnableS147S0200000_6.l1);
    }

    public static final void run$8(ARunnableS147S0200000_6 aRunnableS147S0200000_6) {
        ((MediaLinkDialog) aRunnableS147S0200000_6.l0).lambda$updateFragment$7((C0BW9) aRunnableS147S0200000_6.l1);
    }

    public static final void run$9(ARunnableS147S0200000_6 aRunnableS147S0200000_6) {
        ((MediaLinkDialog) aRunnableS147S0200000_6.l0).lambda$goToFragment$4((C0BW9) aRunnableS147S0200000_6.l1);
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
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
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$13(ARunnableS147S0200000_6 aRunnableS147S0200000_6) throws Resources.NotFoundException {
        C2284171EMa c2284171EMa = (C2284171EMa) aRunnableS147S0200000_6.l0;
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) aRunnableS147S0200000_6.l1;
        if (c2284171EMa.getUserVisibleHint() && c2284171EMa.isResumed()) {
            ((C0B2H) viewHolder).p2();
        }
    }

    public static final void run$6(ARunnableS147S0200000_6 aRunnableS147S0200000_6) throws Resources.NotFoundException {
        C1EMZ c1emz = (C1EMZ) aRunnableS147S0200000_6.l0;
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) aRunnableS147S0200000_6.l1;
        if (c1emz.getUserVisibleHint() && c1emz.isResumed()) {
            ((C0B2H) viewHolder).p2();
        }
    }

    public static final void run$7(ARunnableS147S0200000_6 aRunnableS147S0200000_6) throws Resources.NotFoundException {
        C1EMY c1emy = (C1EMY) aRunnableS147S0200000_6.l0;
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) aRunnableS147S0200000_6.l1;
        if (c1emy.getUserVisibleHint() && c1emy.isResumed()) {
            ((C0B2H) viewHolder).p2();
        }
    }

    public static final void run$10(ARunnableS147S0200000_6 aRunnableS147S0200000_6) {
        C291750BOw c291750BOw = (C291750BOw) aRunnableS147S0200000_6.l0;
        View view = (View) aRunnableS147S0200000_6.l1;
        c291750BOw.getClass();
        c291750BOw.smoothScrollTo(((view.getLeft() + view.getRight()) / 2) - (c291750BOw.getWidth() / 2), 0);
    }

    public static final void run$14(ARunnableS147S0200000_6 aRunnableS147S0200000_6) {
        IImageModel iImageModel = (IImageModel) aRunnableS147S0200000_6.l0;
        View view = (View) aRunnableS147S0200000_6.l1;
        Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(iImageModel);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC918970Zue) observableLJIIJ.compose(new C945080aal()).as(C1634230sWI.LIZJ(view))).LIZJ(new AConsumerS94S0100000_6((Object) new AObjectS298S0100000_6(view, 4), 423), new AConsumerS94S0100000_6((Object) new AObjectS103S0000000_6(4), 424));
    }

    public static final void run$0(ARunnableS147S0200000_6 aRunnableS147S0200000_6) {
        Map map = (Map) aRunnableS147S0200000_6.l0;
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    Iterator it = map.keySet().iterator();
                    while (it.hasNext()) {
                        List<C2219001BmJ> list = (List) map.get((String) it.next());
                        if (list != null && !list.isEmpty()) {
                            new JSONArray();
                            for (C2219001BmJ c2219001BmJ : list) {
                            }
                            C1181120gjT.LIZ("PClassify", "reportPageResult: no match");
                            return;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.saf1.por4", "lam4pagres16", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static final void run$5(ARunnableS147S0200000_6 aRunnableS147S0200000_6) {
        C271670Ae2 c271670Ae2;
        C275340Ajx c275340Ajx;
        C271800AeF c271800AeF = (C271800AeF) aRunnableS147S0200000_6.l0;
        C1161304Zk c1161304Zk = (C1161304Zk) aRunnableS147S0200000_6.l1;
        c271800AeF.getClass();
        Activity activity = c1161304Zk.LJIIJJI;
        if (activity != null && !activity.isFinishing()) {
            if (((InterfaceC272500AfN) c1161304Zk.LIZ(InterfaceC272500AfN.class)).getCurrentFragment() != null && (c275340Ajx = (c271670Ae2 = (C271670Ae2) c271800AeF.a).LJFF) != null) {
                c275340Ajx.onPageSelected(c271670Ae2.LJ.getCurrentItem());
            }
            C271570Ads.LIZLLL((C271890AeO) c1161304Zk.LIZIZ("RoomSessionTaskConst_live_room_container_data"), (C271670Ae2) c271800AeF.a, c1161304Zk, false, LoadMoreTrigger.DATA_NOTIFY_TRIGGER.getSource());
        }
    }

    public ARunnableS147S0200000_6(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
