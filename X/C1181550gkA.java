package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gkA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1181550gkA {
    public static PhotoSearchModel LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (PhotoSearchModel) ViewModelProviders.of(activity).get(PhotoSearchModel.class);
    }
}
