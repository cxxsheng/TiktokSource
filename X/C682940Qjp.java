package X;

import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qjp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682940Qjp extends LogicComponent<InterfaceC688380Qsb> implements InterfaceC688380Qsb, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C682940Qjp h;
    public final C692300Qyv<Integer> i;
    public final C694510R5y<Unit> j;
    public final C694510R5y<Unit> k;
    public final C692300Qyv<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public final C694510R5y<Unit> f2039m;
    public final C692920Qzv n;

    @Override // X.InterfaceC688380Qsb
    public final void Kf0(boolean z) {
    }

    @Override // X.InterfaceC688380Qsb
    public final void sM(int i) {
    }

    @Override // X.InterfaceC688380Qsb
    public final void td0(int i) {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC688380Qsb
    public final void Cg1() {
        this.k.LJI(Unit.INSTANCE);
    }

    @Override // X.InterfaceC688380Qsb
    public final C705340Rer<Unit> Hf() {
        return this.n.f;
    }

    @Override // X.InterfaceC688380Qsb
    public final void be() {
        this.f2039m.LJI(Unit.INSTANCE);
    }

    @Override // X.InterfaceC688380Qsb
    public final List<InterfaceC682130QiW> m00() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC688380Qsb
    public final void q41() {
        this.j.LJI(Unit.INSTANCE);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.e.getValue(this, o[2]);
    }

    public final InterfaceC692890Qzs s0() {
        return (InterfaceC692890Qzs) this.d.getValue(this, o[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C682940Qjp.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C682940Qjp.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C682940Qjp.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C682940Qjp.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C682940Qjp.class, "mediaImportComponent", "getMediaImportComponent()Lcom/ss/android/ugc/aweme/ecommerce/album/component/ECommerceMediaImportApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        C692300Qyv c692300QyvBU0;
        super.onCreate();
        this.a.add(R.id.von, this.n, "RecordDockBarScene");
        s0().DS0().LIZJ(this, new AObjectS286S0100000_16(this, 875));
        C680150QfK c680150QfK = this.c;
        KProperty<?>[] kPropertyArr = o;
        ((InterfaceC684500QmL) c680150QfK.getValue(this, kPropertyArr[0])).RP().observe(this, new AObjectS286S0100000_16(this, 876));
        s0().yj1().observe(this, new AObjectS286S0100000_16(this, 877));
        s0().ff1().observe(this, new AObjectS286S0100000_16(this, 878));
        InterfaceC682950Qjq interfaceC682950Qjq = (InterfaceC682950Qjq) this.g.getValue(this, kPropertyArr[4]);
        if (interfaceC682950Qjq != null && (c692300QyvBU0 = interfaceC682950Qjq.BU0()) != null) {
            c692300QyvBU0.observe(this, new AObjectS286S0100000_16(this, 879));
        }
    }

    @Override // X.InterfaceC688380Qsb
    public final void Ds0(InterfaceC682130QiW interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
    }

    @Override // X.InterfaceC688380Qsb
    public final void Ty0(int i) {
        this.i.LJFF(Integer.valueOf(i));
    }

    public final void t0(int i) {
        this.l.LJFF(Integer.valueOf(i));
    }

    public C682940Qjp(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.c = c680150QfKLIZ;
        this.d = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.e = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC682950Qjq.class);
        this.h = this;
        this.i = new C692300Qyv<>(8);
        this.j = new C694510R5y<>();
        this.k = new C694510R5y<>();
        C692300Qyv<Integer> c692300Qyv = new C692300Qyv<>(8);
        this.l = c692300Qyv;
        C694510R5y<Unit> c694510R5y = new C694510R5y<>();
        this.f2039m = c694510R5y;
        this.n = new C692920Qzv(diContainer, c692300Qyv, c694510R5y, ((InterfaceC684500QmL) c680150QfKLIZ.getValue(this, o[0])).rw());
    }
}
