package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.Unit;

/* renamed from: X.0lFD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354560lFD extends ViewModel {
    public static final /* synthetic */ int f = 0;
    public final MutableLiveData<Boolean> a;
    public final MutableLiveData<Boolean> b;
    public final MutableLiveData<Boolean> c;
    public final NextLiveData<Unit> d;
    public final MutableLiveData<Boolean> e;

    public C1354560lFD() {
        Boolean bool = Boolean.FALSE;
        this.a = new MutableLiveData<>(bool);
        this.b = new MutableLiveData<>(bool);
        this.c = new MutableLiveData<>();
        this.d = new NextLiveData<>();
        this.e = new MutableLiveData<>();
    }
}
