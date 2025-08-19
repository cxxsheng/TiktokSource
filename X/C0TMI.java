package X;

import android.app.Activity;
import android.content.Intent;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.ui.common.PublishActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TMI, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TMI {
    public static Intent LIZ(Activity activity, PublishPageParams params) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!params.LIZ()) {
            return null;
        }
        Intent intent = new Intent(activity, (Class<?>) PublishActivity.class);
        C0TJX.LIZJ(intent, params);
        return intent;
    }
}
