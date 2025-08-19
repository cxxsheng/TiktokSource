package X;

import Y.AObjectS286S0100000_16;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QjM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682650QjM extends LogicComponent<InterfaceC684500QmL> implements InterfaceC684500QmL, InterfaceC680210QfQ, C0GR4 {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C692300Qyv<C682580QjF> c;
    public final DistinctMutableLiveState d;
    public final DistinctMutableLiveState e;
    public final C694510R5y<Unit> f;
    public final C692300Qyv<Boolean> g;
    public final C694510R5y<Unit> h;
    public final C694510R5y<Triple<Integer, Integer, Intent>> i;
    public final C694510R5y<Boolean> j;
    public boolean k;
    public final InterfaceC687550QrG l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f2038m;

    @Override // X.InterfaceC684500QmL
    public final Drawable Iw0(Drawable drawable) {
        return null;
    }

    @Override // X.InterfaceC684500QmL
    public final boolean PE0() {
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC684500QmL
    public final C694510R5y Dj1() {
        return this.j;
    }

    @Override // X.InterfaceC684500QmL
    public final C692300Qyv G40() {
        return this.g;
    }

    @Override // X.InterfaceC684500QmL
    public final C694510R5y J40() {
        return this.f;
    }

    @Override // X.InterfaceC684500QmL
    public final C694510R5y Ky0() {
        return this.h;
    }

    @Override // X.InterfaceC684500QmL
    public final C694510R5y LU() {
        return this.i;
    }

    @Override // X.InterfaceC684500QmL
    public final C692300Qyv RP() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC684500QmL
    public final boolean pC() {
        return this.k;
    }

    @Override // X.InterfaceC684500QmL
    public final C689040Qtf rw() {
        return this.d;
    }

    @Override // X.InterfaceC684500QmL
    public final DistinctMutableLiveState yH() {
        return this.e;
    }

    @Override // X.InterfaceC684500QmL
    public final void he() {
        this.h.LJI(Unit.INSTANCE);
    }

    @Override // X.InterfaceC684500QmL
    public final void MR0() {
        this.f.LJI(Unit.INSTANCE);
        this.g.LJFF(Boolean.TRUE);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C682650QjM.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl);
        n = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        C0GX3 c0gx3;
        super.onDestroy();
        ComponentCallbacks2 componentCallbacks2RequireActivity = this.a.requireActivity();
        if ((componentCallbacks2RequireActivity instanceof C0GX3) && (c0gx3 = (C0GX3) componentCallbacks2RequireActivity) != null) {
            c0gx3.X(this);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C0GX3 c0gx3;
        super.onCreate();
        C680150QfK c680150QfK = this.f2038m;
        KProperty<?>[] kPropertyArr = n;
        ((InterfaceC692890Qzs) c680150QfK.getValue(this, kPropertyArr[0])).yj1().observe(this, new AObjectS286S0100000_16(this, 886));
        ((InterfaceC692890Qzs) this.f2038m.getValue(this, kPropertyArr[0])).XG().observe(this, new AObjectS286S0100000_16(this, 887));
        this.l.Eb1().observe(this, new AObjectS286S0100000_16(this, 888));
        ComponentCallbacks2 activity = this.a.getActivity();
        if ((activity instanceof C0GX3) && (c0gx3 = (C0GX3) activity) != null) {
            c0gx3.LLIIZ(this);
        }
    }

    @Override // X.InterfaceC684500QmL
    public final void v70(boolean z) {
        this.k = z;
    }

    @Override // X.InterfaceC684500QmL
    public final void Yj0(boolean z) {
        VT0(z, false, true);
        this.j.LJI(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC684500QmL
    public final void jw0(boolean z) {
        this.e.LJFF(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC684500QmL
    public final void sh1(Pair<Boolean, Boolean> pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        this.d.LJFF(pair);
    }

    public C682650QjM(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = new C692300Qyv<>(new C682580QjF());
        Boolean bool = Boolean.FALSE;
        this.d = new DistinctMutableLiveState(TuplesKt.to(bool, bool));
        this.e = new DistinctMutableLiveState(bool);
        this.f = new C694510R5y<>();
        this.g = new C692300Qyv<>(bool);
        this.h = new C694510R5y<>();
        this.i = new C694510R5y<>();
        this.j = new C694510R5y<>();
        this.l = (InterfaceC687550QrG) diContainer.LJII(null, InterfaceC687550QrG.class);
        this.f2038m = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
    }

    @Override // X.InterfaceC684500QmL
    public final void VT0(boolean z, boolean z2, boolean z3) {
        this.c.LJFF(new C682580QjF(z, z2, z3));
    }

    @Override // X.C0GR4
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        this.i.LJI(new Triple<>(Integer.valueOf(i), Integer.valueOf(i2), intent));
        return false;
    }
}
