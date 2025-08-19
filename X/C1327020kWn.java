package X;

import Y.AComparatorS81S0000000_28;
import Y.ASListenerS18S0100000_28;
import android.graphics.Rect;
import android.text.TextUtils;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0kWn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327020kWn {
    public final RecyclerView LIZ;
    public final LifecycleOwner LIZIZ;
    public final C1326920kWd LIZJ;
    public final Function0<Unit> LIZLLL;
    public int LJ;
    public final LinkedHashSet<AbstractC1326990kWk> LJFF;
    public final int[] LJI;
    public int LJII;
    public int LJIIIIZZ;
    public final Rect LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;

    public final void LIZ() {
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        if (lifecycleOwner == null) {
            return;
        }
        if ((lifecycleOwner instanceof Fragment) && !((Fragment) lifecycleOwner).isResumed()) {
            return;
        }
        LifecycleOwner lifecycleOwner2 = this.LIZIZ;
        if ((lifecycleOwner2 instanceof FragmentActivity) && !((ComponentActivity) lifecycleOwner2).getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            return;
        }
        if (this.LJII == 0) {
            TimonTransmit.android_view_View_post(this.LIZ, new RunnableC1327030kWo(this));
        }
        TimonTransmit.android_view_View_post(this.LIZ, new Runnable() { // from class: X.0kWm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String aid;
                String aid2;
                HashSet hashSet = new HashSet();
                C1327020kWn c1327020kWn = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c1327020kWn.LIZ, c1327020kWn.LJI);
                Rect rect = c1327020kWn.LJIIIZ;
                int[] iArr = c1327020kWn.LJI;
                int i = iArr[0];
                int i2 = iArr[1];
                rect.set(i, i2, c1327020kWn.LJIIIIZZ + i, c1327020kWn.LJII + i2);
                hashSet.addAll(this.a.LJFF);
                if (hashSet.size() <= 0) {
                    return;
                }
                C1327020kWn c1327020kWn2 = this.a;
                c1327020kWn2.getClass();
                if (!hashSet.isEmpty()) {
                    List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(CollectionsKt___CollectionsKt.toList(hashSet), new AComparatorS81S0000000_28(4));
                    Iterator it = listSortedWith.iterator();
                    int i3 = 0;
                    while (it.hasNext()) {
                        if (((AbstractC1326990kWk) it.next()).LIZJ().left >= (c1327020kWn2.LIZJ.LIZJ + c1327020kWn2.LJIIIZ.left) - 1) {
                            if (i3 >= 0) {
                                Iterator it2 = listSortedWith.iterator();
                                while (it2.hasNext()) {
                                    it2.next();
                                }
                                if (!c1327020kWn2.LJIIJ) {
                                    i3--;
                                }
                                AbstractC1326990kWk abstractC1326990kWk = (AbstractC1326990kWk) listSortedWith.get(Math.max(i3, 0));
                                if (abstractC1326990kWk != null) {
                                    this.a.LIZ.smoothScrollToPosition(abstractC1326990kWk.LIZIZ());
                                    if (this.a.LJ == 2) {
                                        return;
                                    }
                                    Aweme awemeLIZ = abstractC1326990kWk.LIZ();
                                    if (awemeLIZ != null) {
                                        aid = awemeLIZ.getAid();
                                    } else {
                                        aid = null;
                                    }
                                    C1327020kWn c1327020kWn3 = this.a;
                                    Iterator it3 = hashSet.iterator();
                                    while (it3.hasNext()) {
                                        AbstractC1326990kWk abstractC1326990kWk2 = (AbstractC1326990kWk) it3.next();
                                        Aweme awemeLIZ2 = abstractC1326990kWk2.LIZ();
                                        if (awemeLIZ2 != null) {
                                            aid2 = awemeLIZ2.getAid();
                                        } else {
                                            aid2 = null;
                                        }
                                        if (!TextUtils.equals(aid, aid2)) {
                                            c1327020kWn3.getClass();
                                            C1327020kWn.LIZIZ(abstractC1326990kWk2);
                                        }
                                    }
                                    if (abstractC1326990kWk.LIZ != 1) {
                                        abstractC1326990kWk.LJ();
                                        abstractC1326990kWk.LJFF(1);
                                        Function0<Unit> function0 = this.a.LIZLLL;
                                        if (function0 != null) {
                                            function0.invoke();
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
                        i3++;
                    }
                }
            }
        });
    }

    public static void LIZIZ(AbstractC1326990kWk abstractC1326990kWk) {
        Integer numValueOf;
        Aweme awemeLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(abstractC1326990kWk.LIZIZ());
        sb.append(' ');
        Aweme awemeLIZ2 = abstractC1326990kWk.LIZ();
        Integer numValueOf2 = null;
        if (awemeLIZ2 != null) {
            numValueOf = Integer.valueOf(awemeLIZ2.getAwemeType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        sb.append(abstractC1326990kWk.LIZ);
        sb.append(' ');
        StringBuilderCache.release(sb);
        if (abstractC1326990kWk.LIZ == 1 || ((awemeLIZ = abstractC1326990kWk.LIZ()) != null && awemeLIZ.isLive())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("stop_play  ");
            sb2.append(abstractC1326990kWk.LIZIZ());
            sb2.append(' ');
            Aweme awemeLIZ3 = abstractC1326990kWk.LIZ();
            if (awemeLIZ3 != null) {
                numValueOf2 = Integer.valueOf(awemeLIZ3.getAwemeType());
            }
            sb2.append(numValueOf2);
            sb2.append(' ');
            sb2.append(abstractC1326990kWk.LIZ);
            sb2.append(' ');
            StringBuilderCache.release(sb2);
            abstractC1326990kWk.LJFF(0);
            abstractC1326990kWk.LIZLLL();
        }
    }

    public C1327020kWn(RecyclerView mRecyclerView, FragmentActivity fragmentActivity, C1326920kWd mViewParam) {
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        Intrinsics.checkNotNullParameter(mViewParam, "mViewParam");
        this.LIZ = mRecyclerView;
        this.LIZIZ = fragmentActivity;
        this.LIZJ = mViewParam;
        this.LIZLLL = null;
        this.LJFF = new LinkedHashSet<>();
        this.LJI = new int[2];
        this.LJIIIZ = new Rect();
        this.LJIIJ = true;
        TimonTransmit.android_view_View_post(mRecyclerView, new RunnableC1327030kWo(this));
        mRecyclerView.addOnScrollListener(new ASListenerS18S0100000_28(this, 3));
        mRecyclerView.setOnFlingListener(new RecyclerView.OnFlingListener() { // from class: X.0kWp
            @Override // androidx.recyclerview.widget.RecyclerView.OnFlingListener
            public final boolean onFling(int i, int i2) {
                if (Math.abs(i) > 1000) {
                    if (i > 1000) {
                        i = 1000;
                    } else if (i < -1000) {
                        i = -1000;
                    }
                    this.LIZ.LIZ.fling(i, i2);
                    return true;
                }
                return false;
            }
        });
    }
}
