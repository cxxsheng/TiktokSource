package X;

import Y.AObjectS166S0100000_29;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.closefriends.moment3.container.route.MomentFeedPageParam;
import com.ss.android.ugc.aweme.closefriends.moment3.feed.MomentFeedContext;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mXt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404580mXt extends AbstractC1023460cdB<Aweme, C1405530mZQ> implements Observer<List<? extends C1402430mUQ>> {
    public final Fragment a;
    public final InterfaceC1403840mWh b;
    public final InterfaceC1404590mXu c;
    public final C1402880mV9 d;
    public boolean e;
    public List<Aweme> f;
    public int g;
    public long h;
    public final AObjectS166S0100000_29 i;
    public boolean j;
    public boolean k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f3317m;
    public final Lazy n;

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        return this.f;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.b.getHasMore();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, X.0mZQ] */
    @Override // X.C0G80
    public final Object getData() {
        if (this.mData == 0) {
            ?? c1405530mZQ = new C1405530mZQ();
            c1405530mZQ.LJII(this.f);
            this.mData = c1405530mZQ;
        }
        Object data = super.getData();
        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
        return data;
    }

    @Override // X.C0G80
    public final /* bridge */ /* synthetic */ void handleData(Object obj) {
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length < 2) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean deleteItem(Aweme aweme) {
        C1402430mUQ c1402430mUQZk1;
        Aweme aweme2 = aweme;
        if (aweme2 == null) {
            return false;
        }
        C1402880mV9 c1402880mV9 = this.d;
        if (c1402880mV9 != null && (c1402430mUQZk1 = c1402880mV9.Zk1(aweme2)) != null) {
            this.b.LJIILJJIL(c1402430mUQZk1);
            return true;
        }
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.b.getHasMore()) {
            Object obj = params[1];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.closefriends.moment3.feed.data.MomentFetchParams");
            this.b.LJIIJ((C0WG9) obj);
        }
    }

    public final void LJIIJJI(List list) {
        Object value;
        MomentFeedPageParam momentFeedPageParamLJIIJ;
        this.j = this.k;
        int i = this.g;
        if (i == 0) {
            value = this.n.getValue();
        } else if (i == 2) {
            value = this.f3317m.getValue();
        } else if (i == -1 && isHasMore()) {
            value = this.n.getValue();
        } else {
            InterfaceC1404590mXu interfaceC1404590mXu = this.c;
            String enterFrom = null;
            if (interfaceC1404590mXu != null && (momentFeedPageParamLJIIJ = interfaceC1404590mXu.LJIIJ()) != null) {
                enterFrom = momentFeedPageParamLJIIJ.getEnterFrom();
            }
            if (!C1405010mYa.LIZ(enterFrom) || list == null || list.isEmpty()) {
                value = this.l.getValue();
            }
            this.k = false;
        }
        if (value != null) {
            if (list != null) {
                list.add(value);
            }
            this.k = true;
            return;
        }
        this.k = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILIIL(List<? extends InterfaceC1400690mRc> list) {
        List<Aweme> mutableList;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC1400690mRc) it.next()).LJII());
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        } else {
            mutableList = null;
        }
        this.f = mutableList;
        C1402880mV9 c1402880mV9 = this.d;
        if (c1402880mV9 != null) {
            c1402880mV9.o = this.b.LJI();
        }
        C1402880mV9 c1402880mV92 = this.d;
        if (c1402880mV92 != null) {
            c1402880mV92.k.setValue(list);
            c1402880mV92.f3315m.clear();
            if (list != null) {
                for (InterfaceC1400690mRc interfaceC1400690mRc : list) {
                    c1402880mV92.f3315m.put(interfaceC1400690mRc.LJIIJJI(), interfaceC1400690mRc);
                }
            }
        }
        C1402880mV9 c1402880mV93 = this.d;
        if (c1402880mV93 != null) {
            c1402880mV93.l.setValue(list);
        }
        C1405530mZQ c1405530mZQ = (C1405530mZQ) this.mData;
        if (c1405530mZQ != null) {
            c1405530mZQ.LJII(this.f);
        }
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.closefriends.moment3.feed.data.MomentFetchParams");
        C0WG9 c0wg9 = (C0WG9) obj;
        List list = (List) this.b.LJIJI().getValue();
        if (list == null || list.size() <= 0) {
            this.b.LJIIJ(c0wg9);
        }
        this.b.LJIIZILJ().observe(this.a, this.i);
        if (!this.e) {
            this.b.LJIJI().observe(this.a.getViewLifecycleOwner(), this);
            this.e = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r8) {
        /*
            r7 = this;
            java.util.List r8 = (java.util.List) r8
            X.0mV9 r0 = r7.d
            r6 = 0
            if (r0 == 0) goto Lb5
            X.03m5<java.util.List<X.0mUQ>> r0 = r0.j
            if (r0 == 0) goto Lb5
            java.lang.Object r2 = r0.getValue()
            java.util.List r2 = (java.util.List) r2
        L11:
            r5 = 1
            if (r2 == 0) goto L77
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L77
            if (r8 == 0) goto L77
            int r1 = r2.size()
            int r0 = r8.size()
            if (r1 != r0) goto L77
            X.0mV9 r0 = r7.d
            if (r0 == 0) goto L43
            X.03m5<java.util.List<X.0mRc>> r0 = r0.k
            if (r0 == 0) goto L43
            java.lang.Object r1 = r0.getValue()
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L43
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L65
            r0 = r1
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L65
        L43:
            java.util.Iterator r4 = r2.iterator()
            r3 = 0
        L48:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lb8
            java.lang.Object r2 = r4.next()
            int r1 = r3 + 1
            if (r3 >= 0) goto L59
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L59:
            java.lang.Object r0 = r8.get(r3)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L77
            r3 = r1
            goto L48
        L65:
            java.util.Iterator r1 = r1.iterator()
        L69:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L43
            java.lang.Object r0 = r1.next()
            boolean r0 = r0 instanceof X.InterfaceC1401630mT8
            if (r0 == 0) goto L69
        L77:
            X.0mV9 r0 = r7.d
            if (r0 == 0) goto L86
            if (r8 == 0) goto L81
            java.util.List r6 = kotlin.collections.CollectionsKt.toMutableList(r8)
        L81:
            X.03m5<java.util.List<X.0mUQ>> r0 = r0.j
            r0.setValue(r6)
        L86:
            java.util.List r0 = X.C1403050mVQ.LIZIZ(r8)
            r7.LJIIJJI(r0)
            r7.LJIILIIL(r0)
            T r1 = r7.mData
            X.0mZQ r1 = (X.C1405530mZQ) r1
            if (r1 == 0) goto L9b
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r7.f
            r1.LJII(r0)
        L9b:
            java.util.List<X.0Fwf> r0 = r7.mNotifyListeners
            if (r0 == 0) goto Lb8
            java.util.Iterator r1 = r0.iterator()
        La3:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lb8
            java.lang.Object r0 = r1.next()
            X.0Fwf r0 = (X.InterfaceC410620Fwf) r0
            r7.mListQueryType = r5
            r0.onSuccess()
            goto La3
        Lb5:
            r2 = r6
            goto L11
        Lb8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1404580mXt.onChanged(java.lang.Object):void");
    }

    public C1404580mXt(Fragment fragment, InterfaceC1403840mWh momentFeedRepo, MomentFeedContext momentFeedContext) {
        C1402880mV9 c1402880mV9LJJLI;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(momentFeedRepo, "momentFeedRepo");
        this.a = fragment;
        this.b = momentFeedRepo;
        this.c = momentFeedContext;
        if (momentFeedContext != null) {
            c1402880mV9LJJLI = momentFeedContext.LJJLI();
        } else {
            c1402880mV9LJJLI = null;
        }
        this.d = c1402880mV9LJJLI;
        momentFeedRepo.LJIIZILJ().observe(fragment.getViewLifecycleOwner(), new C508040JpP(new ALambdaS913S0100000_29(this, 156)));
        if (c1402880mV9LJJLI != null) {
            c1402880mV9LJJLI.l.setValue(C1403050mVQ.LIZIZ((List) momentFeedRepo.LJIJI().getValue()));
        }
        this.h = -1L;
        this.i = new AObjectS166S0100000_29(this, 65);
        this.j = true;
        this.k = true;
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(206));
        this.f3317m = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(207));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(208));
    }
}
