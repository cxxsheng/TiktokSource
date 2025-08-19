package X;

import Y.ASListenerS0S0110000_21;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import t.TimonTransmit;

/* renamed from: X.0Yd9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882640Yd9 implements ScrollStateObserver.a {
    public static boolean LJIILIIL;
    public final RecyclerView LIZ;
    public final int LIZLLL;
    public final boolean LJ;
    public boolean LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public final Set<ScrollStateObserver> LIZIZ = new LinkedHashSet();
    public int LIZJ = 0;
    public final boolean LJFF = true;
    public int LJI = 0;

    public final int LIZIZ() {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.LIZ, iArr);
        return (iArr[1] + this.LIZ.getHeight()) / 2;
    }

    public final void LJII() {
        Iterator<ScrollStateObserver> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LJJIIJZLJL();
        }
    }

    public final boolean LIZJ() {
        if (CollectionUtils.isEmpty(this.LIZIZ)) {
            return false;
        }
        Iterator<ScrollStateObserver> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            if (it.next().LJIILL()) {
                return true;
            }
        }
        return false;
    }

    public final boolean LIZLLL() {
        if (CollectionUtils.isEmpty(this.LIZIZ)) {
            return false;
        }
        for (ScrollStateObserver scrollStateObserver : this.LIZIZ) {
            if (scrollStateObserver.LJIILL() && (scrollStateObserver.g || scrollStateObserver.LJIILLIIL())) {
                return true;
            }
        }
        return false;
    }

    public final boolean LJ() {
        if (CollectionUtils.isEmpty(this.LIZIZ)) {
            return false;
        }
        for (ScrollStateObserver scrollStateObserver : this.LIZIZ) {
            if (scrollStateObserver.LJIIJJI() == 0) {
                if (LIZIZ() < scrollStateObserver.getLocation().top) {
                    return false;
                }
                return true;
            }
        }
        return true;
    }

    public final boolean LJI() {
        View viewFindViewByPosition;
        RecyclerView.LayoutManager layoutManager = this.LIZ.getLayoutManager();
        if (layoutManager == null || (viewFindViewByPosition = layoutManager.findViewByPosition(0)) == null) {
            return false;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.LIZ, iArr);
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewFindViewByPosition, iArr2);
        if (iArr2[1] < iArr[1]) {
            return false;
        }
        return true;
    }

    public final void LJIIIIZZ() {
        if (this.LJIIIZ != -1) {
            return;
        }
        ScrollStateObserver scrollStateObserver = null;
        for (ScrollStateObserver scrollStateObserver2 : this.LIZIZ) {
            if (scrollStateObserver2.LJIIJJI() == 0) {
                if (LIZIZ() >= scrollStateObserver2.getLocation().top) {
                    scrollStateObserver = scrollStateObserver2;
                }
            } else {
                scrollStateObserver2.LJJIIJZLJL();
            }
        }
        if (scrollStateObserver != null && LIZ(scrollStateObserver)) {
            scrollStateObserver.LJJII();
        }
    }

    public final void LJIIL() {
        if (LJIILIIL || LIZLLL() || this.LJIIIZ != -1) {
            return;
        }
        int i = this.LJIIJ;
        if (i >= 0) {
            LJIIJ(i);
            return;
        }
        int i2 = this.LJIIJJI;
        if (i2 >= 0) {
            LJIIJ(i2);
            return;
        }
        if (this.LJII && this.LJFF) {
            if (!this.LIZIZ.isEmpty()) {
                LJIIIIZZ();
            }
        } else if (LJ()) {
            LJIIIZ();
        } else {
            LJII();
        }
    }

    public final void LJIIIZ() {
        ArrayList arrayList;
        final int iLIZIZ = LIZIZ();
        int i = this.LIZLLL;
        if (i != 1) {
            if (i != 2) {
                arrayList = new ArrayList(this.LIZIZ);
            } else {
                arrayList = new ArrayList(this.LIZIZ.size());
                for (ScrollStateObserver scrollStateObserver : this.LIZIZ) {
                    if ((scrollStateObserver.LJIIJJI() & 1) != 1 && LJFF(iLIZIZ, scrollStateObserver)) {
                        arrayList.add(scrollStateObserver);
                    }
                }
            }
        } else {
            arrayList = new ArrayList(this.LIZIZ.size());
            for (ScrollStateObserver scrollStateObserver2 : this.LIZIZ) {
                if (scrollStateObserver2.LJIIJJI() % 4 == 0 || scrollStateObserver2.LJIIJJI() % 4 == 3) {
                    if (LJFF(iLIZIZ, scrollStateObserver2)) {
                        arrayList.add(scrollStateObserver2);
                    }
                }
            }
        }
        Collections.sort(arrayList, new Comparator<ScrollStateObserver>() { // from class: X.0YdA
            /* JADX WARN: Removed duplicated region for block: B:5:0x0016  */
            @Override // java.util.Comparator
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final int compare(com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver r7, com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver r8) {
                /*
                    r6 = this;
                    com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver r7 = (com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver) r7
                    com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver r8 = (com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver) r8
                    android.graphics.Rect r5 = r7.getLocation()
                    android.graphics.Rect r4 = r8.getLocation()
                    X.0Yd9 r3 = r6.b
                    int r2 = r3.LIZLLL
                    r1 = 1
                    r0 = 2
                    if (r2 == r1) goto L36
                    if (r2 == r0) goto L36
                L16:
                    int r1 = r5.top
                    int r0 = r5.bottom
                    int r1 = r1 + r0
                    int r3 = r1 / 2
                    int r1 = r4.top
                    int r0 = r4.bottom
                    int r1 = r1 + r0
                    int r2 = r1 / 2
                L24:
                    int r0 = r2
                    int r0 = r0 - r3
                    int r1 = java.lang.Math.abs(r0)
                    int r0 = r2
                    int r0 = r0 - r2
                    int r0 = java.lang.Math.abs(r0)
                    if (r1 == r0) goto L46
                    int r1 = r1 - r0
                    return r1
                L36:
                    int r0 = r3.LJI
                    if (r0 <= 0) goto L3f
                    int r3 = r5.top
                    int r2 = r4.top
                    goto L24
                L3f:
                    if (r0 >= 0) goto L16
                    int r3 = r5.bottom
                    int r2 = r4.bottom
                    goto L24
                L46:
                    int r1 = r7.LJIIJJI()
                    int r0 = r8.LJIIJJI()
                    int r1 = r1 - r0
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C882650YdA.compare(java.lang.Object, java.lang.Object):int");
            }
        });
        if (arrayList.size() > 0 && arrayList.get(0) != null) {
            ScrollStateObserver scrollStateObserver3 = (ScrollStateObserver) arrayList.get(0);
            if (!this.LJ && this.LJIIJJI != -1) {
                if (scrollStateObserver3.LJIIJJI() / 2 == this.LJIIJJI / 2) {
                    return;
                }
            }
            int iLJIIJJI = scrollStateObserver3.LJIIJJI();
            for (ScrollStateObserver scrollStateObserver4 : this.LIZIZ) {
                if (scrollStateObserver4.LJIIJJI() == iLJIIJJI && LIZ(scrollStateObserver4)) {
                    if (!scrollStateObserver4.LJIILLIIL() && this.LJIIIZ == -1) {
                        scrollStateObserver4.LJIJJLI(this.LIZJ);
                    }
                } else {
                    scrollStateObserver4.LJIJ();
                }
            }
        }
    }

    public C882640Yd9(RecyclerView recyclerView) {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "DoubleColumnGridAutoPlayManager_<init>_handler");
        this.LJIIIIZZ = -1;
        this.LJIIIZ = -1;
        this.LJIIJ = -1;
        this.LJIIJJI = -1;
        this.LJIIL = -1;
        this.LIZ = recyclerView;
        this.LIZLLL = 0;
        this.LJ = true;
        recyclerView.addOnScrollListener(new ASListenerS0S0110000_21(this, 0));
    }

    public final void LJIIJ(int i) {
        if (CollectionUtils.isEmpty(this.LIZIZ)) {
            return;
        }
        for (ScrollStateObserver scrollStateObserver : this.LIZIZ) {
            if (scrollStateObserver.LJIIJJI() == i) {
                scrollStateObserver.LJJII();
                return;
            }
        }
    }

    public final boolean LIZ(ScrollStateObserver scrollStateObserver) {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.LIZ, iArr);
        int i = iArr[1];
        Iterator<ScrollStateObserver> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            if (it.next().getLocation().top <= i) {
                return true;
            }
        }
        int iLIZIZ = LIZIZ();
        Rect location = scrollStateObserver.getLocation();
        Context context = this.LIZ.getContext();
        int screenHeight = UIUtils.getScreenHeight(context);
        int i2 = location.bottom;
        if (i2 > screenHeight) {
            return false;
        }
        int iAbs = Math.abs(iLIZIZ - ((location.top + i2) / 2));
        if (location.top < iLIZIZ || iAbs <= UIUtils.dip2Px(context, 100.0f)) {
            return true;
        }
        return false;
    }

    public final void LJIIJJI(final C874210YBc c874210YBc) {
        c874210YBc.LJIIIZ();
        if (!LIZJ() && this.LJII && this.LJFF && this.LJIIIIZZ < 0) {
            this.LJIIIIZZ = c874210YBc.LJIIJJI();
            View viewLJIILJJIL = c874210YBc.LJIILJJIL();
            if (viewLJIILJJIL == null) {
                return;
            } else {
                TimonTransmit.android_view_View_post(viewLJIILJJIL, new Runnable() { // from class: X.0YdC
                    @Override // java.lang.Runnable
                    public final void run() {
                        C882640Yd9 c882640Yd9 = this.a;
                        ScrollStateObserver scrollStateObserver = c874210YBc;
                        if (c882640Yd9.LIZ(scrollStateObserver)) {
                            scrollStateObserver.LJJII();
                        }
                    }
                });
            }
        }
        if (this.LJIIIZ >= 0 && c874210YBc.LJIIJJI() == this.LJIIIZ) {
            c874210YBc.LJJII();
            this.LJIIIZ = -1;
        }
        c874210YBc.h = this;
        this.LIZIZ.add(c874210YBc);
    }

    public final boolean LJFF(int i, ScrollStateObserver scrollStateObserver) {
        if (this.LJI == 0) {
            return true;
        }
        Rect location = scrollStateObserver.getLocation();
        if (this.LJI > 0) {
            int i2 = location.top;
            if (i2 <= i && i2 >= i - location.height()) {
                return true;
            }
            return false;
        }
        int i3 = location.bottom;
        if (i3 >= i && i3 <= i + location.height()) {
            return true;
        }
        return false;
    }
}
