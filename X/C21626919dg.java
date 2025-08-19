package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.api.data.StateSensitiveLock;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.19dg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21626919dg extends ViewModel {
    public static final /* synthetic */ int w = 0;
    public boolean a;
    public final C1021910cag b = new C1021910cag();
    public final StateSensitiveLock c = new StateSensitiveLock();
    public String d;
    public Aweme e;
    public final C979203lT<String> f;
    public final MutableLiveData<String> g;
    public String h;
    public Aweme i;
    public boolean j;
    public String k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Integer> f4534m;
    public final MutableLiveData<Object> n;
    public boolean o;
    public final MutableLiveData<Boolean> p;
    public final NextLiveData<List<C858740Xfh>> q;
    public final MutableLiveData<Boolean> r;
    public final MutableLiveData<Integer> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Boolean> f4535t;
    public final MutableLiveData<Boolean> u;
    public final MutableLiveData<Boolean> v;

    @JvmStatic
    public static final C21626919dg Yk1(FragmentActivity fragmentActivity) {
        return C0M4G.LIZ(fragmentActivity);
    }

    public final String getEventType() {
        return this.f.b;
    }

    public C21626919dg() {
        C979203lT<String> c979203lT = new C979203lT<>();
        c979203lT.b = "homepage_hot";
        this.f = c979203lT;
        this.g = new MutableLiveData<>();
        this.l = -1;
        this.f4534m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
        this.p = new MutableLiveData<>();
        this.q = new NextLiveData<>();
        new MutableLiveData<Boolean>() { // from class: X.0ZTm
            {
                Boolean bool = Boolean.TRUE;
            }

            @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
            public final void setValue(Object obj) {
                super.setValue(obj);
            }
        };
        this.r = new MutableLiveData<>(Boolean.TRUE);
        this.s = new MutableLiveData<>(0);
        new MutableLiveData(0);
        Boolean bool = Boolean.FALSE;
        this.f4535t = new MutableLiveData<>(bool);
        this.u = new MutableLiveData<>(bool);
        this.v = new MutableLiveData<>();
    }

    public final void Zk1(String str) {
        this.f.setValue(str);
    }
}
