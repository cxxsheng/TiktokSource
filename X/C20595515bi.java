package X;

import android.content.Context;
import android.os.Message;
import android.view.View;
import androidx.core.util.Pair;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.livecommerce.broadcast.bindcoupon.ui.ECBindCouponFragment;
import com.bytedance.android.livesdk.livecommerce.room.controller.CoreRequests;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.15bi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20595515bi extends C20596815bv implements InterfaceC20594415bX, C0ISV, InterfaceC20597715c4 {
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public long F;
    public boolean G;
    public int H;

    /* renamed from: J, reason: collision with root package name */
    public WeakReference<Context> f4195J;
    public C20594815bb K;
    public MutableLiveData<Void> j;
    public MutableLiveData<Pair<Integer, Integer>> k;
    public MutableLiveData<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public MutableLiveData<C562240Lud> f4196m;
    public MutableLiveData<Void> n;
    public MutableLiveData<Void> o;
    public MutableLiveData<String> p;
    public MutableLiveData<Void> q;
    public MutableLiveData<View> r;
    public MutableLiveData<C20597215bz> s;
    public InterfaceC1902420zUr<C20597215bz> u;
    public InterfaceC1902420zUr<C20597315c0> v;
    public String w;
    public String x;
    public String y;

    /* renamed from: t, reason: collision with root package name */
    public final C20596715bu f4197t = C560440Lrj.LIZ;
    public final C20597815c5 z = new C20597815c5();
    public String I = "";

    public final MutableLiveData<Void> Zk1() {
        if (this.j == null) {
            this.j = new MutableLiveData<>();
        }
        return this.j;
    }

    public final MutableLiveData<Void> al1() {
        if (this.n == null) {
            this.n = new MutableLiveData<>();
        }
        return this.n;
    }

    public final MutableLiveData<Void> bl1() {
        if (this.o == null) {
            this.o = new MutableLiveData<>();
        }
        return this.o;
    }

    public final void cl1() {
        this.A = null;
        C20596715bu c20596715bu = this.f4197t;
        C562240Lud c562240Lud = c20596715bu.LIZLLL;
        if (c562240Lud != null) {
            c562240Lud.LJIIL = 1;
            c20596715bu.LIZLLL = null;
        }
        bl1().postValue(null);
        Zk1().postValue(null);
    }

    public final void LJLIL() {
        if (this.e == null) {
            this.e = new MutableLiveData<>();
        }
        this.e.postValue(null);
        CoreRequests.LJ(this.x, this.y, this.I, 0, new C20595715bk(this));
    }

    @Override // X.InterfaceC20597715c4
    public final void Gf(C08NX c08nx) {
        if (this.r == null) {
            this.r = new MutableLiveData<>();
        }
        this.r.postValue(c08nx);
    }

    @Override // X.C0ISV
    public final void handleMsg(Message message) {
        if (message != null) {
            int i = message.what;
            if (i != 1 && i != 2) {
                return;
            }
            if (this.q == null) {
                this.q = new MutableLiveData<>();
            }
            this.q.postValue(null);
        }
    }

    @Override // X.InterfaceC20594415bX
    public final void Ma1(List<C562240Lud> list) {
        if (list != null && !((ArrayList) list).isEmpty()) {
            LJLIL();
            if (this.l == null) {
                this.l = new MutableLiveData<>();
            }
            this.l.postValue(0);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.15bb] */
    public final void Yk1(FragmentManager fragmentManager) {
        if (this.K == null) {
            this.K = new Object() { // from class: X.15bb
            };
        }
        C20594815bb c20594815bb = this.K;
        String str = this.x;
        String str2 = this.C;
        String str3 = this.B;
        String str4 = this.y;
        c20594815bb.getClass();
        if (fragmentManager != null) {
            ECBindCouponFragment eCBindCouponFragmentNewInstance = ECBindCouponFragment.newInstance(str, str2, str3, str4);
            eCBindCouponFragmentNewInstance.registerCouponObserver(this);
            eCBindCouponFragmentNewInstance.show(fragmentManager, "bind_coupon_fragment");
        }
    }

    @Override // X.InterfaceC20597715c4
    public final void O9(C562240Lud c562240Lud) {
        if (this.A != null) {
            return;
        }
        C20596715bu c20596715bu = this.f4197t;
        if (c20596715bu != null && c562240Lud.LJIIL == 0 && !c20596715bu.LJ) {
            if (this.D != null) {
                if (this.a == null) {
                    this.a = new MutableLiveData<>();
                }
                this.a.postValue(this.D);
                return;
            } else {
                if (this.b == null) {
                    this.b = new MutableLiveData<>();
                }
                this.b.postValue(Integer.valueOf(R.string.__res_0x7f112748));
                return;
            }
        }
        this.A = c562240Lud.LJIIJ;
        if (this.f4196m == null) {
            this.f4196m = new MutableLiveData<>();
        }
        this.f4196m.postValue(c562240Lud);
    }
}
