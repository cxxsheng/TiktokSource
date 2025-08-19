package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.gallery.transfer.BounceBackViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HDS, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HDS extends AbstractC2358361HDj {
    public final C1HDQ c;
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
        C1HDW transConfig = this.c.getTransConfig();
        if (transConfig != null && transConfig.LJIJ != null) {
            return this.a + 1;
        }
        return this.a;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        View view;
        long j;
        boolean z;
        InterfaceC2358491HDw interfaceC2358491HDw;
        C2358391HDm c2358391HDm;
        C1HDQ c1hdq;
        BounceBackViewPager bounceBackViewPager;
        InterfaceC2358401HDn interfaceC2358401HDnLIZ;
        Intrinsics.checkNotNullParameter(container, "container");
        FrameLayout frameLayout = this.e.get(i);
        if (frameLayout == null) {
            C1HDW transConfig = this.c.getTransConfig();
            View view2 = null;
            if (transConfig != null) {
                view = transConfig.LJIJ;
            } else {
                view = null;
            }
            if (view != null && i == this.a) {
                Context context = container.getContext();
                C1HDW transConfig2 = this.c.getTransConfig();
                frameLayout = new FrameLayout(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                if (transConfig2 != null) {
                    view2 = transConfig2.LJIJ;
                }
                frameLayout.addView(view2);
                this.e.put(i, frameLayout);
            } else {
                Context context2 = container.getContext();
                C1HDW transConfig3 = this.c.getTransConfig();
                C2358461HDt c2358461HDt = new C2358461HDt(context2, 0);
                if (transConfig3 != null) {
                    j = transConfig3.LIZLLL;
                } else {
                    j = 0;
                }
                c2358461HDt.setDuration(j);
                c2358461HDt.setScaleType(ImageView.ScaleType.FIT_CENTER);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2358461HDt, new FrameLayout.LayoutParams(-1, -1));
                frameLayout = new FrameLayout(context2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(c2358461HDt);
                if (transConfig3 != null && transConfig3.LJ) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    C1HDQ c1hdq2 = this.c;
                    c1hdq2.getClass();
                    new C1HDV(c1hdq2);
                    C1HDW transConfig4 = c1hdq2.getTransConfig();
                    if (transConfig4 != null && transConfig4.LJIIIIZZ != null && (interfaceC2358401HDnLIZ = transConfig4.LIZ()) != null) {
                        String str = transConfig4.LJIIIIZZ.get(i);
                        C1776930wES c1776930wES = (C1776930wES) interfaceC2358401HDnLIZ;
                        if (c1776930wES.LIZIZ(str)) {
                            Drawable drawableLIZJ = c1776930wES.LIZJ(str);
                            if (drawableLIZJ == null) {
                                c2358461HDt.setImageDrawable(transConfig4.LIZIZ());
                            } else {
                                c2358461HDt.setImageDrawable(drawableLIZJ);
                            }
                        }
                    }
                }
                this.e.put(i, frameLayout);
                if (i == this.d && (interfaceC2358491HDw = this.b) != null && (bounceBackViewPager = (c1hdq = (c2358391HDm = (C2358391HDm) interfaceC2358491HDw).LIZ).b) != null && c1hdq.d != null) {
                    bounceBackViewPager.addOnPageChangeListener(c1hdq.f4965m);
                    C1HDQ c1hdq3 = c2358391HDm.LIZ;
                    C1HDW c1hdw = c1hdq3.d;
                    int i2 = c1hdw.LIZ;
                    if (c1hdw.LJ) {
                        c1hdq3.LJ(i2, 0);
                    } else {
                        c1hdq3.LJ(i2, 1);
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gal.tra.ada.gal2", "ins8it", "java/lang/Exception", ProfileManager.VERSION);
            return frameLayout;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
    }

    public C1HDS(C1HDQ transfer, int i, int i2) {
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
