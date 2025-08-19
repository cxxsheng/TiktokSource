package X;

import com.bytedance.android.ec.core.imagex.ECImageTrackHandler$onFinalImageSet$1;
import com.bytedance.android.ec.core.imagex.ECImageTrackHandlerKt$launchSubContext$1;
import com.bytedance.android.ec.core.imagex.ImageExperiments;
import com.bytedance.android.ec.core.imagex.opt.ECImageMultiSizeReuseOpt;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* renamed from: X.0OL0, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OL0 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Object obj, ImageRequest imageRequest, Object obj2) {
        ImageExperiments.LIZ.getClass();
        if (((Boolean) ImageExperiments.LJ.getValue()).booleanValue()) {
            C621980OKz.LIZ.getClass();
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getUnconfined(), null, new ECImageTrackHandlerKt$launchSubContext$1(new ECImageTrackHandler$onFinalImageSet$1(obj2, obj, imageRequest, System.currentTimeMillis(), null), null), 2, null);
        }
        ECImageMultiSizeReuseOpt.LIZ.getClass();
        if (ECImageMultiSizeReuseOpt.LIZLLL() && (obj instanceof ImageInfo) && imageRequest != null && (obj2 instanceof C1886280z4p)) {
            ECImageMultiSizeReuseOpt.LJIIIZ((C1886280z4p) obj2, imageRequest, (ImageInfo) obj);
        }
    }
}
