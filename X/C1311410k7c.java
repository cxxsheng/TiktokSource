package X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Message;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.commonfeed.api.auto.play.TeenAutoPlayApi;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.TeenNotifyAutoPlayNextAweme;
import com.ss.android.ugc.aweme.teen.commonfeed.photos.widget.TeenPhotosViewPager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import t.TimonTransmit;

/* renamed from: X.0k7c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311410k7c {
    public final TeenPhotosViewPager LIZ;
    public final C1308580k33 LIZIZ;
    public final Context LIZJ;
    public final C1311510k7m LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public String LJII;
    public Aweme LJIIIIZZ;
    public final C1019290cWS LJIIIZ;
    public final ArrayList<ImageUrlStruct> LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public C1019310cWU LJIILIIL;
    public InterfaceC1311380k7Z LJIILJJIL;
    public int LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public final C1311430k7e LJIJI;

    public final void LIZLLL() {
        if (!this.LJIJ) {
            LJIIIIZZ(true);
            C1311430k7e c1311430k7e = this.LJIJI;
            if (c1311430k7e.g) {
                c1311430k7e.g = false;
                InterfaceC1311490k7k interfaceC1311490k7k = c1311430k7e.l;
                if (interfaceC1311490k7k != null) {
                    interfaceC1311490k7k.LIZ();
                }
            }
            c1311430k7e.LIZ(false);
            c1311430k7e.k = 0L;
            c1311430k7e.i = 0.0f;
            QmiHandler.removeMessages2(c1311430k7e.a, 10001);
            LIZJ(this, this.LJ, 100.0f, 100.0f, 0L, this.LJIJ, 8);
        }
    }

    public final void LJ() {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SPV pauseLoop task pause ");
        Aweme aweme = this.LJIIIIZZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        Logger.d("TeenPhotos", StringBuilderCache.release(sb));
        C1311430k7e c1311430k7e = this.LJIJI;
        if (c1311430k7e.g) {
            c1311430k7e.LIZ(true);
            c1311430k7e.k = 0L;
            QmiHandler.removeMessages2(c1311430k7e.a, 10001);
        }
    }

    public final void LJIIL() {
        Iterator it = ((LinkedHashMap) this.LJIIIZ.b).keySet().iterator();
        while (it.hasNext()) {
            ((AbstractC1019300cWT) it.next()).LIZIZ();
        }
        this.LJIILL = 0;
        this.LJIIIIZZ = null;
        this.LJ = 0;
        this.LJFF = 0;
        this.LJI = 0;
        LJIIIIZZ(false);
        this.LJIIZILJ = false;
    }

    public final void LIZIZ() {
        String aid;
        InterfaceC1311380k7Z interfaceC1311380k7Z = this.LJIILJJIL;
        if (interfaceC1311380k7Z != null) {
            interfaceC1311380k7Z.onPlayCompleted(this.LJ);
        }
        int size = ((ArrayList) this.LJIIIZ.a).size();
        int i = this.LJI + 1;
        if (!this.LJIIL && size > 1) {
            InterfaceC1311380k7Z interfaceC1311380k7Z2 = this.LJIILJJIL;
            if (interfaceC1311380k7Z2 != null) {
                interfaceC1311380k7Z2.checkNextEnabled();
            }
            if (i >= 10000) {
                LJII(this, 0, false, 0L, false, 12);
                return;
            }
            if (((TeenAutoPlayApi) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(TeenAutoPlayApi.class))).isExperimentEnable() && ((TeenAutoPlayApi) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(TeenAutoPlayApi.class))).getEnableState() && i == size) {
                Aweme aweme = this.LJIIIIZZ;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                EventBusWrapper.post(new TeenNotifyAutoPlayNextAweme(aid));
            }
            LJII(this, i, true, 0L, false, 12);
        }
    }

    public final void LJI() {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SPV resumeLoop task resume ");
        Aweme aweme = this.LJIIIIZZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        Logger.d("TeenPhotos", StringBuilderCache.release(sb));
        C1311430k7e c1311430k7e = this.LJIJI;
        InterfaceC1311460k7h interfaceC1311460k7h = c1311430k7e.f;
        if ((interfaceC1311460k7h != null && !interfaceC1311460k7h.checkTaskEnable()) || !c1311430k7e.g || !c1311430k7e.h) {
            return;
        }
        c1311430k7e.LIZ(false);
        QmiHandler.removeMessages2(c1311430k7e.a, 10001);
        Message messageObtain = Message.obtain();
        messageObtain.what = 10001;
        messageObtain.obj = Float.valueOf(c1311430k7e.i);
        c1311430k7e.a.sendMessage(messageObtain);
    }

    public final void LJIIJJI() {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SPV stopLoop task stop ");
        Aweme aweme = this.LJIIIIZZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        Logger.d("TeenPhotos", StringBuilderCache.release(sb));
        C1311430k7e c1311430k7e = this.LJIJI;
        if (c1311430k7e.g) {
            c1311430k7e.g = false;
            InterfaceC1311490k7k interfaceC1311490k7k = c1311430k7e.l;
            if (interfaceC1311490k7k != null) {
                interfaceC1311490k7k.LIZ();
            }
        }
        c1311430k7e.LIZ(false);
        c1311430k7e.k = 0L;
        c1311430k7e.i = 0.0f;
        QmiHandler.removeMessages2(c1311430k7e.a, 10001);
        this.LJIIZILJ = false;
    }

    public final void LJIIIIZZ(boolean z) {
        if (this.LJIJ == z) {
            return;
        }
        this.LJIJ = z;
    }

    public final void LIZ(Aweme aweme) {
        List<ImageUrlStruct> list;
        List<ImageUrlStruct> list2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenPhotosView bind images: ");
        if (aweme != null) {
            list = aweme.images;
        } else {
            list = null;
        }
        sb.append(list);
        Logger.d("TeenPhotos", StringBuilderCache.release(sb));
        this.LJIIIIZZ = aweme;
        this.LJIIJ.clear();
        if (aweme != null && (list2 = aweme.images) != null) {
            this.LJIIJ.addAll(list2);
        }
        C1019290cWS c1019290cWS = this.LJIIIZ;
        ArrayList<ImageUrlStruct> arrayList = this.LJIIJ;
        ((ArrayList) c1019290cWS.a).clear();
        if (arrayList != null) {
            ((ArrayList) c1019290cWS.a).addAll(arrayList);
        }
        c1019290cWS.notifyDataSetChanged();
        this.LJIILIIL = null;
        LJIIIIZZ(false);
        this.LJIIZILJ = false;
    }

    public static void LJIIIZ(C1311410k7c c1311410k7c, int i) {
        String aid;
        c1311410k7c.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SPV startLoop() ");
        Aweme aweme = c1311410k7c.LJIIIIZZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        Logger.d("TeenPhotos", StringBuilderCache.release(sb));
        c1311410k7c.LJIIIIZZ(false);
        c1311410k7c.LJIIJ(1800L, false);
    }

    public final void LJFF(int i, long j) {
        int size;
        int size2;
        LJIIJJI();
        int currentItem = this.LIZ.getCurrentItem();
        if (i == 0) {
            LJII(this, 0, false, j, false, 8);
        } else {
            if (((ArrayList) this.LJIIIZ.a).size() > 0) {
                size = currentItem % ((ArrayList) this.LJIIIZ.a).size();
            } else {
                size = currentItem;
            }
            if (size != i) {
                if (((ArrayList) this.LJIIIZ.a).size() > 0) {
                    size2 = currentItem % ((ArrayList) this.LJIIIZ.a).size();
                } else {
                    size2 = currentItem;
                }
                LJII(this, (currentItem - size2) + i, false, j, false, 8);
            }
        }
        this.LIZLLL.LIZ.LIZ = 0;
    }

    public C1311410k7c(TeenPhotosViewPager mViewPager, C1308580k33 c1308580k33) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(mViewPager, "mViewPager");
        this.LIZ = mViewPager;
        this.LIZIZ = c1308580k33;
        Context context = mViewPager.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LIZJ = context;
        C1311510k7m c1311510k7m = new C1311510k7m(context);
        this.LIZLLL = c1311510k7m;
        C1019290cWS c1019290cWS = new C1019290cWS(context);
        this.LJIIIZ = c1019290cWS;
        this.LJIIJ = new ArrayList<>();
        this.LJIIJJI = true;
        InterfaceC1311460k7h interfaceC1311460k7h = new InterfaceC1311460k7h() { // from class: X.0k7V
            @Override // X.InterfaceC1311460k7h
            public final boolean checkTaskEnable() {
                InterfaceC1311380k7Z interfaceC1311380k7Z = this.LIZ.LJIILJJIL;
                boolean z = false;
                if (interfaceC1311380k7Z != null && !interfaceC1311380k7Z.checkTaskEnable()) {
                    z = true;
                }
                return !z;
            }

            @Override // X.InterfaceC1311460k7h
            public final void LIZ(float f, long j, float f2) {
                String aid;
                C1311410k7c c1311410k7c = this.LIZ;
                c1311410k7c.LJIIZILJ = true;
                C1311410k7c.LIZJ(c1311410k7c, c1311410k7c.LJ, f, f2, j, false, 16);
                if (f == 100.0f) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SPV gotoNextProgress() mStopByDrag:");
                    sb.append(this.LIZ.LJIJ);
                    sb.append(' ');
                    Aweme aweme = this.LIZ.LJIIIIZZ;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    Logger.d("TeenPhotos", StringBuilderCache.release(sb));
                    this.LIZ.LIZIZ();
                }
            }
        };
        C1311430k7e c1311430k7e = new C1311430k7e();
        c1311430k7e.f = interfaceC1311460k7h;
        c1311430k7e.l = new InterfaceC1311490k7k() { // from class: X.0k7j
            @Override // X.InterfaceC1311490k7k
            public final void LIZ() {
                this.LIZ.getClass();
            }
        };
        this.LJIJI = c1311430k7e;
        ViewPager.OnPageChangeListener onPageChangeListener = new ViewPager.OnPageChangeListener() { // from class: X.0k7d
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                if (i != 0) {
                    if (i == 1) {
                        C1311410k7c c1311410k7c = this.a;
                        c1311410k7c.LIZLLL.LIZ.LIZLLL = false;
                        c1311410k7c.LJIIL = true;
                        return;
                    }
                    return;
                }
                C1311410k7c c1311410k7c2 = this.a;
                C1318610kJE c1318610kJE = c1311410k7c2.LIZLLL.LIZ;
                c1318610kJE.LIZLLL = false;
                c1318610kJE.LIZ = 0;
                c1311410k7c2.LJIIL = false;
            }

            /* JADX WARN: Removed duplicated region for block: B:113:0x023d  */
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onPageSelected(int r16) {
                /*
                    Method dump skipped, instructions count: 663
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1311420k7d.onPageSelected(int):void");
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                int size;
                C1311410k7c c1311410k7c = this.a;
                if (((ArrayList) c1311410k7c.LJIIIZ.a).size() > 0) {
                    size = i % ((ArrayList) c1311410k7c.LJIIIZ.a).size();
                } else {
                    size = i;
                }
                if (i == 0 && f == 0.0f && this.a.LJIIJJI) {
                    onPageSelected(size);
                }
            }
        };
        mViewPager.setAdapter(c1019290cWS);
        mViewPager.addOnPageChangeListener(onPageChangeListener);
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            declaredField.set(mViewPager, c1311510k7m);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ph.w.StoryViewPagerScroller", "invpag1scr1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        mViewPager.setOffscreenPageLimit(2);
        mViewPager.setScrollListener(new InterfaceC1311520k7n() { // from class: X.0k7i
            @Override // X.InterfaceC1311520k7n
            public final void LIZ() {
                this.LIZ.LIZLLL();
            }
        });
        mViewPager.setISlidesPhotosViewPagerInterceptor(new InterfaceC1312040k8d() { // from class: X.0k7g
            @Override // X.InterfaceC1312040k8d
            public final boolean LIZ() {
                if (this.LIZ.LJ == 0) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1312040k8d
            public final boolean LIZIZ() {
                int size;
                List<ImageUrlStruct> list;
                C1311410k7c c1311410k7c = this.LIZ;
                int i = c1311410k7c.LJ;
                Aweme aweme = c1311410k7c.LJIIIIZZ;
                if (aweme != null && (list = aweme.images) != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                if (i != size - 1) {
                    return false;
                }
                return true;
            }
        });
        this.LIZLLL.LIZIZ = 700;
    }

    public final void LJIIJ(long j, boolean z) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SPV startProgressTask duration:");
        sb.append(j);
        sb.append(" currentP:");
        sb.append(this.LJ);
        sb.append(' ');
        Aweme aweme = this.LJIIIIZZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        Logger.d("TeenPhotos", StringBuilderCache.release(sb));
        C1311430k7e c1311430k7e = this.LJIJI;
        InterfaceC1311460k7h interfaceC1311460k7h = c1311430k7e.f;
        if (interfaceC1311460k7h != null && !interfaceC1311460k7h.checkTaskEnable()) {
            return;
        }
        if (z) {
            if (c1311430k7e.g) {
                c1311430k7e.g = false;
                InterfaceC1311490k7k interfaceC1311490k7k = c1311430k7e.l;
                if (interfaceC1311490k7k != null) {
                    interfaceC1311490k7k.LIZ();
                }
            }
            c1311430k7e.LIZ(false);
            c1311430k7e.k = 0L;
            c1311430k7e.i = 0.0f;
            QmiHandler.removeMessages2(c1311430k7e.a, 10001);
        }
        boolean z2 = c1311430k7e.g;
        if (z2 && !c1311430k7e.h) {
            return;
        }
        c1311430k7e.e = true;
        if (j > 0) {
            c1311430k7e.b = j;
            c1311430k7e.d = (c1311430k7e.c / j) * 100.0f;
        }
        if (!z2) {
            c1311430k7e.g = true;
            InterfaceC1311490k7k interfaceC1311490k7k2 = c1311430k7e.l;
            if (interfaceC1311490k7k2 != null) {
                interfaceC1311490k7k2.LIZ();
            }
        }
        QmiHandler.removeMessages2(c1311430k7e.a, 10001);
        c1311430k7e.k = System.currentTimeMillis();
        Message messageObtain = Message.obtain();
        messageObtain.what = 10001;
        messageObtain.obj = Float.valueOf(0.0f);
        c1311430k7e.a.sendMessage(messageObtain);
    }

    public static void LJII(final C1311410k7c c1311410k7c, final int i, final boolean z, long j, boolean z2, int i2) throws Resources.NotFoundException {
        if ((i2 & 4) != 0) {
            j = 0;
        }
        if ((i2 & 8) == 0 && z2) {
            c1311410k7c.LJIILLIIL = true;
        }
        c1311410k7c.LIZLLL.LIZ.LIZLLL = z;
        if (j > 0) {
            TimonTransmit.android_view_View_postDelayed(c1311410k7c.LIZ, new Runnable() { // from class: X.0k7f
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    this.a.LIZ.setCurrentItem(i, z);
                }
            }, j);
        } else {
            c1311410k7c.LIZ.setCurrentItem(i, z);
        }
    }

    public static void LIZJ(C1311410k7c c1311410k7c, int i, float f, float f2, long j, boolean z, int i2) {
        if ((i2 & 8) != 0) {
            j = 300;
        }
        InterfaceC1311380k7Z interfaceC1311380k7Z = c1311410k7c.LJIILJJIL;
        if (interfaceC1311380k7Z != null) {
            interfaceC1311380k7Z.LIZ(f2, j, i);
        }
    }
}
