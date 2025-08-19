package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HE1, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HE1 extends C1HED {
    public final C1HE2 c;
    public final int d;
    public final SparseArray<FrameLayout> e;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return view == object;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        C1025700cgn transConfig = this.c.getTransConfig();
        if (transConfig != null && transConfig.LJIJI != null) {
            return this.a + 1;
        }
        return this.a;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        View view;
        C1HEK c1hek;
        Drawable drawableLIZ;
        Intrinsics.checkNotNullParameter(container, "container");
        FrameLayout frameLayout = this.e.get(i);
        if (frameLayout == null) {
            C1025700cgn transConfig = this.c.getTransConfig();
            if (transConfig != null) {
                view = transConfig.LJIJI;
            } else {
                view = null;
            }
            if (view != null && i == this.a) {
                Context context = container.getContext();
                C1025700cgn transConfig2 = this.c.getTransConfig();
                frameLayout = new FrameLayout(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(transConfig2.LJIJI);
                this.e.put(i, frameLayout);
            } else {
                Context context2 = container.getContext();
                C1025700cgn transConfig3 = this.c.getTransConfig();
                C2358511HDy c2358511HDy = new C2358511HDy(context2, 0);
                c2358511HDy.setDuration(transConfig3.LIZLLL);
                c2358511HDy.setScaleType(ImageView.ScaleType.FIT_CENTER);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2358511HDy, new FrameLayout.LayoutParams(-1, -1));
                frameLayout = new FrameLayout(context2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(c2358511HDy);
                if (transConfig3.LJ) {
                    C1HE2 c1he2 = this.c;
                    c1he2.getClass();
                    C2358521HDz c2358521HDz = new C2358521HDz(c1he2);
                    C1025700cgn transConfig4 = c1he2.getTransConfig();
                    C1HEG c1hegLIZ = transConfig4.LIZ();
                    String str = transConfig4.LJIIIIZZ.get(i);
                    C1777110wEk c1777110wEk = (C1777110wEk) c1hegLIZ;
                    c1777110wEk.getClass();
                    if (!FrescoHelper.isDownloaded(Uri.parse(str)) || (drawableLIZ = c1777110wEk.LIZ(str)) == null) {
                        c2358511HDy.setImageDrawable(transConfig4.LIZIZ(c2358521HDz.LIZIZ));
                    } else {
                        c2358511HDy.setImageDrawable(drawableLIZ);
                    }
                }
                this.e.put(i, frameLayout);
                if (i == this.d && (c1hek = this.b) != null) {
                    C1HEF c1hef = (C1HEF) c1hek;
                    C1HE2 c1he22 = c1hef.LIZ;
                    c1he22.b.addOnPageChangeListener(c1he22.l);
                    C1HE2 c1he23 = c1hef.LIZ;
                    C1025700cgn c1025700cgn = c1he23.d;
                    int i2 = c1025700cgn.LIZ;
                    if (c1025700cgn.LJ) {
                        c1he23.LJ(i2, 0);
                    } else {
                        c1he23.LJ(i2, 1);
                    }
                }
            }
        }
        ViewGroup viewGroup = (ViewGroup) frameLayout.getParent();
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, frameLayout);
        }
        try {
            container.addView(frameLayout);
            return frameLayout;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.gal.tra.ada.gal2", "ins8it", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return frameLayout;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
    }

    public C1HE1(C1HE2 transfer, int i, int i2) {
        Intrinsics.checkNotNullParameter(transfer, "transfer");
        this.c = transfer;
        this.e = new SparseArray<>();
        this.a = i;
        int i3 = i2 + 1;
        i3 = i3 == i ? i2 - 1 : i3;
        this.d = i3;
        if (i3 < 0) {
            this.d = 0;
        }
    }
}
