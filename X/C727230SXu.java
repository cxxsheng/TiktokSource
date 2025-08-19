package X;

import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.widget.FilterBeautySeekBar;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;

/* renamed from: X.0SXu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C727230SXu implements ByteXGenericLifecycleObserver {
    public View a;
    public final FrameLayout b;
    public AppCompatActivity c;
    public C1367150lZW d;
    public C1FIH e;
    public final C0SY3 f;
    public FilterBeautySeekBar g;
    public FilterBean h;
    public final boolean i;
    public final EditReportModel j;
    public final EditContextModel k;
    public final List<C0SY4> l;

    /* renamed from: m, reason: collision with root package name */
    public final C0SY0 f2206m;
    public final C0SYB n;
    public final C0GX3 o;
    public final C727280SXz p;
    public final Boolean q;
    public final C0R74 r;
    public final InterfaceC1368210lbE s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy<InterfaceC1369000lcV> f2207t;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.a = null;
        ((ArrayList) this.l).clear();
        this.c = null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0SXz] */
    public C727230SXu(C727260SXx c727260SXx, InterfaceC1368210lbE interfaceC1368210lbE, Lazy lazy) {
        ArrayList arrayList = new ArrayList();
        this.l = arrayList;
        this.f2206m = new C0SY0(this);
        this.p = new C0GR3() { // from class: X.0SXz
            @Override // X.C0GR3
            public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                C727230SXu c727230SXu = this.a;
                if (i == 4) {
                    C1FIH c1fih = c727230SXu.e;
                    if (c1fih != null) {
                        c1fih.endTransition(new C696830REw());
                    }
                    C0GX3 c0gx3 = c727230SXu.o;
                    if (c0gx3 != null) {
                        c0gx3.LJJIJIIJIL(c727230SXu.p);
                        return true;
                    }
                    return true;
                }
                c727230SXu.getClass();
                return false;
            }
        };
        this.s = interfaceC1368210lbE;
        this.f2207t = lazy;
        this.c = c727260SXx.LIZ;
        this.b = c727260SXx.LIZIZ;
        this.n = c727260SXx.LJ;
        this.k = c727260SXx.LJFF;
        this.j = c727260SXx.LJI;
        C0SY4 c0sy4 = c727260SXx.LIZJ;
        if (c0sy4 != null) {
            arrayList.add(c0sy4);
        }
        this.o = c727260SXx.LIZLLL;
        this.f = new C0SY3();
        this.q = Boolean.FALSE;
        this.r = null;
        this.i = c727260SXx.LJII;
    }
}
