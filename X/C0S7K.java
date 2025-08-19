package X;

import Y.AObjectS155S0100000_17;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSlideSlipEffectShootWayBlockList;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0S7K, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S7K extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] x;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2146m;
    public final LifecycleOwner n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final C680160QfL q;
    public final C680160QfL r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f2147t;
    public boolean u;
    public final AObjectS155S0100000_17 v;
    public final AObjectS155S0100000_17 w;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f112a5d;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f083312;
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
        return this.f2146m;
    }

    public final VideoPublishEditModel LJJJJ() {
        return (VideoPublishEditModel) this.o.getValue(this, x[0]);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.EFFECT;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.v);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.w);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        C680160QfL c680160QfL = this.r;
        KProperty<?>[] kPropertyArr = x;
        if (c680160QfL.getValue(this, kPropertyArr[3]) != null && this.q.getValue(this, kPropertyArr[2]) != null && C751820TUj.LIZIZ(LJJJJ()) && this.u) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0S7K.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0S7K.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/gamora/editor/preview/AwemeEditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0S7K.class, "editCornerApi", "getEditCornerApi()Lcom/ss/android/ugc/gamora/editor/corner/EditCornerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C0S7K.class, "editEffectApi", "getEditEffectApi()Lcom/ss/android/ugc/aweme/shortvideo/edit/effect/EditEffectApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C0S7K.class, "slideSlipBottomStickerApi", "getSlideSlipBottomStickerApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/EditSlideSlipBottomStickerApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        if (C679530QeK.LIZ() && !EditPageSlideSlipEffectShootWayBlockList.LIZ(LJJJJ().getEditReportModel().getShootWay())) {
            EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) this.s.getValue(this, x[4]);
            if (editSlideSlipBottomStickerApi != null) {
                editSlideSlipBottomStickerApi.LLLLLLLZIL("click_entrance", true, false, true, 1);
                return;
            }
            return;
        }
        C680160QfL c680160QfL = this.q;
        KProperty<?>[] kPropertyArr = x;
        InterfaceC711470Rok interfaceC711470Rok = (InterfaceC711470Rok) c680160QfL.getValue(this, kPropertyArr[2]);
        if (interfaceC711470Rok != null) {
            interfaceC711470Rok.mB0(false);
        }
        InterfaceC709170Rl2 interfaceC709170Rl2 = (InterfaceC709170Rl2) this.r.getValue(this, kPropertyArr[3]);
        if (interfaceC709170Rl2 != null) {
            interfaceC709170Rl2.show();
        }
        ((InterfaceC716520Rwt) this.p.getValue(this, kPropertyArr[1])).tc(false, false, false);
        ((InterfaceC716520Rwt) this.p.getValue(this, kPropertyArr[1])).iq0();
        VideoEditPageMobHelper.LJJJI(LJJJJ());
        ((InterfaceC719860S5l) this.f2147t.getValue()).d10();
        C2311121FRr.LIZJ("effect_panel_show", LJJJJ(), new Pair[0]);
    }

    public C0S7K(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2146m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.p = C680170QfM.LIZ(diContainer, InterfaceC716300RwX.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC711470Rok.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC709170Rl2.class);
        this.s = C680170QfM.LIZIZ(diContainer, EditSlideSlipBottomStickerApi.class);
        this.f2147t = GamoraAlsExtKt.LIZ(this, InterfaceC719860S5l.class);
        this.u = true;
        this.v = new AObjectS155S0100000_17(this, 130);
        this.w = new AObjectS155S0100000_17(this, 133);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIFFI(android.view.View r7, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration r8) {
        /*
            r6 = this;
            X.0QfL r1 = r6.s
            kotlin.reflect.KProperty<java.lang.Object>[] r4 = X.C0S7K.x
            r3 = 4
            r0 = r4[r3]
            java.lang.Object r0 = r1.getValue(r6, r0)
            com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi r0 = (com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi) r0
            r2 = 0
            if (r0 == 0) goto L49
            boolean r1 = r0.LJIILJJIL()
            r0 = 1
            if (r1 != r0) goto L49
        L17:
            r1 = 0
            if (r0 == 0) goto L4b
            if (r8 == 0) goto L20
            X.0RDW r1 = r8.LJJIJIL()
        L20:
            com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition r0 = com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition.EFFECT
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L2f
            if (r7 == 0) goto L2f
            java.lang.String r0 = "特效"
            r7.setContentDescription(r0)
        L2f:
            X.0QfL r1 = r6.s
            r0 = r4[r3]
            java.lang.Object r0 = r1.getValue(r6, r0)
            com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi r0 = (com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi) r0
            if (r0 == 0) goto L44
            r2 = 0
            java.lang.String r1 = "click_sidebar"
            r4 = 1
            r5 = -1
            r3 = r2
            r0.LLLLLLLZIL(r1, r2, r3, r4, r5)
        L44:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r6)
            return r0
        L49:
            r0 = 0
            goto L17
        L4b:
            if (r8 == 0) goto L51
            X.0RDW r1 = r8.LJJIJIL()
        L51:
            com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition r0 = com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition.EFFECT
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L60
            if (r7 == 0) goto L60
            java.lang.String r0 = "特效，已展开"
            r7.setContentDescription(r0)
        L60:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0S7K.LJJIFFI(android.view.View, com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration):boolean");
    }
}
