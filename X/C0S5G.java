package X;

import Y.AObjectS155S0100000_17;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.tools.imagetemplate.CreativeImageTemplateService;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0S5G, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S5G extends AbsToolbarItemConfiguration {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f2138t;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2139m;
    public final LifecycleOwner n;
    public final C680150QfK o;
    public final Lazy p;
    public boolean q;
    public final AObjectS155S0100000_17 r;
    public final AObjectS155S0100000_17 s;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return R.string.__res_0x7f1129e7;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        return R.drawable.__res_0x7f08331a;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f1129e7;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.IMAGE_TEMPLATE;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2139m;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        C2268221DjV.LIZ().LJJIJIIJI();
        return CreativeImageTemplateService.LIZ.LJI();
    }

    public final VideoPublishEditModel LJJJJ() {
        return (VideoPublishEditModel) this.o.getValue(this, f2138t[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0S5G.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        f2138t = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.IMAGE_TEMPLATE;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.r);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.s);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        VideoPublishEditModel videoPublishEditModelLJJJJ = LJJJJ();
        List<String> list = VideoPublishEditModelExtKt.LIZ;
        Intrinsics.checkNotNullParameter(videoPublishEditModelLJJJJ, "<this>");
        if (C676680QZj.LIZ() && LJJJJ().isInCoverEditPage() && this.p.getValue() != null && this.q) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        C1G59.LJIILIIL(C20845416av.LIZIZ, "click image template");
        if (LJJJJ().isInCoverEditPage()) {
            InterfaceC719890S5o interfaceC719890S5o = (InterfaceC719890S5o) this.p.getValue();
            if (interfaceC719890S5o != null) {
                interfaceC719890S5o.We();
                return;
            }
            return;
        }
        ImageTemplateParams imageTemplateParamsLIZ = C0S51.LIZ(LJJJJ());
        if (imageTemplateParamsLIZ == null) {
            return;
        }
        C2268221DjV.LIZ().LJJIJIIJI();
        CreativeImageTemplateService creativeImageTemplateService = CreativeImageTemplateService.LIZ;
        creativeImageTemplateService.LJIIJ(imageTemplateParamsLIZ, LJJJJ().musicId);
        C2268221DjV.LIZ().LJJIJIIJI();
        FragmentActivity fragmentActivityLJI = LJI();
        Intrinsics.checkNotNull(fragmentActivityLJI);
        creativeImageTemplateService.LJIILIIL(fragmentActivityLJI, imageTemplateParamsLIZ);
    }

    public C0S5G(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2139m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.p = GamoraAlsExtKt.LIZIZ(this, InterfaceC719890S5o.class);
        this.q = true;
        this.r = new AObjectS155S0100000_17(this, 153);
        this.s = new AObjectS155S0100000_17(this, 156);
    }
}
