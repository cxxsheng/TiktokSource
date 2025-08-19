package X;

import Y.AObjectS155S0100000_17;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0S5I, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S5I extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] w;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2140m;
    public final LifecycleOwner n;
    public final C680150QfK o;
    public final C680160QfL p;
    public final C680150QfK q;
    public final Lazy r;
    public final C680160QfL s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2141t;
    public final AObjectS155S0100000_17 u;
    public final AObjectS155S0100000_17 v;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f1185e8;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f0826a2;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f1185e8;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.STICKER;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        return this.f2141t;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2140m;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.STICKER;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.u);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.v);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0S5I.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/gamora/editor/preview/AwemeEditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0S5I.class, "editStickerPanelApi", "getEditStickerPanelApi()Lcom/ss/android/ugc/aweme/sticker/EditStickerPanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0S5I.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C0S5I.class, "imageSceneAdapter", "getImageSceneAdapter()Lcom/ss/android/ugc/aweme/privewedit/adapter/IImageEditItemSceneAdapter;", 0);
        Reflection.property1(propertyReference1Impl4);
        w = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        C2268221DjV.LIZ().LJLJLLL().LJJJJJL().LIZLLL();
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.r.getValue();
        if (interfaceC730710Seg != null) {
            interfaceC730710Seg.hc1();
        }
        C680150QfK c680150QfK = this.q;
        KProperty<?>[] kPropertyArr = w;
        if (((VideoPublishEditModel) c680150QfK.getValue(this, kPropertyArr[2])).isInCoverEditPage()) {
            C0S51.LIZ = true;
        }
        C0S5B c0s5b = (C0S5B) this.p.getValue(this, kPropertyArr[1]);
        if (c0s5b != null) {
            c0s5b.LJJLIIJ("shoot_icon", true);
        }
        ((InterfaceC716520Rwt) this.o.getValue(this, kPropertyArr[0])).tc(false, false, false);
        C0S4I c0s4i = (C0S4I) this.s.getValue(this, kPropertyArr[3]);
        if (c0s4i != null) {
            c0s4i.LJJJJLL();
        }
        C2311121FRr.LIZJ("sticker_panel_show", (VideoPublishEditModel) this.q.getValue(this, kPropertyArr[2]), new Pair[0]);
    }

    public C0S5I(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2140m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZ(diContainer, InterfaceC716300RwX.class);
        this.p = C680170QfM.LIZIZ(diContainer, C0S5B.class);
        this.q = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.r = GamoraAlsExtKt.LIZIZ(this, InterfaceC730710Seg.class);
        this.s = C680170QfM.LIZIZ(diContainer, C0S4I.class);
        this.f2141t = true;
        this.u = new AObjectS155S0100000_17(this, 149);
        this.v = new AObjectS155S0100000_17(this, 150);
    }
}
