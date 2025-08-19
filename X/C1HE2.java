package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.fp.compat.ConsumerC;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.gallery.transfer.BounceBackViewPager;
import com.ss.android.ugc.aweme.commerce.sdk.gallery.view.indicator.NumberIndicator;
import com.ss.android.ugc.aweme.commerce.sdk.gallery.view.indicator.TitleIndicator;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.1HE2, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HE2 extends FrameLayout implements InterfaceC291300BNd {
    public C2358511HDy a;
    public BounceBackViewPager b;
    public C1HE1 c;
    public C1025700cgn d;
    public C1HEH e;
    public final Set<Integer> f;
    public C1HEA g;
    public final Context h;
    public final int i;
    public float j;
    public boolean k;
    public final C1036450cy8 l;

    /* renamed from: m, reason: collision with root package name */
    public final C1HEF f4966m;
    public final C1HE4 n;

    public Context getActivityContext() {
        return this.h;
    }

    public C1HED getTransAdapter() {
        return this.c;
    }

    public C1025700cgn getTransConfig() {
        return this.d;
    }

    public C1HEL getTransListener() {
        return this.n;
    }

    public C1025700cgn getTransferConfig() {
        return this.d;
    }

    public ViewPager getViewPager() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public int getCurrentPosition() {
        return this.b.getCurrentItem() % this.d.LJIJJ;
    }

    public final void LJFF() {
        View view;
        ViewGroup viewGroup;
        this.k = false;
        ((HashSet) this.f).clear();
        C1HEE c1hee = this.d.LJIIJJI;
        if (c1hee != null && (view = c1hee.LIZ) != null && (viewGroup = (ViewGroup) view.getParent()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c1hee.LIZ);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        C1HE3 c1he3 = (C1HE3) this.e;
        c1he3.getClass();
        try {
            c1he3.a.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.gal.tra.tra37", "ores6", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        c1he3.d = false;
    }

    public final void LIZ() {
        C1025700cgn c1025700cgn = this.d;
        C1HEE c1hee = c1025700cgn.LJIIJJI;
        if (c1hee != null) {
            if (c1025700cgn.LJIJJ >= 1 || c1025700cgn.LJIILL) {
                c1hee.LIZLLL = this;
                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d076c, (ViewGroup) null);
                c1hee.LIZ = viewInflate;
                c1hee.LIZIZ = (NumberIndicator) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uin);
                c1hee.LIZJ = (TitleIndicator) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1hee.LIZ, R.id.uk__res_0x7f0a8722);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.gravity = 80;
                addView(c1hee.LIZ, layoutParams);
                BounceBackViewPager bounceBackViewPager = this.b;
                c1hee.LIZ.setVisibility(0);
                int i = ((C1HE2) c1hee.LIZLLL).getTransferConfig().LJIJJ;
                c1hee.LIZIZ.setRealSize(i);
                c1hee.LIZIZ.setViewPager(bounceBackViewPager);
                if (i <= 1) {
                    c1hee.LIZIZ.setVisibility(8);
                } else {
                    c1hee.LIZIZ.setVisibility(0);
                }
                TitleIndicator titleIndicator = c1hee.LIZJ;
                if (titleIndicator != null) {
                    InterfaceC291300BNd interfaceC291300BNd = c1hee.LIZLLL;
                    titleIndicator.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(titleIndicator.getContext().getResources(), R.color.TextPrimary));
                    titleIndicator.setTextSize(17.0f);
                    titleIndicator.a = interfaceC291300BNd;
                    if (bounceBackViewPager != null && bounceBackViewPager.getAdapter() != null && titleIndicator.a != null) {
                        titleIndicator.setVisibility(0);
                        bounceBackViewPager.removeOnPageChangeListener(titleIndicator.b);
                        bounceBackViewPager.addOnPageChangeListener(titleIndicator.b);
                        titleIndicator.b.onPageSelected(bounceBackViewPager.getCurrentItem());
                    }
                }
            }
        }
    }

    public void setOnLayoutResetListener(C1HEH c1heh) {
        this.e = c1heh;
    }

    public final int LIZJ(float f) {
        int i = this.d.LIZJ;
        return Color.argb(Math.round(f), Color.red(i), Color.green(i), Color.blue(i));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0cy8] */
    public C1HE2(Context context) {
        super(context);
        this.i = 1;
        this.l = new ViewPager.SimpleOnPageChangeListener() { // from class: X.0cy8
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                C1HE2 c1he2 = this.a;
                C1025700cgn c1025700cgn = c1he2.d;
                int i2 = c1025700cgn.LJIJJ;
                int i3 = 1;
                if (i == i2) {
                    c1he2.LIZIZ(i - 1);
                    return;
                }
                c1025700cgn.LIZ = i % i2;
                if (!c1025700cgn.LJ) {
                    while (true) {
                        C1HE2 c1he22 = this.a;
                        if (i3 > c1he22.i) {
                            break;
                        }
                        c1he22.LJ(i, i3);
                        i3++;
                    }
                } else {
                    c1he2.LJ(i, 0);
                }
                C1HE2 c1he23 = this.a;
                InterfaceC1032150crC interfaceC1032150crC = c1he23.d.LJIJ;
                if (interfaceC1032150crC == null) {
                    return;
                }
                interfaceC1032150crC.LIZ(c1he23.b.getCurrentItem());
            }
        };
        this.f4966m = new C1HEF(this);
        this.n = new C1HE4(this);
        this.h = context;
        this.f = new HashSet();
    }

    public final boolean LIZIZ(int i) {
        C2358511HDy c2358511HDy;
        View view;
        if (this.k || ((c2358511HDy = this.a) != null && c2358511HDy.getState() == 2)) {
            return false;
        }
        InterfaceC1027200cjD interfaceC1027200cjD = this.d.LJIILLIIL;
        if (interfaceC1027200cjD != null) {
            interfaceC1027200cjD.LIZ(i);
        }
        int i2 = this.d.LJFF;
        C2358511HDy c2358511HDyLIZ = null;
        if (i2 > 0 && i >= i2) {
            this.a = null;
        } else {
            C2358521HDz c2358521HDz = new C2358521HDz(this);
            C1025700cgn transConfig = getTransConfig();
            List arrayList = transConfig.LJI;
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            if (arrayList.size() > i && arrayList.get(i) != null) {
                c2358511HDyLIZ = c2358521HDz.LIZ((ImageView) arrayList.get(i));
                c2358521HDz.LIZJ(transConfig.LJIIIIZZ.get(i), c2358511HDyLIZ, false);
                addView(c2358511HDyLIZ, 1);
            }
            this.a = c2358511HDyLIZ;
        }
        if (this.a == null) {
            LJFF();
        } else {
            this.b.setVisibility(4);
        }
        C1025700cgn c1025700cgn = this.d;
        C1HEE c1hee = c1025700cgn.LJIIJJI;
        if (c1hee != null && ((c1025700cgn.LJIJJ >= 2 || c1025700cgn.LJIILL) && (view = c1hee.LIZ) != null)) {
            view.setVisibility(8);
        }
        return true;
    }

    public final void LIZLLL(int i) {
        C2358511HDy c2358511HDy;
        int size = i % this.d.LJII.size();
        C2358521HDz c2358521HDz = new C2358521HDz(this);
        C1HED transAdapter = getTransAdapter();
        C1025700cgn transConfig = getTransConfig();
        FrameLayout frameLayout = ((C1HE1) getTransAdapter()).e.get(size);
        if (frameLayout != null) {
            int childCount = frameLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(frameLayout, i2);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ImageView) {
                    c2358511HDy = (C2358511HDy) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    break;
                }
            }
            c2358511HDy = null;
        } else {
            c2358511HDy = null;
        }
        C1HEG c1hegLIZ = transConfig.LIZ();
        C1041780d6j c1041780d6j = transConfig.LJIIJ;
        FrameLayout frameLayout2 = ((C1HE1) transAdapter).e.get(size);
        c1041780d6j.getClass();
        Context context = frameLayout2.getContext();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        DmtLoadingLayout dmtLoadingLayout = new DmtLoadingLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtLoadingLayout, layoutParams);
        frameLayout2.addView(dmtLoadingLayout, frameLayout2.getChildCount());
        c1041780d6j.LIZ.put(size, dmtLoadingLayout);
        dmtLoadingLayout.setVisibility(0);
        if (transConfig.LJ) {
            c2358521HDz.LIZLLL(c2358511HDy.getDrawable(), size, c2358511HDy, c1041780d6j);
            return;
        }
        String str = transConfig.LJIIIIZZ.get(size);
        final C1777110wEk c1777110wEk = (C1777110wEk) c1hegLIZ;
        c1777110wEk.getClass();
        if (FrescoHelper.isDownloaded(Uri.parse(str))) {
            final C1HEB c1heb = new C1HEB(size, c1041780d6j, c2358521HDz, transConfig, c2358511HDy);
            FrescoHelper.loadBitmapSynchronized(new UrlModel(), 0, 0, new ConsumerC() { // from class: X.1HE8
                @Override // com.ss.android.ugc.aweme.base.fp.compat.ConsumerC
                public final void accept(Object obj) {
                    C1777110wEk c1777110wEk2 = c1777110wEk;
                    C1HEJ c1hej = c1heb;
                    Bitmap bitmap = (Bitmap) obj;
                    c1777110wEk2.getClass();
                    if (c1hej != null) {
                        if (bitmap != null && !bitmap.isRecycled()) {
                            C1HEB c1heb2 = (C1HEB) c1hej;
                            c1heb2.LIZ.LIZLLL(new BitmapDrawable(C1777110wEk.LIZIZ(bitmap)), c1heb2.LIZJ, c1heb2.LIZLLL, c1heb2.LJ);
                            return;
                        }
                        C1HEB c1heb3 = (C1HEB) c1hej;
                        C2358521HDz c2358521HDz2 = c1heb3.LIZ;
                        C1025700cgn c1025700cgn = c1heb3.LIZIZ;
                        c2358521HDz2.LIZLLL(c1025700cgn.LIZIZ(c2358521HDz2.LIZIZ), c1heb3.LIZJ, c1heb3.LIZLLL, c1heb3.LJ);
                    }
                }
            });
        } else {
            c2358521HDz.LIZLLL(transConfig.LIZIZ(c2358521HDz.LIZIZ), size, c2358511HDy, c1041780d6j);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C2358511HDy c2358511HDy;
        C1HEA c1hea;
        boolean zOnInterceptTouchEvent = true;
        if (motionEvent.getPointerCount() == 1 && (c2358511HDy = this.a) != null && !c2358511HDy.v && !c2358511HDy.w && (c1hea = this.g) != null && motionEvent.getPointerCount() == 1) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2 || motionEvent.getRawY() - c1hea.LIZLLL <= c1hea.LJFF) {
                    }
                } else {
                    c1hea.LIZLLL = 0.0f;
                }
            } else {
                c1hea.LIZJ = motionEvent.getRawX();
                c1hea.LIZLLL = motionEvent.getRawY();
                VelocityTracker velocityTracker = c1hea.LIZIZ;
                if (velocityTracker == null) {
                    c1hea.LIZIZ = VelocityTracker.obtain();
                } else {
                    velocityTracker.clear();
                }
                c1hea.LIZIZ.addMovement(motionEvent);
            }
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.gal.tra.TransferLayout", "com_ss_android_ugc_aweme_commerce_sdk_gallery_transfer_TransferLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        C1HEA c1hea = this.g;
        if (c1hea != null) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3 && (velocityTracker = c1hea.LIZIZ) != null) {
                            velocityTracker.recycle();
                            c1hea.LIZIZ = null;
                        }
                    } else {
                        c1hea.LIZIZ.addMovement(motionEvent);
                        float rawX = motionEvent.getRawX() - c1hea.LIZJ;
                        float rawY = motionEvent.getRawY() - c1hea.LIZLLL;
                        float fAbs = Math.abs(rawY);
                        float fMax = Math.max(1.0f - ((fAbs / c1hea.LIZ.getHeight()) * 1.2f), 0.6f);
                        c1hea.LJ = fMax;
                        float f = 1.0f - fMax;
                        float height = f * f * c1hea.LIZ.getHeight() * 0.5f;
                        c1hea.LIZ.j = 255.0f - (Math.min((fAbs / r1.getHeight()) * 2.4f, 0.8f) * 255.0f);
                        C1HE2 c1he2 = c1hea.LIZ;
                        float f2 = c1he2.j;
                        if (f2 < 0.0f) {
                            f2 = 0.0f;
                        }
                        c1he2.j = f2;
                        BounceBackViewPager bounceBackViewPager = c1he2.b;
                        if (bounceBackViewPager.getTranslationY() >= 0.0f) {
                            C1HE2 c1he22 = c1hea.LIZ;
                            c1he22.setBackgroundColor(c1he22.LIZJ(c1he22.j));
                            c1hea.LIZ.getTransferConfig().LJIIJJI.LIZ.setAlpha(Math.round(c1hea.LIZ.j) / 255.0f);
                            bounceBackViewPager.setTranslationX(rawX);
                            bounceBackViewPager.setTranslationY(rawY - height);
                            bounceBackViewPager.setScaleX(c1hea.LJ);
                            bounceBackViewPager.setScaleY(c1hea.LJ);
                        } else {
                            C1HE2 c1he23 = c1hea.LIZ;
                            c1he23.setBackgroundColor(c1he23.getTransConfig().LIZJ);
                            c1hea.LIZ.getTransferConfig().LJIIJJI.LIZ.setAlpha(255 / 255.0f);
                            bounceBackViewPager.setTranslationX(rawX);
                            bounceBackViewPager.setTranslationY(rawY);
                        }
                    }
                } else {
                    c1hea.LIZIZ.addMovement(motionEvent);
                    c1hea.LIZIZ.computeCurrentVelocity(1000);
                    if (c1hea.LIZ.b.getTranslationY() > 0.0f) {
                        C1HE2 c1he24 = c1hea.LIZ;
                        c1he24.LIZIZ(c1he24.getCurrentPosition());
                    } else {
                        BounceBackViewPager bounceBackViewPager2 = c1hea.LIZ.b;
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(bounceBackViewPager2, "scaleX", bounceBackViewPager2.getScaleX(), 1.0f);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(bounceBackViewPager2, "scaleY", bounceBackViewPager2.getScaleX(), 1.0f);
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(bounceBackViewPager2, "translationX", bounceBackViewPager2.getTranslationX(), 0.0f);
                        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(bounceBackViewPager2, "translationY", bounceBackViewPager2.getTranslationY(), 0.0f);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
                        animatorSet.start();
                    }
                    c1hea.LIZJ = 0.0f;
                    c1hea.LIZLLL = 0.0f;
                }
            } else {
                c1hea.LIZJ = motionEvent.getRawX();
                c1hea.LIZLLL = motionEvent.getRawY();
            }
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.gal.tra.TransferLayout", "com_ss_android_ugc_aweme_commerce_sdk_gallery_transfer_TransferLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJ(int i, int i2) {
        int i3 = i - i2;
        int i4 = i2 + i;
        LIZLLL(i);
        ((HashSet) this.f).add(Integer.valueOf(i));
        if (i3 >= 0) {
            if (!((HashSet) this.f).contains(Integer.valueOf(i3))) {
                LIZLLL(i3);
                ((HashSet) this.f).add(Integer.valueOf(i3));
            }
        }
        if (i4 < this.d.LJII.size()) {
            if (!((HashSet) this.f).contains(Integer.valueOf(i4))) {
                LIZLLL(i4);
                ((HashSet) this.f).add(Integer.valueOf(i4));
            }
        }
    }
}
