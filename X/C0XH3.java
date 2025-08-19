package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezlist.paging.EzPagingLoadType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewpager.AsyncQListDataSource;
import com.ss.android.ugc.aweme.kiwi.viewpager.QListDataSource;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XH3, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XH3<Key, Value> implements InterfaceC2373609Br<Key, Value>, InterfaceC20204913uu<QModel> {
    public final QListDataSource a;
    public final InterfaceC850250XGy<Value> b;
    public final InterfaceC850180XGr<Value> c;
    public final C0XH2<Integer> d;
    public final AsyncQListDataSource e;
    public boolean f;

    @Override // X.InterfaceC2373609Br
    public final void release() {
        this.f = true;
    }

    @Override // X.InterfaceC2373609Br
    public final boolean LJ() {
        InterfaceC850180XGr<Value> interfaceC850180XGr = this.c;
        if (interfaceC850180XGr != null) {
            C383970Eum c383970Eum = new C383970Eum(EzPagingLoadType.LOAD_LATEST);
            c383970Eum.LIZ = this.a.getKey();
            interfaceC850180XGr.onEvent(c383970Eum);
        }
        this.d.LIZJ = EzPagingLoadType.LOAD_LATEST;
        this.e.LIZJ();
        return true;
    }

    @Override // X.InterfaceC2373609Br
    public final boolean LJFF() {
        InterfaceC850180XGr<Value> interfaceC850180XGr = this.c;
        if (interfaceC850180XGr != null) {
            C383970Eum c383970Eum = new C383970Eum(EzPagingLoadType.LOAD_MORE);
            c383970Eum.LIZ = this.a.getKey();
            interfaceC850180XGr.onEvent(c383970Eum);
        }
        this.d.LIZJ = EzPagingLoadType.LOAD_MORE;
        this.e.LIZIZ();
        return true;
    }

    @Override // X.InterfaceC2373609Br
    public final boolean LIZ(boolean z) {
        InterfaceC850180XGr<Value> interfaceC850180XGr = this.c;
        if (interfaceC850180XGr != null) {
            C383970Eum c383970Eum = new C383970Eum(EzPagingLoadType.REFRESH);
            c383970Eum.LIZ = this.a.getKey();
            interfaceC850180XGr.onEvent(c383970Eum);
        }
        this.d.LIZJ = EzPagingLoadType.REFRESH;
        return true;
    }

    @Override // X.InterfaceC20204913uu
    public final void LIZIZ(List list, boolean z) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadMore, list(");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(") hasMore(");
        sb.append(z);
        sb.append(')');
        StringBuilderCache.release(sb);
        LJI(list, EzPagingLoadType.LOAD_MORE, new ALambdaS545S0200000_20(this, (C0XH3<Object, Object>) list, (List<? extends QModel>) 76));
    }

    @Override // X.InterfaceC20204913uu
    public final void LIZJ(List list, boolean z) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadLatest, list(");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(") hasMore(");
        sb.append(z);
        sb.append(')');
        StringBuilderCache.release(sb);
        LJI(list, EzPagingLoadType.LOAD_LATEST, new ALambdaS545S0200000_20(this, (C0XH3<Object, Object>) list, (List<? extends QModel>) 75));
    }

    @Override // X.InterfaceC20204913uu
    public final void LIZLLL(List list, boolean z) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRefreshResult, list(");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(") hasMore(");
        sb.append(z);
        sb.append(')');
        StringBuilderCache.release(sb);
        LJI(list, EzPagingLoadType.REFRESH, new ALambdaS545S0200000_20(this, (C0XH3<Object, Object>) list, (List<? extends QModel>) 77));
    }

    public final void LJI(List<? extends QModel> list, EzPagingLoadType ezPagingLoadType, Function0<Unit> function0) {
        Object objCreateFailure;
        if (this.f) {
            return;
        }
        if (list == null) {
            Throwable th = new Throwable("result is null");
            Object key = this.a.getKey();
            this.d.LIZLLL = ezPagingLoadType;
            InterfaceC850180XGr<Value> interfaceC850180XGr = this.c;
            if (interfaceC850180XGr != null) {
                C383960Eul c383960Eul = new C383960Eul(th, ezPagingLoadType);
                c383960Eul.LIZ = key;
                interfaceC850180XGr.onEvent(c383960Eul);
                return;
            }
            return;
        }
        try {
            objCreateFailure = function0.invoke();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.kiw.vie4.in.asy15", "nores", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Object key2 = this.a.getKey();
            this.d.LIZLLL = ezPagingLoadType;
            InterfaceC850180XGr<Value> interfaceC850180XGr2 = this.c;
            if (interfaceC850180XGr2 != null) {
                C383960Eul c383960Eul2 = new C383960Eul(thM1869exceptionOrNullimpl, ezPagingLoadType);
                c383960Eul2.LIZ = key2;
                interfaceC850180XGr2.onEvent(c383960Eul2);
            }
        }
        if (this.d.LJ.LIZ(true, false)) {
            this.d.LIZJ = null;
        }
        this.d.LIZLLL = null;
    }

    public C0XH3(QListDataSource dataSource, C2372909Bk pagingData, C2372909Bk pagingListener, C0XH2 state) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(pagingData, "pagingData");
        Intrinsics.checkNotNullParameter(pagingListener, "pagingListener");
        Intrinsics.checkNotNullParameter(state, "state");
        this.a = dataSource;
        this.b = pagingData;
        this.c = pagingListener;
        this.d = state;
        AsyncQListDataSource asyncQListDataSource = dataSource.getAsyncQListDataSource();
        Intrinsics.checkNotNull(asyncQListDataSource);
        this.e = asyncQListDataSource;
        asyncQListDataSource.LIZ(this);
    }
}
