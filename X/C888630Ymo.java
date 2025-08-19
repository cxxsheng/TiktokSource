package X;

import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ymo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888630Ymo {
    public static final boolean LIZ(FeedStructModel feedStructModel) {
        String dataId;
        Intrinsics.checkNotNullParameter(feedStructModel, "<this>");
        CopyOnWriteArrayList<FeedStructModel> children = feedStructModel.getChildren();
        if (children == null || children.isEmpty() || (dataId = feedStructModel.getDataId()) == null || dataId.length() == 0) {
            return false;
        }
        return true;
    }
}
