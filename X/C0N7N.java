package X;

import android.graphics.PointF;
import android.util.SparseArray;
import android.widget.FrameLayout;
import com.bytedance.android.shopping.api.mall.model.CustomizedMallBgSkin;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.viewpager.RecycleLazyViewPager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N7N, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N7N {
    public final FrameLayout LIZ;
    public final RecycleLazyViewPager LIZIZ;
    public int LIZJ;
    public C0N7O LIZLLL;
    public final C0N40 LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public SparseArray<CustomizedMallBgSkin> LJII;
    public List<MallCategoryTab> LJIIIIZZ;
    public C583870MoQ LJIIIZ;

    public final SparseArray<C0N40> LIZ() {
        return (SparseArray) this.LJI.getValue();
    }

    public final void LIZLLL(int i) {
        int i2 = i - 1;
        if (i2 >= 0) {
            CustomizedMallBgSkin customizedMallBgSkin = this.LJII.get(i2);
            if (customizedMallBgSkin != null && Intrinsics.areEqual(customizedMallBgSkin.isCustomized(), Boolean.TRUE)) {
                C0N40 c0n40LIZJ = LIZJ(i2, customizedMallBgSkin);
                c0n40LIZJ.setAlpha(0.0f);
                LIZ().put(i2, c0n40LIZJ);
            } else {
                LIZ().put(i2, this.LJ);
            }
        }
        int i3 = i + 1;
        if (i3 < this.LJIIIIZZ.size()) {
            CustomizedMallBgSkin customizedMallBgSkin2 = this.LJII.get(i3);
            if (customizedMallBgSkin2 != null && Intrinsics.areEqual(customizedMallBgSkin2.isCustomized(), Boolean.TRUE)) {
                C0N40 c0n40LIZJ2 = LIZJ(i3, customizedMallBgSkin2);
                c0n40LIZJ2.setAlpha(0.0f);
                LIZ().put(i3, c0n40LIZJ2);
            } else {
                LIZ().put(i3, this.LJ);
            }
        }
        CustomizedMallBgSkin customizedMallBgSkin3 = this.LJII.get(i);
        if (customizedMallBgSkin3 != null && Intrinsics.areEqual(customizedMallBgSkin3.isCustomized(), Boolean.TRUE)) {
            LIZ().put(i, LIZJ(i, customizedMallBgSkin3));
        } else {
            LIZ().put(i, this.LJ);
        }
        C0N40 c0n40 = LIZ().get(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallCategoryTabSkinManager onPageSelected: position=");
        sb.append(i);
        C0N7Q.LIZ(StringBuilderCache.release(sb));
        if (this.LIZJ != i) {
            C0N40 c0n402 = LIZ().get(this.LIZJ);
            if (c0n40 != null && c0n402 != null && !Intrinsics.areEqual(c0n40, c0n402)) {
                C0N7O c0n7o = this.LIZLLL;
                if (c0n7o != null) {
                    c0n7o.LIZJ.cancel();
                    c0n7o.LIZ.setAlpha(1.0f);
                    c0n7o.LIZIZ.setAlpha(0.0f);
                }
                C0N7O c0n7o2 = new C0N7O(c0n40, c0n402);
                this.LIZLLL = c0n7o2;
                c0n7o2.LIZJ.playTogether(c0n7o2.LIZLLL, c0n7o2.LJ);
                c0n7o2.LIZJ.start();
            }
        }
        this.LIZJ = i;
    }

    public final C0N40 LIZJ(int i, CustomizedMallBgSkin customizedMallBgSkin) {
        C0N40 c0n40 = (C0N40) ((SparseArray) this.LJFF.getValue()).get(i);
        if (c0n40 == null) {
            C0N40 c0n402 = new C0N40(this.LIZ.getContext());
            LIZIZ(c0n402, Integer.valueOf(i), true);
            c0n402.LJI(customizedMallBgSkin.getPageBackgroundImage(), true);
            ((SparseArray) this.LJFF.getValue()).put(i, c0n402);
            return c0n402;
        }
        c0n40.LJI(customizedMallBgSkin.getPageBackgroundImage(), true);
        return c0n40;
    }

    public C0N7N(FrameLayout bgContainer, RecycleLazyViewPager viewPager) {
        Intrinsics.checkNotNullParameter(bgContainer, "bgContainer");
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.LIZ = bgContainer;
        this.LIZIZ = viewPager;
        this.LIZJ = viewPager.getCurrentItem();
        C0N40 c0n40 = new C0N40(bgContainer.getContext());
        this.LJ = c0n40;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(534));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(535));
        this.LJII = new SparseArray<>();
        LIZIZ(c0n40, null, false);
        this.LJIIIIZZ = CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LIZIZ(C0N40 c0n40, Integer num, boolean z) {
        if (c0n40.getParent() != null) {
            return;
        }
        try {
            this.LIZ.addView(c0n40, new FrameLayout.LayoutParams(-1, -1));
            c0n40.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FOCUS_CROP);
            c0n40.getHierarchy().setActualImageFocusPoint(new PointF(0.5f, 0.0f));
            if (num != null) {
                num.intValue();
                ((SparseArray) this.LJFF.getValue()).put(num.intValue(), c0n40);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.cat1.bac2.MallCategoryBgViewManager", "initImageView", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MallCategoryBackgroundView initImageView, message=");
            sb.append(e.getMessage());
            String message = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(message, "message");
            ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
            if (iOExecutor != null) {
                iOExecutor.submit(new C0N96(message));
            }
            C1026830cic.LIZIZ(new Exception(message, e));
        }
        if (z) {
            c0n40.setAlpha(0.0f);
        }
    }
}
