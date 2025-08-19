package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.1B8W, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B8W {
    public static WeakReference<InterfaceC2205021BBp> LIZ;
    public static final C1B8X LIZIZ = new InterfaceC19949812ur() { // from class: X.1B8X
        @Override // X.InterfaceC19949812ur
        public final int getItemCount() {
            C2Feed c2FeedLIZIZ;
            List<C2Model> mDataList;
            InterfaceC2205021BBp interfaceC2205021BBpLIZ = C1B8W.LIZ();
            if (interfaceC2205021BBpLIZ != null && (c2FeedLIZIZ = interfaceC2205021BBpLIZ.LIZIZ()) != null && (mDataList = c2FeedLIZIZ.getMDataList()) != null) {
                return mDataList.size();
            }
            return -1;
        }

        @Override // X.InterfaceC19949812ur
        public final int LIZ() {
            C1B63 c1b63LJFF;
            List<C2ItemViewHolder> listLJI;
            InterfaceC2205021BBp interfaceC2205021BBpLIZ = C1B8W.LIZ();
            Integer numValueOf = null;
            if (interfaceC2205021BBpLIZ != null && (c1b63LJFF = interfaceC2205021BBpLIZ.LJFF()) != null && (listLJI = c1b63LJFF.LJI()) != null) {
                Iterator<T> it = listLJI.iterator();
                if (it.hasNext()) {
                    numValueOf = Integer.valueOf(((RecyclerView.ViewHolder) it.next()).getAdapterPosition());
                    while (it.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(((RecyclerView.ViewHolder) it.next()).getAdapterPosition());
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                }
            }
            return C0G0D.LJI(numValueOf);
        }

        @Override // X.InterfaceC19949812ur
        public final int LIZJ() {
            C1B63 c1b63LJFF;
            List<C2ItemViewHolder> listLJI;
            InterfaceC2205021BBp interfaceC2205021BBpLIZ = C1B8W.LIZ();
            Integer numValueOf = null;
            if (interfaceC2205021BBpLIZ != null && (c1b63LJFF = interfaceC2205021BBpLIZ.LJFF()) != null && (listLJI = c1b63LJFF.LJI()) != null) {
                Iterator<T> it = listLJI.iterator();
                if (it.hasNext()) {
                    numValueOf = Integer.valueOf(((RecyclerView.ViewHolder) it.next()).getAdapterPosition());
                    while (it.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(((RecyclerView.ViewHolder) it.next()).getAdapterPosition());
                        if (numValueOf.compareTo(numValueOf2) > 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                }
            }
            return C0G0D.LJI(numValueOf);
        }

        @Override // X.InterfaceC19949812ur
        public final Integer LJ(String str) {
            C1B63 c1b63LJFF;
            C2ItemViewHolder c2ItemViewHolderLIZJ;
            InterfaceC2205021BBp interfaceC2205021BBpLIZ = C1B8W.LIZ();
            if (interfaceC2205021BBpLIZ == null || (c1b63LJFF = interfaceC2205021BBpLIZ.LJFF()) == null || (c2ItemViewHolderLIZJ = c1b63LJFF.LIZJ(str)) == null) {
                return null;
            }
            return c2ItemViewHolderLIZJ.c;
        }

        @Override // X.InterfaceC19949812ur
        public final int LJFF(String str) {
            C2Feed c2FeedLIZIZ;
            RecyclerView recyclerView;
            RecyclerView.LayoutManager layoutManager;
            View viewFindViewByPosition;
            if (str == null) {
                return -1;
            }
            InterfaceC2205021BBp interfaceC2205021BBpLIZ = C1B8W.LIZ();
            ViewGroup.LayoutParams layoutParams = null;
            if (interfaceC2205021BBpLIZ != null) {
                c2FeedLIZIZ = interfaceC2205021BBpLIZ.LIZIZ();
            } else {
                c2FeedLIZIZ = null;
            }
            Integer numLJ = LJ(str);
            if (numLJ != null) {
                if (c2FeedLIZIZ != null && (recyclerView = c2FeedLIZIZ.getRecyclerView()) != null && (layoutManager = recyclerView.getLayoutManager()) != null && (viewFindViewByPosition = layoutManager.findViewByPosition(numLJ.intValue())) != null) {
                    layoutParams = viewFindViewByPosition.getLayoutParams();
                }
                if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                    return ((StaggeredGridLayoutManager.LayoutParams) layoutParams).getSpanIndex();
                }
            }
            return -1;
        }

        @Override // X.InterfaceC19949812ur
        public final Aweme getAwemeById(String str) {
            C1B63 c1b63LJFF;
            C2ItemViewHolder c2ItemViewHolderLIZJ;
            C1B9D c1b9d;
            InterfaceC2205021BBp interfaceC2205021BBpLIZ = C1B8W.LIZ();
            if (interfaceC2205021BBpLIZ == null || (c1b63LJFF = interfaceC2205021BBpLIZ.LJFF()) == null || (c2ItemViewHolderLIZJ = c1b63LJFF.LIZJ(str)) == null) {
                return null;
            }
            C2Model mCurrentData = c2ItemViewHolderLIZJ.getMCurrentData();
            if (!(mCurrentData instanceof C1B9D) || (c1b9d = (C1B9D) mCurrentData) == null) {
                return null;
            }
            return c1b9d.b;
        }

        @Override // X.InterfaceC19949812ur
        public final Aweme getAwemeByIndex(int i) {
            C2Model c2Model;
            C1B9D c1b9d;
            Aweme aweme;
            C2Feed c2FeedLIZIZ;
            List<C2Model> mDataList;
            InterfaceC2205021BBp interfaceC2205021BBpLIZ = C1B8W.LIZ();
            if (interfaceC2205021BBpLIZ != null && (c2FeedLIZIZ = interfaceC2205021BBpLIZ.LIZIZ()) != null && (mDataList = c2FeedLIZIZ.getMDataList()) != null) {
                c2Model = (C2Model) CollectionsKt___CollectionsKt.getOrNull(mDataList, i);
            } else {
                c2Model = null;
            }
            if (!(c2Model instanceof C1B9D) || (c1b9d = (C1B9D) c2Model) == null || (aweme = c1b9d.b) == null) {
                return null;
            }
            return aweme;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
        @Override // X.InterfaceC19949812ur
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> LIZIZ(int r7) {
            /*
                r6 = this;
                r5 = 0
                if (r7 > 0) goto L4
                return r5
            L4:
                X.1BBp r0 = X.C1B8W.LIZ()     // Catch: java.lang.Throwable -> L43
                if (r0 == 0) goto L19
                com.ss.android.ugc.aweme.o.c2feed.core.C2Feed r4 = r0.LIZIZ()     // Catch: java.lang.Throwable -> L43
            Le:
                java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L43
                r3.<init>()     // Catch: java.lang.Throwable -> L43
                int r2 = r6.LIZJ()     // Catch: java.lang.Throwable -> L43
                int r7 = r7 + r2
                goto L1b
            L19:
                r4 = r5
                goto Le
            L1b:
                if (r2 >= r7) goto L42
                if (r4 == 0) goto L20
                goto L22
            L20:
                r1 = r5
                goto L2e
            L22:
                java.util.List r0 = r4.getMDataList()     // Catch: java.lang.Throwable -> L43
                if (r0 == 0) goto L20
                java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r0, r2)     // Catch: java.lang.Throwable -> L43
                com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model r1 = (com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model) r1     // Catch: java.lang.Throwable -> L43
            L2e:
                boolean r0 = r1 instanceof X.C1B9D     // Catch: java.lang.Throwable -> L43
                if (r0 == 0) goto L35
                X.1B9D r1 = (X.C1B9D) r1     // Catch: java.lang.Throwable -> L43
                goto L36
            L35:
                r1 = r5
            L36:
                if (r1 == 0) goto L3f
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.b     // Catch: java.lang.Throwable -> L43
                if (r0 == 0) goto L3f
                r3.add(r0)     // Catch: java.lang.Throwable -> L43
            L3f:
                int r2 = r2 + 1
                goto L1b
            L42:
                return r3
            L43:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.c2p.im.h.MLC2AdapterHelper$sAdapter$1"
                java.lang.String r2 = "getCurAwemeList"
                java.lang.String r1 = "java/lang/Throwable"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1B8X.LIZIZ(int):java.util.List");
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
        @Override // X.InterfaceC19949812ur
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> LIZLLL(int r8) {
            /*
                r7 = this;
                r6 = 0
                if (r8 > 0) goto L4
                return r6
            L4:
                X.1BBp r0 = X.C1B8W.LIZ()     // Catch: java.lang.Throwable -> L49
                if (r0 == 0) goto L1f
                com.ss.android.ugc.aweme.o.c2feed.core.C2Feed r5 = r0.LIZIZ()     // Catch: java.lang.Throwable -> L49
            Le:
                java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L49
                r4.<init>()     // Catch: java.lang.Throwable -> L49
                int r3 = r7.LIZJ()     // Catch: java.lang.Throwable -> L49
                int r1 = r3 - r8
                r0 = 0
                int r2 = java.lang.Math.max(r1, r0)     // Catch: java.lang.Throwable -> L49
                goto L21
            L1f:
                r5 = r6
                goto Le
            L21:
                if (r2 >= r3) goto L48
                if (r5 == 0) goto L26
                goto L28
            L26:
                r1 = r6
                goto L34
            L28:
                java.util.List r0 = r5.getMDataList()     // Catch: java.lang.Throwable -> L49
                if (r0 == 0) goto L26
                java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r0, r2)     // Catch: java.lang.Throwable -> L49
                com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model r1 = (com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model) r1     // Catch: java.lang.Throwable -> L49
            L34:
                boolean r0 = r1 instanceof X.C1B9D     // Catch: java.lang.Throwable -> L49
                if (r0 == 0) goto L3b
                X.1B9D r1 = (X.C1B9D) r1     // Catch: java.lang.Throwable -> L49
                goto L3c
            L3b:
                r1 = r6
            L3c:
                if (r1 == 0) goto L45
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.b     // Catch: java.lang.Throwable -> L49
                if (r0 == 0) goto L45
                r4.add(r0)     // Catch: java.lang.Throwable -> L49
            L45:
                int r2 = r2 + 1
                goto L21
            L48:
                return r4
            L49:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.c2p.im.h.MLC2AdapterHelper$sAdapter$1"
                java.lang.String r2 = "getRecentAwemeList"
                java.lang.String r1 = "java/lang/Throwable"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1B8X.LIZLLL(int):java.util.List");
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
        @Override // X.InterfaceC19949812ur
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> LJI(int r7) {
            /*
                r6 = this;
                r5 = 0
                if (r7 > 0) goto L4
                return r5
            L4:
                X.1BBp r0 = X.C1B8W.LIZ()     // Catch: java.lang.Throwable -> L45
                if (r0 == 0) goto L1b
                com.ss.android.ugc.aweme.o.c2feed.core.C2Feed r4 = r0.LIZIZ()     // Catch: java.lang.Throwable -> L45
            Le:
                java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L45
                r3.<init>()     // Catch: java.lang.Throwable -> L45
                int r0 = r6.LIZ()     // Catch: java.lang.Throwable -> L45
                int r2 = r0 + 1
                int r7 = r7 + r2
                goto L1d
            L1b:
                r4 = r5
                goto Le
            L1d:
                if (r2 >= r7) goto L44
                if (r4 == 0) goto L22
                goto L24
            L22:
                r1 = r5
                goto L30
            L24:
                java.util.List r0 = r4.getMDataList()     // Catch: java.lang.Throwable -> L45
                if (r0 == 0) goto L22
                java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r0, r2)     // Catch: java.lang.Throwable -> L45
                com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model r1 = (com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model) r1     // Catch: java.lang.Throwable -> L45
            L30:
                boolean r0 = r1 instanceof X.C1B9D     // Catch: java.lang.Throwable -> L45
                if (r0 == 0) goto L37
                X.1B9D r1 = (X.C1B9D) r1     // Catch: java.lang.Throwable -> L45
                goto L38
            L37:
                r1 = r5
            L38:
                if (r1 == 0) goto L41
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.b     // Catch: java.lang.Throwable -> L45
                if (r0 == 0) goto L41
                r3.add(r0)     // Catch: java.lang.Throwable -> L45
            L41:
                int r2 = r2 + 1
                goto L1d
            L44:
                return r3
            L45:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.c2p.im.h.MLC2AdapterHelper$sAdapter$1"
                java.lang.String r2 = "getNextAwemeList"
                java.lang.String r1 = "java/lang/Throwable"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1B8X.LJI(int):java.util.List");
        }
    };

    public static InterfaceC2205021BBp LIZ() {
        WeakReference<InterfaceC2205021BBp> weakReference = LIZ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }
}
