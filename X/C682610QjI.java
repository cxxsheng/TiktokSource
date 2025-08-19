package X;

import Y.AObjectS286S0100000_16;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import com.bytedance.als.DistinctMutableLiveState;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.ui.InterceptFrameLayout;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QjI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682610QjI extends LogicComponent<InterfaceC684500QmL> implements InterfaceC684500QmL, InterfaceC680210QfQ, C0GR4, C0GR3 {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final C692300Qyv<C682580QjF> d;
    public final C694510R5y<Boolean> e;
    public final DistinctMutableLiveState f;
    public final DistinctMutableLiveState g;
    public final C694510R5y<Unit> h;
    public final C692300Qyv<Boolean> i;
    public final C694510R5y<Triple<Integer, Integer, Intent>> j;
    public final C694510R5y<Unit> k;
    public final InterfaceC687550QrG l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f2036m;
    public final C682620QjJ n;
    public final C680220QfR o;
    public boolean p;
    public InterceptFrameLayout q;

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
        return this.e;
    }

    @Override // X.InterfaceC684500QmL
    public final C692300Qyv G40() {
        return this.i;
    }

    @Override // X.InterfaceC684500QmL
    public final C694510R5y J40() {
        return this.h;
    }

    @Override // X.InterfaceC684500QmL
    public final C694510R5y Ky0() {
        return this.k;
    }

    @Override // X.InterfaceC684500QmL
    public final C694510R5y LU() {
        return this.j;
    }

    @Override // X.InterfaceC684500QmL
    public final C692300Qyv RP() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC684500QmL
    public final boolean pC() {
        return this.p;
    }

    @Override // X.InterfaceC684500QmL
    public final C689040Qtf rw() {
        return this.f;
    }

    @Override // X.InterfaceC684500QmL
    public final DistinctMutableLiveState yH() {
        return this.g;
    }

    @Override // X.InterfaceC684500QmL
    public final void he() {
        this.k.LJI(Unit.INSTANCE);
    }

    @Override // X.InterfaceC684500QmL
    public final void MR0() {
        this.h.LJI(Unit.INSTANCE);
        this.i.LJFF(Boolean.TRUE);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        C0GX3 c0gx3;
        super.onDestroy();
        ComponentCallbacks2 componentCallbacks2RequireActivity = this.a.requireActivity();
        if ((componentCallbacks2RequireActivity instanceof C0GX3) && (c0gx3 = (C0GX3) componentCallbacks2RequireActivity) != null) {
            c0gx3.X(this);
            c0gx3.LJJIJIIJIL(this);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C682610QjI.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C682610QjI.class, "planCUIApiComponent", "getPlanCUIApiComponent()Lcom/ss/android/ugc/aweme/poi/content/component/PoiRecordUIRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C682610QjI.class, "exitApiComponent", "getExitApiComponent()Lcom/ss/android/ugc/gamora/recorder/exit/ExitApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C0GX3 c0gx3;
        super.onCreate();
        this.q = (InterceptFrameLayout) this.a.findViewById(this.c);
        C680150QfK c680150QfK = this.f2036m;
        KProperty<?>[] kPropertyArr = r;
        ((InterfaceC692890Qzs) c680150QfK.getValue(this, kPropertyArr[0])).yj1().observe(this, new AObjectS286S0100000_16(this, 126));
        ((InterfaceC692890Qzs) this.f2036m.getValue(this, kPropertyArr[0])).XG().observe(this, new AObjectS286S0100000_16(this, NitaOptAB.OPEN_ALL));
        this.l.Eb1().observe(this, new AObjectS286S0100000_16(this, 128));
        ComponentCallbacks2 activity = this.a.getActivity();
        if ((activity instanceof C0GX3) && (c0gx3 = (C0GX3) activity) != null) {
            c0gx3.LLIIZ(this);
            c0gx3.LJJLIL(this);
        }
    }

    @Override // X.InterfaceC684500QmL
    public final void v70(boolean z) {
        this.p = z;
    }

    @Override // X.InterfaceC684500QmL
    public final Drawable Iw0(Drawable drawable) {
        InterceptFrameLayout interceptFrameLayout = this.q;
        if (interceptFrameLayout == null) {
            return null;
        }
        Drawable background = interceptFrameLayout.getBackground();
        interceptFrameLayout.setBackground(drawable);
        return background;
    }

    @Override // X.InterfaceC684500QmL
    public final void Yj0(boolean z) {
        VT0(z, false, true);
        this.e.LJI(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC684500QmL
    public final void jw0(boolean z) {
        this.g.LJFF(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC684500QmL
    public final void sh1(Pair<Boolean, Boolean> pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        this.f.LJFF(pair);
    }

    @Override // X.C0GR3
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        InterfaceC683350QkU interfaceC683350QkU;
        if (i != 4) {
            return false;
        }
        C682620QjJ c682620QjJ = this.n;
        KProperty<Object>[] kPropertyArr = r;
        InterfaceC682590QjG interfaceC682590QjG = (InterfaceC682590QjG) c682620QjJ.getValue(this, kPropertyArr[1]);
        if ((interfaceC682590QjG == null || !interfaceC682590QjG.onBackPressed()) && (interfaceC683350QkU = (InterfaceC683350QkU) this.o.getValue(this, kPropertyArr[2])) != null) {
            interfaceC683350QkU.U20(System.currentTimeMillis(), null, true, false);
        }
        return true;
    }

    public C682610QjI(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.vo4;
        this.d = new C692300Qyv<>(new C682580QjF());
        this.e = new C694510R5y<>();
        Boolean bool = Boolean.FALSE;
        this.f = new DistinctMutableLiveState(TuplesKt.to(bool, bool));
        this.g = new DistinctMutableLiveState(bool);
        this.h = new C694510R5y<>();
        this.i = new C692300Qyv<>(bool);
        this.j = new C694510R5y<>();
        this.k = new C694510R5y<>();
        this.l = (InterfaceC687550QrG) diContainer.LJII(null, InterfaceC687550QrG.class);
        this.f2036m = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.n = new C682620QjJ(diContainer);
        this.o = new C680220QfR(diContainer);
    }

    @Override // X.InterfaceC684500QmL
    public final void VT0(boolean z, boolean z2, boolean z3) {
        this.d.LJFF(new C682580QjF(z, z2, z3));
    }

    @Override // X.C0GR4
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        this.j.LJI(new Triple<>(Integer.valueOf(i), Integer.valueOf(i2), intent));
        return false;
    }
}
