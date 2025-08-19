package Y;

import X.C19ZM;
import X.C21586219Td;
import X.C21607219aV;
import X.ViewTreeObserverOnGlobalLayoutListenerC21586319Te;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes40.dex */
public class ARunnableS42S0201000_44 implements Runnable {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    public static final void run$2(ARunnableS42S0201000_44 aRunnableS42S0201000_44) throws JSONException {
        ExcitingSdkMonitorUtils.monitorVideoBitRateSelect((VideoAd) aRunnableS42S0201000_44.l0, (Map) aRunnableS42S0201000_44.l1, aRunnableS42S0201000_44.i2);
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

    public static final void run$1(ARunnableS42S0201000_44 aRunnableS42S0201000_44) {
        ViewTreeObserverOnGlobalLayoutListenerC21586319Te viewTreeObserverOnGlobalLayoutListenerC21586319Te = (ViewTreeObserverOnGlobalLayoutListenerC21586319Te) aRunnableS42S0201000_44.l0;
        int i = aRunnableS42S0201000_44.i2;
        Aweme aweme = (Aweme) aRunnableS42S0201000_44.l1;
        C21586219Td c21586219Td = viewTreeObserverOnGlobalLayoutListenerC21586319Te.c;
        c21586219Td.C = c21586219Td.r.getHeight();
        C21586219Td c21586219Td2 = viewTreeObserverOnGlobalLayoutListenerC21586319Te.c;
        c21586219Td2.A = (c21586219Td2.C * i) / c21586219Td2.LJJII(aweme);
        viewTreeObserverOnGlobalLayoutListenerC21586319Te.c.getClass();
    }

    public static final void run$0(ARunnableS42S0201000_44 aRunnableS42S0201000_44) {
        final C21607219aV c21607219aV = (C21607219aV) aRunnableS42S0201000_44.l0;
        int i = aRunnableS42S0201000_44.i2;
        View view = (View) aRunnableS42S0201000_44.l1;
        c21607219aV.getClass();
        String strLJJJIL = ShareUtilImpl.LJJJLIIL().LJJJIL();
        if (TextUtils.equals(strLJJJIL, "chat_merge")) {
            strLJJJIL = "weixin";
        }
        if (i == 2) {
            strLJJJIL = "chat_merge";
        }
        Drawable drawableLJJJLL = c21607219aV.LJJJLL((Activity) c21607219aV.H, strLJJJIL);
        if (TextUtils.equals(strLJJJIL, "chat_merge")) {
            IMProxy.get().getShareService().LL((SimpleDraweeView) c21607219aV.b.LJIIJ(R.id.x37).LJJIJIL(), new Callback() { // from class: X.19ZO
                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(Object obj) {
                    final C21607219aV c21607219aV2 = c21607219aV;
                    final Boolean bool = (Boolean) obj;
                    c21607219aV2.getClass();
                    C1653010t0a.LIZ.LIZ(new RunnableC780560Uct(new Runnable() { // from class: X.19ZJ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (!bool.booleanValue()) {
                                String strLJJJJZ = C21607219aV.LJJJJZ((Activity) c21607219aV2.H);
                                C21607219aV c21607219aV3 = c21607219aV2;
                                Drawable drawableLJJJLL2 = c21607219aV3.LJJJLL((Activity) c21607219aV3.H, strLJJJJZ);
                                C21607219aV c21607219aV4 = c21607219aV2;
                                c21607219aV4.K = strLJJJJZ;
                                if (drawableLJJJLL2 != null) {
                                    c21607219aV4.b.LJIIJ(R.id.x37).LJIILL(drawableLJJJLL2);
                                }
                            } else {
                                c21607219aV2.K = "chat_merge";
                            }
                            c21607219aV2.LJJLIIIJ();
                        }
                    }, false));
                }
            });
        } else {
            if (drawableLJJJLL != null || (drawableLJJJLL = c21607219aV.LJJJLL((Activity) c21607219aV.H, (strLJJJIL = C21607219aV.LJJJJZ((Activity) c21607219aV.H)))) != null) {
                c21607219aV.b.LJIIJ(R.id.x37).LJIILL(drawableLJJJLL);
            }
            c21607219aV.K = strLJJJIL;
            c21607219aV.LJJLIIIJ();
        }
        if (NunkiOptAB.LIZ()) {
            NunkiKt.LIZLLL("enable_share_widget_anim_degrade", new AObjectS484S0100000_1(view, 1), new AObjectS346S0200000_44(c21607219aV, view, 3));
        } else if (BizDegradeStrategy.LIZ("enable_share_widget_anim_degrade")) {
            view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        } else {
            view.animate().scaleX(1.02f).scaleY(1.02f).setDuration(150L).withEndAction(new C19ZM(view)).start();
        }
    }

    public ARunnableS42S0201000_44(Object obj, Object obj2, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.i2 = i;
    }
}
