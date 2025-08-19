package X;

import Y.AObjectS154S0100000_16;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QxI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C691290QxI extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] r;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2047m;
    public final LifecycleOwner n;
    public final C680160QfL o;
    public boolean p;
    public final AObjectS154S0100000_16 q;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f1104be;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f083241;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f1104bd;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.AI_TEXT;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        return this.p;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2047m;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C691290QxI.class, "aiTextApi", "getAiTextApi()Lcom/ss/android/ugc/aweme/tools/infini/aitext/InfiniAiTextApi;", 0);
        Reflection.property1(propertyReference1Impl);
        r = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(OptimizeEditToolbarLocalPosition.AI_TEXT);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.q);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        InterfaceC676000QWt interfaceC676000QWt = (InterfaceC676000QWt) this.o.getValue(this, r[0]);
        if (interfaceC676000QWt != null) {
            interfaceC676000QWt.VD();
        }
    }

    public C691290QxI(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2047m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC676000QWt.class);
        this.p = true;
        this.q = new AObjectS154S0100000_16(this, 27);
    }
}
