package X;

import android.graphics.drawable.Animatable;
import com.facebook.drawee.controller.BaseControllerListener;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.widget.UploadButton;

/* renamed from: X.0QdN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C678940QdN extends BaseControllerListener {
    public final /* synthetic */ UploadButton LIZ;

    public C678940QdN(UploadButton uploadButton) {
        this.LIZ = uploadButton;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
        this.LIZ.LIZIZ(-1, false);
        AVPerformance.a.end("tool_performance_record_album_cover_loaded_time", "onFinalImageSet");
    }
}
