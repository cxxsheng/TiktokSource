package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.shortvideo.UploadPermissionChangeFallback;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.utils.StoryPublishPermissionChecker;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TFa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747830TFa {
    public static final void LIZ(int i) {
        if (UploadPermissionChangeFallback.isEnable()) {
            String stackTraceString = Log.getStackTraceString(new Exception());
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPermission");
            sb.append(i);
            sb.append(' ');
            sb.append(stackTraceString);
            C1G59.LJI(c1339120kqJ, StringBuilderCache.release(sb));
            Lazy lazy = StoryPublishPermissionChecker.LIZ;
            if (StoryPublishPermissionChecker.LIZIZ()) {
                StoryPublishPermissionChecker.LIZJ.add(stackTraceString);
            }
        }
    }

    public static final void LIZIZ(EditPermissionModel model, String creationId) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        LIZ(C748930TJg.LJ(new C745360T5n(AwemePermissionDependScene.BIZ_LOG, creationId), model));
    }
}
