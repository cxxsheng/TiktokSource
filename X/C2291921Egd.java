package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Scroller;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.banner.BannerViewPager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import t.TimonTransmit;

/* renamed from: X.1Egd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2291921Egd extends FrameLayout implements ViewPager.OnPageChangeListener {
    public final BannerViewPager A;
    public final LinearLayout B;
    public C2291931Ege C;
    public ViewPager.OnPageChangeListener D;
    public boolean E;
    public final List<LynxUI> F;
    public final RunnableC2291941Egf G;
    public Method H;
    public Field I;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public String f4837m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f4838t;
    public int u;
    public int v;
    public int w;
    public int x;
    public int y;
    public final List<View> z;

    public final void LJIIIIZZ() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.G);
        TimonTransmit.android_view_View_postDelayed(this, this.G, this.e);
    }

    public final boolean LIZLLL() {
        if (this.E && this.o && LiveAudienceAvatarConfig.DEFAULT.equals(this.f4837m) && ((CopyOnWriteArrayList) this.F).size() == 2) {
            return true;
        }
        return false;
    }

    public final void LJ() {
        try {
            if (this.I == null) {
                Field declaredField = ViewPager.class.getDeclaredField("mFirstLayout");
                this.I = declaredField;
                declaredField.setAccessible(true);
            }
            this.I.set(this.A, Boolean.TRUE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.ban.Banner", "reFirstLayout", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final void LIZJ() {
        int i;
        if (this.C != null) {
            Iterator it = ((ArrayList) this.z).iterator();
            while (it.hasNext()) {
                ((View) it.next()).setBackground(LIZ(this.v));
            }
            int i2 = this.w;
            if (i2 >= 0 && i2 < ((ArrayList) this.z).size()) {
                i = this.w;
            } else {
                i = 0;
            }
            if (((ArrayList) this.z).size() > 0) {
                ((View) ((ArrayList) this.z).get(i)).setBackground(LIZ(this.u));
                this.x = this.A.getCurrentItem();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.1Ege] */
    public final void LJII() throws Resources.NotFoundException {
        int i;
        LJFF(this.g, this.h, this.i, this.f4837m);
        boolean z = this.q;
        this.q = z;
        BannerViewPager bannerViewPager = this.A;
        if (bannerViewPager != null) {
            bannerViewPager.setScrollable(z);
        }
        if (this.C == null) {
            this.C = new PagerAdapter() { // from class: X.1Ege
                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getItemPosition(Object obj) {
                    return -2;
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final boolean isViewFromObject(View view, Object obj) {
                    return view == obj;
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getCount() {
                    C2291921Egd c2291921Egd = this.a;
                    if (c2291921Egd.o) {
                        return c2291921Egd.a;
                    }
                    return ((CopyOnWriteArrayList) c2291921Egd.F).size();
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final float getPageWidth(int i2) {
                    if (this.a.f4837m.equals("multi-pages")) {
                        int i3 = this.a.y;
                        if (i3 == 0) {
                            return 1.0f;
                        }
                        return r0.l / i3;
                    }
                    if (!this.a.f4837m.equals("carousel")) {
                        return 1.0f;
                    }
                    return 0.8f;
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final Object instantiateItem(ViewGroup viewGroup, int i2) {
                    boolean z2;
                    View view;
                    int iLJIIIZ = this.a.LJIIIZ(i2);
                    C2291921Egd c2291921Egd = this.a;
                    if (((CopyOnWriteArrayList) c2291921Egd.F).size() == 0) {
                        view = new View(c2291921Egd.getContext());
                    } else {
                        LynxUI lynxUI = (LynxUI) ((CopyOnWriteArrayList) c2291921Egd.F).get(iLJIIIZ);
                        View view2 = lynxUI.getView();
                        FrameLayout frameLayout = new FrameLayout(c2291921Egd.getContext());
                        if (view2 instanceof ViewGroup) {
                            if (lynxUI.getOverflow() == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            frameLayout.setClipChildren(z2);
                        }
                        if (view2.getParent() instanceof ViewGroup) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) view2.getParent(), view2);
                        }
                        if (c2291921Egd.E) {
                            view2.setTag("swiper_lynx_view_tag");
                        }
                        frameLayout.addView(view2);
                        View view3 = new View(c2291921Egd.getContext());
                        frameLayout.addView(view3, new FrameLayout.LayoutParams(-1, -1));
                        if (!c2291921Egd.r) {
                            view3.setBackgroundColor(c2291921Egd.f4838t);
                            view3.setTag("swiper_item_mask_tag");
                        }
                        view = frameLayout;
                        if (c2291921Egd.E) {
                            frameLayout.setTag(Integer.valueOf(i2));
                            view = frameLayout;
                        }
                    }
                    viewGroup.addView(view);
                    return view;
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final void destroyItem(ViewGroup viewGroup, int i2, Object obj) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (View) obj);
                }
            };
            this.A.addOnPageChangeListener(this);
            this.A.setAdapter(this.C);
        }
        int i2 = this.w;
        if (i2 < 0 || i2 >= ((CopyOnWriteArrayList) this.F).size()) {
            this.w = 0;
        }
        if (this.o) {
            i = (this.a / 2) + this.w;
        } else {
            i = this.w;
        }
        boolean z2 = this.s;
        try {
            LJ();
            if (this.H == null) {
                Class cls = Boolean.TYPE;
                Method declaredMethod = ViewPager.class.getDeclaredMethod("setCurrentItemInternal", Integer.TYPE, cls, cls);
                this.H = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.H, this.A, new Object[]{Integer.valueOf(i), Boolean.valueOf(z2), Boolean.TRUE});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xe.ban.Banner", "setCurrentItemInternal", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            this.A.setCurrentItem(i, z2);
        }
        if (this.p) {
            LJIIIIZZ();
        }
    }

    public void setOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.D = onPageChangeListener;
    }

    public void setTwoItemCircularSwipe(boolean z) {
        this.E = z;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.D;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(i);
        }
    }

    public void setLayerTextureType(int i) {
        this.A.setLayerType(i, null);
    }

    public static GradientDrawable LIZ(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    public void setOverflow(int i) {
        boolean z = false;
        if (i == 0) {
            this.A.setLayerType(0, null);
        } else {
            z = true;
        }
        setClipChildren(z);
    }

    public final void LJI(final int i) {
        C2291931Ege c2291931Ege;
        this.w = i;
        if (LJIIIZ(this.A.getCurrentItem()) == i && (c2291931Ege = this.C) != null && c2291931Ege.getCount() > 0) {
            return;
        }
        C2291931Ege c2291931Ege2 = this.C;
        if (c2291931Ege2 != null && i < c2291931Ege2.getCount()) {
            TimonTransmit.android_view_View_post(this.A, new Runnable() { // from class: X.1Egg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    C2291921Egd c2291921Egd = this.b;
                    if (c2291921Egd.o) {
                        int currentItem = c2291921Egd.A.getCurrentItem();
                        C2291921Egd c2291921Egd2 = this.b;
                        c2291921Egd2.A.setCurrentItem((i + currentItem) - c2291921Egd2.LJIIIZ(currentItem), this.b.s);
                    } else {
                        c2291921Egd.w = Math.max(Math.min(c2291921Egd.w, ((CopyOnWriteArrayList) c2291921Egd.F).size()), 0);
                        C2291921Egd c2291921Egd3 = this.b;
                        c2291921Egd3.A.setCurrentItem(c2291921Egd3.w, c2291921Egd3.s);
                    }
                }
            });
        } else {
            TimonTransmit.android_view_View_postDelayed(this.A, new Runnable() { // from class: X.1Egi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    this.a.LJII();
                }
            }, 200L);
        }
    }

    public final int LJIIIZ(int i) {
        if (((CopyOnWriteArrayList) this.F).size() != 0 && this.o) {
            int i2 = i - (this.a / 2);
            int iAbs = Math.abs(i2) % ((CopyOnWriteArrayList) this.F).size();
            if (i2 >= 0 || iAbs == 0) {
                return iAbs;
            }
            return ((CopyOnWriteArrayList) this.F).size() - iAbs;
        }
        return i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.p) {
            int action = motionEvent.getAction();
            if (action != 1 && action != 3 && action != 4) {
                if (action == 0) {
                    TimonTransmit.android_view_View_removeCallbacks(this, this.G);
                }
            } else {
                LJIIIIZZ();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.xe.ban.Banner", "com_bytedance_ies_xelement_banner_Banner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.1Egf] */
    public C2291921Egd(Context context) throws Throwable {
        super(context, null, 0);
        this.a = 5000;
        this.b = 5;
        this.c = 20;
        this.d = 20;
        this.e = 5000;
        this.f = LivePhotoEditExperiments.DEFAULT;
        this.g = 10;
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.l = 1;
        this.f4837m = LiveAudienceAvatarConfig.DEFAULT;
        this.n = true;
        this.o = true;
        this.p = true;
        this.q = true;
        this.r = true;
        this.s = true;
        this.f4838t = Color.argb(128, 0, 0, 0);
        this.u = Color.argb(255, 255, 255, 255);
        this.v = Color.argb(89, 255, 255, 255);
        this.w = 0;
        this.x = 0;
        this.y = 0;
        this.E = false;
        this.F = new CopyOnWriteArrayList();
        this.G = new Runnable() { // from class: X.1Egf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                boolean z;
                int i;
                C2291921Egd c2291921Egd = this.a;
                if (c2291921Egd.p) {
                    if (c2291921Egd.o) {
                        if (!c2291921Egd.f4837m.equals("coverflow") && !this.a.f4837m.equals("flat-coverflow")) {
                            z = false;
                        } else {
                            z = true;
                        }
                        int size = ((CopyOnWriteArrayList) this.a.F).size();
                        if (this.a.LIZLLL()) {
                            i = 2;
                        } else {
                            i = 3;
                        }
                        if (size <= 5 && (z || size < i)) {
                            return;
                        }
                        int currentItem = this.a.A.getCurrentItem() + 1;
                        C2291921Egd c2291921Egd2 = this.a;
                        int i2 = c2291921Egd2.a;
                        if (currentItem >= i2) {
                            c2291921Egd2.A.setCurrentItem(i2 / 2, false);
                        } else {
                            c2291921Egd2.A.setCurrentItem(currentItem, c2291921Egd2.s);
                        }
                        C2291921Egd c2291921Egd3 = this.a;
                        TimonTransmit.android_view_View_postDelayed(c2291921Egd3, c2291921Egd3.G, c2291921Egd3.e);
                        return;
                    }
                    int currentItem2 = c2291921Egd.A.getCurrentItem() + 1;
                    if (currentItem2 >= this.a.A.getAdapter().getCount()) {
                        this.a.A.setCurrentItem(0, false);
                        C2291921Egd c2291921Egd4 = this.a;
                        TimonTransmit.android_view_View_postDelayed(c2291921Egd4, c2291921Egd4.G, c2291921Egd4.e);
                    } else {
                        C2291921Egd c2291921Egd5 = this.a;
                        c2291921Egd5.A.setCurrentItem(currentItem2, c2291921Egd5.s);
                        C2291921Egd c2291921Egd6 = this.a;
                        TimonTransmit.android_view_View_postDelayed(c2291921Egd6, c2291921Egd6.G, c2291921Egd6.e);
                    }
                }
            }
        };
        this.z = new ArrayList();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4503, this, true);
        BannerViewPager bannerViewPager = (BannerViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bm9);
        this.A = bannerViewPager;
        this.B = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dl4);
        try {
            Field declaredField = ViewPager.class.getDeclaredField("mScroller");
            declaredField.setAccessible(true);
            final Context context2 = bannerViewPager.getContext();
            declaredField.set(bannerViewPager, new Scroller(context2) { // from class: X.1Egh
                @Override // android.widget.Scroller
                public final void startScroll(int i, int i2, int i3, int i4) {
                    super.startScroll(i, i2, i3, i4, this.LIZ.f);
                }

                @Override // android.widget.Scroller
                public final void startScroll(int i, int i2, int i3, int i4, int i5) {
                    super.startScroll(i, i2, i3, i4, this.LIZ.f);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.ban.Banner", "invpag1scr1", "java/lang/Exception", ProfileManager.VERSION);
            LLog.e("Banner", e.getMessage());
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.D;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(LJIIIZ(i));
        }
        if (this.n) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.c, this.d);
            int i2 = this.b;
            layoutParams.leftMargin = i2;
            layoutParams.rightMargin = i2;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.c, this.d);
            int i3 = this.b;
            layoutParams2.leftMargin = i3;
            layoutParams2.rightMargin = i3;
            int iLJIIIZ = LJIIIZ(this.x);
            int iLJIIIZ2 = LJIIIZ(i);
            if (((CopyOnWriteArrayList) this.F).size() == 0) {
                iLJIIIZ2 = 0;
            }
            if (!((ArrayList) this.z).isEmpty()) {
                List<View> list = this.z;
                if (iLJIIIZ >= 0 && iLJIIIZ < ((ArrayList) list).size()) {
                    List<View> list2 = this.z;
                    if (iLJIIIZ2 >= 0 && iLJIIIZ2 < ((ArrayList) list2).size()) {
                        ((View) ((ArrayList) this.z).get(iLJIIIZ)).setBackground(LIZ(this.v));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) ((ArrayList) this.z).get(iLJIIIZ), layoutParams2);
                        ((View) ((ArrayList) this.z).get(iLJIIIZ2)).setBackground(LIZ(this.u));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) ((ArrayList) this.z).get(iLJIIIZ2), layoutParams);
                        this.x = i;
                    }
                }
            }
        }
    }

    public final void LIZIZ(int i, View view) {
        int iLJIIIZ;
        List<LynxUI> list;
        View view2;
        if ((view instanceof ViewGroup) && view.findViewWithTag("swiper_lynx_view_tag") == null && (iLJIIIZ = LJIIIZ(i)) >= 0 && (list = this.F) != null && ((CopyOnWriteArrayList) list).size() != 0 && iLJIIIZ < ((CopyOnWriteArrayList) this.F).size() && (view2 = ((LynxUI) ((CopyOnWriteArrayList) this.F).get(iLJIIIZ)).getView()) != null) {
            if (view2.getParent() instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) view2.getParent(), view2);
            }
            ((ViewGroup) view).addView(view2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0112 A[PHI: r5
      0x0112: PHI (r5v1 android.view.View) = 
      (r5v0 android.view.View)
      (r5v4 android.view.View)
      (r5v4 android.view.View)
      (r5v4 android.view.View)
      (r5v4 android.view.View)
     binds: [B:58:0x010e, B:26:0x006b, B:28:0x0073, B:30:0x007d, B:34:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageScrolled(int r8, float r9, int r10) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2291921Egd.onPageScrolled(int, float, int):void");
    }

    public final void LJFF(int i, int i2, int i3, String str) throws Resources.NotFoundException {
        int i4;
        C2291931Ege c2291931Ege = this.C;
        if (c2291931Ege != null) {
            c2291931Ege.notifyDataSetChanged();
        }
        if (!str.equals("coverflow") && !str.equals("flat-coverflow")) {
            if (str.equals("multi-pages")) {
                this.A.setClipToPadding(false);
                int i5 = this.j;
                if (i5 >= 0 && (i4 = this.k) >= 0) {
                    this.A.setPadding(i5, 0, i4, 0);
                }
                this.A.setPageMargin(i);
                this.A.setOffscreenPageLimit(1);
                return;
            }
            this.A.setPageMargin(i);
            ViewGroup.LayoutParams layoutParams = this.A.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams.rightMargin = 0;
            }
            this.A.setOffscreenPageLimit(1);
            this.A.setPageTransformer(false, null);
            return;
        }
        this.A.setClipToPadding(false);
        int i6 = this.y / 5;
        if (i2 >= 0 && i3 >= 0) {
            this.A.setPadding(i2 + i, 0, i3 + i, 0);
        } else {
            this.A.setPadding(i6, 0, i6, 0);
        }
        this.A.setPageMargin(i);
        this.A.setOffscreenPageLimit(2);
        if (!str.equals("coverflow")) {
            return;
        }
        this.A.setPageTransformer(false, new ViewPager.PageTransformer() { // from class: X.19Lp
            @Override // androidx.viewpager.widget.ViewPager.PageTransformer
            public final void transformPage(View view, float f) {
                float f2;
                View view2 = (View) view.getParent();
                int left = (view.getLeft() - view2.getPaddingLeft()) - view2.getScrollX();
                int measuredWidth = (view2.getMeasuredWidth() - view2.getPaddingLeft()) - view2.getPaddingRight();
                if (measuredWidth != 0) {
                    f2 = left / measuredWidth;
                } else {
                    f2 = 0.0f;
                }
                float fMin = Math.min(9.0f, Math.max(-9.0f, f2 * 9.0f));
                view.setCameraDistance(1280.0f);
                view.setRotationY(-fMin);
            }
        });
    }
}
