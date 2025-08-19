package X;

import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.Mode;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M5S, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M5S {
    public static final List<MediaModel> LIZ(List<MediaModel> list, Mode mode) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(mode, "mode");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            MediaModel mediaModel = (MediaModel) obj;
            int i = C0M5R.LIZ[mode.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3 || mediaModel.isImage() || mediaModel.isGif()) {
                    }
                } else if (mediaModel.isVideo()) {
                }
            }
            arrayList.add(obj);
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }
}
