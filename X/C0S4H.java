package X;

import Y.AObjectS155S0100000_17;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.gamora.editor.image.adapter.ImageEditHelper;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0S4H, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S4H extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] v;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2136m;
    public final LifecycleOwner n;
    public final C680150QfK o;
    public final C680160QfL p;
    public final C680160QfL q;
    public final C680160QfL r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS155S0100000_17 f2137t;
    public final AObjectS155S0100000_17 u;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return R.string.__res_0x7f110760;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return OptimizeEditToolbarLocalPosition.AUTO_ENHANCE;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2136m;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        if (LJJJJ().autoEnhanceOn) {
            return R.string.__res_0x7f110764;
        }
        return R.string.__res_0x7f110763;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        if (LJJJJ().autoEnhanceOn) {
            return R.drawable.__res_0x7f083315;
        }
        return R.drawable.__res_0x7f083313;
    }

    public final VideoPublishEditModel LJJJJ() {
        return (VideoPublishEditModel) this.o.getValue(this, v[0]);
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        C0UCM c0ucmLJIIJ = LJIIJ();
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.AUTO_ENHANCE;
        MutableLiveData mutableLiveDataBd1 = c0ucmLJIIJ.bd1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.f2137t);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(optimizeEditToolbarLocalPosition);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.u);
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJJI() {
        boolean z;
        VideoPublishEditModel model = LJJJJ();
        Intrinsics.checkNotNullParameter(model, "model");
        String str = C1390140mAb.LIZ;
        if (C0SD0.LIZJ() && !model.isTextMode) {
            z = true;
        } else {
            z = false;
        }
        model.isSupportHDR = z;
        if (z && this.s) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0S4H.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0S4H.class, "editAutoEnhanceApi", "getEditAutoEnhanceApi()Lcom/ss/android/ugc/gamora/editor/enhance/EditAutoEnhanceApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0S4H.class, "imageSceneAdapter", "getImageSceneAdapter()Lcom/ss/android/ugc/aweme/privewedit/adapter/IImageEditItemSceneAdapter;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C0S4H.class, "imageEditHelper", "getImageEditHelper()Lcom/ss/android/ugc/gamora/editor/image/adapter/ImageEditHelper;", 0);
        Reflection.property1(propertyReference1Impl4);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        int i;
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        boolean z = !LJJJJ().autoEnhanceOn;
        if (view != null) {
            Context context = view.getContext();
            if (z) {
                i = R.string.__res_0x7f110762;
            } else {
                i = R.string.__res_0x7f110761;
            }
            C1473905j4.LIZ(view, context.getString(i));
        }
        int i2 = 2;
        if (LJJJJ().isImageEditMode()) {
            LJJJJ().autoEnhanceOn = z;
            int i3 = 0;
            for (Object obj : LJJJJ().getImageAlbumData().getImageAlbumItems()) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                ((ImageEditBean) obj).getHdrInfo().setEnableHDRNet(!r0.getHdrInfo().getEnableHDRNet());
                i3 = i4;
            }
            C680160QfL c680160QfL = this.q;
            KProperty<?>[] kPropertyArr = v;
            C0S4I c0s4i = (C0S4I) c680160QfL.getValue(this, kPropertyArr[2]);
            if (c0s4i != null) {
                c0s4i.g8(true);
            }
            ImageEditHelper imageEditHelper = (ImageEditHelper) this.r.getValue(this, kPropertyArr[3]);
            if (imageEditHelper != null) {
                imageEditHelper.LJIIJJI();
            }
            ImageEditHelper imageEditHelper2 = (ImageEditHelper) this.r.getValue(this, kPropertyArr[3]);
            if (imageEditHelper2 != null) {
                ImageEditHelper.LJIIIZ(imageEditHelper2);
            }
            LJIILLIIL(true);
            VideoEditPageMobHelper.LJJIJIIJI(LJJJJ());
            return;
        }
        InterfaceC718560S0l interfaceC718560S0l = (InterfaceC718560S0l) this.p.getValue(this, v[1]);
        if (interfaceC718560S0l != null) {
            interfaceC718560S0l.Rd(z);
        }
        if (!z) {
            i2 = 1;
        }
        LIZJ(i2, true);
        VideoEditPageMobHelper.LJJIJIIJI(LJJJJ());
    }

    public C0S4H(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2136m = diContainer;
        this.n = lifecycleOwner;
        this.o = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.p = C680170QfM.LIZIZ(diContainer, InterfaceC718560S0l.class);
        this.q = C680170QfM.LIZIZ(diContainer, C0S4I.class);
        this.r = C680170QfM.LIZIZ(diContainer, ImageEditHelper.class);
        this.s = true;
        this.f2137t = new AObjectS155S0100000_17(this, 132);
        this.u = new AObjectS155S0100000_17(this, 138);
    }
}
