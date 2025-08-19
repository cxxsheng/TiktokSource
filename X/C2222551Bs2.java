package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.Scroller;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.reader.ReaderEventListener;
import com.bytedance.bdp.app.miniapp.reader.ui.flip_container.FlipContainerType;
import com.bytedance.bdp.app.miniapp.reader.ui.page.v2.LoadingReaderPage;
import com.bytedance.bdp.app.miniapp.reader.ui.page.v2.content.ChapterContentReaderPage;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.reader.model.custom_view.general.GeneralElement;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.1Bs2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2222551Bs2 extends LinearLayout implements InterfaceC2222301Brd {
    public final C2220501Boj a;
    public final InterfaceC2222581Bs5 b;
    public final InterfaceC2222531Bs0 c;
    public final boolean d;
    public final Scroller e;
    public final VelocityTracker f;
    public float g;
    public float h;
    public float i;
    public float j;
    public final float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f4615m;
    public int n;
    public int o;
    public AbstractC2222311Bre p;
    public AbstractC2222311Bre q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f4616t;
    public int u;
    public int v;
    public int w;

    @Override // X.InterfaceC2222301Brd
    public final int LIZIZ() {
        return 12;
    }

    @Override // X.InterfaceC2222301Brd
    public final int LIZLLL() {
        return 12;
    }

    public final int getBottomAddLineY() {
        return this.u;
    }

    public final int getBottomRemoveLineY() {
        return this.w;
    }

    public C2220501Boj getConfig() {
        return this.a;
    }

    @Override // X.InterfaceC2222301Brd
    public AbstractC2222311Bre getCurrentPage() {
        return this.p;
    }

    public final AbstractC2222311Bre getFirstVisiblePage() {
        return this.p;
    }

    public final float getIntercentStartPointX() {
        return this.i;
    }

    public final float getIntercentStartPointY() {
        return this.j;
    }

    public final AbstractC2222311Bre getLastVisiblePage() {
        return this.q;
    }

    public final int getLayoutedFirstViewIndex() {
        return this.o;
    }

    public final int getLayoutedFirstViewTop() {
        return this.n;
    }

    public InterfaceC2222531Bs0 getListener() {
        return this.c;
    }

    public final int getMLastY() {
        return this.f4615m;
    }

    public final Scroller getMScroller() {
        return this.e;
    }

    public final float getMoveSlop() {
        return this.k;
    }

    public final boolean getMoveSlopReached() {
        return this.l;
    }

    public InterfaceC2222581Bs5 getPageFactory() {
        return this.b;
    }

    public boolean getShouldAutoInit() {
        return this.d;
    }

    public final float getStartPointX() {
        return this.g;
    }

    public final float getStartPointY() {
        return this.h;
    }

    public final int getTopAddLineY() {
        return this.f4616t;
    }

    public final int getTopRemoveLineY() {
        return this.v;
    }

    @Override // X.InterfaceC2222301Brd
    public FlipContainerType getType() {
        return FlipContainerType.VERTICAL_LOOP;
    }

    public final VelocityTracker getVelocityTracker() {
        return this.f;
    }

    public final List<AbstractC2222311Bre> getSortedPages() {
        ArrayList arrayList = new ArrayList();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            Object tag = null;
            if (childAt instanceof AbstractC2222311Bre) {
                if (childAt != null) {
                    tag = childAt.getTag(R.id.t3__res_0x7f0a83d5);
                }
            } else {
                childAt = null;
            }
            if ((tag instanceof Integer) && tag != null) {
                arrayList.add(childAt);
            }
        }
        return CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: X.02BU
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                Integer num;
                int iIntValue;
                Integer num2;
                Object tag2 = ((View) t2).getTag(R.id.t3__res_0x7f0a83d5);
                if (tag2 instanceof Integer) {
                    num = (Integer) tag2;
                } else {
                    num = null;
                }
                int iIntValue2 = 0;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer numValueOf = Integer.valueOf(iIntValue);
                Object tag3 = ((View) t3).getTag(R.id.t3__res_0x7f0a83d5);
                if ((tag3 instanceof Integer) && (num2 = (Integer) tag3) != null) {
                    iIntValue2 = num2.intValue();
                }
                return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(iIntValue2));
            }
        });
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.e.computeScrollOffset()) {
            Pair<Integer, Boolean> pairLJIIJ = LJIIJ(this.e.getCurrY() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
            scrollBy(0, pairLJIIJ.getFirst().intValue());
            LJII(pairLJIIJ.getFirst().intValue());
            if (pairLJIIJ.getSecond().booleanValue()) {
                this.e.abortAnimation();
                this.f.clear();
                this.s = false;
                this.l = false;
                LJIIZILJ(false);
                this.r = false;
                BdpLogger.d("ScrollVerticalFlipContainer", "computeScroll: end");
            }
            postInvalidate();
            return;
        }
        if (!this.s) {
            return;
        }
        this.s = false;
        this.l = false;
        LJIIZILJ(false);
        this.r = false;
        BdpLogger.d("ScrollVerticalFlipContainer", "computeScroll: end");
    }

    public final void LJIIL() {
        for (AbstractC2222311Bre abstractC2222311Bre : getSortedPages()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("findFirstVisiblePage: checking id=");
            sb.append(abstractC2222311Bre.getTag(R.id.t3__res_0x7f0a83d5));
            sb.append(", top=");
            sb.append(abstractC2222311Bre.getTop() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
            sb.append(", bottom=");
            sb.append(abstractC2222311Bre.getBottom() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
            sb.append(", height=");
            sb.append(getHeight());
            BdpLogger.i("ScrollVerticalFlipContainer", StringBuilderCache.release(sb));
            if (abstractC2222311Bre.getTop() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) <= 0 && abstractC2222311Bre.getBottom() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) > 0) {
                this.p = abstractC2222311Bre;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getFirstVisiblePage: ");
                sb2.append(abstractC2222311Bre.getTag(R.id.t3__res_0x7f0a83d5));
                BdpLogger.d("ScrollVerticalFlipContainer", StringBuilderCache.release(sb2));
                return;
            }
        }
        BdpLogger.e("ScrollVerticalFlipContainer", "findFirstVisiblePage: not found");
    }

    public final void LJIILIIL() {
        for (AbstractC2222311Bre abstractC2222311Bre : CollectionsKt___CollectionsKt.reversed(getSortedPages())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("findLastVisiblePage: checking id=");
            sb.append(abstractC2222311Bre.getTag(R.id.t3__res_0x7f0a83d5));
            sb.append(", top=");
            sb.append(abstractC2222311Bre.getTop() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
            sb.append(", bottom=");
            sb.append(abstractC2222311Bre.getBottom() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
            sb.append(", height=");
            sb.append(getHeight());
            BdpLogger.i("ScrollVerticalFlipContainer", StringBuilderCache.release(sb));
            if (abstractC2222311Bre.getTop() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) < getHeight() && abstractC2222311Bre.getBottom() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) >= getHeight()) {
                this.q = abstractC2222311Bre;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getLastVisiblePage: ");
                sb2.append(abstractC2222311Bre.getTag(R.id.t3__res_0x7f0a83d5));
                BdpLogger.d("ScrollVerticalFlipContainer", StringBuilderCache.release(sb2));
                return;
            }
        }
        BdpLogger.e("ScrollVerticalFlipContainer", "findLastVisiblePage: not found");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ() {
        /*
            r9 = this;
            java.util.List r1 = r9.getSortedPages()
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto Lb
            return
        Lb:
            java.lang.Object r4 = kotlin.collections.CollectionsKt.lastOrNull(r1)
            X.1Bre r4 = (X.AbstractC2222311Bre) r4
            int r0 = r1.size()
            int r0 = r0 + (-2)
            java.lang.Object r5 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            X.1Bre r5 = (X.AbstractC2222311Bre) r5
            r7 = 1
            r8 = 0
            r6 = 0
            if (r4 == 0) goto L9a
            java.lang.String r1 = r4.getContentId()
            if (r1 == 0) goto L9a
            if (r5 == 0) goto L98
            java.lang.String r0 = r5.getContentId()
        L2e:
            boolean r0 = r1.equals(r0)
            if (r0 != r7) goto L9a
            X.1BsA r1 = r4.getIndexOfContent()
            boolean r0 = r1 instanceof X.C2222321Brf
            if (r0 == 0) goto L9a
            X.1Brf r1 = (X.C2222321Brf) r1
            if (r1 == 0) goto L9a
            int r0 = r1.LIZIZ
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r5 == 0) goto L96
            X.1BsA r1 = r5.getIndexOfContent()
        L4c:
            boolean r0 = r1 instanceof X.C2222321Brf
            if (r0 == 0) goto L94
            X.1Brf r1 = (X.C2222321Brf) r1
            if (r1 == 0) goto L94
            int r0 = r1.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L5a:
            boolean r0 = r2.equals(r0)
            if (r0 != r7) goto L9a
            r3 = 1
        L61:
            java.lang.Object[] r2 = new java.lang.Object[r7]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "removeViewBottom, lastPageIndex="
            r1.append(r0)
            if (r5 == 0) goto L75
            r0 = 2131395541(0x7f0a83d5, float:1.8411797E38)
            java.lang.Object r6 = r5.getTag(r0)
        L75:
            r1.append(r6)
            java.lang.String r0 = ", shouldRemoveSecondView="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r8] = r0
            java.lang.String r0 = "ScrollVerticalFlipContainer"
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r0, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r9, r4)
            if (r3 == 0) goto L93
            r9.LJIJ()
        L93:
            return
        L94:
            r0 = r6
            goto L5a
        L96:
            r1 = r6
            goto L4c
        L98:
            r0 = r6
            goto L2e
        L9a:
            r3 = 0
            goto L61
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2222551Bs2.LJIJ():void");
    }

    public final void LJIIIIZZ() {
        View view = (View) CollectionsKt___CollectionsKt.lastOrNull((List) getSortedPages());
        if (view != null && view.getBottom() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) < this.u) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appendPageBottomIfNotReachLimit, lastPage tag=");
            sb.append(view.getTag(R.id.t3__res_0x7f0a83d5));
            sb.append(", height=");
            sb.append(Integer.valueOf(view.getMeasuredHeight()));
            sb.append(", position=[");
            sb.append(Integer.valueOf(view.getTop()));
            sb.append(',');
            sb.append(Integer.valueOf(view.getBottom()));
            sb.append("] realbottom=");
            sb.append(Integer.valueOf(view.getBottom() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)));
            sb.append(", limit=");
            sb.append(this.u);
            BdpLogger.d("ScrollVerticalFlipContainer", StringBuilderCache.release(sb));
            AbstractC2222311Bre abstractC2222311Bre = (AbstractC2222311Bre) CollectionsKt___CollectionsKt.lastOrNull((List) getSortedPages());
            if (abstractC2222311Bre instanceof AbstractC2222411Bro) {
                InterfaceC2222581Bs5 pageFactory = getPageFactory();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                List<AbstractC2222311Bre> listLIZLLL = pageFactory.LIZLLL(context, abstractC2222311Bre.getContentId(), abstractC2222311Bre.getIndexOfContent().LIZ(), true, getListener(), false);
                if (!listLIZLLL.isEmpty()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("appendPageBottom, contentId=");
                    sb2.append(abstractC2222311Bre.getContentId());
                    sb2.append(", indexOfContent=");
                    sb2.append(abstractC2222311Bre.getIndexOfContent().LIZIZ());
                    sb2.append(", size=");
                    sb2.append(listLIZLLL.size());
                    BdpLogger.d("ScrollVerticalFlipContainer", StringBuilderCache.release(sb2));
                    Iterator<T> it = listLIZLLL.iterator();
                    while (it.hasNext()) {
                        LJFF((AbstractC2222311Bre) it.next());
                    }
                }
            }
        }
    }

    public final void LJIIIZ() {
        Object tag;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        View view = (View) CollectionsKt___CollectionsKt.firstOrNull((List) getSortedPages());
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appendPageTopIfNotReachLimit, firstPage tag=");
        Integer numValueOf4 = null;
        if (view != null) {
            tag = view.getTag(R.id.t3__res_0x7f0a83d5);
        } else {
            tag = null;
        }
        sb.append(tag);
        sb.append(", height=");
        if (view != null) {
            numValueOf = Integer.valueOf(view.getHeight());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", position=[");
        if (view != null) {
            numValueOf2 = Integer.valueOf(view.getTop());
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append(',');
        if (view != null) {
            numValueOf3 = Integer.valueOf(view.getBottom());
        } else {
            numValueOf3 = null;
        }
        sb.append(numValueOf3);
        sb.append("] realtop=");
        if (view != null) {
            numValueOf4 = Integer.valueOf(view.getTop() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
        }
        sb.append(numValueOf4);
        sb.append(", limit=");
        sb.append(this.f4616t);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.d("ScrollVerticalFlipContainer", objArr);
        if (view != null && view.getTop() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) > this.f4616t) {
            AbstractC2222311Bre abstractC2222311Bre = (AbstractC2222311Bre) CollectionsKt___CollectionsKt.firstOrNull((List) getSortedPages());
            if (abstractC2222311Bre instanceof AbstractC2222411Bro) {
                InterfaceC2222581Bs5 pageFactory = getPageFactory();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                List<AbstractC2222311Bre> listLIZJ = pageFactory.LIZJ(context, abstractC2222311Bre.getContentId(), abstractC2222311Bre.getIndexOfContent().LIZ(), true, getListener(), false);
                if (!listLIZJ.isEmpty()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("addPageTop, contentId=");
                    sb2.append(abstractC2222311Bre.getContentId());
                    sb2.append(", indexOfContent=");
                    sb2.append(abstractC2222311Bre.getIndexOfContent().LIZIZ());
                    sb2.append(", size=");
                    sb2.append(listLIZJ.size());
                    BdpLogger.d("ScrollVerticalFlipContainer", StringBuilderCache.release(sb2));
                    Iterator it = CollectionsKt___CollectionsKt.reversed(listLIZJ).iterator();
                    while (it.hasNext()) {
                        LJI((AbstractC2222311Bre) it.next());
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI() {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2222551Bs2.LJIJI():void");
    }

    public final void setAnimating(boolean z) {
        this.s = z;
    }

    public final void setBottomAddLineY(int i) {
        this.u = i;
    }

    public final void setBottomRemoveLineY(int i) {
        this.w = i;
    }

    public final void setFirstVisiblePage(AbstractC2222311Bre abstractC2222311Bre) {
        this.p = abstractC2222311Bre;
    }

    public final void setIntercentStartPointX(float f) {
        this.i = f;
    }

    public final void setIntercentStartPointY(float f) {
        this.j = f;
    }

    public final void setLastVisiblePage(AbstractC2222311Bre abstractC2222311Bre) {
        this.q = abstractC2222311Bre;
    }

    public final void setLayoutedFirstViewIndex(int i) {
        this.o = i;
    }

    public final void setLayoutedFirstViewTop(int i) {
        this.n = i;
    }

    public final void setMLastY(int i) {
        this.f4615m = i;
    }

    public final void setMoveSlopReached(boolean z) {
        this.l = z;
    }

    public final void setScrolling(boolean z) {
        this.r = z;
    }

    public final void setStartPointX(float f) {
        this.g = f;
    }

    public final void setStartPointY(float f) {
        this.h = f;
    }

    public final void setTopAddLineY(int i) {
        this.f4616t = i;
    }

    public final void setTopRemoveLineY(int i) {
        this.v = i;
    }

    public final AbstractC2222311Bre LJIILJJIL(int i) {
        for (AbstractC2222311Bre abstractC2222311Bre : getSortedPages()) {
            if (abstractC2222311Bre.getTop() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) <= i && abstractC2222311Bre.getBottom() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) > i) {
                return abstractC2222311Bre;
            }
        }
        return null;
    }

    public final void LJFF(AbstractC2222311Bre v) {
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(v, "v");
        try {
            AbstractC2222311Bre abstractC2222311Bre = (AbstractC2222311Bre) CollectionsKt___CollectionsKt.lastOrNull((List) getSortedPages());
            if (getChildCount() == 0) {
                v.setTag(R.id.t3__res_0x7f0a83d5, 0);
                addView(v);
                return;
            }
            Object tag = null;
            if (abstractC2222311Bre != null) {
                tag = abstractC2222311Bre.getTag(R.id.t3__res_0x7f0a83d5);
            }
            if ((tag instanceof Integer) && (num = (Integer) tag) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            v.setTag(R.id.t3__res_0x7f0a83d5, Integer.valueOf(iIntValue + 1));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addViewBottom, tagId=");
            sb.append(v.getTag(R.id.t3__res_0x7f0a83d5));
            BdpLogger.d("ScrollVerticalFlipContainer", StringBuilderCache.release(sb));
            addView(v);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.fli2.im.scr26", "addViewBottom", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("ScrollVerticalFlipContainer", "addViewBottom failed", e);
        }
    }

    public final void LJI(AbstractC2222311Bre v) {
        int iIntValue;
        Integer num;
        Intrinsics.checkNotNullParameter(v, "v");
        try {
            AbstractC2222311Bre abstractC2222311Bre = (AbstractC2222311Bre) CollectionsKt___CollectionsKt.firstOrNull((List) getSortedPages());
            if (getChildCount() == 0) {
                v.setTag(R.id.t3__res_0x7f0a83d5, 0);
                addView(v);
                return;
            }
            Object tag = null;
            if (abstractC2222311Bre != null) {
                tag = abstractC2222311Bre.getTag(R.id.t3__res_0x7f0a83d5);
            }
            if ((tag instanceof Integer) && (num = (Integer) tag) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            v.setTag(R.id.t3__res_0x7f0a83d5, Integer.valueOf(iIntValue - 1));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addViewTop, tagId=");
            sb.append(v.getTag(R.id.t3__res_0x7f0a83d5));
            BdpLogger.d("ScrollVerticalFlipContainer", StringBuilderCache.release(sb));
            addView(v, 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.fli2.im.scr26", "addViewTop", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("ScrollVerticalFlipContainer", "addViewTop failed", e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC2222311Bre LJIILL(X.AbstractC2222311Bre r10) {
        /*
            r9 = this;
            r8 = 2131395541(0x7f0a83d5, float:1.8411797E38)
            java.lang.Object r1 = r10.getTag(r8)
            boolean r0 = r1 instanceof java.lang.Integer
            r7 = 0
            if (r0 == 0) goto L42
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L42
            int r6 = r1.intValue()
            int r5 = r9.getChildCount()
            r4 = 0
        L19:
            if (r4 >= r5) goto L42
            android.view.View r3 = r9.getChildAt(r4)
            boolean r0 = r3 instanceof X.AbstractC2222311Bre
            if (r0 == 0) goto L3f
            X.1Bre r3 = (X.AbstractC2222311Bre) r3
            if (r3 == 0) goto L40
            java.lang.Object r2 = r3.getTag(r8)
        L2b:
            boolean r0 = r2 instanceof java.lang.Integer
            if (r0 == 0) goto L3c
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r1 = r6 + 1
            if (r2 == 0) goto L3c
            int r0 = r2.intValue()
            if (r0 != r1) goto L3c
            return r3
        L3c:
            int r4 = r4 + 1
            goto L19
        L3f:
            r3 = r7
        L40:
            r2 = r7
            goto L2b
        L42:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2222551Bs2.LJIILL(X.1Bre):X.1Bre");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC2222311Bre LJIILLIIL(X.AbstractC2222311Bre r10) {
        /*
            r9 = this;
            r8 = 2131395541(0x7f0a83d5, float:1.8411797E38)
            java.lang.Object r1 = r10.getTag(r8)
            boolean r0 = r1 instanceof java.lang.Integer
            r7 = 0
            if (r0 == 0) goto L42
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L42
            int r6 = r1.intValue()
            int r5 = r9.getChildCount()
            r4 = 0
        L19:
            if (r4 >= r5) goto L42
            android.view.View r3 = r9.getChildAt(r4)
            boolean r0 = r3 instanceof X.AbstractC2222311Bre
            if (r0 == 0) goto L3f
            X.1Bre r3 = (X.AbstractC2222311Bre) r3
            if (r3 == 0) goto L40
            java.lang.Object r2 = r3.getTag(r8)
        L2b:
            boolean r0 = r2 instanceof java.lang.Integer
            if (r0 == 0) goto L3c
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r1 = r6 + (-1)
            if (r2 == 0) goto L3c
            int r0 = r2.intValue()
            if (r0 != r1) goto L3c
            return r3
        L3c:
            int r4 = r4 + 1
            goto L19
        L3f:
            r3 = r7
        L40:
            r2 = r7
            goto L2b
        L42:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2222551Bs2.LJIILLIIL(X.1Bre):X.1Bre");
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (motionEvent != null) {
            if (motionEvent.getAction() == 0) {
                onTouchEvent(motionEvent);
            } else {
                float x = motionEvent.getX() - this.g;
                float y = motionEvent.getY() - this.h;
                if ((x * x) + (y * y) > this.k) {
                    zOnInterceptTouchEvent = true;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onInterceptTouchEvent: moveSlopReached, deltaX=");
                    sb.append(x);
                    sb.append(", deltaY=");
                    sb.append(y);
                    BdpLogger.i("ScrollVerticalFlipContainer", StringBuilderCache.release(sb));
                }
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
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.fli2.im.scr26", "com_bytedance_bdp_app_miniapp_reader_ui_flip_container_impl_ScrollVerticalFlipContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJII(int i) {
        Integer num;
        Object tag;
        Integer num2;
        Integer num3;
        Object tag2;
        Integer num4;
        int iIntValue = 0;
        Object tag3 = null;
        if (i > 0) {
            AbstractC2222311Bre abstractC2222311Bre = this.p;
            if (abstractC2222311Bre != null) {
                Intrinsics.checkNotNull(abstractC2222311Bre);
                if (abstractC2222311Bre.getBottom() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) <= 0) {
                    LJIIL();
                    AbstractC2222311Bre abstractC2222311Bre2 = this.p;
                    if (abstractC2222311Bre2 instanceof AbstractC2222411Bro) {
                        Intrinsics.checkNotNull(abstractC2222311Bre2);
                        AbstractC2222311Bre abstractC2222311BreLJIILLIIL = LJIILLIIL(abstractC2222311Bre2);
                        if (abstractC2222311BreLJIILLIIL instanceof AbstractC2222411Bro) {
                            AbstractC2222311Bre abstractC2222311Bre3 = this.p;
                            if (abstractC2222311Bre3 != null) {
                                tag2 = abstractC2222311Bre3.getTag(R.id.t3__res_0x7f0a83d5);
                            } else {
                                tag2 = null;
                            }
                            if ((tag2 instanceof Integer) && (num4 = (Integer) tag2) != null) {
                                iIntValue = num4.intValue();
                            }
                            InterfaceC2222531Bs0 listener = getListener();
                            AbstractC2222311Bre abstractC2222311Bre4 = this.p;
                            Intrinsics.checkNotNull(abstractC2222311Bre4, "null cannot be cast to non-null type com.bytedance.bdp.app.miniapp.reader.ui.page.v2.ContentReaderPage");
                            listener.LJFF(iIntValue, 1, (AbstractC2222411Bro) abstractC2222311Bre4, (AbstractC2222411Bro) abstractC2222311BreLJIILLIIL);
                        }
                    }
                }
            }
            AbstractC2222311Bre abstractC2222311Bre5 = this.q;
            if (abstractC2222311Bre5 != null) {
                Intrinsics.checkNotNull(abstractC2222311Bre5);
                if (abstractC2222311Bre5.getBottom() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) < getHeight()) {
                    LJIILIIL();
                    AbstractC2222311Bre abstractC2222311Bre6 = this.q;
                    if (abstractC2222311Bre6 instanceof AbstractC2222411Bro) {
                        Intrinsics.checkNotNull(abstractC2222311Bre6);
                        AbstractC2222311Bre abstractC2222311BreLJIILLIIL2 = LJIILLIIL(abstractC2222311Bre6);
                        if (abstractC2222311BreLJIILLIIL2 instanceof AbstractC2222411Bro) {
                            AbstractC2222311Bre abstractC2222311Bre7 = this.q;
                            if (abstractC2222311Bre7 != null) {
                                tag3 = abstractC2222311Bre7.getTag(R.id.t3__res_0x7f0a83d5);
                            }
                            if ((tag3 instanceof Integer) && (num3 = (Integer) tag3) != null) {
                                num3.intValue();
                            }
                            InterfaceC2222531Bs0 listener2 = getListener();
                            AbstractC2222311Bre abstractC2222311Bre8 = this.q;
                            Intrinsics.checkNotNull(abstractC2222311Bre8, "null cannot be cast to non-null type com.bytedance.bdp.app.miniapp.reader.ui.page.v2.ContentReaderPage");
                            listener2.LJI(1, (AbstractC2222411Bro) abstractC2222311Bre8, (AbstractC2222411Bro) abstractC2222311BreLJIILLIIL2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i >= 0) {
            return;
        }
        AbstractC2222311Bre abstractC2222311Bre9 = this.q;
        if (abstractC2222311Bre9 != null) {
            Intrinsics.checkNotNull(abstractC2222311Bre9);
            if (abstractC2222311Bre9.getTop() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) >= getHeight()) {
                LJIILIIL();
                AbstractC2222311Bre abstractC2222311Bre10 = this.q;
                if (abstractC2222311Bre10 instanceof AbstractC2222411Bro) {
                    Intrinsics.checkNotNull(abstractC2222311Bre10);
                    AbstractC2222311Bre abstractC2222311BreLJIILL = LJIILL(abstractC2222311Bre10);
                    if (abstractC2222311BreLJIILL instanceof AbstractC2222411Bro) {
                        AbstractC2222311Bre abstractC2222311Bre11 = this.q;
                        if (abstractC2222311Bre11 != null) {
                            tag = abstractC2222311Bre11.getTag(R.id.t3__res_0x7f0a83d5);
                        } else {
                            tag = null;
                        }
                        if ((tag instanceof Integer) && (num2 = (Integer) tag) != null) {
                            iIntValue = num2.intValue();
                        }
                        InterfaceC2222531Bs0 listener3 = getListener();
                        AbstractC2222311Bre abstractC2222311Bre12 = this.q;
                        Intrinsics.checkNotNull(abstractC2222311Bre12, "null cannot be cast to non-null type com.bytedance.bdp.app.miniapp.reader.ui.page.v2.ContentReaderPage");
                        listener3.LJFF(iIntValue, -1, (AbstractC2222411Bro) abstractC2222311Bre12, (AbstractC2222411Bro) abstractC2222311BreLJIILL);
                    }
                }
            }
        }
        AbstractC2222311Bre abstractC2222311Bre13 = this.p;
        if (abstractC2222311Bre13 == null) {
            return;
        }
        Intrinsics.checkNotNull(abstractC2222311Bre13);
        if (abstractC2222311Bre13.getTop() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) <= 0) {
            return;
        }
        LJIIL();
        AbstractC2222311Bre abstractC2222311Bre14 = this.p;
        if (!(abstractC2222311Bre14 instanceof AbstractC2222411Bro)) {
            return;
        }
        Intrinsics.checkNotNull(abstractC2222311Bre14);
        AbstractC2222311Bre abstractC2222311BreLJIILL2 = LJIILL(abstractC2222311Bre14);
        if (!(abstractC2222311BreLJIILL2 instanceof AbstractC2222411Bro)) {
            return;
        }
        AbstractC2222311Bre abstractC2222311Bre15 = this.p;
        if (abstractC2222311Bre15 != null) {
            tag3 = abstractC2222311Bre15.getTag(R.id.t3__res_0x7f0a83d5);
        }
        if ((tag3 instanceof Integer) && (num = (Integer) tag3) != null) {
            num.intValue();
        }
        InterfaceC2222531Bs0 listener4 = getListener();
        AbstractC2222311Bre abstractC2222311Bre16 = this.p;
        Intrinsics.checkNotNull(abstractC2222311Bre16, "null cannot be cast to non-null type com.bytedance.bdp.app.miniapp.reader.ui.page.v2.ContentReaderPage");
        listener4.LJI(-1, (AbstractC2222411Bro) abstractC2222311Bre16, (AbstractC2222411Bro) abstractC2222311BreLJIILL2);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Integer, java.lang.Boolean> LJIIJ(int r13) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2222551Bs2.LJIIJ(int):kotlin.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(boolean r8) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2222551Bs2.LJIIZILJ(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00cb A[PHI: r2
      0x00cb: PHI (r2v9 X.1Bro) = (r2v7 X.1Bro), (r2v8 X.1Bro), (r2v10 X.1Bro) binds: [B:40:0x00c9, B:36:0x00bf, B:32:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r16) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2222551Bs2.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v32, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v33 */
    @Override // X.InterfaceC2222301Brd
    public final boolean LJ(String contentId) {
        Integer num;
        Object tag;
        boolean zEquals;
        Object tag2;
        int iIntValue;
        Integer num2;
        Integer num3;
        Object tag3;
        boolean zEquals2;
        Object tag4;
        int iIntValue2;
        Integer num4;
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fillPageWithContentId: contentId=");
        sb.append(contentId);
        ?? r1 = 0;
        BdpLogger.i("ScrollVerticalFlipContainer", StringBuilderCache.release(sb));
        List<AbstractC2222311Bre> sortedPages = getSortedPages();
        AbstractC2222311Bre abstractC2222311Bre = (AbstractC2222311Bre) CollectionsKt___CollectionsKt.firstOrNull((List) sortedPages);
        AbstractC2222311Bre abstractC2222311Bre2 = (AbstractC2222311Bre) CollectionsKt___CollectionsKt.lastOrNull((List) sortedPages);
        boolean z = abstractC2222311Bre2 instanceof LoadingReaderPage;
        int i = R.id.t3__res_0x7f0a83d5;
        if (z && Intrinsics.areEqual(abstractC2222311Bre2.getContentId(), contentId)) {
            int top = abstractC2222311Bre2.getTop() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            Object tag5 = abstractC2222311Bre2.getTag(R.id.t3__res_0x7f0a83d5);
            if (tag5 instanceof Integer) {
                num3 = (Integer) tag5;
            } else {
                num3 = null;
            }
            AbstractC2222311Bre abstractC2222311Bre3 = this.q;
            if (abstractC2222311Bre3 != null) {
                tag3 = abstractC2222311Bre3.getTag(R.id.t3__res_0x7f0a83d5);
            } else {
                tag3 = null;
            }
            if (!(tag3 instanceof Integer)) {
                tag3 = null;
            }
            if (num3 != null) {
                zEquals2 = num3.equals(tag3);
            } else {
                zEquals2 = false;
            }
            InterfaceC2222581Bs5 pageFactory = getPageFactory();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            List<AbstractC2222311Bre> listLJFF = pageFactory.LJFF(context, abstractC2222311Bre2.getContentId(), abstractC2222311Bre2.getIndexOfContent(), true, getListener(), false, false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fillPageWithContentId: contentId=");
            sb2.append(contentId);
            sb2.append(", bottom, fill size=");
            sb2.append(listLJFF.size());
            BdpLogger.i("ScrollVerticalFlipContainer", StringBuilderCache.release(sb2));
            if (!listLJFF.isEmpty()) {
                LJIJ();
                int i2 = 0;
                for (Object obj : listLJFF) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    AbstractC2222311Bre abstractC2222311Bre4 = (AbstractC2222311Bre) obj;
                    if (i2 == 0) {
                        if ((abstractC2222311Bre4 instanceof ChapterContentReaderPage) && top >= 0 && top < getHeight()) {
                            LJIIJJI((ChapterContentReaderPage) abstractC2222311Bre4, r1);
                        }
                        if (zEquals2) {
                            Object[] objArr = new Object[1];
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("fillPageWithContentId: contentId=");
                            sb3.append(contentId);
                            sb3.append(", bottom, send event");
                            objArr[r1] = StringBuilderCache.release(sb3);
                            BdpLogger.i("ScrollVerticalFlipContainer", objArr);
                            LJIIL();
                            AbstractC2222311Bre abstractC2222311Bre5 = this.p;
                            if (abstractC2222311Bre5 instanceof AbstractC2222411Bro) {
                                Intrinsics.checkNotNull(abstractC2222311Bre5);
                                AbstractC2222311Bre abstractC2222311BreLJIILLIIL = LJIILLIIL(abstractC2222311Bre5);
                                if (abstractC2222311BreLJIILLIIL instanceof AbstractC2222411Bro) {
                                    AbstractC2222311Bre abstractC2222311Bre6 = this.p;
                                    if (abstractC2222311Bre6 != null) {
                                        tag4 = abstractC2222311Bre6.getTag(R.id.t3__res_0x7f0a83d5);
                                    } else {
                                        tag4 = null;
                                    }
                                    if ((tag4 instanceof Integer) && (num4 = (Integer) tag4) != null) {
                                        iIntValue2 = num4.intValue();
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    InterfaceC2222531Bs0 listener = getListener();
                                    AbstractC2222311Bre abstractC2222311Bre7 = this.p;
                                    Intrinsics.checkNotNull(abstractC2222311Bre7, "null cannot be cast to non-null type com.bytedance.bdp.app.miniapp.reader.ui.page.v2.ContentReaderPage");
                                    listener.LJFF(iIntValue2, 1, (AbstractC2222411Bro) abstractC2222311Bre7, (AbstractC2222411Bro) abstractC2222311BreLJIILLIIL);
                                }
                            }
                        }
                    }
                    LJFF(abstractC2222311Bre4);
                    i2 = i3;
                    r1 = 0;
                }
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1Bs6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJIIIIZZ();
                        this.a.LJIIIZ();
                    }
                });
                return true;
            }
        } else if ((abstractC2222311Bre instanceof LoadingReaderPage) && Intrinsics.areEqual(abstractC2222311Bre.getContentId(), contentId)) {
            int bottom = abstractC2222311Bre.getBottom() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            Object tag6 = abstractC2222311Bre.getTag(R.id.t3__res_0x7f0a83d5);
            if (tag6 instanceof Integer) {
                num = (Integer) tag6;
            } else {
                num = null;
            }
            AbstractC2222311Bre abstractC2222311Bre8 = this.p;
            if (abstractC2222311Bre8 != null) {
                tag = abstractC2222311Bre8.getTag(R.id.t3__res_0x7f0a83d5);
            } else {
                tag = null;
            }
            if (!(tag instanceof Integer)) {
                tag = null;
            }
            if (num != null) {
                zEquals = num.equals(tag);
            } else {
                zEquals = false;
            }
            InterfaceC2222581Bs5 pageFactory2 = getPageFactory();
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            List<AbstractC2222311Bre> listLJFF2 = pageFactory2.LJFF(context2, abstractC2222311Bre.getContentId(), abstractC2222311Bre.getIndexOfContent(), true, getListener(), false, false);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("fillPageWithContentId: contentId=");
            sb4.append(contentId);
            sb4.append(", top, fill size=");
            sb4.append(listLJFF2.size());
            int i4 = 0;
            BdpLogger.i("ScrollVerticalFlipContainer", StringBuilderCache.release(sb4));
            if (!listLJFF2.isEmpty()) {
                LJIJI();
                int i5 = 0;
                for (Object obj2 : CollectionsKt___CollectionsKt.reversed(listLJFF2)) {
                    i4++;
                    if (i5 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    AbstractC2222311Bre abstractC2222311Bre9 = (AbstractC2222311Bre) obj2;
                    if (i5 == 0) {
                        if ((abstractC2222311Bre9 instanceof ChapterContentReaderPage) && bottom > 0 && bottom <= getHeight()) {
                            LJIIJJI((ChapterContentReaderPage) abstractC2222311Bre9, false);
                        }
                        if (zEquals) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("fillPageWithContentId: contentId=");
                            sb5.append(contentId);
                            sb5.append(", top, send event");
                            BdpLogger.i("ScrollVerticalFlipContainer", StringBuilderCache.release(sb5));
                            LJIILIIL();
                            AbstractC2222311Bre abstractC2222311Bre10 = this.q;
                            if (abstractC2222311Bre10 instanceof AbstractC2222411Bro) {
                                Intrinsics.checkNotNull(abstractC2222311Bre10);
                                AbstractC2222311Bre abstractC2222311BreLJIILL = LJIILL(abstractC2222311Bre10);
                                if (abstractC2222311BreLJIILL instanceof AbstractC2222411Bro) {
                                    AbstractC2222311Bre abstractC2222311Bre11 = this.q;
                                    if (abstractC2222311Bre11 != null) {
                                        tag2 = abstractC2222311Bre11.getTag(i);
                                    } else {
                                        tag2 = null;
                                    }
                                    if ((tag2 instanceof Integer) && (num2 = (Integer) tag2) != null) {
                                        iIntValue = num2.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    InterfaceC2222531Bs0 listener2 = getListener();
                                    AbstractC2222311Bre abstractC2222311Bre12 = this.q;
                                    Intrinsics.checkNotNull(abstractC2222311Bre12, "null cannot be cast to non-null type com.bytedance.bdp.app.miniapp.reader.ui.page.v2.ContentReaderPage");
                                    listener2.LJFF(iIntValue, -1, (AbstractC2222411Bro) abstractC2222311Bre12, (AbstractC2222411Bro) abstractC2222311BreLJIILL);
                                }
                            }
                        }
                    }
                    LJI(abstractC2222311Bre9);
                    i5 = i4;
                    i = R.id.t3__res_0x7f0a83d5;
                }
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1Bs7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJIIIIZZ();
                        this.a.LJIIIZ();
                    }
                });
                return true;
            }
        }
        BdpLogger.e("ScrollVerticalFlipContainer", "fillPageWithContentId: no page to fill");
        return false;
    }

    public final void LJIIJJI(final ChapterContentReaderPage chapterContentReaderPage, final boolean z) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1Brp
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() throws JSONException {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                IntRange intRangeUntil = RangesKt___RangesKt.until(0, chapterContentReaderPage.getChildCount());
                ChapterContentReaderPage chapterContentReaderPage2 = chapterContentReaderPage;
                C2222551Bs2 c2222551Bs2 = this;
                long j = jCurrentTimeMillis;
                boolean z2 = z;
                Iterator<Integer> it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    View childAt = chapterContentReaderPage2.getChildAt(((IntIterator) it).nextInt());
                    if (childAt instanceof C1095904Ag) {
                        Rect rect = new Rect();
                        childAt.getGlobalVisibleRect(rect);
                        int iWidth = rect.width();
                        int iHeight = rect.height();
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("sensitive_word_detect", z2);
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.fli2.im.ScrollVerticalFlipContainer$detectLCPElement$globalLayoutListener$1", "onGlobalLayout", "java/lang/Exception", ProfileManager.VERSION);
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                        }
                        if (iWidth > 0 && iHeight > 0) {
                            c2222551Bs2.getListener().LIZ(ReaderEventListener.ViewType.Text, j, iWidth, iHeight, null, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        }
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.getViewTreeObserver(), this);
            }
        });
    }

    @Override // X.InterfaceC2222301Brd
    public final void LIZ(String contentId, C2222321Brf indexOfContent) {
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(indexOfContent, "indexOfContent");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        this.n = 0;
        this.o = 0;
        InterfaceC2222581Bs5 pageFactory = getPageFactory();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        Iterator<T> it = pageFactory.LJFF(context, contentId, indexOfContent, true, getListener(), false, true).iterator();
        while (it.hasNext()) {
            LJFF((AbstractC2222311Bre) it.next());
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1Bs4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2222551Bs2 c2222551Bs2 = this.a;
                c2222551Bs2.setTopAddLineY(-c2222551Bs2.getHeight());
                C2222551Bs2 c2222551Bs22 = this.a;
                c2222551Bs22.setBottomAddLineY(c2222551Bs22.getHeight() * 2);
                C2222551Bs2 c2222551Bs23 = this.a;
                c2222551Bs23.setTopRemoveLineY((-c2222551Bs23.getHeight()) * 3);
                C2222551Bs2 c2222551Bs24 = this.a;
                c2222551Bs24.setBottomRemoveLineY(c2222551Bs24.getHeight() * 4);
                this.a.LJIIIIZZ();
                this.a.LJIIIZ();
                this.a.LJIIZILJ(true);
                List<AbstractC2222311Bre> sortedPages = this.a.getSortedPages();
                ArrayList arrayList = new ArrayList();
                for (Object obj : sortedPages) {
                    if (obj instanceof ChapterContentReaderPage) {
                        arrayList.add(obj);
                    }
                }
                C2222551Bs2 c2222551Bs25 = this.a;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ChapterContentReaderPage chapterContentReaderPage = (ChapterContentReaderPage) it2.next();
                    if ((chapterContentReaderPage.getTop() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c2222551Bs25) >= 0 && chapterContentReaderPage.getTop() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c2222551Bs25) < c2222551Bs25.getHeight()) || (chapterContentReaderPage.getBottom() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c2222551Bs25) > 0 && chapterContentReaderPage.getBottom() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c2222551Bs25) <= c2222551Bs25.getHeight())) {
                        c2222551Bs25.LJIIJJI(chapterContentReaderPage, true);
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC2222301Brd
    public final boolean LIZJ(UUID uuid, String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<AbstractC2222311Bre> sortedPages = getSortedPages();
        ArrayList arrayList = new ArrayList();
        for (Object obj : sortedPages) {
            if (obj instanceof InterfaceC2222611Bs8) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            InterfaceC2222611Bs8 interfaceC2222611Bs8 = (InterfaceC2222611Bs8) it.next();
            if (uuid == null) {
                if (interfaceC2222611Bs8.LIZ(event, jSONObject)) {
                    z = true;
                }
            } else if (Intrinsics.areEqual(interfaceC2222611Bs8.getUuid(), uuid)) {
                boolean zLIZ = interfaceC2222611Bs8.LIZ(event, jSONObject);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendPageElementEvent event=");
                sb.append(event);
                sb.append(", uuid=");
                sb.append(uuid);
                sb.append(" res=");
                sb.append(zLIZ);
                BdpLogger.i("ScrollVerticalFlipContainer", StringBuilderCache.release(sb));
                return zLIZ;
            }
        }
        if (uuid == null) {
            BdpLogger.i("ScrollVerticalFlipContainer", "sendPageElementEvent event=" + event + ", uuid=" + uuid + " isSuccess=" + z);
            return z;
        }
        BdpLogger.e("ScrollVerticalFlipContainer", "sendPageElementEvent event=" + event + ", uuid=" + uuid + " fail");
        return z;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        AbstractC2222311Bre abstractC2222311Bre = this.p;
        if (abstractC2222311Bre != null) {
            Intrinsics.checkNotNull(abstractC2222311Bre);
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            AbstractC2222311Bre abstractC2222311Bre2 = this.p;
            Intrinsics.checkNotNull(abstractC2222311Bre2);
            abstractC2222311Bre.LJIIIIZZ(null, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY - abstractC2222311Bre2.getTop()));
        }
        AbstractC2222311Bre abstractC2222311Bre3 = this.q;
        if (abstractC2222311Bre3 != null) {
            Intrinsics.checkNotNull(abstractC2222311Bre3);
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this);
            AbstractC2222311Bre abstractC2222311Bre4 = this.q;
            Intrinsics.checkNotNull(abstractC2222311Bre4);
            abstractC2222311Bre3.LJIIIIZZ(null, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY2 - abstractC2222311Bre4.getTop()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2222551Bs2(Context context, C2220501Boj config, InterfaceC2222581Bs5 pageFactory, InterfaceC2222531Bs0 listener) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(pageFactory, "pageFactory");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = config;
        this.b = pageFactory;
        this.c = listener;
        this.d = true;
        this.e = new Scroller(context);
        this.f = VelocityTracker.obtain();
        this.f4616t = -6000;
        this.u = 8000;
        this.v = -8000;
        this.w = 10000;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -1));
        setOrientation(1);
        float scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.k = scaledTouchSlop * scaledTouchSlop;
        Iterator<T> it = getPageFactory().LIZ(context, true, getListener()).iterator();
        while (it.hasNext()) {
            LJFF((AbstractC2222311Bre) it.next());
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1Bs3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ScrollVerticalFlipContainer, width=");
                sb.append(this.a.getWidth());
                sb.append(", height=");
                sb.append(this.a.getHeight());
                BdpLogger.i("ReaderSize", StringBuilderCache.release(sb));
                C2222551Bs2 c2222551Bs2 = this.a;
                c2222551Bs2.setTopAddLineY(-c2222551Bs2.getHeight());
                C2222551Bs2 c2222551Bs22 = this.a;
                c2222551Bs22.setBottomAddLineY(c2222551Bs22.getHeight() * 2);
                C2222551Bs2 c2222551Bs23 = this.a;
                c2222551Bs23.setTopRemoveLineY((-c2222551Bs23.getHeight()) * 3);
                C2222551Bs2 c2222551Bs24 = this.a;
                c2222551Bs24.setBottomRemoveLineY(c2222551Bs24.getHeight() * 4);
                if (this.a.getShouldAutoInit()) {
                    this.a.LJIIIIZZ();
                    this.a.LJIIIZ();
                    this.a.LJIIZILJ(true);
                    List<AbstractC2222311Bre> sortedPages = this.a.getSortedPages();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : sortedPages) {
                        if (obj instanceof ChapterContentReaderPage) {
                            arrayList.add(obj);
                        }
                    }
                    C2222551Bs2 c2222551Bs25 = this.a;
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ChapterContentReaderPage chapterContentReaderPage = (ChapterContentReaderPage) it2.next();
                        if ((chapterContentReaderPage.getTop() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c2222551Bs25) >= 0 && chapterContentReaderPage.getTop() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c2222551Bs25) < c2222551Bs25.getHeight()) || (chapterContentReaderPage.getBottom() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c2222551Bs25) > 0 && chapterContentReaderPage.getBottom() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(c2222551Bs25) <= c2222551Bs25.getHeight())) {
                            c2222551Bs25.LJIIJJI(chapterContentReaderPage, false);
                        }
                    }
                }
            }
        });
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        List<AbstractC2222311Bre> listEmptyList;
        ChapterContentReaderPage chapterContentReaderPage;
        List<GeneralElement> generalElementList;
        int iIntValue;
        Integer num;
        Integer num2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("====== count: ");
        sb.append(getChildCount());
        sb.append(" ====================");
        String strRelease = StringBuilderCache.release(sb);
        int i5 = 0;
        BdpLogger.d("ScrollVerticalFlipContainer", strRelease);
        List<AbstractC2222311Bre> sortedPages = getSortedPages();
        int i6 = this.n;
        Iterator<AbstractC2222311Bre> it = sortedPages.iterator();
        int i7 = 0;
        while (true) {
            if (it.hasNext()) {
                Object tag = it.next().getTag(R.id.t3__res_0x7f0a83d5);
                if (tag instanceof Integer) {
                    num2 = (Integer) tag;
                } else {
                    num2 = null;
                }
                int i8 = this.o;
                if (num2 == null || num2.intValue() != i8) {
                    i7++;
                }
            } else {
                i7 = -1;
                break;
            }
        }
        try {
            listEmptyList = sortedPages.subList(0, i7);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.fli2.im.scr26", "olay", "java/lang/Exception", ProfileManager.VERSION);
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        try {
            sortedPages = sortedPages.subList(i7, sortedPages.size());
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.rea1.ui.fli2.im.scr26", "olay", "java/lang/Exception", ProfileManager.VERSION);
        }
        int i9 = i6;
        for (AbstractC2222311Bre abstractC2222311Bre : CollectionsKt___CollectionsKt.reversed(listEmptyList)) {
            int measuredWidth = abstractC2222311Bre.getMeasuredWidth();
            int measuredHeight = abstractC2222311Bre.getMeasuredHeight();
            int i10 = i9 - measuredHeight;
            abstractC2222311Bre.layout(i5, i10, measuredWidth, i9);
            this.n = i10;
            Object tag2 = abstractC2222311Bre.getTag(R.id.t3__res_0x7f0a83d5);
            if ((tag2 instanceof Integer) && (num = (Integer) tag2) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            this.o = iIntValue;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onLayout: ");
            sb2.append(abstractC2222311Bre.getTag(R.id.t3__res_0x7f0a83d5));
            sb2.append(", addTop, height=");
            sb2.append(measuredHeight);
            sb2.append(", {0, ");
            sb2.append(i10 - measuredHeight);
            sb2.append(", ");
            sb2.append(measuredWidth);
            sb2.append(", ");
            sb2.append(i10);
            sb2.append("}, type=");
            sb2.append(abstractC2222311Bre.getClass().getName());
            sb2.append(", contentId=");
            sb2.append(abstractC2222311Bre.getContentId());
            sb2.append(", indexOfContent=");
            sb2.append(abstractC2222311Bre.getIndexOfContent().LIZIZ());
            BdpLogger.d("ScrollVerticalFlipContainer", StringBuilderCache.release(sb2));
            i9 = i10;
            i5 = 0;
        }
        int i11 = 0;
        for (Object obj : sortedPages) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            AbstractC2222311Bre abstractC2222311Bre2 = (AbstractC2222311Bre) obj;
            int measuredWidth2 = abstractC2222311Bre2.getMeasuredWidth();
            int measuredHeight2 = abstractC2222311Bre2.getMeasuredHeight();
            int i13 = i6 + measuredHeight2;
            abstractC2222311Bre2.layout(0, i6, measuredWidth2, i13);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onLayout: ");
            sb3.append(abstractC2222311Bre2.getTag(R.id.t3__res_0x7f0a83d5));
            sb3.append(", addBottom, height=");
            sb3.append(measuredHeight2);
            sb3.append(", {0, ");
            sb3.append(i6);
            sb3.append(", ");
            sb3.append(measuredWidth2);
            sb3.append(", ");
            sb3.append(i13);
            sb3.append("}, type=");
            sb3.append(abstractC2222311Bre2.getClass().getName());
            sb3.append(", contentId=");
            sb3.append(abstractC2222311Bre2.getContentId());
            sb3.append(", indexOfContent=");
            sb3.append(abstractC2222311Bre2.getIndexOfContent().LIZIZ());
            BdpLogger.d("ScrollVerticalFlipContainer", StringBuilderCache.release(sb3));
            if (!(abstractC2222311Bre2 instanceof C2222351Bri)) {
                if ((abstractC2222311Bre2 instanceof ChapterContentReaderPage) && (chapterContentReaderPage = (ChapterContentReaderPage) abstractC2222311Bre2) != null && (generalElementList = chapterContentReaderPage.getGeneralElementList()) != null && (!(generalElementList instanceof Collection) || !generalElementList.isEmpty())) {
                    Iterator<T> it2 = generalElementList.iterator();
                    while (it2.hasNext()) {
                        if (((GeneralElement) it2.next()).getType() == GeneralElement.Type.LYNX_VIEW) {
                            if (abstractC2222311Bre2.getBottom() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) <= 0) {
                            }
                        }
                    }
                }
            } else if (abstractC2222311Bre2.getBottom() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) <= 0 && abstractC2222311Bre2.getBottom() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) < getHeight()) {
                int bottom = (abstractC2222311Bre2.getBottom() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this)) - getHeight();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onLayout: ");
                sb4.append(abstractC2222311Bre2.getTag(R.id.t3__res_0x7f0a83d5));
                sb4.append(", needPositionAdjustment, offset=");
                sb4.append(bottom);
                BdpLogger.i("ScrollVerticalFlipContainer", StringBuilderCache.release(sb4));
                scrollBy(0, bottom);
                LJIIZILJ(true);
            }
            i6 = i13;
            i11 = i12;
        }
        LJIIL();
        LJIILIIL();
    }
}
