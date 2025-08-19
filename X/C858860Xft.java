package X;

import Y.AComparatorS803S0100000_20;
import Y.AObjectS158S0100000_20;
import Y.ASListenerS11S0100000_20;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Xft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C858860Xft {
    public final RecyclerView LIZ;
    public final LifecycleOwner LIZIZ;
    public boolean LIZJ;
    public final LinkedHashSet<AbstractC858890Xfw> LIZLLL;
    public final int[] LJ;
    public int LJFF;
    public int LJI;
    public final Rect LJII;
    public final int LJIIIIZZ;
    public AbstractC858890Xfw LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public boolean LJIIL;

    public final void LIZJ() {
        if (CollectionUtils.isEmpty(this.LIZLLL)) {
            return;
        }
        Iterator<AbstractC858890Xfw> it = this.LIZLLL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            AbstractC858890Xfw next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            LIZLLL(next);
        }
    }

    public final void LIZ() {
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        if ((lifecycleOwner instanceof Fragment) && !((Fragment) lifecycleOwner).isResumed()) {
            return;
        }
        LifecycleOwner lifecycleOwner2 = this.LIZIZ;
        if ((lifecycleOwner2 instanceof FragmentActivity) && !((ComponentActivity) lifecycleOwner2).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            return;
        }
        if (this.LJFF == 0) {
            TimonTransmit.android_view_View_post(this.LIZ, new RunnableC858880Xfv(this));
        }
        TimonTransmit.android_view_View_post(this.LIZ, new Runnable() { // from class: X.0Xfu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object next;
                String aid;
                String aid2;
                String aid3;
                String aid4;
                Aweme awemeLIZ;
                int iIntValue;
                HashSet hashSet = new HashSet();
                C858860Xft c858860Xft = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c858860Xft.LIZ, c858860Xft.LJ);
                Rect rect = c858860Xft.LJII;
                int[] iArr = c858860Xft.LJ;
                int i = iArr[0];
                int i2 = iArr[1];
                rect.set(i, i2, c858860Xft.LJI + i, c858860Xft.LJFF + i2);
                hashSet.addAll(this.a.LIZLLL);
                if (hashSet.size() <= 0) {
                    return;
                }
                C858860Xft c858860Xft2 = this.a;
                c858860Xft2.getClass();
                if (!hashSet.isEmpty()) {
                    Iterator it = CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.toList(hashSet), new AComparatorS803S0100000_20(c858860Xft2, 1)).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            Rect rectLIZIZ = ((AbstractC858890Xfw) next).LIZIZ();
                            Integer numValueOf = Integer.valueOf((rectLIZIZ.top - rectLIZIZ.bottom) / 3);
                            if (numValueOf.intValue() > 0) {
                                iIntValue = numValueOf.intValue();
                            } else {
                                iIntValue = c858860Xft2.LJIIJ;
                            }
                            int i3 = rectLIZIZ.bottom;
                            Rect rect2 = c858860Xft2.LJII;
                            if (i3 > rect2.top + iIntValue && rectLIZIZ.top < (rect2.bottom - iIntValue) - c858860Xft2.LJIIJJI) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    AbstractC858890Xfw abstractC858890Xfw = (AbstractC858890Xfw) next;
                    if (abstractC858890Xfw != null) {
                        AbstractC858890Xfw abstractC858890Xfw2 = this.a.LJIIIZ;
                        if (abstractC858890Xfw2 != null && (awemeLIZ = abstractC858890Xfw2.LIZ()) != null) {
                            aid = awemeLIZ.getAid();
                        } else {
                            aid = null;
                        }
                        Aweme awemeLIZ2 = abstractC858890Xfw.LIZ();
                        if (awemeLIZ2 != null) {
                            aid2 = awemeLIZ2.getAid();
                        } else {
                            aid2 = null;
                        }
                        if (TextUtils.equals(aid, aid2) && abstractC858890Xfw.LIZ == 1) {
                            return;
                        }
                        Aweme awemeLIZ3 = abstractC858890Xfw.LIZ();
                        if (awemeLIZ3 != null) {
                            aid3 = awemeLIZ3.getAid();
                        } else {
                            aid3 = null;
                        }
                        C858860Xft c858860Xft3 = this.a;
                        Iterator it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            AbstractC858890Xfw abstractC858890Xfw3 = (AbstractC858890Xfw) it2.next();
                            Aweme awemeLIZ4 = abstractC858890Xfw3.LIZ();
                            if (awemeLIZ4 != null) {
                                aid4 = awemeLIZ4.getAid();
                            } else {
                                aid4 = null;
                            }
                            if (!TextUtils.equals(aid3, aid4)) {
                                c858860Xft3.getClass();
                                C858860Xft.LIZLLL(abstractC858890Xfw3);
                            }
                        }
                        if (abstractC858890Xfw.LIZ != 1) {
                            this.a.LJIIIZ = abstractC858890Xfw;
                            abstractC858890Xfw.LIZLLL();
                            abstractC858890Xfw.LIZ = 1;
                            this.a.LJIIL = false;
                            return;
                        }
                        return;
                    }
                }
                AbstractC858890Xfw abstractC858890Xfw4 = this.a.LJIIIZ;
                if (abstractC858890Xfw4 != null && C858860Xft.LIZIZ(abstractC858890Xfw4)) {
                    C858860Xft.LIZLLL(abstractC858890Xfw4);
                }
            }
        });
    }

    public static void LIZLLL(AbstractC858890Xfw abstractC858890Xfw) {
        if (LIZIZ(abstractC858890Xfw)) {
            abstractC858890Xfw.LIZ = 0;
            abstractC858890Xfw.LIZJ();
        }
    }

    public static boolean LIZIZ(AbstractC858890Xfw abstractC858890Xfw) {
        Aweme awemeLIZ;
        if (abstractC858890Xfw == null) {
            return false;
        }
        if (abstractC858890Xfw.LIZ != 1 && ((awemeLIZ = abstractC858890Xfw.LIZ()) == null || !awemeLIZ.isLive())) {
            return false;
        }
        return true;
    }

    public C858860Xft(LifecycleOwner mLifeCycleOwner, RecyclerView mRecyclerView) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        Intrinsics.checkNotNullParameter(mLifeCycleOwner, "mLifeCycleOwner");
        this.LIZ = mRecyclerView;
        this.LIZIZ = mLifeCycleOwner;
        this.LIZLLL = new LinkedHashSet<>();
        this.LJ = new int[2];
        this.LJII = new Rect();
        AhaUtil.Companion.getClass();
        Context context = mRecyclerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LJIIIIZZ = C553640Lgl.LIZ(context);
        this.LJIIJ = UnitUtils.dp2px(60.0d);
        this.LJIIJJI = UnitUtils.dp2px(64.0d);
        TimonTransmit.android_view_View_post(mRecyclerView, new RunnableC858880Xfv(this));
        mRecyclerView.addOnScrollListener(new ASListenerS11S0100000_20(this, 10));
        Context context2 = mRecyclerView.getContext();
        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LLI(fragmentActivity, fragmentActivity, new AObjectS158S0100000_20(this, 83));
        }
    }
}
