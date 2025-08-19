package X;

import Y.AObjectS155S0100000_17;
import android.os.SystemClock;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SIN, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SIN extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] u;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2167m;
    public final LifecycleOwner n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final C680160QfL q;
    public boolean r;
    public final AObjectS155S0100000_17 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS155S0100000_17 f2168t;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f11b8d3;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f0826a4;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f11b8d3;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.TEXT;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2167m;
    }

    public final InterfaceC730710Seg LJJJJ() {
        return (InterfaceC730710Seg) this.p.getValue(this, u[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0SIN.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0SIN.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0SIN.class, "infiniPreviewApi", "getInfiniPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.TEXT;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.s);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.f2168t);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        InfiniWindowsPreviewApi infiniWindowsPreviewApi;
        InterfaceC741680SwN interfaceC741680SwNR5;
        InfiniPackData data;
        if (this.r) {
            C680150QfK c680150QfK = this.o;
            KProperty<?>[] kPropertyArr = u;
            if (!CreationReviewerExtKt.Z((CreationData) c680150QfK.getValue(this, kPropertyArr[0])) && ((infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.q.getValue(this, kPropertyArr[2])) == null || (interfaceC741680SwNR5 = infiniWindowsPreviewApi.r5()) == null || (data = interfaceC741680SwNR5.getData()) == null || !C760300TlJ.LIZIZ(data))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        InterfaceC733950Sju interfaceC733950SjuXw0;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC739180SsL flashMobStickerEditApi;
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if ((num == null || num.intValue() != 0) && LJJJJ().hf0().getEditStickerServiceApi() != null) {
            InterfaceC732660Shp editStickerServiceApi = LJJJJ().hf0().getEditStickerServiceApi();
            if (editStickerServiceApi != null && (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) != null && interfaceC733950SjuXw0.LJIILL()) {
                InterfaceC730710Seg interfaceC730710SegLJJJJ = LJJJJ();
                if (interfaceC730710SegLJJJJ != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegLJJJJ.hf0()) != null && (flashMobStickerEditApi = interfaceC737140Sp3Hf0.getFlashMobStickerEditApi()) != null) {
                    flashMobStickerEditApi.x80();
                }
                LJJJJ().hc1();
                InterfaceC727360SYh textStickerEditApi = LJJJJ().hf0().getTextStickerEditApi();
                if (textStickerEditApi != null) {
                    textStickerEditApi.cw0(null, new C737920SqJ(SystemClock.elapsedRealtime(), C690540Qw5.LIZIZ), null);
                }
                VideoEditPageMobHelper.LJJJJZ((CreationData) this.o.getValue(this, u[0]), "click_button", false, false);
                return;
            }
            C0SXE.LIZ(Boolean.valueOf(C0SIO.LIZ()), "InfiniTextConfig");
        }
    }

    public C0SIN(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2167m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZ(diContainer, CreationData.class);
        this.p = C680170QfM.LIZ(diContainer, InterfaceC730710Seg.class);
        this.q = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.r = true;
        this.s = new AObjectS155S0100000_17(this, 76);
        this.f2168t = new AObjectS155S0100000_17(this, 78);
    }
}
