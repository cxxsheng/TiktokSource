package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.SystemClock;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0z15, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1883960z15 extends C1883970z16 {
    public boolean LIZ;
    public long LIZIZ;

    @Override // X.C1883970z16, com.facebook.drawee.controller.ControllerListener
    public final /* bridge */ /* synthetic */ void onFinalImageSet(String str, Object obj, Animatable animatable) {
        onFinalImageSet(str, (ImageInfo) obj, animatable);
    }

    @Override // X.C1883970z16
    /* renamed from: LIZIZ */
    public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) throws JSONException {
        if (!this.LIZ) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jElapsedRealtime - this.LIZIZ);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("virtual_avatar_download_duration", jSONObject, "com.ss.android.ugc.aweme.clonex.CloneXAnimAvatarDownloadMonitor", "com.ss.android.ugc.aweme.clonex.CloneXAnimAvatarDownloadMonitor", "onFinalImageSet", "(Ljava/lang/String;Lcom/facebook/imagepipeline/image/ImageInfo;Landroid/graphics/drawable/Animatable;)V", "0");
        }
    }

    @Override // X.C1883970z16, com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
    public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
        Uri sourceUri;
        super.onRequestStart(imageRequest, obj, str, z);
        if (imageRequest != null && (sourceUri = imageRequest.getSourceUri()) != null) {
            this.LIZ = ImagePipelineFactory.getInstance().getMainFileCache().hasKey(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequestBuilder.newBuilderWithSource(sourceUri).build(), null));
        }
        this.LIZIZ = SystemClock.elapsedRealtime();
    }
}
