package X;

import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleResourceManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.ratio.PreviewRatioConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.NCChooseEditActivityParams;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0U0i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC769490U0i extends AbstractC770800U5j implements PreviewApiComponent {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final C680150QfK b;
    public final MutableLiveData<PreviewRatioConfig> c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;

    @Override // com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.PreviewApiComponent
    public final MutableLiveData Yc() {
        return this.c;
    }

    public final AbstractC765770Tu8 LLJJIJIIJIL() {
        return (AbstractC765770Tu8) this.d.getValue(this, k[1]);
    }

    public final ICoverEditData LLJJIJIL() {
        return (ICoverEditData) this.e.getValue(this, k[2]);
    }

    public final C765800TuB LLJJJ() {
        return (C765800TuB) this.i.getValue(this, k[6]);
    }

    public final NewCoverMob LLJJJIL() {
        return (NewCoverMob) this.j.getValue(this, k[7]);
    }

    public final NCChooseEditActivityParams LLJJL() {
        return (NCChooseEditActivityParams) this.f.getValue(this, k[3]);
    }

    public final InterfaceC769530U0m LLJLIL() {
        return (InterfaceC769530U0m) this.h.getValue(this, k[5]);
    }

    public final PreviewNleResourceManager LLJLLIL() {
        return (PreviewNleResourceManager) this.g.getValue(this, k[4]);
    }

    @Override // com.bytedance.scene.Scene
    public void onDestroyView() {
        super.onDestroyView();
        LLJLIL().release();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AbstractC769490U0i.class, "previewApiComponent", "getPreviewApiComponent$tools_creative_camera_edit_release()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/preview/PreviewApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AbstractC769490U0i.class, "config", "getConfig$tools_creative_camera_edit_release()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/Config;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AbstractC769490U0i.class, "mModel", "getMModel$tools_creative_camera_edit_release()Lcom/ss/android/ugc/aweme/shortvideo/newcover/ICoverEditData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AbstractC769490U0i.class, "params", "getParams$tools_creative_camera_edit_release()Lcom/ss/android/ugc/aweme/shortvideo/newcover/NCChooseEditActivityParams;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AbstractC769490U0i.class, "previewNLEResourceManager", "getPreviewNLEResourceManager$tools_creative_camera_edit_release()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/nle/PreviewNleResourceManager;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AbstractC769490U0i.class, "previewNLEImageRender", "getPreviewNLEImageRender$tools_creative_camera_edit_release()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/nle/IPreviewNleImageRender;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(AbstractC769490U0i.class, "newCoverEditContext", "getNewCoverEditContext$tools_creative_camera_edit_release()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/NewCoverEditContext;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(AbstractC769490U0i.class, "newCoverMob", "getNewCoverMob$tools_creative_camera_edit_release()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/utils/NewCoverMob;", 0);
        Reflection.property1(propertyReference1Impl8);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC769490U0i(ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.b = C680170QfM.LIZ(this.a, PreviewApiComponent.class);
        this.c = new MutableLiveData<>();
        this.d = C680170QfM.LIZ(this.a, AbstractC765770Tu8.class);
        this.e = C680170QfM.LIZ(this.a, ICoverEditData.class);
        this.f = C680170QfM.LIZ(this.a, NCChooseEditActivityParams.class);
        this.g = C680170QfM.LIZ(this.a, PreviewNleResourceManager.class);
        this.h = C680170QfM.LIZ(this.a, InterfaceC769530U0m.class);
        this.i = C680170QfM.LIZ(this.a, C765800TuB.class);
        this.j = C680170QfM.LIZ(this.a, NewCoverMob.class);
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "AbsPreviewScene_<init>_uiHandler");
    }
}
