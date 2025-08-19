package X;

import Y.AObjectS155S0100000_17;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Rw6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C716030Rw6 extends AbsToolbarItemConfiguration {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f2107t;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2108m;
    public final LifecycleOwner n;
    public final C680150QfK o;
    public final C680160QfL p;
    public boolean q;
    public final AObjectS155S0100000_17 r;
    public final AObjectS155S0100000_17 s;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f11b400;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f0832ba;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f11b400;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.KTV_TUNING;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2108m;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        if (!((VideoPublishEditModel) this.o.getValue(this, f2107t[0])).isDuetSing() || !this.q) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C716030Rw6.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C716030Rw6.class, "ktvTuningApi", "getKtvTuningApi()Lcom/ss/android/ugc/aweme/tools/ktv/edit/tuning/KtvTuningApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        f2107t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.KTV_TUNING;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.r);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.s);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        C680160QfL c680160QfL = this.p;
        KProperty<?>[] kPropertyArr = f2107t;
        InterfaceC678630Qcs interfaceC678630Qcs = (InterfaceC678630Qcs) c680160QfL.getValue(this, kPropertyArr[1]);
        if (interfaceC678630Qcs != null) {
            interfaceC678630Qcs.show();
        }
        VideoEditPageMobHelper.LJJJLIIL((VideoPublishEditModel) this.o.getValue(this, kPropertyArr[0]));
    }

    public C716030Rw6(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2108m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC678630Qcs.class);
        this.q = true;
        this.r = new AObjectS155S0100000_17(this, 157);
        this.s = new AObjectS155S0100000_17(this, BalanceExecutionNormalLow.ID);
    }
}
