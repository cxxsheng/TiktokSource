package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03nX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C992003nX implements QModel {
    public final FragmentActivity a;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final ShareFissionFeedVM LIZ() {
        C992703ne c992703ne = ShareFissionFeedVM.s;
        return C992203nZ.LIZ(this.a);
    }

    public C992003nX(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
    }
}
