package Y;

import X.C0Z16;
import X.C0Z65;
import X.C0Z66;
import X.C0ZHL;
import X.C1184720gpH;
import X.C176200fF;
import X.C882120YcJ;
import X.C894450YwC;
import X.C898510Z6o;
import X.InterfaceC898320Z5v;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.absettings.RVAnimationOpt;
import com.ss.android.ugc.aweme.discover.absettings.RVClearDataAnimationOpt;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamEndAtIllegalStateException;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class AObjectS125S0300000_21 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$2(Y.AObjectS125S0300000_21 r7, java.lang.Object r8) {
        /*
            X.0Z16 r8 = (X.C0Z16) r8
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState r0 = r8.LIZIZ
            int[] r1 = X.C0YV4.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r6 = 1
            r5 = 0
            if (r1 == r6) goto L4a
            r0 = 2
            if (r1 != r0) goto L45
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType r1 = r8.LIZ
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType r0 = com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType.REFRESH
            if (r1 != r0) goto L2c
            java.lang.Object r2 = r7.l1
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn.MultiColumnModule r2 = (com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn.MultiColumnModule) r2
            X.0gpH<?> r0 = r8.LJI
            if (r0 == 0) goto L48
            RESPONSE_BODY r1 = r0.LIZIZ
        L23:
            boolean r0 = r1 instanceof X.C898510Z6o
            if (r0 == 0) goto L46
            X.0Z6o r1 = (X.C898510Z6o) r1
        L29:
            r2.K0(r1)
        L2c:
            boolean r0 = com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchDoubleColumnGsRsFeatureExp.LIZIZ
            if (r0 == 0) goto L45
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn.MultiColumnModule r0 = (com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn.MultiColumnModule) r0
            com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel r1 = r0.d
            if (r1 == 0) goto L45
            java.lang.Object r0 = r7.l0
            X.0ZHL r0 = (X.C0ZHL) r0
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.search.model.SearchResultParam r5 = X.C897930Z4i.LJIIIZ(r0)
        L42:
            r1.kl1(r5)
        L45:
            return
        L46:
            r1 = r5
            goto L29
        L48:
            r1 = r5
            goto L23
        L4a:
            java.lang.Object r0 = r7.l0
            X.0ZHL r0 = (X.C0ZHL) r0
            androidx.fragment.app.FragmentActivity r0 = r0.LIZJ
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r0)
            java.lang.Class<com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel> r0 = com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel.class
            androidx.lifecycle.ViewModel r3 = r1.get(r0)
            com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel r3 = (com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel) r3
            X.0Z0P r0 = r8.LJ
            if (r0 == 0) goto Lc0
            X.0gUn r4 = r0.LIZ
            java.util.Map<java.lang.String, java.lang.String> r1 = r0.LIZIZ
            if (r1 == 0) goto Lc1
            java.lang.String r0 = "keyword"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
        L6e:
            r2 = 0
            if (r1 == 0) goto Lbe
            int r0 = r1.length()
            if (r0 <= 0) goto Lbe
            if (r3 == 0) goto Lbe
            boolean r0 = r3.Yk1(r1)
            if (r0 != r6) goto Lbe
        L7f:
            if (r4 == 0) goto Lbc
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType r1 = r4.LJII
        L83:
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType r0 = com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType.PULL_REFRESH
            if (r1 == r0) goto L8e
            if (r6 != 0) goto L8e
            if (r3 == 0) goto L8e
            r3.ll1(r2)
        L8e:
            if (r4 == 0) goto L92
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType r5 = r4.LJII
        L92:
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType r0 = com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NewRequestType.FIRST_BRUSH
            if (r5 != r0) goto La5
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn.MultiColumnModule r0 = (com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.multicolumn.MultiColumnModule) r0
            X.0YeB r1 = r0.n
            if (r1 == 0) goto La5
            r1.y = r2
            r0 = -1
            r1.z = r0
            r1.S = r0
        La5:
            if (r3 == 0) goto L45
            java.lang.Object r0 = r7.l2
            com.ss.android.ugc.aweme.keyword.SearchEditTextViewModel r0 = (com.ss.android.ugc.aweme.keyword.SearchEditTextViewModel) r0
            com.bytedance.ies.sdk.widgets.NextLiveData r0 = r0.Yk1()
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto Lb9
            java.lang.String r0 = ""
        Lb9:
            r3.i = r0
            return
        Lbc:
            r1 = r5
            goto L83
        Lbe:
            r6 = 0
            goto L7f
        Lc0:
            r4 = r5
        Lc1:
            r1 = r5
            goto L6e
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS125S0300000_21.onChanged$2(Y.AObjectS125S0300000_21, java.lang.Object):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$1(AObjectS125S0300000_21 aObjectS125S0300000_21, Object obj) {
        C0Z65 c0z65;
        boolean z;
        C0Z65 c0z652;
        C0Z66 c0z66P;
        InterfaceC898320Z5v interfaceC898320Z5v;
        C898510Z6o c898510Z6o;
        View view;
        SimpleItemAnimator simpleItemAnimator;
        RecyclerView recyclerView;
        View view2;
        C0Z16 networkState = (C0Z16) obj;
        CachalotFeedViewModule cachalotFeedViewModule = (CachalotFeedViewModule) aObjectS125S0300000_21.l0;
        Intrinsics.checkNotNull(networkState);
        cachalotFeedViewModule.getClass();
        Intrinsics.checkNotNullParameter(networkState, "networkState");
        int i = C882120YcJ.LIZ[networkState.LIZIZ.ordinal()];
        boolean zHasMore = true;
        if (i != 1) {
            C898510Z6o c898510Z6o2 = null;
            itemAnimator = null;
            RecyclerView.ItemAnimator itemAnimator = null;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        ((CachalotFeedViewModule) aObjectS125S0300000_21.l0).getClass();
                        return;
                    }
                    ((CachalotFeedViewModule) aObjectS125S0300000_21.l0).getClass();
                    if (networkState.LIZJ == ResponseType.CHUNK_STREAM && networkState.LIZ == RequestType.REFRESH) {
                        ((CachalotFeedViewModule) aObjectS125S0300000_21.l0).getClass();
                        C0Z65 c0z653 = ((CachalotFeedViewModule) aObjectS125S0300000_21.l0).f;
                        if (c0z653 != null && (view2 = c0z653.getView()) != null) {
                            final CachalotFeedViewModule cachalotFeedViewModule2 = (CachalotFeedViewModule) aObjectS125S0300000_21.l0;
                            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0Z62
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C0Z65 c0z654 = cachalotFeedViewModule2.f;
                                    if (c0z654 != null) {
                                        c0z654.LJJJJJL(true);
                                    }
                                }
                            });
                        }
                        InterfaceC898320Z5v interfaceC898320Z5v2 = (InterfaceC898320Z5v) aObjectS125S0300000_21.l2;
                        if (interfaceC898320Z5v2 != null) {
                            interfaceC898320Z5v2.onComplete();
                        }
                        ((CachalotFeedViewModule) aObjectS125S0300000_21.l0).getClass();
                    }
                    if (((Boolean) RVAnimationOpt.LIZ.getValue()).booleanValue() || ((Boolean) RVClearDataAnimationOpt.LIZ.getValue()).booleanValue()) {
                        View viewLJJIJL = ((CachalotFeedViewModule) aObjectS125S0300000_21.l0).LJJIJL();
                        if ((viewLJJIJL instanceof RecyclerView) && (recyclerView = (RecyclerView) viewLJJIJL) != null) {
                            itemAnimator = recyclerView.getItemAnimator();
                        }
                        if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
                            simpleItemAnimator.setSupportsChangeAnimations(false);
                        }
                    }
                    ((CachalotFeedViewModule) aObjectS125S0300000_21.l0).I0();
                    return;
                }
                ((CachalotFeedViewModule) aObjectS125S0300000_21.l0).getClass();
                if (networkState.LIZ == RequestType.REFRESH) {
                    C1184720gpH<?> c1184720gpH = networkState.LJI;
                    if (c1184720gpH != null) {
                        c898510Z6o = c1184720gpH.LIZIZ;
                    } else {
                        c898510Z6o = null;
                    }
                    if (c898510Z6o instanceof C898510Z6o) {
                        c898510Z6o2 = c898510Z6o;
                    }
                    if (C176200fF.LIZ && c898510Z6o2 != null) {
                        zHasMore = c898510Z6o2.hasMore();
                    }
                    ((CachalotFeedViewModule) aObjectS125S0300000_21.l0).R0(c898510Z6o2);
                    if (networkState.LIZJ == ResponseType.CHUNK_STREAM || !zHasMore) {
                        return;
                    }
                    ((CachalotFeedViewModule) aObjectS125S0300000_21.l0).getClass();
                    C0Z65 c0z654 = ((CachalotFeedViewModule) aObjectS125S0300000_21.l0).f;
                    if (c0z654 == null || (view = c0z654.getView()) == null) {
                        return;
                    }
                    final CachalotFeedViewModule cachalotFeedViewModule3 = (CachalotFeedViewModule) aObjectS125S0300000_21.l0;
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Z61
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C0Z65 c0z655 = cachalotFeedViewModule3.f;
                            if (c0z655 != null) {
                                c0z655.LJJJJJL(true);
                            }
                        }
                    });
                    return;
                }
                CachalotFeedViewModule cachalotFeedViewModule4 = (CachalotFeedViewModule) aObjectS125S0300000_21.l0;
                cachalotFeedViewModule4.K0();
                cachalotFeedViewModule4.Q0();
                return;
            }
            CachalotALog.LJ(((CachalotFeedViewModule) aObjectS125S0300000_21.l0).e, "error");
            ((CachalotFeedViewModule) aObjectS125S0300000_21.l0).getClass();
            if (networkState.LIZJ == ResponseType.CHUNK_STREAM && networkState.LIZ == RequestType.REFRESH && (interfaceC898320Z5v = (InterfaceC898320Z5v) aObjectS125S0300000_21.l2) != null) {
                interfaceC898320Z5v.onFailed(networkState.LJII);
            }
            if (networkState.LIZ == RequestType.LOAD_MORE) {
                ((CachalotFeedViewModule) aObjectS125S0300000_21.l0).X0(new Exception());
                return;
            }
            ((CachalotFeedViewModule) aObjectS125S0300000_21.l0).getClass();
            ((CachalotFeedViewModule) aObjectS125S0300000_21.l0).clearData();
            if (!(networkState.LJII instanceof ChunkStreamEndAtIllegalStateException) || (c0z652 = ((CachalotFeedViewModule) aObjectS125S0300000_21.l0).f) == null || (c0z66P = c0z652.P()) == null) {
                return;
            }
            c0z66P.LIZLLL();
            c0z66P.LJFF();
            return;
        }
        SearchTool.LIZIZ("");
        C0Z65 c0z655 = ((CachalotFeedViewModule) aObjectS125S0300000_21.l0).f;
        if (c0z655 != null) {
            if (networkState.LIZ == RequestType.LOAD_MORE) {
                z = true;
            } else {
                z = false;
            }
            c0z655.onRequest(z);
        }
        RequestType requestType = networkState.LIZ;
        if (requestType == RequestType.LOAD_MORE) {
            CachalotFeedViewModule cachalotFeedViewModule5 = (CachalotFeedViewModule) aObjectS125S0300000_21.l0;
            C0Z65 c0z656 = cachalotFeedViewModule5.f;
            if (c0z656 != null) {
                c0z656.LJJJJJL(true);
            }
            C0Z65 c0z657 = cachalotFeedViewModule5.f;
            if (c0z657 == null) {
                return;
            }
            c0z657.showLoadMoreLoading();
            return;
        }
        if (requestType != RequestType.REFRESH) {
            return;
        }
        String scene = ((C0ZHL) aObjectS125S0300000_21.l1).LJ.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(scene, "scene");
        C894450YwC.LIZ.put(scene, Long.valueOf(jCurrentTimeMillis));
        ((CachalotFeedViewModule) aObjectS125S0300000_21.l0).getClass();
        if (networkState.LIZJ != ResponseType.CHUNK_STREAM || (c0z65 = ((CachalotFeedViewModule) aObjectS125S0300000_21.l0).f) == null) {
            return;
        }
        c0z65.LJJJJJL(false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$0(Y.AObjectS125S0300000_21 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 1614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS125S0300000_21.onChanged$0(Y.AObjectS125S0300000_21, java.lang.Object):void");
    }

    public AObjectS125S0300000_21(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
