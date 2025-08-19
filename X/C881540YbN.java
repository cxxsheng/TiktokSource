package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.flowfeed.utils.RecyclerViewAbstract;
import com.ss.android.ugc.aweme.search.api.business.OnScrollListenerOnce;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YbN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881540YbN implements InterfaceC889500YoD {
    public final C0ZHL LIZ;

    @Override // X.InterfaceC889500YoD
    public final View LJIIIIZZ() {
        return null;
    }

    @Override // X.InterfaceC892650YtI
    public final Pair<Integer, Integer> LIZIZ() {
        C874120YAt c874120YAt;
        Object next;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        C0ZHL c0zhl = this.LIZ;
        if (c0zhl == null || (c874120YAt = c0zhl.LIZLLL) == null) {
            return null;
        }
        Iterator<T> it = c874120YAt.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
        if (interfaceC891850Ys0 == null || (interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ()) == null) {
            return null;
        }
        return interfaceC884120YfXLJJLIIIJJIZ.LIZIZ();
    }

    @Override // X.InterfaceC892650YtI
    public final InterfaceC893430YuY LJFF() {
        C874120YAt c874120YAt;
        Object next;
        C0ZHL c0zhl = this.LIZ;
        if (c0zhl == null || (c874120YAt = c0zhl.LIZLLL) == null) {
            return null;
        }
        Iterator<T> it = c874120YAt.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
        if (interfaceC891850Ys0 == null) {
            return null;
        }
        return interfaceC891850Ys0.LJFF();
    }

    @Override // X.InterfaceC892650YtI
    public final String LJJJI() {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        String strLJJJI;
        C0ZHL c0zhl = this.LIZ;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC891850Ys0) {
                obj = next;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
            if (interfaceC891850Ys0 != null && (strLJJJI = interfaceC891850Ys0.LJJJI()) != null) {
                return strLJJJI;
            }
        }
        return "";
    }

    @Override // X.InterfaceC892650YtI
    public final int LJJJJZ() {
        C874120YAt c874120YAt;
        Object next;
        View viewLJJIJL;
        C0ZHL c0zhl = this.LIZ;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC891850Ys0)) {
                next = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
            if (interfaceC891850Ys0 != null && (viewLJJIJL = interfaceC891850Ys0.LJJIJL()) != null) {
                return viewLJJIJL.getPaddingTop();
            }
            return 0;
        }
        return 0;
    }

    @Override // X.InterfaceC892650YtI
    public final Pair<Integer, Integer> LJJJLIIL() {
        int top;
        C874120YAt c874120YAt;
        Object next;
        C0ZHL c0zhl = this.LIZ;
        View viewLJJIJL = null;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC891850Ys0)) {
                next = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
            if (interfaceC891850Ys0 != null) {
                viewLJJIJL = interfaceC891850Ys0.LJJIJL();
            }
        }
        int bottom = 0;
        if (viewLJJIJL != null) {
            top = viewLJJIJL.getTop();
        } else {
            top = 0;
        }
        Integer numValueOf = Integer.valueOf(top);
        if (viewLJJIJL != null) {
            bottom = viewLJJIJL.getBottom();
        }
        return new Pair<>(numValueOf, Integer.valueOf(bottom));
    }

    public C881540YbN(C0ZHL c0zhl) {
        this.LIZ = c0zhl;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003b  */
    @Override // X.InterfaceC889500YoD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC887440Ykt LIZJ(int r6) {
        /*
            r5 = this;
            java.lang.String r4 = "card_popular_recommend_words"
            X.0ZHL r0 = r5.LIZ
            r3 = 0
            if (r0 == 0) goto L3b
            X.0YAt r0 = r0.LIZLLL
            if (r0 == 0) goto L3b
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        L13:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L39
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 == 0) goto L13
        L21:
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 != 0) goto L26
            r1 = r3
        L26:
            X.0Ys0 r1 = (X.InterfaceC891850Ys0) r1
            if (r1 == 0) goto L3b
            X.0Ykv r1 = r1.LIZJ(r6)
        L2e:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
            if (r0 == 0) goto L3d
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard r1 = (com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard) r1
            X.0Ykt r0 = r1.LJJZZIII(r4)
            return r0
        L39:
            r1 = r3
            goto L21
        L3b:
            r1 = r3
            goto L2e
        L3d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C881540YbN.LIZJ(int):X.0Ykt");
    }

    @Override // X.InterfaceC889500YoD
    public final void LJ(Runnable block) {
        C874120YAt c874120YAt;
        Object next;
        RecyclerViewAbstract recyclerViewAbstractE;
        Intrinsics.checkNotNullParameter(block, "block");
        C0ZHL c0zhl = this.LIZ;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC891850Ys0)) {
                next = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
            if (interfaceC891850Ys0 != null && (recyclerViewAbstractE = interfaceC891850Ys0.e()) != null) {
                recyclerViewAbstractE.LJ(block);
                return;
            }
        }
        block.run();
    }

    @Override // X.InterfaceC892650YtI
    public final void LJI(OnScrollListenerOnce listener) {
        C874120YAt c874120YAt;
        Object next;
        RecyclerViewAbstract recyclerViewAbstractE;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0ZHL c0zhl = this.LIZ;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC891850Ys0)) {
                next = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
            if (interfaceC891850Ys0 != null && (recyclerViewAbstractE = interfaceC891850Ys0.e()) != null) {
                recyclerViewAbstractE.LJI(listener);
            }
        }
    }

    @Override // X.InterfaceC892650YtI
    public final void LJJJJLI(InterfaceC893530Yui detailPageStatusListener) {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(detailPageStatusListener, "detailPageStatusListener");
        C0ZHL c0zhl = this.LIZ;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC891850Ys0) {
                obj = next;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
            if (interfaceC891850Ys0 != null) {
                interfaceC891850Ys0.LJJJJLI(detailPageStatusListener);
            }
        }
    }

    @Override // X.InterfaceC892650YtI
    public final void LJJJLL(C893340YuP detailPageStatusListener) {
        C874120YAt c874120YAt;
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(detailPageStatusListener, "detailPageStatusListener");
        C0ZHL c0zhl = this.LIZ;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC891850Ys0) {
                obj = next;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
            if (interfaceC891850Ys0 != null) {
                interfaceC891850Ys0.LJLLLLLL(detailPageStatusListener);
            }
        }
    }

    @Override // X.InterfaceC889500YoD
    public final void LIZLLL(boolean z) {
        InterfaceC887430Yks interfaceC887430Yks;
        C874120YAt c874120YAt;
        Object next;
        C0ZHL c0zhl = this.LIZ;
        FragmentActivity fragmentActivity = null;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC887430Yks) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC887430Yks)) {
                next = null;
            }
            interfaceC887430Yks = (InterfaceC887430Yks) next;
        } else {
            interfaceC887430Yks = null;
        }
        if (z) {
            if (interfaceC887430Yks != null) {
                interfaceC887430Yks.onResume();
                return;
            }
            return;
        }
        C0ZHL c0zhl2 = this.LIZ;
        if (c0zhl2 != null) {
            fragmentActivity = c0zhl2.LIZJ;
        }
        if (fragmentActivity != AppMonitor.INSTANCE.getCurrentActivity() || interfaceC887430Yks == null) {
            return;
        }
        interfaceC887430Yks.onPause();
    }

    @Override // X.InterfaceC892650YtI
    public final List<String> LJIILLIIL(String cardId) {
        C874120YAt c874120YAt;
        Object next;
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        C0ZHL c0zhl = this.LIZ;
        List<String> listLJIILLIIL = null;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC881550YbO) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC881550YbO)) {
                next = null;
            }
            InterfaceC881550YbO interfaceC881550YbO = (InterfaceC881550YbO) next;
            if (interfaceC881550YbO != null) {
                listLJIILLIIL = interfaceC881550YbO.LJIILLIIL(cardId);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getStreamDataList cardId=");
        sb.append(cardId);
        sb.append(", result=");
        sb.append(listLJIILLIIL);
        C1181120gjT.LIZLLL("SseDataAppendModule", StringBuilderCache.release(sb));
        return listLJIILLIIL;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006b  */
    @Override // X.InterfaceC892650YtI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLL(int r6) {
        /*
            r5 = this;
            X.0ZHL r0 = r5.LIZ
            r4 = 0
            if (r0 == 0) goto L6b
            X.0YAt r0 = r0.LIZLLL
            if (r0 == 0) goto L6b
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        L11:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L69
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 == 0) goto L11
        L1f:
            boolean r0 = r1 instanceof X.InterfaceC891850Ys0
            if (r0 != 0) goto L24
            r1 = r4
        L24:
            X.0Ys0 r1 = (X.InterfaceC891850Ys0) r1
            if (r1 == 0) goto L6b
            X.0Ykv r3 = r1.LIZJ(r6)
        L2c:
            X.0ZHL r0 = r5.LIZ
            if (r0 == 0) goto L66
            X.0YAt r0 = r0.LIZLLL
            if (r0 == 0) goto L66
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r2 = r0.iterator()
        L3c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof X.InterfaceC881550YbO
            if (r0 == 0) goto L3c
        L4a:
            boolean r0 = r1 instanceof X.InterfaceC881550YbO
            if (r0 != 0) goto L4f
            r1 = r4
        L4f:
            X.0YbO r1 = (X.InterfaceC881550YbO) r1
            if (r1 == 0) goto L66
            if (r3 == 0) goto L59
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r4 = r3.getModel()
        L59:
            X.0ZHL r0 = r5.LIZ
            java.lang.String r0 = X.C897930Z4i.LJ(r0)
            if (r0 != 0) goto L63
            java.lang.String r0 = ""
        L63:
            r1.LLLLLLZZ(r4, r0)
        L66:
            return
        L67:
            r1 = r4
            goto L4a
        L69:
            r1 = r4
            goto L1f
        L6b:
            r3 = r4
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C881540YbN.LJJJJLL(int):void");
    }

    @Override // X.InterfaceC889500YoD
    public final void LJII(InterfaceC873680Y9b interfaceC873680Y9b) {
        InterfaceC873680Y9b interfaceC873680Y9b2;
        Integer numValueOf;
        InterfaceC873680Y9b interfaceC873680Y9b3;
        C874120YAt c874120YAt;
        Object next;
        C0ZHL c0zhl = this.LIZ;
        String strM1 = null;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC880530YZk) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC880530YZk)) {
                next = null;
            }
            InterfaceC880530YZk interfaceC880530YZk = (InterfaceC880530YZk) next;
            if (interfaceC880530YZk != null) {
                interfaceC880530YZk.pauseMusic();
            }
        }
        if (interfaceC873680Y9b != null) {
            SearchMediaCenter searchMediaCenter = SearchMediaCenter.LIZ;
            if (SearchMediaCenter.LJII) {
                WeakReference<InterfaceC873680Y9b> weakReference = SearchMediaCenter.LIZIZ;
                if (weakReference != null) {
                    interfaceC873680Y9b2 = weakReference.get();
                } else {
                    interfaceC873680Y9b2 = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[pauseOthersExcept] cur:");
                if (interfaceC873680Y9b2 != null) {
                    numValueOf = Integer.valueOf(interfaceC873680Y9b2.hashCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(' ');
                if (interfaceC873680Y9b2 != null) {
                    strM1 = interfaceC873680Y9b2.M1();
                }
                sb.append(strM1);
                C1181120gjT.LIZ("SearchMediaCenter", StringBuilderCache.release(sb));
                for (Reference reference : SearchMediaCenter.LJIILL(searchMediaCenter).LIZ()) {
                    if (!SearchMediaCenter.LJIIIIZZ(interfaceC873680Y9b2, (InterfaceC873680Y9b) reference.get()) && !SearchMediaCenter.LJI(interfaceC873680Y9b2, (InterfaceC873680Y9b) reference.get()) && reference.get() != interfaceC873680Y9b && (interfaceC873680Y9b3 = (InterfaceC873680Y9b) reference.get()) != null) {
                        interfaceC873680Y9b3.LJIIIZ();
                    }
                }
                return;
            }
            return;
        }
        SearchMediaCenter.LIZ.LJIIL();
    }

    @Override // X.InterfaceC892650YtI
    public final List<String> LJJJJZI(int i) {
        C874120YAt c874120YAt;
        Object next;
        AbstractC887460Ykv<?> abstractC887460YkvLIZJ;
        FeedStructModel model;
        String id;
        FeedStructModel model2;
        FeedModel feedModel;
        JsonObject log;
        JsonElement jsonElement;
        String asString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getStreamDataList position: ");
        sb.append(i);
        C1181120gjT.LIZLLL("SseDataAppendModule", StringBuilderCache.release(sb));
        C0ZHL c0zhl = this.LIZ;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC891850Ys0)) {
                next = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
            if (interfaceC891850Ys0 != null && (abstractC887460YkvLIZJ = interfaceC891850Ys0.LIZJ(i)) != null && (model = abstractC887460YkvLIZJ.getModel()) != null && (id = model.getId()) != null && (model2 = abstractC887460YkvLIZJ.getModel()) != null && (feedModel = model2.getFeedModel()) != null && (log = feedModel.getLog()) != null && (jsonElement = log.get("search_id")) != null && (asString = jsonElement.getAsString()) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(asString);
                sb2.append('_');
                sb2.append(id);
                return LJIILLIIL(StringBuilderCache.release(sb2));
            }
        }
        return null;
    }

    @Override // X.InterfaceC892650YtI
    public final void LIZ(int i, int i2) {
        C874120YAt c874120YAt;
        Object next;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        C0ZHL c0zhl = this.LIZ;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC891850Ys0)) {
                next = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
            if (interfaceC891850Ys0 != null && (interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ()) != null) {
                interfaceC884120YfXLJJLIIIJJIZ.LIZ(i, i2);
            }
        }
    }

    @Override // X.InterfaceC892650YtI
    public final void scrollToPositionWithOffset(int i, int i2) {
        C874120YAt c874120YAt;
        Object next;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        C0ZHL c0zhl = this.LIZ;
        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (!(next instanceof InterfaceC891850Ys0)) {
                next = null;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
            if (interfaceC891850Ys0 != null && (interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ()) != null) {
                interfaceC884120YfXLJJLIIIJJIZ.scrollToPositionWithOffset(i, i2);
            }
        }
    }
}
