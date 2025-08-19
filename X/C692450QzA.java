package X;

import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QzA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C692450QzA extends LogicComponent<C0RHO> implements C0RHO, InterfaceC680210QfQ, InterfaceC681150Qgw {
    public static final /* synthetic */ KProperty<Object>[] x;
    public final AbstractC2274651Dts a;
    public final int b;
    public final ObjectContainer c;
    public final C692450QzA d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680370Qfg g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C682900Qjl f2049m;
    public final C431470GpC<Boolean> n;
    public final C694510R5y<String> o;
    public final C692300Qyv<Integer> p;
    public C692460QzB q;
    public boolean r;
    public Effect s;

    /* renamed from: t, reason: collision with root package name */
    public C0RVK f2050t;
    public final List<C692500QzF> u;
    public boolean v;
    public boolean w;

    @Override // X.C0RHO
    public final C431470GpC Eb() {
        return this.n;
    }

    @Override // X.C0RHO
    public final C694510R5y Hd() {
        return this.o;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.c;
    }

    public final InterfaceC692890Qzs A0() {
        return (InterfaceC692890Qzs) this.e.getValue(this, x[0]);
    }

    public final InterfaceC690730QwO B0() {
        return (InterfaceC690730QwO) this.j.getValue(this, x[5]);
    }

    public final int D0() {
        return getShortVideoContext().LIZLLL().size();
    }

    public final InterfaceC687510QrC E0() {
        return (InterfaceC687510QrC) this.l.getValue(this, x[7]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.h.getValue(this, x[3]);
    }

    public final InterfaceC697230RGk getStickerCoreApiComponent() {
        return (InterfaceC697230RGk) this.g.getValue(this, x[2]);
    }

    public final InterfaceC689590QuY x0() {
        return (InterfaceC689590QuY) this.k.getValue(this, x[6]);
    }

    @Override // X.C0RHO
    public final boolean x9() {
        if (this.s != null && getShortVideoContext().LJJIJIIJIL() && !C692510QzG.LIZ(getShortVideoContext())) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C692450QzA.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C692450QzA.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C692450QzA.class, "stickerCoreApiComponent", "getStickerCoreApiComponent()Lcom/bytedance/creativex/recorder/sticker/api/StickerCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C692450QzA.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C692450QzA.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C692450QzA.class, "recordControlProgressRootApi", "getRecordControlProgressRootApi()Lcom/ss/android/ugc/gamora/recorder/progress/root/RecordControlProgressRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C692450QzA.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C692450QzA.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C692450QzA.class, "speedApiComponent", "getSpeedApiComponent()Lcom/ss/android/ugc/gamora/recorder/speed/SpeedApiComponent;", 0);
        Reflection.property1(propertyReference1Impl9);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        C692300Qyv c692300QyvD11;
        C694510R5y c694510R5yR0;
        C694510R5y c694510R5yUh;
        super.onCreate();
        if (C692510QzG.LIZ(getShortVideoContext())) {
            InterfaceC697230RGk stickerCoreApiComponent = getStickerCoreApiComponent();
            if (stickerCoreApiComponent != null && (c694510R5yUh = stickerCoreApiComponent.uh()) != null) {
                c694510R5yUh.observe(this, new AObjectS286S0100000_16(this, 446));
                return;
            }
            return;
        }
        C692460QzB c692460QzB = new C692460QzB(this.c, this.p);
        this.q = c692460QzB;
        this.a.add(this.b, c692460QzB, "MultiSegmentStickerScene");
        if (this.c.LIZLLL(InterfaceC692890Qzs.class)) {
            whenReadyOrThrowInternal(this.c, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 875));
        }
        if (this.c.LIZLLL(InterfaceC697230RGk.class)) {
            whenReadyOrThrowInternal(this.c, InterfaceC697230RGk.class, new ALambdaS900S0100000_16(this, 876));
        }
        ((InterfaceC684500QmL) this.f.getValue(this, x[1])).RP().observe(this, new AObjectS286S0100000_16(this, 450));
        InterfaceC689590QuY interfaceC689590QuYX0 = x0();
        if (interfaceC689590QuYX0 != null && (c694510R5yR0 = interfaceC689590QuYX0.R0()) != null) {
            c694510R5yR0.observe(this, new AObjectS286S0100000_16(this, 451));
        }
        InterfaceC687510QrC interfaceC687510QrCE0 = E0();
        if (interfaceC687510QrCE0 == null || (c692300QyvD11 = interfaceC687510QrCE0.D11()) == null) {
            return;
        }
        c692300QyvD11.observe(this, new AObjectS286S0100000_16(this, 452));
    }

    @Override // X.C0RHO
    public final void r3(String splitShootTabName) {
        Intrinsics.checkNotNullParameter(splitShootTabName, "splitShootTabName");
        if (C692510QzG.LIZ(getShortVideoContext())) {
            return;
        }
        this.o.LJI(splitShootTabName);
    }

    public final void I0(int i) {
        ((C0R1H) this.i.getValue(this, x[4])).l0().getEffectController().LIZJ(i, D0() + 1, 0L, "multiSegment");
    }

    public final void s0(int i) {
        InterfaceC690730QwO interfaceC690730QwOB0 = B0();
        if (D0() <= 0) {
            i = 8;
        }
        interfaceC690730QwOB0.j6(i);
        if (D0() >= ((ArrayList) this.u).size()) {
            B0().Bh(true);
        } else {
            B0().Bh(false);
        }
    }

    public final void u0(boolean z) {
        if (this.r && x9() && z) {
            this.n.LJI(Boolean.TRUE);
            this.p.LJFF(0);
            InterfaceC685240QnX interfaceC685240QnX = (InterfaceC685240QnX) this.f2049m.getValue(this, x[8]);
            if (interfaceC685240QnX != null) {
                interfaceC685240QnX.Mo(false);
                return;
            }
            return;
        }
        this.n.LJI(Boolean.FALSE);
        this.p.LJFF(8);
    }

    public final long z0(int i) {
        long duration;
        List<C692500QzF> list = this.u;
        if (list != null && !list.isEmpty() && i < ((ArrayList) this.u).size()) {
            int i2 = i + 1;
            long j = 0;
            for (int i3 = 0; i3 < i2; i3++) {
                if (getShortVideoContext().LIZLLL().size() > i3) {
                    duration = getShortVideoContext().LIZLLL().get(i3).getDuration();
                } else {
                    duration = (long) (((C692500QzF) ((ArrayList) this.u).get(i3)).LIZ * 1000);
                }
                j += duration;
            }
            return j;
        }
        return getShortVideoContext().b.b;
    }

    public C692450QzA(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = R.id.voj;
        this.c = diContainer;
        this.d = this;
        this.e = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
        this.g = new C680370Qfg(diContainer);
        this.h = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.i = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC690730QwO.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.f2049m = new C682900Qjl(diContainer);
        this.n = new C431470GpC<>();
        new C694510R5y();
        this.o = new C694510R5y<>();
        this.p = new C692300Qyv<>(8);
        this.u = new ArrayList();
    }

    public static final void F0(final C0RVK c0rvk, final C692450QzA c692450QzA, final boolean z) {
        Activity activityLJ = C2274291DtI.LJ(c692450QzA);
        C1DRD c1drd = new C1DRD();
        c1drd.LIZ.LIZIZ = C2274291DtI.LJ(c692450QzA).getString(R.string.__res_0x7f11115a);
        c1drd.LIZ.LIZ = C2274291DtI.LJ(c692450QzA).getString(R.string.__res_0x7f118bb1);
        c1drd.LIZIZ(C2274291DtI.LJ(c692450QzA).getString(R.string.__res_0x7f111e69), new DialogInterface.OnClickListener() { // from class: X.0Qvj
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                c692450QzA.A0().uO(true, false);
                if (z) {
                    C692450QzA c692450QzA2 = c692450QzA;
                    c692450QzA2.f2050t = c0rvk;
                    InterfaceC697230RGk stickerCoreApiComponent = c692450QzA2.getStickerCoreApiComponent();
                    if (stickerCoreApiComponent != null) {
                        C700060RRh.LJIIIZ(stickerCoreApiComponent, c0rvk);
                        return;
                    }
                    return;
                }
                InterfaceC697230RGk stickerCoreApiComponent2 = c692450QzA.getStickerCoreApiComponent();
                if (stickerCoreApiComponent2 == null) {
                    return;
                }
                C700060RRh.LJIIIIZZ(stickerCoreApiComponent2, null);
            }
        });
        c1drd.LIZ(C2274291DtI.LJ(c692450QzA).getString(R.string.__res_0x7f111e68), new DialogInterface.OnClickListener() { // from class: X.0QzH
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
            }
        });
        C2260271DSc c2260271DSc = c1drd.LIZ;
        c2260271DSc.LJIILL = false;
        c2260271DSc.LJIILLIIL = false;
        CreativeStyleDialogFactory.LIZ(activityLJ, 1407, c1drd).show();
    }

    public static void t0(C692450QzA c692450QzA, boolean z, boolean z2, int i) {
        C692460QzB c692460QzB;
        C692470QzC c692470QzC;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        Iterator it = ((ArrayList) c692450QzA.u).iterator();
        int i2 = 0;
        while (true) {
            c692460QzB = null;
            c692470QzC = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C692500QzF c692500QzF = (C692500QzF) next;
            if (i2 < c692450QzA.D0()) {
                c692500QzF.LIZIZ = 2;
            } else if (i2 > c692450QzA.D0()) {
                c692500QzF.LIZIZ = 0;
                c692500QzF.LIZJ = null;
            } else {
                c692500QzF.LIZIZ = 1;
                c692500QzF.LIZJ = null;
            }
            i2 = i3;
        }
        if (z) {
            if (!((ArrayList) c692450QzA.u).isEmpty()) {
                C692460QzB c692460QzB2 = c692450QzA.q;
                if (c692460QzB2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("multiSegmentPropScene");
                    c692460QzB2 = null;
                }
                List<C692500QzF> models = c692450QzA.u;
                c692460QzB2.getClass();
                Intrinsics.checkNotNullParameter(models, "models");
                C692470QzC c692470QzC2 = c692460QzB2.c;
                if (c692470QzC2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    c692470QzC2 = null;
                }
                c692470QzC2.getClass();
                c692470QzC2.a = models;
                C692470QzC c692470QzC3 = c692460QzB2.c;
                if (c692470QzC3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    c692470QzC = c692470QzC3;
                }
                c692470QzC.notifyDataSetChanged();
                return;
            }
            return;
        }
        C692460QzB c692460QzB3 = c692450QzA.q;
        if (c692460QzB3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiSegmentPropScene");
        } else {
            c692460QzB = c692460QzB3;
        }
        c692460QzB.LLJJIJIL(c692450QzA.D0(), z2);
    }
}
