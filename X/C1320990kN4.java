package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0kN4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320990kN4 extends QViewModel {
    public final MutableLiveData<List<Aweme>> a;
    public final MutableLiveData<Boolean> b;
    public final MutableLiveData<TeenAlbumInfo> c;
    public final MutableLiveData d;
    public final MutableLiveData e;
    public final MutableLiveData f;
    public C1320980kN3<Aweme, Integer> g;

    public final List<Aweme> Yk1() {
        C1320980kN3<Aweme, Integer> c1320980kN3 = this.g;
        if (c1320980kN3 != null) {
            return c1320980kN3.LJII;
        }
        return null;
    }

    public final boolean Zk1() {
        if (this.g != null) {
            return !((ArrayList) r0.LJIIIZ).isEmpty();
        }
        return false;
    }

    public C1320990kN4() {
        MutableLiveData<List<Aweme>> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.b = new MutableLiveData<>();
        MutableLiveData<TeenAlbumInfo> mutableLiveData3 = new MutableLiveData<>();
        this.c = mutableLiveData3;
        this.d = mutableLiveData3;
        this.e = mutableLiveData;
        this.f = mutableLiveData2;
    }

    public final void al1(C1320950kN0 c1320950kN0) {
        C1320980kN3<Aweme, Integer> c1320980kN3 = this.g;
        if (c1320980kN3 != null && c1320980kN3.LJI) {
            synchronized (c1320980kN3.LJIIJJI) {
                boolean z = !((ArrayList) c1320980kN3.LJIIJJI).isEmpty();
                if (!((ArrayList) c1320980kN3.LJIIJJI).contains(c1320950kN0)) {
                    ((ArrayList) c1320980kN3.LJIIJJI).add(c1320950kN0);
                }
                if (!z) {
                    c1320980kN3.LIZIZ();
                }
            }
        }
    }

    public final boolean bl1(C1321080kND<Aweme, Integer> c1321080kND) {
        C1320980kN3<Aweme, Integer> c1320980kN3 = this.g;
        if (c1320980kN3 == null) {
            return false;
        }
        if (!c1320980kN3.LJFF) {
            return true;
        }
        synchronized (c1320980kN3.LJIIIZ) {
            boolean z = !((ArrayList) c1320980kN3.LJIIIZ).isEmpty();
            if (!((ArrayList) c1320980kN3.LJIIIZ).contains(c1321080kND)) {
                ((ArrayList) c1320980kN3.LJIIIZ).add(c1321080kND);
            }
            if (!z) {
                c1320980kN3.LIZJ();
            }
        }
        return true;
    }
}
