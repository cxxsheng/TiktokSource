package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kN3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320980kN3<DATA, PASSBACK> {
    public static final /* synthetic */ int LJIIL = 0;
    public final InterfaceC1321070kNC<DATA, PASSBACK> LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public PASSBACK LIZLLL;
    public PASSBACK LJ;
    public boolean LJFF;
    public boolean LJI;
    public List<? extends DATA> LJII;
    public final List<InterfaceC1315130kDc<DATA, PASSBACK>> LJIIIIZZ;
    public final List<InterfaceC1315130kDc<DATA, PASSBACK>> LJIIIZ;
    public final List<InterfaceC1315140kDd<DATA, PASSBACK>> LJIIJ;
    public final List<InterfaceC1315140kDd<DATA, PASSBACK>> LJIIJJI;

    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("issueLoadLatestRequest, passback=");
        sb.append(this.LJ);
        sb.append(", ongoing=");
        sb.append(((ArrayList) this.LJIIJJI).size());
        ALog.d("PagingRepository", StringBuilderCache.release(sb));
        this.LIZ.LIZIZ(this.LJ, new C1320960kN1(this));
    }

    public final void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("issueLoadMoreRequest, passback=");
        sb.append(this.LIZLLL);
        sb.append(", ongoing=");
        sb.append(((ArrayList) this.LJIIIZ).size());
        ALog.d("PagingRepository", StringBuilderCache.release(sb));
        this.LIZ.LIZ(this.LIZLLL, new InterfaceC1315130kDc<DATA, PASSBACK>(this) { // from class: X.0kN2
            public final /* synthetic */ C1320980kN3<DATA, PASSBACK> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC1315130kDc
            public final void onError(Throwable th) {
                ArrayList arrayList;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onError, message=");
                sb2.append((String) null);
                sb2.append(", exception=");
                ALog.w("PagingRepository", StringBuilderCache.release(sb2), th);
                C1320980kN3<DATA, PASSBACK> c1320980kN3 = this.LIZ;
                synchronized (c1320980kN3.LJIIIZ) {
                    arrayList = new ArrayList(c1320980kN3.LJIIIZ);
                    ((ArrayList) c1320980kN3.LJIIIZ).clear();
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1315130kDc) it.next()).onError(th);
                }
                Iterator it2 = ((ArrayList) this.LIZ.LJIIIIZZ).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1315130kDc) it2.next()).onError(th);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1315130kDc
            public final void LIZ(Object obj, List newData, boolean z) {
                ArrayList arrayList;
                Intrinsics.checkNotNullParameter(newData, "newData");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onSuccess, newData.size=");
                sb2.append(newData.size());
                sb2.append(", hasMore=");
                sb2.append(z);
                sb2.append(", passback=");
                sb2.append(obj);
                ALog.i("PagingRepository", StringBuilderCache.release(sb2));
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(this.LIZ.LJII);
                arrayList2.addAll(newData);
                C1320980kN3<DATA, PASSBACK> c1320980kN3 = this.LIZ;
                synchronized (c1320980kN3.LJIIIZ) {
                    c1320980kN3.LJII = arrayList2;
                    c1320980kN3.LJFF = z;
                    c1320980kN3.LIZLLL = obj;
                    arrayList = new ArrayList(c1320980kN3.LJIIIZ);
                    ((ArrayList) c1320980kN3.LJIIIZ).clear();
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    InterfaceC1315130kDc interfaceC1315130kDc = (InterfaceC1315130kDc) it.next();
                    if (interfaceC1315130kDc != null) {
                        interfaceC1315130kDc.LIZ(obj, newData, z);
                    }
                }
                Iterator it2 = ((ArrayList) this.LIZ.LJIIIIZZ).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1315130kDc) it2.next()).LIZ(obj, newData, z);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1315130kDc
            public final void LIZIZ(Object obj, boolean z, Object obj2, boolean z2) {
                C1320980kN3<DATA, PASSBACK> c1320980kN3 = this.LIZ;
                c1320980kN3.LJFF = z;
                c1320980kN3.LIZLLL = obj;
                c1320980kN3.LJI = z2;
                c1320980kN3.LJ = obj2;
            }
        });
    }

    public final void LIZ(C1321080kND<DATA, PASSBACK> loadMoreListener) {
        Intrinsics.checkNotNullParameter(loadMoreListener, "loadMoreListener");
        if (((ArrayList) this.LJIIIIZZ).contains(loadMoreListener)) {
            return;
        }
        synchronized (this.LJIIIIZZ) {
            ((ArrayList) this.LJIIIIZZ).add(loadMoreListener);
        }
    }

    public C1320980kN3(C1314970kDM loader) {
        Intrinsics.checkNotNullParameter(loader, "loader");
        this.LIZ = loader;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(185));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(70));
        this.LJFF = true;
        this.LJII = CollectionsKt__CollectionsKt.emptyList();
        this.LJIIIIZZ = new ArrayList();
        this.LJIIIZ = new ArrayList();
        this.LJIIJ = new ArrayList();
        this.LJIIJJI = new ArrayList();
    }
}
