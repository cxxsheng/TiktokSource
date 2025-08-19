package X;

import com.ss.android.ugc.cut_ui.MediaItem;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lIC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1356410lIC {
    public static final boolean LIZ(C1377920lqt c1377920lqt) {
        Intrinsics.checkNotNullParameter(c1377920lqt, "<this>");
        List<MediaItem> list = c1377920lqt.LJIIJ;
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            for (MediaItem mediaItem : list) {
                if (mediaItem.g == 0) {
                    String str = mediaItem.h;
                    if (str != null && str.length() != 0) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }
}
