package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.performance.MaterialProcessPipeline;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m6p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1387800m6p {
    public void LIZIZ() {
    }

    public void LIZJ(AbstractC1387760m6l event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public static void LIZ(String file, int i, MaterialProcessPipeline pipeline) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(pipeline, "pipeline");
        if (TextUtils.isEmpty(file)) {
            return;
        }
        MyMediaModel myMediaModel = new MyMediaModel(0L);
        myMediaModel.setFileLocalUriPath(file);
        myMediaModel.setType(i);
        pipeline.LIZ(new C702810Ram(myMediaModel, false, null, false));
    }
}
