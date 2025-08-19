package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doDeleteRequestOpt$2;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doLoadMoreRequestOpt$2;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.FireFoxTabVideoManageViewModel$doRefreshRequestOpt$2;
import com.ss.android.ugc.aweme.profile.tab2.batch_manage.LoadStatus;
import com.ss.android.ugc.aweme.profile.tab3.FireFoxFavoriteTabForAwemes;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0LPy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C546830LPy extends ViewModel implements C10JL {
    public final C0M64 a;
    public final C0M64 b;
    public InterfaceC2262671DaY c;
    public Aweme d;
    public int e;

    @Override // X.C10JL
    public final Aweme G4() {
        return this.d;
    }

    @Override // X.C10JL
    public final C0M64 Mz0() {
        return this.b;
    }

    @Override // X.C10JL
    public final int P8() {
        return this.e;
    }

    public C546830LPy() {
        C0M64 c0m64 = new C0M64();
        this.a = c0m64;
        this.b = c0m64;
    }

    @Override // X.C10JL
    public final boolean hasMore() {
        C0LQG c0lqgLJJJJJL;
        InterfaceC2262671DaY interfaceC2262671DaY = this.c;
        if (interfaceC2262671DaY != null && (c0lqgLJJJJJL = interfaceC2262671DaY.LJJJJJL()) != null) {
            return c0lqgLJJJJJL.LIZLLL;
        }
        return false;
    }

    @Override // X.C10JL
    public final void onDestroy() {
        this.a.setValue(null);
        this.c = null;
        this.d = null;
    }

    @Override // X.C10JL
    public final List<Aweme> getItems() {
        AbstractC1328450kZ6 adapter;
        List<Aweme> data;
        InterfaceC2262671DaY interfaceC2262671DaY = this.c;
        if (interfaceC2262671DaY == null || (adapter = interfaceC2262671DaY.getAdapter()) == null || (data = adapter.getData()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return data;
    }

    @Override // X.C10JL
    public final void LJJIIJZLJL() {
        this.a.setValue(new C0LRZ(LoadStatus.LOADING, null, 14));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C546810LPw(CoroutineExceptionHandler.Key, this)), null, new FireFoxTabVideoManageViewModel$doRefreshRequestOpt$2(this, null), 2, null);
    }

    @Override // X.C10JL
    public final void loadMore() {
        Boolean boolValueOf;
        C0LQG c0lqgLJJJJJL;
        boolean z;
        InterfaceC2262671DaY interfaceC2262671DaY = this.c;
        if (interfaceC2262671DaY != null && (c0lqgLJJJJJL = interfaceC2262671DaY.LJJJJJL()) != null) {
            if (!c0lqgLJJJJJL.LIZIZ && !c0lqgLJJJJJL.LIZJ) {
                z = false;
            } else {
                z = true;
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            return;
        }
        InterfaceC2262671DaY interfaceC2262671DaY2 = this.c;
        if (interfaceC2262671DaY2 != null) {
            interfaceC2262671DaY2.LJJJJZI();
        }
        this.a.setValue(new C0LRZ(LoadStatus.LOADING_MORE, null, 14));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C546800LPv(CoroutineExceptionHandler.Key, this)), null, new FireFoxTabVideoManageViewModel$doLoadMoreRequestOpt$2(this, null), 2, null);
    }

    public final void Yk1(InterfaceC2262671DaY model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.c = model;
        this.a.setValue(new C0LRZ(LoadStatus.SUCCESS, getItems(), 12));
    }

    @Override // X.C10JL
    public final void aH(List<? extends Aweme> data) {
        FireFoxFavoriteTabForAwemes fireFoxFavoriteTabForAwemes;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC2262671DaY interfaceC2262671DaY = this.c;
        if ((interfaceC2262671DaY instanceof FireFoxFavoriteTabForAwemes) && (fireFoxFavoriteTabForAwemes = (FireFoxFavoriteTabForAwemes) interfaceC2262671DaY) != null) {
            this.a.setValue(new C0LRZ(LoadStatus.LOADING_DELETE, null, 14));
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C546790LPu(CoroutineExceptionHandler.Key, this, data)), null, new FireFoxTabVideoManageViewModel$doDeleteRequestOpt$2(this, data, fireFoxFavoriteTabForAwemes, null), 2, null);
        }
    }
}
