package X;

import com.bytedance.ies.ezlist.paging.EzPagingConfig;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.bytedance.ies.ezlist.paging.EzPagingFetcher;
import com.bytedance.ies.ezlist.paging.EzPagingFetcher$cancelPreJob$1;
import com.bytedance.ies.ezlist.paging.EzPagingLoadType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* renamed from: X.0XGq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850170XGq<Key, Value> implements InterfaceC850180XGr<Value>, InterfaceC850150XGo<Key, Value> {
    public final C0XK7<Value> LIZ;
    public final C0XH2<Key> LIZIZ;
    public final EzPagingFetcher<Key, Value> LIZJ;
    public final MutableSharedFlow<EzPagingEvent<Value>> LIZLLL;
    public String LJ;

    @Override // X.InterfaceC850150XGo
    public final void destroy() {
    }

    @Override // X.InterfaceC850150XGo
    public final C0XK7 LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC850150XGo
    public final MutableSharedFlow<EzPagingEvent<Value>> getFlow() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC850150XGo
    public final C0XH2 r() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC850150XGo
    public final C0XH2<Key> o() {
        return this.LIZJ.e;
    }

    @Override // X.InterfaceC850150XGo
    public final void q() {
        EzPagingFetcher<Key, Value> ezPagingFetcher = this.LIZJ;
        Job job = ezPagingFetcher.i;
        if (job != null && !job.isActive()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ezPagingFetcher, ezPagingFetcher.g, null, new EzPagingFetcher$cancelPreJob$1(ezPagingFetcher, null), 2, null);
    }

    @Override // X.InterfaceC850150XGo
    public final boolean retry() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EzPaging#");
        sb.append(this.LJ);
        C0X2M.LIZ(StringBuilderCache.release(sb), "startRetry");
        EzPagingFetcher<Key, Value> ezPagingFetcher = this.LIZJ;
        if (!ezPagingFetcher.e.LJ.LIZ(false, true)) {
            return false;
        }
        C0XH2<Key> c0xh2 = ezPagingFetcher.e;
        EzPagingLoadType ezPagingLoadType = c0xh2.LIZLLL;
        c0xh2.LIZLLL = null;
        if (ezPagingLoadType != null) {
            int i = C847790X7m.LIZ[ezPagingLoadType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ezPagingFetcher.LIZ(false, 1);
                    }
                } else {
                    ezPagingFetcher.LIZIZ(false, 1);
                }
            } else {
                ezPagingFetcher.LIZLLL(false);
            }
        }
        return true;
    }

    @Override // X.InterfaceC850150XGo
    public final void u(boolean z) {
        this.LIZJ.j = z;
    }

    @Override // X.InterfaceC850180XGr
    public void onEvent(EzPagingEvent<Value> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZLLL.tryEmit(event);
    }

    @Override // X.InterfaceC850150XGo
    public final boolean LIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EzPaging#");
        sb.append(this.LJ);
        C0X2M.LIZ(StringBuilderCache.release(sb), "startRefresh");
        return this.LIZJ.LIZLLL(z);
    }

    @Override // X.InterfaceC850150XGo
    public final void s(C0XH2<Key> state) {
        Intrinsics.checkNotNullParameter(state, "state");
        EzPagingFetcher<Key, Value> ezPagingFetcher = this.LIZJ;
        ezPagingFetcher.getClass();
        C0XH2<Key> c0xh2 = ezPagingFetcher.e;
        c0xh2.LIZ = state.LIZ;
        c0xh2.LIZIZ = state.LIZIZ;
    }

    public C850170XGq(EzPagingConfig<Key, Value> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C0XK7<Value> c0xk7 = new C0XK7<>(this);
        this.LIZ = c0xk7;
        C0XH2<Key> c0xh2 = new C0XH2<>();
        this.LIZIZ = c0xh2;
        this.LIZJ = new EzPagingFetcher<>(config.LIZJ, c0xk7, config, this, c0xh2);
        this.LIZLLL = SharedFlowKt.MutableSharedFlow$default(0, UserPublishActiveness.INVALID_VALUE, null, 5, null);
        this.LJ = "ezlist_unknown_scene";
    }

    @Override // X.InterfaceC850150XGo
    public final boolean p(boolean z, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EzPaging#");
        sb.append(this.LJ);
        C0X2M.LIZ(StringBuilderCache.release(sb), "startLoadLatest");
        return this.LIZJ.LIZ(z, i);
    }

    @Override // X.InterfaceC850150XGo
    public final boolean t(boolean z, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EzPaging#");
        sb.append(this.LJ);
        C0X2M.LIZ(StringBuilderCache.release(sb), "startLoadMore");
        return this.LIZJ.LIZIZ(z, i);
    }
}
