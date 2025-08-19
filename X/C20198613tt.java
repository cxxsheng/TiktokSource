package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* renamed from: X.13tt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20198613tt implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final NextLiveData<Boolean> b;
    public final NextLiveData<Boolean> c;
    public final MutableLiveData<List<C1231190i2E>> d;
    public final MutableLiveData<Boolean> e;
    public CompositeDisposable f;
    public final Lazy g;
    public final C20198513ts h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        this.f.dispose();
        this.f = new CompositeDisposable();
        this.d.setValue(CollectionsKt__CollectionsKt.emptyList());
    }

    public C20198613tt(Fragment fragment) {
        Lifecycle lifecycle;
        this.a = fragment;
        NextLiveData<Boolean> nextLiveData = new NextLiveData<>();
        this.b = nextLiveData;
        NextLiveData<Boolean> nextLiveData2 = new NextLiveData<>();
        this.c = nextLiveData2;
        MutableLiveData<List<C1231190i2E>> mutableLiveData = new MutableLiveData<>();
        this.d = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.e = mutableLiveData2;
        this.f = new CompositeDisposable();
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(613));
        this.h = new C20198513ts(nextLiveData, nextLiveData2, mutableLiveData, mutableLiveData2);
        if (fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    public final void LIZ(C084J c084j) {
        Object objValueOf;
        String strLIZJ;
        this.e.setValue(Boolean.FALSE);
        this.c.setValue(Boolean.TRUE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSkylightItems failed, status code: ");
        String str = "NA";
        if (c084j == null) {
            objValueOf = "NA";
        } else {
            objValueOf = Integer.valueOf(c084j.LIZIZ());
        }
        sb.append(objValueOf);
        sb.append(", message: ");
        if (c084j != null && (strLIZJ = c084j.LIZJ()) != null) {
            str = strLIZJ;
        }
        sb.append(str);
        ALog.e("LASkylightSource", StringBuilderCache.release(sb));
    }
}
