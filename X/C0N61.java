package X;

import com.bytedance.android.ec.host.api.core.api.IECImageXService;
import com.bytedance.android.ec.host.api.fresco.IECHostFrescoService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.hybrid.ui.ECImageCustomDiskCacheHelper;
import com.bytedance.android.ec.sdk.ECSdk;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.cache.BufferedDiskCache;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N61, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N61 implements InterfaceC589740Mxt {
    public static final C0N61 LIZIZ = new C0N61();
    public static final IECHostFrescoService LIZJ;

    @Override // X.InterfaceC589740Mxt
    public final Map<String, BufferedDiskCache> LIZIZ() {
        return ImagePipelineFactory.getInstance().getCustomImageBufferedDiskCacheMap();
    }

    static {
        IECHostFrescoService iECHostFrescoService;
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        if (iECHostService != null) {
            iECHostFrescoService = iECHostService.getIECHostFrescoService();
        } else {
            iECHostFrescoService = null;
        }
        LIZJ = iECHostFrescoService;
    }

    @Override // X.InterfaceC589740Mxt
    public final void LIZJ(SimpleDraweeView draweeView, List imageRequests, Object obj) {
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        Intrinsics.checkNotNullParameter(imageRequests, "imageRequests");
        IECImageXService iECImageXService = (IECImageXService) ECSdk.INSTANCE.getService(IECImageXService.class);
        if (iECImageXService != null) {
            iECImageXService.bindImageByRequest(draweeView, imageRequests, null, obj);
        }
    }

    @Override // X.InterfaceC589740Mxt
    public final boolean LIZ(String url, String bizTag, String sceneTag, Function1 function1) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        IECImageXService iECImageXService = (IECImageXService) ECSdk.INSTANCE.getService(IECImageXService.class);
        if (iECImageXService != null) {
            return iECImageXService.downloadByImageX(url, bizTag, sceneTag, null, null, null, function1);
        }
        return false;
    }

    @Override // X.InterfaceC589740Mxt
    public final Pair<List<ImageRequest>, Object> prepareImageRequest(String url, String bizTag, String sceneTag, Function0<? extends Map<String, ? extends Object>> function0) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        IECImageXService iECImageXService = (IECImageXService) ECSdk.INSTANCE.getService(IECImageXService.class);
        if (iECImageXService != null) {
            return iECImageXService.prepareImageRequest(url, bizTag, sceneTag, function0);
        }
        return null;
    }

    @Override // X.InterfaceC589740Mxt
    public final void LJ(List images, Priority priority, String bizTag, String sceneTag, HashMap monitor, String str) {
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        Iterator it = images.iterator();
        while (it.hasNext()) {
            LIZIZ.LJFF((String) it.next(), priority, bizTag, sceneTag, monitor, true, str, null, null);
        }
    }

    @Override // X.InterfaceC589740Mxt
    public final boolean LIZLLL(SimpleDraweeView draweeView, ControllerListener<? super ImageInfo> controllerListener, String url, String str, String str2, HashMap<String, Object> monitor, String str3, Function0<? extends Map<String, ? extends Object>> function0) {
        String strLIZ = str3;
        Intrinsics.checkNotNullParameter(draweeView, "draweeView");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        IECImageXService iECImageXService = (IECImageXService) ECSdk.INSTANCE.getService(IECImageXService.class);
        if (iECImageXService == null) {
            return false;
        }
        LIZIZ.getClass();
        if (strLIZ == null || strLIZ.length() == 0) {
            strLIZ = ECImageCustomDiskCacheHelper.LIZ(str, str2, url);
        }
        return iECImageXService.bindByImageX(draweeView, controllerListener, url, str, str2, monitor, strLIZ, function0);
    }

    @Override // X.InterfaceC589740Mxt
    public final void LJFF(String imageUrl, Priority priority, String bizTag, String sceneTag, HashMap<String, Object> monitor, boolean z, String str, Integer num, Integer num2) {
        String strLIZ = str;
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        IECImageXService iECImageXService = (IECImageXService) ECSdk.INSTANCE.getService(IECImageXService.class);
        if (iECImageXService != null) {
            if (strLIZ == null || strLIZ.length() == 0) {
                strLIZ = ECImageCustomDiskCacheHelper.LIZ(bizTag, sceneTag, imageUrl);
            }
            iECImageXService.preloadImage(imageUrl, priority, bizTag, sceneTag, monitor, z, strLIZ, null, num, num2);
        }
    }
}
