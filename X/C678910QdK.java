package X;

import Y.ARunnableS352S0100000_16;
import android.graphics.drawable.Animatable;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.property.RecordAlbumIconLoadOpti;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.widget.UploadButton;
import t.TimonTransmit;

/* renamed from: X.0QdK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C678910QdK extends BaseControllerListener<ImageInfo> {
    public final /* synthetic */ UploadButton LIZ;

    public C678910QdK(UploadButton uploadButton) {
        this.LIZ = uploadButton;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onSubmit(String str, Object obj) {
        super.onSubmit(str, obj);
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
        this.LIZ.i = false;
        C1G59.LJIIIIZZ(C418110GKw.LIZIZ, "AlbumIconPreload load cache failed", th);
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
        UploadButton uploadButton = this.LIZ;
        uploadButton.LIZIZ(uploadButton.k, true);
        AVPerformance.a.step("tool_performance_record_album_cover_loaded_time", "showCache");
        if (RecordAlbumIconLoadOpti.LJII) {
            TimonTransmit.android_view_View_postDelayed(this.LIZ.c, new ARunnableS352S0100000_16(this, 22), 500L);
        } else {
            this.LIZ.i = false;
        }
    }
}
