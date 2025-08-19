package X;

import Y.AObjectS155S0100000_17;
import android.os.SystemClock;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Sd8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C729750Sd8 extends AbsToolbarItemConfiguration {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f2218t;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2219m;
    public final LifecycleOwner n;
    public final C680150QfK o;
    public final C680160QfL p;
    public boolean q;
    public final AObjectS155S0100000_17 r;
    public final AObjectS155S0100000_17 s;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f114e48;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f084bc7;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f114e48;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.IMAGE_TEMPLATE;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        return this.q;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2219m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final Float LJJIIJZLJL() {
        float f;
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 1) {
            f = 1.0f;
        } else {
            f = 0.3f;
        }
        return Float.valueOf(f);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C729750Sd8.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C729750Sd8.class, "infiniImageTemplateApi", "getInfiniImageTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        f2218t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.IMAGE_TEMPLATE;
        MutableLiveData mutableLiveDataBf1 = c0ucmLJIIJ.Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.r);
        }
        MutableLiveData mutableLiveDataBd1 = LJIIJ().bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.s);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f114dc9, LJI());
            return;
        }
        C680150QfK c680150QfK = this.o;
        KProperty<?>[] kPropertyArr = f2218t;
        NoteMobUtils.LJIIJ((CreationData) c680150QfK.getValue(this, kPropertyArr[0]), "click_entrance_icon");
        InterfaceC731710SgI interfaceC731710SgI = (InterfaceC731710SgI) this.p.getValue(this, kPropertyArr[1]);
        if (interfaceC731710SgI != null) {
            interfaceC731710SgI.Nb1(new C729760Sd9(SystemClock.elapsedRealtime()));
        }
    }

    public C729750Sd8(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2219m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZ(diContainer, CreationData.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC731710SgI.class);
        this.q = true;
        this.r = new AObjectS155S0100000_17(this, 94);
        this.s = new AObjectS155S0100000_17(this, 92);
    }
}
