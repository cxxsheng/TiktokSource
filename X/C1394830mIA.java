package X;

import Y.AObjectS287S0100000_17;
import android.content.res.Resources;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.ToolbarSceneV3;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.gamora.recorder.toolbar.optimize.OptimizedRecordToolbarLocalPosition;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0mIA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1394830mIA extends UIStateComponent<C0UCM, C696420RDh, C1394840mIB> implements InterfaceC680210QfQ, C0UCM, InterfaceC762870TpS, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] E;
    public final Map<C0RDW, MutableLiveData<Float>> A;
    public final Map<C0RDW, MutableLiveData<Integer>> B;
    public final String C;
    public final C679470QeE D;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final C0RE3 d;
    public final int e;
    public final boolean f;
    public final Function0<C696420RDh> g;
    public final Function0<C1394840mIB> h;
    public final Lazy i;
    public final C680150QfK j;
    public final C680150QfK k;
    public C0UCH l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC731390Sfm f3308m;
    public EditSlideSlipBottomStickerApi n;
    public C0U8H o;
    public C0UD0 p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData f3309t;
    public final MutableLiveData u;
    public final MutableLiveData v;
    public final MutableLiveData w;
    public final Map<C0RDW, MutableLiveData<Boolean>> x;
    public final Map<C0RDW, MutableLiveData<Boolean>> y;
    public final Map<C0RDW, MutableLiveData<Float>> z;

    @Override // X.C0UCM
    public final void vR0(SmartImageView view, AbsToolbarItemConfiguration config, List configs) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(configs, "configs");
    }

    @Override // X.C0UCM
    public final MutableLiveData K40() {
        return this.f3309t;
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.D;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C696420RDh> getDefaultStates() {
        return this.g;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.C;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.C0UCM
    public final int getPageType() {
        return this.e;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1394840mIB> getSceneActions() {
        return this.h;
    }

    @Override // X.C0UCM
    public final MutableLiveData gq0() {
        return this.v;
    }

    @Override // X.C0UCM
    public final LiveData<Boolean> no() {
        return this.u;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.r.getValue(this, E[3]);
    }

    @Override // X.C0UCM
    public final boolean hasMore() {
        return Intrinsics.areEqual(this.d.LIZ.getValue(), Boolean.TRUE);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        if (this.f) {
            return;
        }
        A0(true);
    }

    public final InfiniWindowsPreviewApi u0() {
        return (InfiniWindowsPreviewApi) this.j.getValue(this, E[0]);
    }

    @Override // X.C0UCM
    public final boolean u6() {
        return this.d.LJIILL.invoke().booleanValue();
    }

    public final AbstractC1394950mIM x0() {
        return (AbstractC1394950mIM) this.i.getValue();
    }

    public final void B0() {
        if (!this.b.isAdded(x0())) {
            return;
        }
        this.b.hide(x0());
        x0().LLJJIJIIJIL(5);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C2268221DjV.LIZ().getAccountService().unregisterLoginOrLogoutListener((C729630Scw) this.s.getValue());
    }

    public final void D0() throws Resources.NotFoundException {
        if (!this.b.isAdded(x0())) {
            this.b.add(this.c, x0(), "ToolbarSceneV3");
        } else {
            if (this.b.isShowing(x0())) {
                return;
            }
            this.b.show(x0());
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1394830mIA.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1394830mIA.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1394830mIA.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C1394830mIA.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        E = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0UCM
    public final int Pj1() {
        List<C1395010mIS> listLJIIIIZZ;
        InterfaceC1394960mIN interfaceC1394960mIN = this.d.LJFF.LIZ;
        int i = 0;
        if (interfaceC1394960mIN != null && (listLJIIIIZZ = interfaceC1394960mIN.LJIIIIZZ()) != null && (!(listLJIIIIZZ instanceof Collection) || !listLJIIIIZZ.isEmpty())) {
            Iterator<T> it = listLJIIIIZZ.iterator();
            i = 0;
            while (it.hasNext()) {
                Float f = (Float) in0(((C1395010mIS) it.next()).a).getValue();
                if (f != null && f.floatValue() > 0.0f && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        boolean zIsLogin;
        boolean z;
        InterfaceC497690JWy accountService;
        super.onCreate();
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        new C420420GTt(zIsLogin);
        if (!zIsLogin) {
            u0().Yh().observe(this, new AObjectS287S0100000_17(this, 153));
        }
        CreationData creationData = getCreationData();
        if (creationData != null && CreationReviewerExtKt.LJIJJLI(creationData)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            z0();
            if (this.f) {
                A0(false);
                InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.q.getValue(this, E[2]);
                if (interfaceC767530Twy != null) {
                    interfaceC767530Twy.SE0(new C1373490ljk(this, this, true));
                    return;
                }
                return;
            }
            return;
        }
        if (!this.f) {
            return;
        }
        z0();
        A0(false);
        InterfaceC767530Twy interfaceC767530Twy2 = (InterfaceC767530Twy) this.q.getValue(this, E[2]);
        if (interfaceC767530Twy2 == null) {
            return;
        }
        interfaceC767530Twy2.SE0(new C1373490ljk(this, this, true));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z0() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1394830mIA.z0():void");
    }

    @Override // X.C0UCM
    public final C0RDW B4(int i) {
        return this.d.LJIIIIZZ.B4(i);
    }

    @Override // X.C0UCM
    public final MutableLiveData Bf1(C0RDW position) {
        Intrinsics.checkNotNullParameter(position, "position");
        return t0(this.x, position, null);
    }

    @Override // X.C0UCM
    public final MutableLiveData SK0(OptimizeEditToolbarLocalPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        return t0(this.B, position, null);
    }

    @Override // X.C0UCM
    public final MutableLiveData bd1(C0RDW position) {
        Intrinsics.checkNotNullParameter(position, "position");
        return t0(this.y, position, null);
    }

    @Override // X.C0UCM
    public final void vx0(boolean z) throws Resources.NotFoundException {
        if (z) {
            D0();
        } else {
            B0();
        }
    }

    @Override // X.C0UCM
    public final MutableLiveData in0(C0RDW position) {
        Intrinsics.checkNotNullParameter(position, "position");
        return t0(this.z, position, Float.valueOf(0.0f));
    }

    @Override // X.C0UCM
    public final void of1(OptimizedRecordToolbarLocalPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        Map<C0RDW, MutableLiveData<Float>> map = this.A;
        Float fValueOf = Float.valueOf(1.0f);
        t0(map, position, fValueOf).setValue(fValueOf);
    }

    @Override // X.C0UCM
    public final MutableLiveData x00(C0RDW position) {
        Intrinsics.checkNotNullParameter(position, "position");
        return t0(this.A, position, Float.valueOf(1.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0UCM
    public final boolean p50(C0RDW position) {
        int iLJIIIZ;
        Integer num;
        Intrinsics.checkNotNullParameter(position, "position");
        if (!Intrinsics.areEqual(this.f3309t.getValue(), Boolean.TRUE)) {
            InterfaceC1394960mIN interfaceC1394960mIN = this.d.LJFF.LIZ;
            if (interfaceC1394960mIN != null) {
                iLJIIIZ = interfaceC1394960mIN.LJIIIZ(position);
            } else {
                iLJIIIZ = -1;
            }
            if (iLJIIIZ < 0 || (num = (Integer) this.w.getValue()) == null || iLJIIIZ >= num.intValue()) {
                return false;
            }
        }
        return true;
    }

    public final void A0(boolean z) {
        List<AbsToolbarItemConfiguration> allConfigs;
        InterfaceC1394960mIN interfaceC1394960mIN = this.d.LJFF.LIZ;
        if (interfaceC1394960mIN != null) {
            interfaceC1394960mIN.LJIIJ(z);
        }
        InterfaceC1394960mIN interfaceC1394960mIN2 = this.d.LJFF.LIZ;
        if (interfaceC1394960mIN2 != null && (allConfigs = interfaceC1394960mIN2.getAllConfigs()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : allConfigs) {
                if (C1394860mID.LIZ(this.d.LJIIIZ, (AbsToolbarItemConfiguration) obj)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                WF0(true, ((AbsToolbarItemConfiguration) it.next()).LJJIJIL(), null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int s0(X.C736770SoS r6) {
        /*
            r5 = this;
            X.0UCH r0 = r5.l
            r2 = 1
            r4 = 0
            if (r0 == 0) goto L27
            boolean r0 = r0.isShowing()
            if (r0 != r2) goto L27
            r0 = 2131167921(0x7f070ab1, float:1.795013E38)
            int r4 = X.C817760Vvn.LIZJ(r0)
            r0 = 2131167922(0x7f070ab2, float:1.7950131E38)
            int r0 = X.C817760Vvn.LIZJ(r0)
            int r4 = r4 - r0
        L1b:
            com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter r1 = com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter.LIZ
            r0 = 0
            int r0 = r1.LJIILJJIL(r0)
            int r0 = java.lang.Math.max(r4, r0)
            return r0
        L27:
            X.0Sfm r0 = r5.f3308m
            if (r0 == 0) goto L44
            X.0Qyv r0 = r0.a01()
            if (r0 == 0) goto L44
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L44
            r0 = 120(0x78, float:1.68E-43)
            int r4 = X.C719500S4b.LIZ(r0)
            goto L1b
        L44:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.getCreationData()
            if (r0 == 0) goto L6c
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.z(r0)
            if (r0 != r2) goto L6c
            r2 = 4635470653959438336(0x4054800000000000, double:82.0)
        L55:
            if (r6 == 0) goto L59
            int r4 = r6.LIZJ
        L59:
            r0 = 4631530004285489152(0x4046800000000000, double:45.0)
            int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            int r4 = java.lang.Math.max(r4, r0)
            int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r2)
            int r4 = r4 + r0
            goto L1b
        L6c:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.getCreationData()
            if (r0 == 0) goto L85
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.getCreationData()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = X.C1831270xe6.LIZ(r0)
            if (r0 == 0) goto L85
            r2 = 4637159503819702272(0x405a800000000000, double:106.0)
            goto L55
        L85:
            r2 = 4635259547726905344(0x4053c00000000000, double:79.0)
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1394830mIA.s0(X.0SoS):int");
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        B0();
        return true;
    }

    @Override // X.C0UCM
    public final void J71(C0RDW position, float f) {
        Intrinsics.checkNotNullParameter(position, "position");
        t0(this.z, position, Float.valueOf(0.0f)).setValue(Float.valueOf(f));
    }

    @Override // X.C0UCM
    public final void WA(OptimizeEditToolbarLocalPosition position, int i) {
        Intrinsics.checkNotNullParameter(position, "position");
        t0(this.B, position, null).setValue(Integer.valueOf(i));
    }

    @Override // X.C0UCM
    public final void cl(C0RDW position, boolean z) {
        Intrinsics.checkNotNullParameter(position, "position");
        t0(this.x, position, null).setValue(Boolean.valueOf(z));
    }

    @Override // X.C0UCM
    public final void jI(C0RDW position, boolean z) {
        Intrinsics.checkNotNullParameter(position, "position");
        t0(this.y, position, null).setValue(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) throws Resources.NotFoundException {
        ToolbarSceneV3 toolbarSceneV3;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == UIAreaManagerReason.FirstActive) {
            if (!this.f) {
                z0();
                return true;
            }
            return true;
        }
        D0();
        AbstractC1394950mIM abstractC1394950mIMX0 = x0();
        if (!(abstractC1394950mIMX0 instanceof ToolbarSceneV3) || (toolbarSceneV3 = (ToolbarSceneV3) abstractC1394950mIMX0) == null) {
            return true;
        }
        toolbarSceneV3.LLLLLILLIL();
        return true;
    }

    @Override // X.C0UCM
    public final void Cd0(Integer num, boolean z) {
        if (Intrinsics.areEqual(this.d.LIZJ.getValue(), Boolean.valueOf(z))) {
            return;
        }
        if (z && !Intrinsics.areEqual(this.d.LIZ.getValue(), Boolean.TRUE)) {
            return;
        }
        this.d.LIZJ.setValue(Boolean.valueOf(z));
        x0().LLJJJIL(z);
        if (num == null || num.intValue() != 0) {
            CreativeMonitorExperiment.LJII("edit_bar_slide", new ALambdaS482S0200000_9(this, num, 256));
        }
    }

    @Override // X.C0UCM
    public final void WF0(boolean z, C0RDW c0rdw, Long l) {
        AbstractC1394950mIM.LLJJL(x0(), z, c0rdw, null, 12);
    }

    public final MutableLiveData t0(Map map, Object obj, Object obj2) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2 = (MutableLiveData) map.get(obj);
        if (mutableLiveData2 == null) {
            if (obj2 == null) {
                mutableLiveData = new MutableLiveData();
            } else {
                mutableLiveData = new MutableLiveData(obj2);
            }
            map.put(obj, mutableLiveData);
            return mutableLiveData;
        }
        return mutableLiveData2;
    }

    public C1394830mIA(ObjectContainer diContainer, AbstractC2274651Dts parentScene, int i, C0RE3 componentConf, boolean z) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(componentConf, "componentConf");
        this.a = diContainer;
        this.b = parentScene;
        this.c = i;
        this.d = componentConf;
        this.e = 2;
        this.f = z;
        this.g = new ALambdaS860S0100000_29(this, 1149);
        this.h = AFLambdaS327S0000000_29.get$arr$(723);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1150));
        this.j = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC730710Seg.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.r = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 851));
        this.f3309t = componentConf.LIZJ;
        this.u = componentConf.LIZ;
        this.v = componentConf.LIZIZ;
        this.w = componentConf.LIZLLL;
        new MutableLiveData();
        this.x = new LinkedHashMap();
        this.y = new LinkedHashMap();
        new LinkedHashMap();
        this.z = new LinkedHashMap();
        this.A = new LinkedHashMap();
        this.B = new LinkedHashMap();
        this.C = "InfiniToolbarComponent";
        this.D = new C679470QeE(AreaType.EDITOR_RIGHT, PermanentType.ENABLE, AreaPriority.DEFAULT);
    }
}
