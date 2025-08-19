package X;

import android.graphics.Bitmap;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tx0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689230tx0 extends ViewModel implements InterfaceC941450aUu {
    public int e;
    public long f;
    public int j;
    public final MutableLiveData<EntItemStruct> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>(Boolean.TRUE);
    public final QLiveData<Boolean> c = new QLiveData<>();
    public boolean d = true;
    public int g = -1;
    public boolean h = true;
    public final C0XHK i = new C0XHK();
    public final QArchLiveData<Boolean> k = new QArchLiveData<>();
    public final String l = "theater_banner";

    /* renamed from: m, reason: collision with root package name */
    public String f3648m = "";
    public final MutableLiveData<Long> n = new MutableLiveData<>(0L);
    public final MutableLiveData<Long> o = new MutableLiveData<>(0L);
    public final MutableLiveData<Boolean> p = new MutableLiveData<>(Boolean.FALSE);
    public final MutableLiveData<List<String>> q = new MutableLiveData<>(new ArrayList());
    public final MutableLiveData<Pair<C1684710tpi, Bitmap>> r = new MutableLiveData<>(null);

    @Override // X.InterfaceC941450aUu
    public final boolean dI() {
        Boolean value;
        QLiveData<Boolean> qLiveData = this.c;
        if (qLiveData != null && (value = qLiveData.getValue()) != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC941450aUu
    public final void dn(Function1<? super Boolean, Unit> func) {
        Intrinsics.checkNotNullParameter(func, "func");
        QLiveData<Boolean> qLiveData = this.c;
        if (qLiveData != null) {
            qLiveData.removeObserver(new C509950JsU(func));
        }
    }

    @Override // X.InterfaceC941450aUu
    public final void Ys0(LifecycleOwner owner, Function1<? super Boolean, Unit> func) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(func, "func");
        QLiveData<Boolean> qLiveData = this.c;
        if (qLiveData != null) {
            qLiveData.observe(owner, new C509950JsU(func));
        }
    }
}
