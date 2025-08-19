package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gkC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1181570gkC {
    public static PhotoSearchModelV1 LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (PhotoSearchModelV1) ViewModelProviders.of(activity).get(PhotoSearchModelV1.class);
    }
}
