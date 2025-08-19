package X;

import X.C1275970jCS;
import X.C1375930lng;
import Y.AObjectS288S0100000_18;
import android.app.Application;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Size;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0TyC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768290TyC extends LogicComponent<InterfaceC768210Ty4> implements InterfaceC680210QfQ, InterfaceC768210Ty4, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final MutableLiveData<C1375930lng> f;
    public final String g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC768210Ty4
    public final MutableLiveData Qk0() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        MutableLiveData mutableLiveDataRl0;
        super.onCreate();
        InterfaceC764340Trp interfaceC764340Trp = (InterfaceC764340Trp) this.e.getValue(this, h[3]);
        if (interfaceC764340Trp != null && (mutableLiveDataRl0 = interfaceC764340Trp.Rl0()) != null) {
            mutableLiveDataRl0.observe(this, new AObjectS288S0100000_18(this, 87));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C768290TyC.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C768290TyC.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C768290TyC.class, "processApi", "getProcessApi()Lcom/ss/android/ugc/aweme/tools/infini/erase/EditEraseProcessApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C768290TyC.class, "cropSupportDataApi", "getCropSupportDataApi()Lcom/ss/android/ugc/aweme/tools/infini/aienhance/utils/CropSupportDataApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public C768290TyC(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC1375810lnU.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC764340Trp.class);
        this.f = new MutableLiveData<>();
        this.g = "InfiniEditSourceInfoComponent";
    }

    public final void s0(C1375920lnf c1375920lnf) {
        if (!CreativeLoginDSLKt.LJIIIIZZ()) {
            Application applicationLIZIZ = C2268221DjV.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
            if (NetworkUtils.isNetworkAvailable(applicationLIZIZ)) {
                C680160QfL c680160QfL = this.d;
                KProperty<?>[] kPropertyArr = h;
                InterfaceC1375810lnU interfaceC1375810lnU = (InterfaceC1375810lnU) c680160QfL.getValue(this, kPropertyArr[2]);
                if (interfaceC1375810lnU != null) {
                    String creationId = ((BaseShortVideoContext) this.c.getValue(this, kPropertyArr[1])).getEditContextModel().getCreationId();
                    if (creationId == null) {
                        creationId = C500380Jd3.LIZ();
                    }
                    interfaceC1375810lnU.Wu0(new C1375770lnQ(creationId, C1375880lnb.LIZIZ(c1375920lnf), c1375920lnf.LIZJ), new AbstractC1375790lnS() { // from class: X.0lnT
                        @Override // X.AbstractC1375790lnS
                        public final void LIZ(String uuid, C1375900lnd c1375900lnd, String str) {
                            Intrinsics.checkNotNullParameter(uuid, "uuid");
                        }
                    });
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.String] */
    @Override // X.InterfaceC768210Ty4
    public final void Xa1(final C768190Ty2 listener) {
        Object next;
        Pair<String, Integer> resourceInfo;
        ?? first;
        boolean z;
        String cropOriginPath;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = h;
        InterfaceC741680SwN interfaceC741680SwNR5 = ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[0])).r5();
        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) interfaceC741680SwNR5.getData().getOriginDataList());
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = infiniClipOriginalData.getDraftDirFilePath();
        if (C0TWZ.LIZJ(((CreationData) this.c.getValue(this, kPropertyArr[1])).getLivePhotoModel()) || C760580Tll.LJI(interfaceC741680SwNR5)) {
            Iterator<T> it = interfaceC741680SwNR5.getEditor().LJIIJ().LLJ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((InterfaceC732090Sgu) next).getResourceInfo().getSecond().intValue() == 1) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) next;
            if (interfaceC732090Sgu != null && (resourceInfo = interfaceC732090Sgu.getResourceInfo()) != null && (first = resourceInfo.getFirst()) != 0) {
                objectRef.element = first;
            }
        }
        CharSequence charSequence = (CharSequence) objectRef.element;
        if (charSequence != null && charSequence.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            listener.onFailed("主轨资源不合法");
            return;
        }
        final PreviewRenderInfo previewInfo = interfaceC741680SwNR5.getEditor().LJIIJ().LJJIII().getPreviewInfo();
        T t2 = objectRef.element;
        if (!TextUtils.isEmpty(interfaceC741680SwNR5.getData().getEraseData().getOriginFilePath()) && Intrinsics.areEqual(interfaceC741680SwNR5.getData().getEraseData().getOriginFilePath(), t2) && !TextUtils.isEmpty(interfaceC741680SwNR5.getData().getEraseData().getCropOriginPath())) {
            cropOriginPath = interfaceC741680SwNR5.getData().getEraseData().getCropOriginPath();
        } else {
            cropOriginPath = (String) objectRef.element;
        }
        if (cropOriginPath != null && cropOriginPath.length() != 0) {
            C1375930lng value = this.f.getValue();
            if (value != null && Intrinsics.areEqual(value.LIZ, objectRef.element) && Intrinsics.areEqual(value.LIZ(), cropOriginPath)) {
                s0(new C1375920lnf((String) objectRef.element, cropOriginPath, cropOriginPath, cropOriginPath, (WeakReference) null, (Size) null, (Size) null, (Size) null, (Size) null, (String) null, 2032));
                listener.LIZ(value);
                return;
            }
            s0(new C1375920lnf((String) objectRef.element, cropOriginPath, cropOriginPath, cropOriginPath, (WeakReference) null, (Size) null, (Size) null, (Size) null, (Size) null, (String) null, 2032));
            final Pair pairLIZLLL = C527310KfO.LIZLLL(cropOriginPath);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new File(cropOriginPath));
            lightenImageRequestBuilderLoad.with(C2268221DjV.LIZIZ());
            final String str = cropOriginPath;
            lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: com.ss.android.ugc.aweme.tools.infini.erase.EditEraseSourceInfoComponent$getSourceInfo$3
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS849S0100000_18(listener, 629));
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS543S0200000_18(listener, th, 60));
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    C1275970jCS.LIZ(bitmap);
                    if (bitmap != null) {
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS292S0300000_18(this, new C1375930lng(objectRef.element, str, bitmap, new Size(bitmap.getWidth(), bitmap.getHeight()), new Size(pairLIZLLL.getFirst().intValue(), pairLIZLLL.getSecond().intValue()), new Size(previewInfo.getRenderCanvasWidth(), previewInfo.getRenderCanvasHeight()), new Size(pairLIZLLL.getFirst().intValue(), pairLIZLLL.getSecond().intValue())), listener, 52));
                    } else {
                        ThreadExtensionKt.LIZLLL(0L, new ALambdaS849S0100000_18(listener, 630));
                    }
                }
            });
            return;
        }
        listener.onFailed("主轨资源不合法");
    }
}
