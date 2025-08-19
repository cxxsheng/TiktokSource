package X;

import Y.ASListenerS22S0100000_33;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0tf8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678150tf8 implements InterfaceC1025590cgc {
    public final RecyclerView LIZ;
    public final LifecycleOwner LIZIZ;
    public final InterfaceC972203kL LIZJ;
    public int LIZLLL;
    public int LJ;
    public final int LJFF;
    public final int[] LJI;
    public final Rect LJII;
    public boolean LJIIIIZZ;
    public final LinkedHashSet<AbstractC1678190tfC> LJIIIZ;
    public AbstractC1678190tfC LJIIJ;
    public AbstractC1678190tfC LJIIJJI;
    public AbstractC1678190tfC LJIIL;

    public final void LJII() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.LIZ, this.LJI);
        Rect rect = this.LJII;
        int[] iArr = this.LJI;
        int i = iArr[0];
        int i2 = iArr[1];
        rect.set(i, i2, this.LJ + i, this.LIZLLL + i2);
    }

    @Override // X.InterfaceC1025590cgc
    public final void LIZ() {
        if (CollectionUtils.isEmpty(this.LJIIIZ)) {
            return;
        }
        Iterator<AbstractC1678190tfC> it = this.LJIIIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            AbstractC1678190tfC next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            AbstractC1678190tfC abstractC1678190tfC = next;
            if (abstractC1678190tfC.LIZ == 1) {
                abstractC1678190tfC.LJFF();
                abstractC1678190tfC.LIZ = 0;
            }
        }
    }

    @Override // X.InterfaceC1025590cgc
    public final void onPause() {
        if (!CollectionUtils.isEmpty(this.LJIIIZ)) {
            Iterator<AbstractC1678190tfC> it = this.LJIIIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                AbstractC1678190tfC next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                LJIIIZ(next, true);
            }
        }
        this.LJIIIIZZ = false;
    }

    @Override // X.InterfaceC1025590cgc
    public final void LIZJ(AbstractC1678190tfC abstractC1678190tfC) {
        this.LJIIL = abstractC1678190tfC;
    }

    @Override // X.InterfaceC1025590cgc
    public final void LJ(AbstractC1678190tfC abstractC1678190tfC) {
        this.LJIIJJI = abstractC1678190tfC;
    }

    @Override // X.InterfaceC1025590cgc
    public final void LJFF(C1677860tef c1677860tef) {
        if (c1677860tef != null) {
            this.LJIIIZ.remove(c1677860tef);
            LJIIIZ(c1677860tef, false);
        }
    }

    @Override // X.InterfaceC1025590cgc
    public final void LIZIZ(final AbstractC1678190tfC abstractC1678190tfC) {
        if (!(this.LIZIZ instanceof Fragment)) {
            return;
        }
        TimonTransmit.android_view_View_post(this.LIZ, new Runnable() { // from class: X.0tfB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC973003kT interfaceC973003kTLIZ;
                Integer numValueOf;
                String aid;
                Aweme awemeLIZ;
                AbstractC1678190tfC abstractC1678190tfC2 = this.a.LJIIJ;
                if (Intrinsics.areEqual(abstractC1678190tfC2, abstractC1678190tfC)) {
                    return;
                }
                if (abstractC1678190tfC2 != null && abstractC1678190tfC2.LIZLLL()) {
                    this.a.getClass();
                    C1678150tf8.LJIIIZ(abstractC1678190tfC2, false);
                }
                HashSet hashSet = new HashSet();
                hashSet.addAll(this.a.LJIIIZ);
                C1678150tf8 c1678150tf8 = this.a;
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    AbstractC1678190tfC abstractC1678190tfC3 = (AbstractC1678190tfC) it.next();
                    c1678150tf8.getClass();
                    C1678150tf8.LJIIIZ(abstractC1678190tfC3, false);
                }
                AbstractC1678190tfC abstractC1678190tfC4 = abstractC1678190tfC;
                if ((abstractC1678190tfC4 != null && abstractC1678190tfC4.LIZ == 1) || (interfaceC973003kTLIZ = this.a.LIZJ.LIZ()) == null || !interfaceC973003kTLIZ.getCanPlay()) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[focusSpecifiedItem] try start play ");
                AbstractC1678190tfC abstractC1678190tfC5 = abstractC1678190tfC;
                if (abstractC1678190tfC5 != null) {
                    numValueOf = Integer.valueOf(abstractC1678190tfC5.LIZJ());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(' ');
                AbstractC1678190tfC abstractC1678190tfC6 = abstractC1678190tfC;
                if (abstractC1678190tfC6 == null || (awemeLIZ = abstractC1678190tfC6.LIZ()) == null || (aid = awemeLIZ.getAid()) == null) {
                    aid = "null";
                }
                sb.append(aid);
                C1677760teV.LIZIZ("StoryScrollStateManager", StringBuilderCache.release(sb));
                C1678150tf8 c1678150tf82 = this.a;
                AbstractC1678190tfC abstractC1678190tfC7 = abstractC1678190tfC;
                c1678150tf82.LJIIJ = abstractC1678190tfC7;
                if (abstractC1678190tfC7 != null) {
                    abstractC1678190tfC7.LJ();
                }
                AbstractC1678190tfC abstractC1678190tfC8 = abstractC1678190tfC;
                if (abstractC1678190tfC8 != null) {
                    abstractC1678190tfC8.LIZ = 1;
                }
                this.a.getClass();
            }
        });
    }

    @Override // X.InterfaceC1025590cgc
    public final void LIZLLL(C1677860tef c1677860tef) {
        if (c1677860tef != null) {
            if (c1677860tef.LIZLLL()) {
                c1677860tef.LJFF();
            }
            c1677860tef.LIZ = 0;
            this.LJIIIZ.add(c1677860tef);
        }
    }

    public final void LJIIIIZZ(final boolean z) {
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        if ((lifecycleOwner instanceof Fragment) && !((Fragment) lifecycleOwner).isResumed()) {
            return;
        }
        InterfaceC986203mb interfaceC986203mbLIZIZ = this.LIZJ.LIZIZ();
        if (interfaceC986203mbLIZIZ != null && interfaceC986203mbLIZIZ.cF()) {
            AbstractC1678190tfC abstractC1678190tfC = this.LJIIJ;
            if (abstractC1678190tfC != null) {
                LJIIIZ(abstractC1678190tfC, false);
                return;
            }
            return;
        }
        if (this.LIZLLL == 0) {
            TimonTransmit.android_view_View_post(this.LIZ, new RunnableC1678200tfD(this));
        }
        TimonTransmit.android_view_View_post(this.LIZ, new Runnable() { // from class: X.0tfA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1678190tfC abstractC1678190tfCLJI;
                String aid;
                String aid2;
                String aid3;
                InterfaceC973003kT interfaceC973003kTLIZ;
                String aid4;
                String aid5;
                Aweme awemeLIZ;
                HashSet<AbstractC1678190tfC> hashSet = new HashSet<>();
                this.a.LJII();
                hashSet.addAll(this.a.LJIIIZ);
                if (hashSet.isEmpty()) {
                    return;
                }
                if (z) {
                    C1678150tf8 c1678150tf8 = this.a;
                    abstractC1678190tfCLJI = c1678150tf8.LJIIJJI;
                    if (abstractC1678190tfCLJI == null) {
                        abstractC1678190tfCLJI = c1678150tf8.LJI(hashSet);
                    }
                    this.a.LJIIJJI = null;
                } else {
                    C1678150tf8 c1678150tf82 = this.a;
                    abstractC1678190tfCLJI = c1678150tf82.LJIIL;
                    if (abstractC1678190tfCLJI == null) {
                        abstractC1678190tfCLJI = c1678150tf82.LJI(hashSet);
                    }
                    this.a.LJIIL = null;
                }
                AbstractC1678190tfC abstractC1678190tfC2 = this.a.LJIIJ;
                if (abstractC1678190tfCLJI == null) {
                    if (abstractC1678190tfC2 != null && abstractC1678190tfC2.LIZLLL()) {
                        this.a.getClass();
                        C1678150tf8.LJIIIZ(abstractC1678190tfC2, false);
                        return;
                    }
                    return;
                }
                if (abstractC1678190tfC2 != null && (awemeLIZ = abstractC1678190tfC2.LIZ()) != null) {
                    aid = awemeLIZ.getAid();
                } else {
                    aid = null;
                }
                Aweme awemeLIZ2 = abstractC1678190tfCLJI.LIZ();
                if (awemeLIZ2 != null) {
                    aid2 = awemeLIZ2.getAid();
                } else {
                    aid2 = null;
                }
                if (TextUtils.equals(aid, aid2) && abstractC1678190tfCLJI.LIZ == 1) {
                    return;
                }
                Aweme awemeLIZ3 = abstractC1678190tfCLJI.LIZ();
                if (awemeLIZ3 != null) {
                    aid3 = awemeLIZ3.getAid();
                } else {
                    aid3 = null;
                }
                Iterator<AbstractC1678190tfC> it = hashSet.iterator();
                while (it.hasNext()) {
                    AbstractC1678190tfC next = it.next();
                    Aweme awemeLIZ4 = next.LIZ();
                    if (awemeLIZ4 != null) {
                        aid5 = awemeLIZ4.getAid();
                    } else {
                        aid5 = null;
                    }
                    if (!TextUtils.equals(aid3, aid5)) {
                        C1678150tf8.LJIIIZ(next, false);
                    }
                }
                if (abstractC1678190tfCLJI.LIZ != 1 && (interfaceC973003kTLIZ = this.a.LIZJ.LIZ()) != null && interfaceC973003kTLIZ.getCanPlay()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[handleVideoPlayStatus] try start play ");
                    sb.append(abstractC1678190tfCLJI.LIZJ());
                    sb.append(' ');
                    Aweme awemeLIZ5 = abstractC1678190tfCLJI.LIZ();
                    if (awemeLIZ5 == null || (aid4 = awemeLIZ5.getAid()) == null) {
                        aid4 = "null";
                    }
                    sb.append(aid4);
                    C1677760teV.LIZIZ("StoryScrollStateManager", StringBuilderCache.release(sb));
                    this.a.LJIIJ = abstractC1678190tfCLJI;
                    abstractC1678190tfCLJI.LJ();
                    abstractC1678190tfCLJI.LIZ = 1;
                    this.a.getClass();
                }
            }
        });
    }

    public final AbstractC1678190tfC LJI(HashSet<AbstractC1678190tfC> hashSet) {
        Object obj = null;
        if (hashSet.isEmpty()) {
            return null;
        }
        Iterator it = CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.toList(hashSet), new Comparator() { // from class: X.0tf1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                AbstractC1678190tfC abstractC1678190tfC = (AbstractC1678190tfC) t2;
                AbstractC1678190tfC abstractC1678190tfC2 = (AbstractC1678190tfC) t3;
                return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(Math.abs(((abstractC1678190tfC.LIZIZ().top + abstractC1678190tfC.LIZIZ().bottom) / 2) - (this.a.LJFF / 2))), Integer.valueOf(Math.abs(((abstractC1678190tfC2.LIZIZ().top + abstractC1678190tfC2.LIZIZ().bottom) / 2) - (this.a.LJFF / 2))));
            }
        }).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Rect rectLIZIZ = ((AbstractC1678190tfC) next).LIZIZ();
            Integer numValueOf = Integer.valueOf((rectLIZIZ.top - rectLIZIZ.bottom) / 3);
            if (numValueOf.intValue() > 0) {
                numValueOf.intValue();
            }
            int i = rectLIZIZ.bottom;
            Rect rect = this.LJII;
            if (i > rect.top && rectLIZIZ.top < rect.bottom) {
                obj = next;
                break;
            }
        }
        return (AbstractC1678190tfC) obj;
    }

    @Override // X.InterfaceC1025590cgc
    public final void onResume(boolean z) {
        InterfaceC986203mb interfaceC986203mbLIZIZ = this.LIZJ.LIZIZ();
        if (interfaceC986203mbLIZIZ != null && interfaceC986203mbLIZIZ.cF()) {
            return;
        }
        CommentService.LIZ.getClass();
        if (!CommentServiceImpl.LLLL().LLIIIZ(this.LIZ.getContext())) {
            if (z) {
                LifecycleOwner lifecycleOwner = this.LIZIZ;
                if ((lifecycleOwner instanceof Fragment) && !((Fragment) lifecycleOwner).isResumed()) {
                    return;
                }
                InterfaceC986203mb interfaceC986203mbLIZIZ2 = this.LIZJ.LIZIZ();
                if (interfaceC986203mbLIZIZ2 != null && interfaceC986203mbLIZIZ2.cF()) {
                    AbstractC1678190tfC abstractC1678190tfC = this.LJIIJ;
                    if (abstractC1678190tfC == null) {
                        return;
                    }
                    LJIIIZ(abstractC1678190tfC, false);
                    return;
                }
                TimonTransmit.android_view_View_post(this.LIZ, new Runnable() { // from class: X.0tf9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Integer numValueOf;
                        Object next;
                        InterfaceC973003kT interfaceC973003kTLIZ;
                        String aid;
                        Aweme awemeLIZ;
                        Boolean boolValueOf;
                        HashSet hashSet = new HashSet();
                        this.a.LJII();
                        hashSet.addAll(this.a.LJIIIZ);
                        if (hashSet.isEmpty()) {
                            return;
                        }
                        C1678150tf8 c1678150tf8 = this.a;
                        Iterator it = hashSet.iterator();
                        while (true) {
                            numValueOf = null;
                            if (it.hasNext()) {
                                next = it.next();
                                AbstractC1678190tfC abstractC1678190tfC2 = (AbstractC1678190tfC) next;
                                InterfaceC986203mb interfaceC986203mbLIZIZ3 = c1678150tf8.LIZJ.LIZIZ();
                                if (interfaceC986203mbLIZIZ3 == null || !interfaceC986203mbLIZIZ3.u11() || abstractC1678190tfC2.LIZJ() != 1) {
                                    InterfaceC986203mb interfaceC986203mbLIZIZ4 = c1678150tf8.LIZJ.LIZIZ();
                                    if (interfaceC986203mbLIZIZ4 != null) {
                                        boolValueOf = Boolean.valueOf(interfaceC986203mbLIZIZ4.u11());
                                    } else {
                                        boolValueOf = null;
                                    }
                                    if (C098S.LIZ(boolValueOf) && abstractC1678190tfC2.LIZJ() == 0) {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        AbstractC1678190tfC abstractC1678190tfC3 = (AbstractC1678190tfC) next;
                        AbstractC1678190tfC abstractC1678190tfC4 = this.a.LJIIJ;
                        if (abstractC1678190tfC4 != null && abstractC1678190tfC4.LIZLLL()) {
                            this.a.getClass();
                            C1678150tf8.LJIIIZ(abstractC1678190tfC4, false);
                        }
                        C1678150tf8 c1678150tf82 = this.a;
                        Iterator it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            AbstractC1678190tfC abstractC1678190tfC5 = (AbstractC1678190tfC) it2.next();
                            c1678150tf82.getClass();
                            C1678150tf8.LJIIIZ(abstractC1678190tfC5, false);
                        }
                        if ((abstractC1678190tfC3 != null && abstractC1678190tfC3.LIZ == 1) || (interfaceC973003kTLIZ = this.a.LIZJ.LIZ()) == null || !interfaceC973003kTLIZ.getCanPlay()) {
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[handleRefreshPlayStatus] try start play ");
                        if (abstractC1678190tfC3 != null) {
                            numValueOf = Integer.valueOf(abstractC1678190tfC3.LIZJ());
                        }
                        sb.append(numValueOf);
                        sb.append(' ');
                        if (abstractC1678190tfC3 == null || (awemeLIZ = abstractC1678190tfC3.LIZ()) == null || (aid = awemeLIZ.getAid()) == null) {
                            aid = "null";
                        }
                        sb.append(aid);
                        C1677760teV.LIZIZ("StoryScrollStateManager", StringBuilderCache.release(sb));
                        this.a.LJIIJ = abstractC1678190tfC3;
                        if (abstractC1678190tfC3 != null) {
                            abstractC1678190tfC3.LJ();
                            abstractC1678190tfC3.LIZ = 1;
                        }
                        this.a.getClass();
                    }
                });
                return;
            }
            LJIIIIZZ(true);
        }
    }

    public static void LJIIIZ(AbstractC1678190tfC abstractC1678190tfC, boolean z) {
        String aid;
        if (abstractC1678190tfC.LIZLLL() || z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try stop play ");
            sb.append(abstractC1678190tfC.LIZJ());
            sb.append(' ');
            Aweme awemeLIZ = abstractC1678190tfC.LIZ();
            if (awemeLIZ == null || (aid = awemeLIZ.getAid()) == null) {
                aid = "null";
            }
            sb.append(aid);
            C1677760teV.LIZIZ("StoryScrollStateManager", StringBuilderCache.release(sb));
            abstractC1678190tfC.LIZ = 0;
            abstractC1678190tfC.LJFF();
        }
    }

    public C1678150tf8(RecyclerView recyclerView, LifecycleOwner lifecycleOwner, InterfaceC972203kL storyFlowContext) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(storyFlowContext, "storyFlowContext");
        this.LIZ = recyclerView;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = storyFlowContext;
        AhaUtil.Companion.getClass();
        Context context = recyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LJFF = C553640Lgl.LIZ(context);
        this.LJI = new int[2];
        this.LJII = new Rect();
        this.LJIIIZ = new LinkedHashSet<>();
        UnitUtils.dp2px(60.0d);
        UnitUtils.dp2px(64.0d);
        TimonTransmit.android_view_View_post(recyclerView, new RunnableC1678200tfD(this));
        recyclerView.addOnScrollListener(new ASListenerS22S0100000_33(this, 0));
    }
}
