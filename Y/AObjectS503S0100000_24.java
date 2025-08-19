package Y;

import X.C1069200dox;
import X.C1077430e2E;
import X.C21607219aV;
import X.C2242661CjN;
import X.C2265751DfW;
import X.C814400VqN;
import X.C814520VqZ;
import X.C814680Vqp;
import X.C817430VvG;
import X.ViewOnClickListenerC1072750dug;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextSwitcher;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes18.dex */
public class AObjectS503S0100000_24 implements Function0 {
    public final int $t;
    public Object l0;

    public static final Object invoke$1(AObjectS503S0100000_24 aObjectS503S0100000_24) {
        return C1069200dox.LIZ((C1069200dox) aObjectS503S0100000_24.l0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static final Object invoke$6(AObjectS503S0100000_24 aObjectS503S0100000_24) {
        return ((ViewOnClickListenerC1072750dug) aObjectS503S0100000_24.l0).a.L;
    }

    public static final Object invoke$2(AObjectS503S0100000_24 aObjectS503S0100000_24) {
        C1077430e2E c1077430e2E = (C1077430e2E) aObjectS503S0100000_24.l0;
        TextSwitcher textSwitcher = (TextSwitcher) c1077430e2E.b.LJIIJ(R.id.d_k).LJJIJIL();
        if (textSwitcher.getChildCount() == 0) {
            c1077430e2E.LJJJZ(textSwitcher);
            return null;
        }
        return null;
    }

    public static final Object invoke$4(AObjectS503S0100000_24 aObjectS503S0100000_24) {
        Context context;
        C21607219aV c21607219aV = (C21607219aV) aObjectS503S0100000_24.l0;
        if (c21607219aV.V != null && (context = c21607219aV.H) != null) {
            DialogShowingManager.getInstance(context).removeObserver("share_panel", c21607219aV.V);
            return null;
        }
        return null;
    }

    public static final Object invoke$8(AObjectS503S0100000_24 aObjectS503S0100000_24) {
        FragmentActivity fragmentActivity = ((C2242661CjN) aObjectS503S0100000_24.l0).k;
        DuxToast.showText(fragmentActivity, fragmentActivity.getString(R.string.__res_0x7f110b9d));
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS503S0100000_24 aObjectS503S0100000_24) throws JSONException {
        Aweme aweme;
        C1069200dox c1069200dox = (C1069200dox) aObjectS503S0100000_24.l0;
        if (c1069200dox.x != null && (aweme = c1069200dox.y) != null && aweme.isAd() && AwemeRawAdExtensions.LIZIZ(c1069200dox.y) != null) {
            c1069200dox.LJI(MiPushMessage.KEY_TITLE);
            return null;
        }
        return null;
    }

    public static final Object invoke$7(AObjectS503S0100000_24 aObjectS503S0100000_24) {
        C21607219aV c21607219aV = (C21607219aV) aObjectS503S0100000_24.l0;
        if (c21607219aV.V == null) {
            c21607219aV.V = new AObjectS162S0100000_24(c21607219aV, 68);
        }
        Context context = c21607219aV.H;
        if (context != null) {
            DialogShowingManager.getInstance(context).observeLiveData("share_panel", c21607219aV.g.feedItemFragment, c21607219aV.V);
            return null;
        }
        return null;
    }

    public static final Object invoke$5(AObjectS503S0100000_24 aObjectS503S0100000_24) {
        C21607219aV c21607219aV = (C21607219aV) aObjectS503S0100000_24.l0;
        Aweme aweme = c21607219aV.h;
        TextView textView = (TextView) c21607219aV.b.LJIIJ(R.id.x1__res_0x7f0a9cee).LJJIJL();
        if (textView != null) {
            if (C814680Vqp.LIZ(aweme)) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c21607219aV.H, R.color.__res_0x7f060095));
                textView.setShadowLayer(2.0f, 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c21607219aV.H, R.color.__res_0x7f060261));
                return null;
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
            textView.setShadowLayer(4.0f, 0.0f, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8C000000"));
            return null;
        }
        return null;
    }

    public static final Object invoke$3(AObjectS503S0100000_24 aObjectS503S0100000_24) throws Resources.NotFoundException {
        Aweme aweme;
        float fLJIILJJIL;
        C1077430e2E c1077430e2E = (C1077430e2E) aObjectS503S0100000_24.l0;
        if (CommonAdDataBaseUtils.LJJIL(c1077430e2E.h) || ((aweme = c1077430e2E.h) != null && aweme.isCmtSwt())) {
            c1077430e2E.b.LJIIJ(R.id.d_k).LJIIL();
            return null;
        }
        c1077430e2E.b.LJIIJ(R.id.d_k).LJJIJLIJ(0);
        c1077430e2E.I = c1077430e2E.f2919J.get(c1077430e2E.h.getAid());
        c1077430e2E.LJJLIIIJILLIZJL();
        Aweme aweme2 = c1077430e2E.h;
        TextSwitcher textSwitcher = (TextSwitcher) c1077430e2E.b.LJIIJ(R.id.d_k).LJJIJL();
        if (textSwitcher != null) {
            c1077430e2E.LJJJZ(textSwitcher);
            int childCount = textSwitcher.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(textSwitcher, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof DuxTextView) {
                    TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    if (C814680Vqp.LIZ(aweme2)) {
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1077430e2E.z, R.color.__res_0x7f060095));
                        textView.setShadowLayer(2.0f, 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1077430e2E.z, R.color.__res_0x7f060261));
                    } else {
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFFFF"));
                        textView.setShadowLayer(4.0f, 0.0f, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8C000000"));
                    }
                }
            }
        }
        TextSwitcher textSwitcher2 = (TextSwitcher) c1077430e2E.b.LJIIJ(R.id.d_k).LJJIJIL();
        if (textSwitcher2.getChildCount() == 0) {
            c1077430e2E.LJJJZ(textSwitcher2);
        }
        if (!C2265751DfW.LIZIZ.LIZJ() && !FeedLargeScreenAdaption.LIZJ()) {
            fLJIILJJIL = C814400VqN.LIZLLL();
        } else {
            fLJIILJJIL = C814520VqZ.LJIILJJIL(c1077430e2E.z);
        }
        float fLIZ = C817430VvG.LIZ(Float.valueOf(fLJIILJJIL));
        ((TextView) textSwitcher2.getCurrentView()).setTextSize(1, fLIZ);
        ((TextView) textSwitcher2.getNextView()).setTextSize(1, fLIZ);
        return null;
    }

    public AObjectS503S0100000_24(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
