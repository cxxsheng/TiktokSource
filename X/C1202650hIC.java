package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.component.ui.input.content.SendBtnType;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Unit;

/* renamed from: X.0hIC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202650hIC extends C861450Xk4 {
    public static final /* synthetic */ int v = 0;
    public InterfaceC1202820hIT a;
    public boolean c;
    public final NextLiveData e;
    public final NextLiveData f;
    public final NextLiveData<Boolean> g;
    public final NextLiveData<Boolean> h;
    public final NextLiveData<Unit> i;
    public final NextLiveData<SendBtnType> j;
    public final NextLiveData<Integer> k;
    public final NextLiveData<Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final NextLiveData<Boolean> f3062m;
    public final MutableLiveData<String> n;
    public final NextLiveData<Boolean> o;
    public final NextLiveData<Unit> p;
    public final NextLiveData<Unit> q;
    public final NextLiveData<C1201590hGU> r;
    public final NextLiveData<Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public final NextLiveData<Unit> f3063t;
    public final NextLiveData<String> u;
    public final NextLiveData<Unit> b = new NextLiveData<>();
    public final NextLiveData<String> d = new NextLiveData<>();

    public final boolean Yk1() {
        String value = this.n.getValue();
        if (value == null || !StringExtKt.isNotNullOrEmpty(value)) {
            return false;
        }
        return true;
    }

    public C1202650hIC() {
        C1201850hGu.a.getClass();
        this.e = C1201850hGu.b;
        this.f = C1201850hGu.c;
        Boolean bool = Boolean.FALSE;
        this.g = new NextLiveData<>(bool);
        this.h = new NextLiveData<>(bool);
        this.i = new NextLiveData<>();
        this.j = new NextLiveData<>(SendBtnType.GONE);
        this.k = new NextLiveData<>(Integer.valueOf((int) C938603ev.LIZ(232)));
        this.l = new NextLiveData<>();
        this.f3062m = new NextLiveData<>();
        this.n = new MutableLiveData<>();
        this.o = new NextLiveData<>(bool);
        this.p = new NextLiveData<>();
        this.q = new NextLiveData<>();
        this.r = new NextLiveData<>();
        this.s = new NextLiveData<>();
        this.f3063t = new NextLiveData<>();
        this.u = new NextLiveData<>();
    }
}
