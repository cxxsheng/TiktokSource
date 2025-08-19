package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.util.PublishPerfMobHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679840Qep {
    @JvmStatic
    public static PublishPerfMobHelper LIZ(FragmentActivity activity, VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        PublishPerfMobHelper publishPerfMobHelper = new PublishPerfMobHelper(activity.getIntent(), model);
        Lifecycle lifecycle = activity.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        lifecycle.addObserver(publishPerfMobHelper);
        return publishPerfMobHelper;
    }
}
