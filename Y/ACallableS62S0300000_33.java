package Y;

import X.C10XR;
import X.C1668590tPi;
import X.InterfaceC1649706Rg;
import X.InterfaceC1669760tRb;
import X.InterfaceC1673890tYG;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.util.SparseArray;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.DataAsyncProcessor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class ACallableS62S0300000_33 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS62S0300000_33 aCallableS62S0300000_33) {
        DataAsyncProcessor dataAsyncProcessor = (DataAsyncProcessor) aCallableS62S0300000_33.l0;
        SparseArray sparseArray = (SparseArray) aCallableS62S0300000_33.l1;
        List list = (List) aCallableS62S0300000_33.l2;
        dataAsyncProcessor.getClass();
        System.currentTimeMillis();
        Iterator<InterfaceC1673890tYG> it = dataAsyncProcessor.LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                InterfaceC1673890tYG next = it.next();
                for (int i = 0; i < sparseArray.size(); i++) {
                    next.LIZ(sparseArray.keyAt(i), (Aweme) sparseArray.valueAt(i), list);
                }
            } else {
                dataAsyncProcessor.LIZIZ = false;
                return null;
            }
        }
    }

    public static final Object call$1(ACallableS62S0300000_33 aCallableS62S0300000_33) throws Resources.NotFoundException {
        View view = (View) aCallableS62S0300000_33.l0;
        Context context = (Context) aCallableS62S0300000_33.l1;
        final FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) aCallableS62S0300000_33.l2;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.share_container);
        C1668590tPi c1668590tPi = new C1668590tPi((Activity) context);
        String str = context.getResources().getString(R.string.__res_0x7f11b6df);
        Intrinsics.checkNotNullParameter(str, "str");
        c1668590tPi.LJIIJ = str;
        c1668590tPi.LJII = 5000L;
        c1668590tPi.LJIJI = false;
        c1668590tPi.LJ = false;
        c1668590tPi.LJI = (int) UIUtils.dip2Px(context, 2.0f);
        c1668590tPi.LJIILJJIL = new InterfaceC1649706Rg() { // from class: X.07ml
            @Override // X.InterfaceC1649706Rg
            public final void clickBubble() {
                feedItemFragmentVM.g2.setValue(3);
            }
        };
        C10XR c10xr = new C10XR(c1668590tPi);
        c10xr.LJJIIJZLJL = new InterfaceC1669760tRb() { // from class: X.0tMq
            @Override // X.InterfaceC1669760tRb
            public final Object get() {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
                return new Point(iArr[0], iArr[1]);
            }
        };
        c10xr.LJIILIIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 3, true);
        Keva.getRepo("keva_video_analyse").storeBoolean("video_analyse_bubble_show", true);
        return null;
    }

    public ACallableS62S0300000_33(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
