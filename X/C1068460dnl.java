package X;

import android.content.res.Configuration;
import android.text.Editable;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.lang.ref.SoftReference;

/* renamed from: X.0dnl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1068460dnl extends QViewModel {
    public static final /* synthetic */ int o = 0;
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final MutableLiveData<Boolean> d;
    public final MutableLiveData<Boolean> e;
    public final MutableLiveData<Boolean> f;
    public final MutableLiveData<Boolean> g;
    public final MutableLiveData<Configuration> h;
    public final C1072130dtg<SoftReference<InterfaceC1056080dTn>> i;
    public final C1072130dtg<Editable> j;
    public final C1072130dtg<Object> k;
    public final C1072130dtg<String> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Boolean> f2887m;
    public final C1072130dtg<String> n;

    public C1068460dnl() {
        Boolean bool = Boolean.FALSE;
        this.d = new MutableLiveData<>(bool);
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>(Boolean.TRUE);
        this.h = new MutableLiveData<>();
        this.i = new C1072130dtg<>();
        this.j = new C1072130dtg<>();
        this.k = new C1072130dtg<>();
        this.l = new C1072130dtg<>();
        this.f2887m = new MutableLiveData<>(bool);
        this.n = new C1072130dtg<>();
    }
}
