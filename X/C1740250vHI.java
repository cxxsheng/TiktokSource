package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import com.ss.android.ugc.aweme.emoji.views.SwipeControlledViewPager;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vHI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740250vHI extends PagerAdapter {
    public final ViewPager a;
    public final List<AbsEmoticonPage<?>> b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return view == object;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.b).size();
    }

    public C1740250vHI(SwipeControlledViewPager viewpager) {
        Intrinsics.checkNotNullParameter(viewpager, "viewpager");
        this.a = viewpager;
        this.b = new ArrayList();
    }

    public final AbsEmoticonPage<?> LJJ(int i) {
        AbsEmoticonPage<?> absEmoticonPage = (AbsEmoticonPage) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
        if (absEmoticonPage != null) {
            return absEmoticonPage;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmoticonPagerAdapter-getItem,not found page, position=");
        sb.append(i);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final int LJJI(AbsEmoticonPage<?> page) {
        Intrinsics.checkNotNullParameter(page, "page");
        int i = 0;
        for (AbsEmoticonPage<?> absEmoticonPage : this.b) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(absEmoticonPage, page)) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0099  */
    @Override // androidx.viewpager.widget.PagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object instantiateItem(android.view.ViewGroup r9, int r10) {
        /*
            r8 = this;
            java.lang.String r0 = "container"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage r6 = r8.LJJ(r10)
            androidx.viewpager.widget.ViewPager r0 = r8.a
            int r0 = r0.getCurrentItem()
            r5 = 0
            if (r0 != r10) goto Lb7
            r7 = 1
        L13:
            com.ss.android.ugc.aweme.utils.EventBusWrapper.register(r6)
            java.lang.String r2 = r6.LJIILIIL()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "instantiateItemView,isCurrentShow="
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZIZ(r2, r0)
            T extends X.0vGk r0 = r6.LIZIZ
            r0.LJ = r7
            android.view.View r4 = r6.LJ
            if (r4 != 0) goto Laa
            com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM r0 = r6.LIZ
            com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view.PaneViewCreator r2 = r0.LJJI
            int r1 = r6.LJIIL()
            java.lang.String r0 = r6.LIZJ()
            android.view.View r4 = r2.LIZIZ(r9, r1, r0)
            r6.LJ = r4
            int r1 = r9.getMeasuredWidth()
            com.ss.android.ugc.aweme.emoji.emoticonpanel.panel.EmoticonPanelVM r0 = r6.LIZ
            r0.LJIJJ = r1
            X.0vGe r1 = r6.LJJIJ(r1)
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r6.LJIIIZ = r1
            boolean r0 = com.ss.android.ugc.aweme.emoji.experiment.IMEnableEmojiPanelUp.LIZ()
            if (r0 == 0) goto La7
            com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams r0 = r6.LIZJ
            boolean r0 = r0.isIMScene()
            if (r0 == 0) goto La7
            com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams r1 = r6.LIZJ
            boolean r0 = r1.enableHigherPanel
            if (r0 == 0) goto La7
            boolean r0 = r1.isLandscape
            if (r0 != 0) goto La7
            android.view.View r1 = r6.LJ
            r3 = 0
            if (r1 == 0) goto Lb4
            r0 = 2131406838(0x7f0aaff6, float:1.843471E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            if (r2 == 0) goto Lb5
            android.view.ViewParent r0 = r2.getParent()
            if (r0 == 0) goto Lb5
            android.view.ViewParent r0 = r0.getParent()
            if (r0 == 0) goto Lb5
            android.view.ViewParent r1 = r0.getParent()
        L90:
            boolean r0 = r1 instanceof android.view.View
            if (r0 == 0) goto L97
            r3 = r1
            android.view.View r3 = (android.view.View) r3
        L97:
            if (r2 == 0) goto La4
            X.045F r0 = new X.045F
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r2, r0)
            r2.setVisibility(r5)
        La4:
            r6.LJJIIJZLJL(r2)
        La7:
            r6.LJIJJ(r4, r7)
        Laa:
            int r0 = r9.indexOfChild(r4)
            if (r0 >= 0) goto Lb3
            r9.addView(r4)
        Lb3:
            return r4
        Lb4:
            r2 = r3
        Lb5:
            r1 = r3
            goto L90
        Lb7:
            r7 = 0
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1740250vHI.instantiateItem(android.view.ViewGroup, int):java.lang.Object");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
    }
}
