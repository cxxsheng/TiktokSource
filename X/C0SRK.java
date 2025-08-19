package X;

import Y.AObjectS155S0100000_17;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SRK, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SRK extends AbsToolbarItemConfiguration {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f2180t;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2181m;
    public final LifecycleOwner n;
    public boolean o;
    public final AObjectS155S0100000_17 p;
    public final AObjectS155S0100000_17 q;
    public final C680160QfL r;
    public final C680160QfL s;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.UploadImage;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        return this.o;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2181m;
    }

    public final InfiniWindowsPreviewApi LJJJJ() {
        return (InfiniWindowsPreviewApi) this.s.getValue(this, f2180t[2]);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final Drawable LJJIJ() {
        Drawable drawable = ContextCompat.getDrawable(LJI(), R.drawable.__res_0x7f082d34);
        if (drawable != null) {
            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJI(), R.color.ConstTextInverse));
            return drawable;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        InterfaceC741680SwN interfaceC741680SwNR5;
        InfiniPackData data;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLJJJJ = LJJJJ();
        if (infiniWindowsPreviewApiLJJJJ != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApiLJJJJ.r5()) != null && (data = interfaceC741680SwNR5.getData()) != null && C760300TlJ.LIZIZ(data)) {
            return R.drawable.__res_0x7f08267c;
        }
        return -1;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0SRK.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0SRK.class, "stickerPanelApi", "getStickerPanelApi()Lcom/ss/android/ugc/aweme/tools/infini/sticker/panel/InfiniStickerPanelApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0SRK.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        f2180t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.UploadImage;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.p);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.q);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        InterfaceC741680SwN interfaceC741680SwNR5;
        InfiniPackData data;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLJJJJ = LJJJJ();
        if (infiniWindowsPreviewApiLJJJJ != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApiLJJJJ.r5()) != null && (data = interfaceC741680SwNR5.getData()) != null && C760300TlJ.LIZIZ(data)) {
            return R.string.__res_0x7f114dee;
        }
        return R.string.__res_0x7f114ded;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        InterfaceC741680SwN interfaceC741680SwNR5;
        InfiniPackData data;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLJJJJ = LJJJJ();
        if (infiniWindowsPreviewApiLJJJJ != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApiLJJJJ.r5()) != null && (data = interfaceC741680SwNR5.getData()) != null && C760300TlJ.LIZIZ(data)) {
            return R.string.__res_0x7f114dee;
        }
        return R.string.__res_0x7f114ded;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        Effect effectLIZLLL;
        InterfaceC741680SwN interfaceC741680SwNR5;
        InfiniPackData data;
        super.onClick(view);
        C1G59.LJIILIIL(C756860Tfl.LIZIZ, "InfiniUploadImageToolbarConfig, onClick call");
        InterfaceC421880GZj interfaceC421880GZjLIZJ = C763150Tpu.LIZIZ.LIZJ();
        if (interfaceC421880GZjLIZJ != null && (effectLIZLLL = interfaceC421880GZjLIZJ.LIZLLL()) != null) {
            boolean z = true;
            C0SPL c0spl = (C0SPL) this.r.getValue(this, f2180t[1]);
            if (c0spl != null) {
                InfiniWindowsPreviewApi infiniWindowsPreviewApiLJJJJ = LJJJJ();
                if (infiniWindowsPreviewApiLJJJJ == null || (interfaceC741680SwNR5 = infiniWindowsPreviewApiLJJJJ.r5()) == null || (data = interfaceC741680SwNR5.getData()) == null || !C760300TlJ.LIZIZ(data)) {
                    z = false;
                }
                c0spl.UY(effectLIZLLL, z);
            }
        }
    }

    public C0SRK(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2181m = diContainer;
        this.n = lifecycleOwner;
        this.o = true;
        C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.p = new AObjectS155S0100000_17(this, 83);
        this.q = new AObjectS155S0100000_17(this, 85);
        this.r = C680170QfM.LIZIZ(diContainer, C0SPL.class);
        this.s = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
    }
}
