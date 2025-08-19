package X;

import Y.AObjectS155S0100000_17;
import Y.AObjectS156S0100000_18;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.SlideSlipUtilKt;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilm;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSlideSlipEffectShootWayBlockList;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Tyw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768750Tyw extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] z;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2301m;
    public final LifecycleOwner n;
    public boolean o;
    public final C768760Tyx p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f2302t;
    public final C680160QfL u;
    public Boolean v;
    public final AObjectS155S0100000_17 w;
    public final AObjectS156S0100000_18 x;
    public final AObjectS156S0100000_18 y;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f112a5d;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f083311;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f112a5d;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.EFFECT;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2301m;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIJJ() {
        CreationData creationDataLJJJJ = LJJJJ();
        if (creationDataLJJJJ != null) {
            SlideSlipUtilKt.LIZIZ("show_edit_slidebar_icon", creationDataLJJJJ, null);
        }
    }

    public final CreationData LJJJJ() {
        return (CreationData) this.s.getValue(this, z[3]);
    }

    public final InterfaceC767530Twy LJJJJI() {
        return (InterfaceC767530Twy) this.r.getValue(this, z[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C768750Tyw.class, "slideSlipBottomStickerApi", "getSlideSlipBottomStickerApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/EditSlideSlipBottomStickerApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C768750Tyw.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C768750Tyw.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C768750Tyw.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C768750Tyw.class, "syncAICreationApi", "getSyncAICreationApi()Lcom/ss/android/ugc/aweme/tools/infini/effect/ai/InfiniAICreationNewApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C768750Tyw.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        z = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        MutableLiveData mutableLiveDataUX;
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.EFFECT;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.w);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.x);
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.u.getValue(this, z[5]);
        if (infiniWindowsPreviewApi != null && (mutableLiveDataUX = infiniWindowsPreviewApi.uX()) != null) {
            mutableLiveDataUX.observe(this.n, this.y);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJI() {
        /*
            r5 = this;
            boolean r0 = X.C679530QeK.LIZ()
            r4 = 0
            if (r0 == 0) goto Lb9
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.LJJJJ()
            if (r0 == 0) goto Ld6
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            if (r0 == 0) goto Ld6
            java.lang.String r0 = r0.getShootWay()
        L17:
            boolean r0 = com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSlideSlipEffectShootWayBlockList.LIZ(r0)
            if (r0 != 0) goto Lb9
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.LJJJJ()
            r3 = 1
            if (r0 == 0) goto Lb9
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            if (r0 == 0) goto Lb9
            java.util.List r0 = r0.getPackData()
            if (r0 == 0) goto Lb9
            int r0 = r0.size()
            if (r3 != r0) goto Lb9
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.LJJJJ()
            if (r0 == 0) goto Lb9
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.j0(r0)
            if (r0 != 0) goto Lb9
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.LJJJJ()
            if (r0 == 0) goto Lba
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLJILJILJ(r0)
            if (r0 != r3) goto Lba
        L4e:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.LJJJJ()
            if (r0 == 0) goto L64
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLD(r0)
            if (r0 != r3) goto L64
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.LJJJJ()
            boolean r0 = com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilm.LIZ(r0)
            if (r0 == 0) goto Lb9
        L64:
            boolean r0 = r5.o
            if (r0 == 0) goto Lb9
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.LJJJJ()
            if (r0 == 0) goto L8c
            com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r0.getCreation()
            if (r0 == 0) goto L8c
            com.ss.ugc.aweme.creation.ComposerFeature r0 = r0.getComposerFeature()
            if (r0 == 0) goto L8c
            com.ss.ugc.aweme.creation.EditorFeature r0 = r0.getEditorFeature()
            if (r0 == 0) goto L8c
            java.lang.Boolean r1 = r0.getAutoDisplayEditorPreview()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lb9
        L8c:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.LJJJJ()
            if (r0 == 0) goto Lb9
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJ(r0)
            if (r0 != r3) goto Lb9
            X.0QfL r2 = r5.u
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C768750Tyw.z
            r0 = 5
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r5, r0)
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = (com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi) r0
            if (r0 == 0) goto Ld9
            X.0SwN r0 = r0.r5()
            if (r0 == 0) goto Ld9
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = r0.getData()
            if (r0 == 0) goto Ld9
            boolean r0 = X.C760300TlJ.LIZIZ(r0)
            if (r0 != r3) goto Ld9
        Lb9:
            return r4
        Lba:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.LJJJJ()
            if (r0 == 0) goto L4e
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLIZLLLIL(r0)
            if (r0 != r3) goto L4e
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = r5.LJJJJ()
            if (r1 == 0) goto Lb9
            com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig r0 = com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig.LIZ
            boolean r0 = com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEffectConfig.LJFF(r1)
            if (r0 != r3) goto Lb9
            goto L4e
        Ld6:
            r0 = 0
            goto L17
        Ld9:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C768750Tyw.LJJJI():boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        String shootWay;
        C0U93 c0u93LIZIZ;
        C0U93 c0u93LIZIZ2;
        C0U93 c0u93LIZIZ3;
        List<C1373490ljk> listLIZIZ;
        C0U93 c0u93LIZIZ4;
        EditReportModel editReportModel;
        MutableLiveData mutableLiveDataZm;
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        String strUz0 = null;
        value = null;
        Object value = null;
        if (num != null && num.intValue() == 0) {
            if (MixMaterialEditOneClickFilm.LIZ(LJJJJ())) {
                C0UC9 c0uc9 = (C0UC9) this.f2301m.LJIILIIL(null, C0UC9.class);
                if (c0uc9 != null && (mutableLiveDataZm = c0uc9.Zm()) != null) {
                    value = mutableLiveDataZm.getValue();
                }
                if (value instanceof C0UCT) {
                    String string = LJI().getString(R.string.__res_0x7f11b4d3, LJI().getString(R.string.__res_0x7f116484), LJI().getString(R.string.__res_0x7f112a5d));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    CreativeStyleToastFactory.LIZJ(LJI(), string);
                    return;
                }
                return;
            }
            return;
        }
        C680160QfL c680160QfL = this.f2302t;
        KProperty<?>[] kPropertyArr = z;
        InterfaceC418310GLq interfaceC418310GLq = (InterfaceC418310GLq) c680160QfL.getValue(this, kPropertyArr[4]);
        if (interfaceC418310GLq != null && interfaceC418310GLq.Jk()) {
            FragmentActivity fragmentActivityLJI = LJI();
            C677850Qbc c677850Qbc = new C677850Qbc();
            InterfaceC418310GLq interfaceC418310GLq2 = (InterfaceC418310GLq) this.f2302t.getValue(this, kPropertyArr[4]);
            if (interfaceC418310GLq2 != null) {
                strUz0 = interfaceC418310GLq2.uz0();
            }
            c677850Qbc.LIZ.LIZ = strUz0;
            c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
            CreativeStyleToastFactory.LIZ(fragmentActivityLJI, c677850Qbc).show();
            return;
        }
        if (C679530QeK.LIZ()) {
            CreationData creationDataLJJJJ = LJJJJ();
            if (creationDataLJJJJ != null && (editReportModel = creationDataLJJJJ.getEditReportModel()) != null) {
                shootWay = editReportModel.getShootWay();
            } else {
                shootWay = null;
            }
            if (!EditPageSlideSlipEffectShootWayBlockList.LIZ(shootWay)) {
                Object objLJII = this.f2301m.LJII(null, InterfaceC419010GOi.class);
                Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
                C0U8O c0u8o = (C0U8O) ((InterfaceC419010GOi) objLJII).B41(C0U8O.class);
                if (c0u8o != null && c0u8o.Eh0()) {
                    c0u8o.WI("click_entrance");
                    return;
                }
                C768770Tyy c768770Tyy = new C768770Tyy();
                if (C0TSQ.LIZJ(LJJJJ())) {
                    InterfaceC767530Twy interfaceC767530TwyLJJJJI = LJJJJI();
                    if (interfaceC767530TwyLJJJJI != null && (c0u93LIZIZ3 = C768780Tyz.LIZIZ(interfaceC767530TwyLJJJJI)) != null && (listLIZIZ = c0u93LIZIZ3.LIZIZ()) != null) {
                        Iterator it = ((ArrayList) C764590TsE.LIZ(listLIZIZ)).iterator();
                        while (it.hasNext()) {
                            C1373490ljk c1373490ljk = (C1373490ljk) it.next();
                            InterfaceC767530Twy interfaceC767530TwyLJJJJI2 = LJJJJI();
                            if (interfaceC767530TwyLJJJJI2 != null && (c0u93LIZIZ4 = C768780Tyz.LIZIZ(interfaceC767530TwyLJJJJI2)) != null) {
                                c0u93LIZIZ4.LJFF(new C1373260ljN(c1373490ljk.LIZ.getClass()), UIAreaManagerReason.EffectConfig);
                            }
                        }
                    }
                    Map mapMapOf = MapsKt__MapsKt.mapOf(new Pair("slide_slip_bottom_sticker_ui_area_key_with_anim", Boolean.TRUE), new Pair("slide_slip_bottom_sticker_ui_area_key_panel_params", c768770Tyy));
                    InterfaceC767530Twy interfaceC767530TwyLJJJJI3 = LJJJJI();
                    if (interfaceC767530TwyLJJJJI3 != null && (c0u93LIZIZ2 = C768780Tyz.LIZIZ(interfaceC767530TwyLJJJJI3)) != null) {
                        c0u93LIZIZ2.LJFF(new C1373400ljb(EditSlideSlipBottomStickerApi.class, mapMapOf), UIAreaManagerReason.EffectConfig);
                    }
                    InterfaceC767530Twy interfaceC767530TwyLJJJJI4 = LJJJJI();
                    if (interfaceC767530TwyLJJJJI4 == null || (c0u93LIZIZ = C768780Tyz.LIZIZ(interfaceC767530TwyLJJJJI4)) == null) {
                        return;
                    }
                    c0u93LIZIZ.LJFF(new C1373400ljb(C0U8H.class, mapMapOf), UIAreaManagerReason.EffectConfig);
                    return;
                }
                C0U8H c0u8h = (C0U8H) this.q.getValue(this, kPropertyArr[1]);
                if (c0u8h != null) {
                    c0u8h.LLLLLLLZIL(c768770Tyy.LJ, true, false, true, c768770Tyy.LIZLLL);
                }
                EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) this.p.getValue(this, kPropertyArr[0]);
                if (editSlideSlipBottomStickerApi == null) {
                    return;
                }
                editSlideSlipBottomStickerApi.LLLLLLLZIL(c768770Tyy.LJ, true, false, true, c768770Tyy.LIZLLL);
            }
        }
    }

    public C768750Tyw(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2301m = diContainer;
        this.n = lifecycleOwner;
        this.o = true;
        this.p = new C768760Tyx(diContainer);
        this.q = C680170QfM.LIZIZ(diContainer, C0U8H.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.s = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.f2302t = C680170QfM.LIZIZ(diContainer, InterfaceC418310GLq.class);
        this.u = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.w = new AObjectS155S0100000_17(this, 98);
        this.x = new AObjectS156S0100000_18(this, 50);
        this.y = new AObjectS156S0100000_18(this, 47);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJIFFI(View view, AbsToolbarItemConfiguration absToolbarItemConfiguration) {
        boolean z2;
        C0RDW c0rdwLJJIJIL;
        C0U8H c0u8h;
        C768760Tyx c768760Tyx = this.p;
        KProperty<?>[] kPropertyArr = z;
        EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) c768760Tyx.getValue(this, kPropertyArr[0]);
        if (editSlideSlipBottomStickerApi != null && editSlideSlipBottomStickerApi.LJIILJJIL()) {
            z2 = true;
        } else {
            z2 = false;
        }
        C0RDW c0rdwLJJIJIL2 = null;
        if (z2 || ((c0u8h = (C0U8H) this.q.getValue(this, kPropertyArr[1])) != null && c0u8h.LJIILJJIL())) {
            if (absToolbarItemConfiguration != null) {
                c0rdwLJJIJIL = absToolbarItemConfiguration.LJJIJIL();
            } else {
                c0rdwLJJIJIL = null;
            }
            if (Intrinsics.areEqual(c0rdwLJJIJIL, OptimizeEditToolbarLocalPosition.EFFECT) && view != null) {
                view.setContentDescription("特效");
            }
            Object objLJII = this.f2301m.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            C0U8O c0u8o = (C0U8O) ((InterfaceC419010GOi) objLJII).B41(C0U8O.class);
            if (c0u8o != null && c0u8o.Eh0()) {
                return false;
            }
            C0U8H c0u8h2 = (C0U8H) this.q.getValue(this, kPropertyArr[1]);
            if (c0u8h2 != null) {
                c0u8h2.LLLLLLLZIL("click_sidebar", false, false, true, -1);
            }
            EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi2 = (EditSlideSlipBottomStickerApi) this.p.getValue(this, kPropertyArr[0]);
            if (editSlideSlipBottomStickerApi2 != null) {
                editSlideSlipBottomStickerApi2.LLLLLLLZIL("click_sidebar", false, false, true, -1);
            }
            return Intrinsics.areEqual(absToolbarItemConfiguration, this);
        }
        if (absToolbarItemConfiguration != null) {
            c0rdwLJJIJIL2 = absToolbarItemConfiguration.LJJIJIL();
        }
        if (Intrinsics.areEqual(c0rdwLJJIJIL2, OptimizeEditToolbarLocalPosition.EFFECT) && view != null) {
            view.setContentDescription("特效，已展开");
        }
        return false;
    }
}
