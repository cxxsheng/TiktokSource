package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import kotlin.Unit;

/* renamed from: X.0hGV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201600hGV extends C861450Xk4 {
    public C1201420hGD a;
    public InterfaceC957903i2 c;
    public InterfaceC1201440hGF d;
    public boolean e;
    public final NextLiveData g;
    public final NextLiveData h;
    public final NextLiveData<InputMode> i;
    public boolean j;
    public final NextLiveData<Boolean> k;
    public AbstractViewOnTouchListenerC1201650hGa l;

    /* renamed from: m, reason: collision with root package name */
    public final NextLiveData<Boolean> f3059m;
    public final NextLiveData<Unit> n;
    public final NextLiveData<Unit> o;
    public final MutableLiveData<C439001gX> b = new MutableLiveData<>();
    public final NextLiveData<String> f = new NextLiveData<>();

    public C1201600hGV() {
        C1201850hGu.a.getClass();
        this.g = C1201850hGu.b;
        this.h = C1201850hGu.c;
        this.i = new NextLiveData<>(InputMode.MANUAL);
        this.k = new NextLiveData<>();
        this.f3059m = new NextLiveData<>(Boolean.FALSE);
        this.n = new NextLiveData<>();
        this.o = new NextLiveData<>();
    }
}
