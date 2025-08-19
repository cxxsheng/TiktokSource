package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.hades.HadesEmojiWindowManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0uYM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712390uYM extends PagerAdapter {
    public static final int g;
    public static final int h;
    public final List<C1720340ulB> a;
    public final Function1<C1720340ulB, Unit> b;
    public final Map<Integer, GridView> c;
    public final List<GridView> d;
    public final int e;
    public final List<C1712330uYG> f;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.e + 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0069 A[PHI: r0
      0x0069: PHI (r0v17 int) = (r0v16 int), (r0v22 int) binds: [B:6:0x0064, B:8:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    static {
        /*
            android.content.Context r6 = X.C1740710vI2.LIZJ()
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic> r1 = com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic.class
            com.ss.android.ugc.aweme.RipsScene r0 = com.ss.android.ugc.aweme.RipsScene.ChatRoom
            java.lang.Object r0 = com.ss.android.ugc.aweme.rips.RipsDslKt.getRipsService(r6, r1, r0)
            com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic r0 = (com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic) r0
            if (r0 == 0) goto L7f
            int r5 = r0.LJIJI()
        L14:
            android.content.res.Resources r1 = r6.getResources()
            r0 = 2131166860(0x7f07068c, float:1.7947977E38)
            float r4 = r1.getDimension(r0)
            r0 = 2
            float r3 = (float) r0
            float r4 = r4 * r3
            android.content.res.Resources r1 = r6.getResources()
            r0 = 2131166784(0x7f070640, float:1.7947823E38)
            float r2 = r1.getDimension(r0)
            float r2 = r2 * r3
            int r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.hades.HadesEmojiWindowManager.LJIJ
            android.content.res.Resources r1 = r6.getResources()
            r0 = 2131166861(0x7f07068d, float:1.794798E38)
            float r0 = r1.getDimension(r0)
            int r0 = (int) r0
            int r0 = r0 * 2
            float r1 = (float) r5
            float r1 = r1 - r4
            float r1 = r1 - r2
            float r0 = (float) r0
            float r1 = r1 - r0
            int r3 = (int) r1
            int r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickWindowManagerNew.n
            int r2 = r3 / r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "yyyyyyyyy calculateCount = "
            r1.append(r0)
            r1.append(r2)
            r0 = 32
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
            r0 = 1
            if (r2 < r0) goto L69
            r0 = 6
            if (r2 <= r0) goto L6a
        L69:
            r2 = r0
        L6a:
            X.C1712390uYM.g = r2
            android.content.Context r0 = X.C1740710vI2.LIZJ()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131166825(0x7f070669, float:1.7947906E38)
            float r0 = r1.getDimension(r0)
            int r0 = (int) r0
            X.C1712390uYM.h = r0
            return
        L7f:
            int r5 = com.bytedance.common.utility.UIUtils.getScreenWidth(r6)
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1712390uYM.<clinit>():void");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object any) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(any, "any");
        return Intrinsics.areEqual(view, any);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1712390uYM(List<? extends C1720340ulB> hadesEmojis, Function1<? super C1720340ulB, Unit> itemClickListener) {
        Intrinsics.checkNotNullParameter(hadesEmojis, "hadesEmojis");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.a = hadesEmojis;
        this.b = itemClickListener;
        this.c = new LinkedHashMap();
        this.d = new ArrayList();
        int iCeil = (int) Math.ceil((hadesEmojis.size() * 1.0f) / ((g * 4) - 1));
        this.e = iCeil;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1712330uYG(hadesEmojis, iCeil - 1, itemClickListener));
        Iterator<Integer> it = RangesKt___RangesKt.until(0, iCeil).iterator();
        while (it.hasNext()) {
            arrayList.add(new C1712330uYG(this.a, ((IntIterator) it).nextInt(), this.b));
        }
        arrayList.add(new C1712330uYG(this.a, 0, this.b));
        this.f = arrayList;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        GridView gridView;
        Intrinsics.checkNotNullParameter(container, "container");
        if (((ArrayList) this.d).isEmpty()) {
            Context context = container.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            gridView = new GridView(context);
            gridView.setSelector(R.color.transparent);
            gridView.setVerticalSpacing(h);
            gridView.setStretchMode(1);
            gridView.setGravity(17);
            gridView.setNumColumns(g);
            gridView.setColumnWidth(HadesEmojiWindowManager.LJJII);
        } else {
            gridView = (GridView) CollectionsKt__MutableCollectionsKt.removeFirst(this.d);
        }
        gridView.setAdapter((ListAdapter) ((ArrayList) this.f).get(i));
        container.addView(gridView);
        this.c.put(Integer.valueOf(i), gridView);
        return gridView;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object any) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(any, "any");
        GridView gridViewRemove = this.c.remove(Integer.valueOf(i));
        if (gridViewRemove != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, gridViewRemove);
            ((ArrayList) this.d).add(gridViewRemove);
        }
    }
}
