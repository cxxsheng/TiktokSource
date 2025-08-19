package X;

import Y.AObjectS155S0100000_17;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0RwQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C716230RwQ extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] v;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2121m;
    public final LifecycleOwner n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final C680160QfL q;
    public final C680160QfL r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS155S0100000_17 f2122t;
    public final AObjectS155S0100000_17 u;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f1129c9;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f08327c;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f1129c9;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.BEAUTY;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2121m;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.BEAUTY;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.f2122t);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.u);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C716230RwQ.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C716230RwQ.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/gamora/editor/preview/AwemeEditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C716230RwQ.class, "editCornerApi", "getEditCornerApi()Lcom/ss/android/ugc/gamora/editor/corner/EditCornerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C716230RwQ.class, "editBeautyApi", "getEditBeautyApi()Lcom/ss/android/ugc/gamora/editor/beauty/api/EditBeautyApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        if (!C0RE2.LIZ()) {
            return false;
        }
        C680150QfK c680150QfK = this.o;
        KProperty<?>[] kPropertyArr = v;
        if (((VideoPublishEditModel) c680150QfK.getValue(this, kPropertyArr[0])).isImageEditMode() || ((VideoPublishEditModel) this.o.getValue(this, kPropertyArr[0])).isKtvMode() || ((VideoPublishEditModel) this.o.getValue(this, kPropertyArr[0])).isTextMode || this.q.getValue(this, kPropertyArr[2]) == null || !this.s) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if ((num == null || num.intValue() != 0) && C0RE2.LIZ()) {
            C680160QfL c680160QfL = this.q;
            KProperty<?>[] kPropertyArr = v;
            InterfaceC711470Rok interfaceC711470Rok = (InterfaceC711470Rok) c680160QfL.getValue(this, kPropertyArr[2]);
            if (interfaceC711470Rok != null) {
                interfaceC711470Rok.mB0(false);
            }
            InterfaceC718520S0h interfaceC718520S0h = (InterfaceC718520S0h) this.r.getValue(this, kPropertyArr[3]);
            if (interfaceC718520S0h != null) {
                interfaceC718520S0h.LLIILII(true);
            }
            ((InterfaceC716520Rwt) this.p.getValue(this, kPropertyArr[1])).tc(false, false, false);
        }
    }

    public C716230RwQ(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2121m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.p = C680170QfM.LIZ(diContainer, InterfaceC716300RwX.class);
        this.q = C680170QfM.LIZIZ(diContainer, InterfaceC711470Rok.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC718520S0h.class);
        this.s = true;
        this.f2122t = new AObjectS155S0100000_17(this, 141);
        this.u = new AObjectS155S0100000_17(this, 144);
    }
}
