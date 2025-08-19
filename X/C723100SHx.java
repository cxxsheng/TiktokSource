package X;

import Y.AObjectS155S0100000_17;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adjust.config.ImageAdjustMobClick;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SHx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723100SHx extends AbsToolbarItemConfiguration {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f2163t;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2164m;
    public final AbstractC2274651Dts n;
    public final C680160QfL o;
    public final C680150QfK p;
    public final C680150QfK q;
    public boolean r;
    public final AObjectS155S0100000_17 s;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f083310;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.IMAGE_ADJUST;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2164m;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(OptimizeEditToolbarLocalPosition.IMAGE_ADJUST);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.s);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C723100SHx.class, "infiniImageAdjustApi", "getInfiniImageAdjustApi()Lcom/ss/android/ugc/aweme/tools/infini/imageadjust/InfiniImageAdjustApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C723100SHx.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C723100SHx.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        f2163t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        if (this.r) {
            C680150QfK c680150QfK = this.p;
            KProperty<?>[] kPropertyArr = f2163t;
            if (CreationReviewerExtKt.LLLLLJIL((CreationData) c680150QfK.getValue(this, kPropertyArr[1])) && !CreationReviewerExtKt.LJIIIIZZ((CreationData) this.p.getValue(this, kPropertyArr[1]))) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        super.onClick(view);
        C680160QfL c680160QfL = this.o;
        KProperty<?>[] kPropertyArr = f2163t;
        InterfaceC723110SHy interfaceC723110SHy = (InterfaceC723110SHy) c680160QfL.getValue(this, kPropertyArr[0]);
        if (interfaceC723110SHy != null) {
            interfaceC723110SHy.LJJLIIIJ();
        }
        ImageAdjustMobClick.LIZIZ((CreationData) this.p.getValue(this, kPropertyArr[1]), ((InfiniWindowsPreviewApi) this.q.getValue(this, kPropertyArr[2])).Ae().LJJIJLIJ().indexOf(((InfiniWindowsPreviewApi) this.q.getValue(this, kPropertyArr[2])).r5()));
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final CharSequence LJJIIJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getString(R.string.__res_0x7f1107c9);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final CharSequence LJJIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getString(R.string.__res_0x7f1107bc);
    }

    public C723100SHx(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.f2164m = diContainer;
        this.n = parentScene;
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC723110SHy.class);
        this.p = C680170QfM.LIZ(diContainer, CreationData.class);
        this.q = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.r = true;
        this.s = new AObjectS155S0100000_17(this, 90);
    }
}
