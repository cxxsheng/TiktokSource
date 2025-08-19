package X;

import android.view.MotionEvent;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector.TouchSide;
import com.ss.android.ugc.aweme.o.oplayer.modules.physical.OPhysicalArea;
import kotlin.Pair;
import kotlin.Unit;

/* renamed from: X.093s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23529093s extends QViewModel {
    public final QArchLiveData<C09F6> a = new QArchLiveData<>();
    public final QArchLiveData<Boolean> b = new QArchLiveData<>();
    public final QArchLiveData<Boolean> c = new QArchLiveData<>();
    public final QArchLiveData<Pair<Float, Float>> d = new QArchLiveData<>();
    public final QArchLiveData<Float> e = new QArchLiveData<>();
    public final QArchLiveData<Float> f = new QArchLiveData<>();
    public final QArchLiveData<Float> g = new QArchLiveData<>();
    public final QArchLiveData<Unit> h = new QArchLiveData<>();
    public final QArchLiveData<Unit> i = new QArchLiveData<>();
    public final QArchLiveData<MotionEvent> j = new QArchLiveData<>();
    public final QArchLiveData<Pair<MotionEvent, TouchSide>> k = new QArchLiveData<>();
    public final QArchLiveData<MotionEvent> l = new QArchLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final QArchLiveData<MotionEvent> f1309m = new QArchLiveData<>();
    public final QArchLiveData<Boolean> n = new QArchLiveData<>();
    public final QArchLiveData<Boolean> o = new QArchLiveData<>();
    public final QArchLiveData<Float> p = new QArchLiveData<>();
    public final QArchLiveData<C2330908y0> q;
    public final QArchLiveData<C23528093r> r;
    public final QArchLiveData<OPhysicalArea> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Boolean> f1310t;
    public final MutableLiveData<C2336108yq> u;
    public final QArchLiveData<C2331008y1> v;
    public final MutableLiveData<C281550Aty> w;

    public C23529093s() {
        new QArchLiveData();
        this.q = new QArchLiveData<>();
        this.r = new QArchLiveData<>();
        this.s = new QArchLiveData<>();
        this.f1310t = new MutableLiveData<>();
        this.u = new MutableLiveData<>();
        this.v = new QArchLiveData<>();
        this.w = new MutableLiveData<>();
    }
}
