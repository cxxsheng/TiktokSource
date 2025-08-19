package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezlist.paging.EzPagingConfig;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.bytedance.ies.ezlist.paging.EzPagingLoadType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewpager.DataCenterSubmitExperiment;
import com.ss.android.ugc.aweme.kiwi.viewpager.QDataChangeType;
import com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource;
import com.ss.android.ugc.aweme.kiwi.viewpager.QLoadingType;
import com.ss.android.ugc.aweme.kiwi.viewpager.QViewPager2;
import com.ss.android.ugc.aweme.kiwi.viewpager.internal.EzPagingSourceWrapper;
import com.ss.android.ugc.aweme.kiwi.viewpager.internal.QPagingFetcher;
import com.ss.android.ugc.aweme.kiwi.viewpager.internal.QViewPager2Adapter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09JI, reason: invalid class name */
/* loaded from: classes45.dex */
public abstract class C09JI<T extends QModel> implements InterfaceC1654450t2u<T>, InterfaceC850180XGr<QModel>, InterfaceC850250XGy<QModel> {
    public QViewPager2Adapter LIZ;
    public QViewPager2 LIZIZ;
    public QListDataSource LIZJ;
    public InterfaceC2373609Br<Integer, QModel> LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;

    public List LJIIJJI(QDataChangeType type, List newList, List oldList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        Intrinsics.checkNotNullParameter(type, "type");
        return newList;
    }

    public void LJIIZILJ(QListDataSource dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
    }

    public void LJIJJ(QLoadingType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    public void LJIJJLI(List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    public final List<T> LJIIL() {
        return CollectionsKt___CollectionsKt.toMutableList((Collection) getList());
    }

    public C09JI() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "AbsQDataCenter_<init>_handler");
    }

    public final int LJIJ() {
        QViewPager2Adapter qViewPager2Adapter = this.LIZ;
        if (qViewPager2Adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            qViewPager2Adapter = null;
        }
        List<QModel> list = qViewPager2Adapter.a.LJFF;
        Intrinsics.checkNotNullExpressionValue(list, "getCurrentList(...)");
        return list.size();
    }

    @Override // X.InterfaceC1654450t2u
    public final List<T> getList() {
        QViewPager2Adapter qViewPager2Adapter = this.LIZ;
        if (qViewPager2Adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            qViewPager2Adapter = null;
        }
        List<T> list = (List<T>) qViewPager2Adapter.a.LJFF;
        Intrinsics.checkNotNullExpressionValue(list, "getCurrentList(...)");
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<T of com.ss.android.ugc.aweme.kiwi.viewpager.AbsQDataCenter>");
        return list;
    }

    public final T LJIILIIL(int i) {
        return getList().get(i);
    }

    public final int LJIILLIIL(T item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return getList().indexOf(item);
    }

    public static QLoadingType LJIILL(EzPagingLoadType ezPagingLoadType) {
        int i = C09JK.LIZIZ[ezPagingLoadType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return QLoadingType.LOAD_LATEST;
                }
                throw new NoWhenBranchMatchedException();
            }
            return QLoadingType.LOAD_MORE;
        }
        return QLoadingType.REFRESH;
    }

    public static QLoadingType LJIILJJIL(EzPagingEvent ezPagingEvent) {
        if (ezPagingEvent instanceof EzPagingEvent.Success.Refresh) {
            return QLoadingType.REFRESH;
        }
        if (ezPagingEvent instanceof C0XEX) {
            return QLoadingType.LOAD_MORE;
        }
        if (ezPagingEvent instanceof C0XEW) {
            return QLoadingType.LOAD_LATEST;
        }
        if (ezPagingEvent instanceof C383970Eum) {
            return LJIILL(((C383970Eum) ezPagingEvent).LIZIZ);
        }
        if (ezPagingEvent instanceof C383960Eul) {
            return LJIILL(((C383960Eul) ezPagingEvent).LIZJ);
        }
        return null;
    }

    @Override // X.InterfaceC850180XGr
    public final void onEvent(EzPagingEvent<QModel> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C383970Eum) {
            QLoadingType qLoadingTypeLJIILJJIL = LJIILJJIL(event);
            Intrinsics.checkNotNull(qLoadingTypeLJIILJJIL);
            LJIJJ(qLoadingTypeLJIILJJIL);
        } else {
            if (!(event instanceof C383960Eul)) {
                return;
            }
            QLoadingType qLoadingTypeLJIILJJIL2 = LJIILJJIL(event);
            Intrinsics.checkNotNull(qLoadingTypeLJIILJJIL2);
            LJIJI(qLoadingTypeLJIILJJIL2, null, event.LIZ);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [Key, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v6, types: [Key, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v7, types: [Key, java.lang.Integer] */
    public final void LJJ(QListDataSource dataSource) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        InterfaceC2373609Br<Integer, QModel> interfaceC2373609Br = this.LIZLLL;
        if (interfaceC2373609Br != null) {
            interfaceC2373609Br.release();
        }
        this.LJ = false;
        this.LJFF = false;
        this.LJI = false;
        this.LIZJ = dataSource;
        if (dataSource.getAsyncQListDataSource() != null) {
            this.LIZJ = dataSource;
            C0XH2 c0xh2 = new C0XH2();
            c0xh2.LIZ = 1;
            c0xh2.LIZIZ = 1;
            C2372909Bk c2372909Bk = (C2372909Bk) this;
            this.LIZLLL = new C0XH3(dataSource, c2372909Bk, c2372909Bk, c0xh2);
        } else {
            EzPagingConfig ezPagingConfig = new EzPagingConfig(8, 8, new EzPagingSourceWrapper(dataSource));
            C0XH2 c0xh22 = new C0XH2();
            c0xh22.LIZ = 1;
            c0xh22.LIZIZ = 1;
            C2372909Bk c2372909Bk2 = (C2372909Bk) this;
            this.LIZLLL = new QPagingFetcher(ezPagingConfig.LIZJ, c2372909Bk2, ezPagingConfig, c2372909Bk2, c0xh22);
        }
        LJIIZILJ(dataSource);
    }

    public final void LJIL(List newLists, Runnable runnable) {
        Intrinsics.checkNotNullParameter(newLists, "newLists");
        LJJI(newLists, runnable);
    }

    public final void LJJI(List<? extends T> newLists, Runnable runnable) {
        Intrinsics.checkNotNullParameter(newLists, "newLists");
        LJJIFFI(new ArrayList(newLists), QDataChangeType.SUBMIT_LIST, runnable);
    }

    public final void LJIIJ(List list, Runnable runnable) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<T> listLJIIL = LJIIL();
        listLJIIL.addAll(0, list);
        LJJIFFI(listLJIIL, QDataChangeType.ADD, runnable);
    }

    @Override // X.InterfaceC850250XGy
    public final void LIZ(final Object obj, final List items, boolean z) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (!this.LJFF) {
            return;
        }
        List<T> listLJIIL = LJIIL();
        listLJIIL.addAll(items);
        LJJIFFI(listLJIIL, QDataChangeType.LOAD_MORE, new Runnable(this) { // from class: X.09JN
            public CallbackRunnable _d_p;
            public final /* synthetic */ C09JI<QModel> a;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIJI(QLoadingType.LOAD_MORE, items, obj);
            }
        });
    }

    @Override // X.InterfaceC850250XGy
    public final void LJIIIZ(final Object obj, final List items, boolean z) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (!this.LJ) {
            return;
        }
        List<T> listLJIIL = LJIIL();
        listLJIIL.addAll(0, items);
        LJJIFFI(listLJIIL, QDataChangeType.LOAD_LATEST, new Runnable(this) { // from class: X.09JM
            public CallbackRunnable _d_p;
            public final /* synthetic */ C09JI<QModel> a;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIJI(QLoadingType.LOAD_LATEST, items, obj);
            }
        });
    }

    public void LJIJI(QLoadingType type, List<? extends T> list, Object obj) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(type, "type");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VM: onLoadComplete! type(");
        sb.append(type);
        sb.append(") items(");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(')');
        StringBuilderCache.release(sb);
        int i = C09JK.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.LJI = false;
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            this.LJFF = false;
            return;
        }
        this.LJ = false;
    }

    public final void LJJIFFI(List<? extends T> list, QDataChangeType qDataChangeType, final Runnable runnable) {
        QModel qModel;
        final int iIndexOf;
        final List<? extends T> listLJIIJJI = LJIIJJI(qDataChangeType, list, LJIIL());
        QViewPager2Adapter qViewPager2Adapter = null;
        if (((Boolean) DataCenterSubmitExperiment.LIZ.getValue()).booleanValue()) {
            QViewPager2Adapter qViewPager2Adapter2 = this.LIZ;
            if (qViewPager2Adapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                qViewPager2Adapter2 = null;
            }
            List<QModel> list2 = qViewPager2Adapter2.a.LJFF;
            Intrinsics.checkNotNullExpressionValue(list2, "getCurrentList(...)");
            QViewPager2 qViewPager2 = this.LIZIZ;
            if (qViewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                qViewPager2 = null;
            }
            final int currentItem = qViewPager2.getViewPager2().getCurrentItem();
            if (currentItem >= 0 && currentItem < list2.size() && (iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends QModel>) listLJIIJJI, (qModel = list2.get(currentItem)))) >= 0) {
                QViewPager2 qViewPager22 = this.LIZIZ;
                if (qViewPager22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    qViewPager22 = null;
                }
                int offscreenPageLimit = qViewPager22.getViewPager2().getOffscreenPageLimit();
                final ArrayList arrayList = new ArrayList();
                int i = currentItem - offscreenPageLimit;
                int i2 = offscreenPageLimit + currentItem;
                if (i <= i2) {
                    while (true) {
                        if (i >= 0 && i < list2.size() && i != currentItem) {
                            int iIndexOf2 = CollectionsKt___CollectionsKt.indexOf((List<? extends QModel>) listLJIIJJI, list2.get(i));
                            if (iIndexOf2 >= 0 && iIndexOf - iIndexOf2 != currentItem - i) {
                                QViewPager2Adapter qViewPager2Adapter3 = this.LIZ;
                                if (qViewPager2Adapter3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                    qViewPager2Adapter3 = null;
                                }
                                arrayList.add(Long.valueOf(qViewPager2Adapter3.getItemId(i)));
                            }
                        }
                        if (i == i2) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                if (arrayList.size() > 0) {
                    List<? extends QModel> listListOf = CollectionsKt__CollectionsJVMKt.listOf(qModel);
                    QViewPager2Adapter qViewPager2Adapter4 = this.LIZ;
                    if (qViewPager2Adapter4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    } else {
                        qViewPager2Adapter = qViewPager2Adapter4;
                    }
                    qViewPager2Adapter.submitList(listListOf, new Runnable() { // from class: X.09JJ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws SecurityException {
                            QViewPager2Adapter qViewPager2Adapter5;
                            Method declaredMethod;
                            Iterator<Long> it = arrayList.iterator();
                            while (true) {
                                qViewPager2Adapter5 = null;
                                if (!it.hasNext()) {
                                    break;
                                }
                                long jLongValue = it.next().longValue();
                                C09JI<QModel> c09ji = this;
                                c09ji.getClass();
                                try {
                                    QViewPager2Adapter qViewPager2Adapter6 = c09ji.LIZ;
                                    if (qViewPager2Adapter6 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                        qViewPager2Adapter6 = null;
                                    }
                                    Class<? super Object> superclass = qViewPager2Adapter6.getClass().getSuperclass();
                                    if (superclass != null && (declaredMethod = superclass.getDeclaredMethod("removeFragment", Long.TYPE)) != null) {
                                        declaredMethod.setAccessible(true);
                                        QViewPager2Adapter qViewPager2Adapter7 = c09ji.LIZ;
                                        if (qViewPager2Adapter7 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                                        } else {
                                            qViewPager2Adapter5 = qViewPager2Adapter7;
                                        }
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, qViewPager2Adapter5, new Object[]{Long.valueOf(jLongValue)});
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.kiw.vie4.abs119", "trremfr", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                            QViewPager2Adapter qViewPager2Adapter8 = this.LIZ;
                            if (qViewPager2Adapter8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                            } else {
                                qViewPager2Adapter5 = qViewPager2Adapter8;
                            }
                            List<QModel> list3 = listLJIIJJI;
                            final int i3 = currentItem;
                            final int i4 = iIndexOf;
                            final C09JI<QModel> c09ji2 = this;
                            final Runnable runnable2 = runnable;
                            qViewPager2Adapter5.submitList(list3, new Runnable() { // from class: X.09Bv
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (i3 != i4) {
                                        QViewPager2 qViewPager23 = c09ji2.LIZIZ;
                                        if (qViewPager23 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                                            qViewPager23 = null;
                                        }
                                        qViewPager23.getViewPager2().setCurrentItem(i4, false);
                                    }
                                    Runnable runnable3 = runnable2;
                                    if (runnable3 != null) {
                                        runnable3.run();
                                    }
                                }
                            });
                        }
                    });
                } else if (currentItem != iIndexOf) {
                    QViewPager2Adapter qViewPager2Adapter5 = this.LIZ;
                    if (qViewPager2Adapter5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        qViewPager2Adapter5 = null;
                    }
                    qViewPager2Adapter5.submitList(listLJIIJJI, new Runnable(this) { // from class: X.09Bw
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ C09JI<QModel> a;

                        {
                            this.a = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            QViewPager2 qViewPager23 = this.a.LIZIZ;
                            if (qViewPager23 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                                qViewPager23 = null;
                            }
                            qViewPager23.getViewPager2().setCurrentItem(iIndexOf, false);
                            Runnable runnable2 = runnable;
                            if (runnable2 != null) {
                                runnable2.run();
                            }
                        }
                    });
                }
                LJIJJLI(listLJIIJJI);
                return;
            }
        }
        QViewPager2Adapter qViewPager2Adapter6 = this.LIZ;
        if (qViewPager2Adapter6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            qViewPager2Adapter = qViewPager2Adapter6;
        }
        qViewPager2Adapter.submitList(listLJIIJJI, runnable);
        LJIJJLI(listLJIIJJI);
    }

    @Override // X.InterfaceC850250XGy
    public final void LIZIZ(final Object obj, final List items, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (!this.LJI) {
            return;
        }
        List<T> listLJIIL = LJIIL();
        listLJIIL.clear();
        listLJIIL.addAll(items);
        LJJIFFI(listLJIIL, QDataChangeType.REFRESH, new Runnable(this) { // from class: X.09JO
            public CallbackRunnable _d_p;
            public final /* synthetic */ C09JI<QModel> a;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIJI(QLoadingType.REFRESH, items, obj);
            }
        });
    }
}
