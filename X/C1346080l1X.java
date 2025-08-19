package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l1X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346080l1X {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final List<String> LIZ(List<String> urlList, Aweme aweme, Video video) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        ArrayList arrayList = new ArrayList();
        for (String str : urlList) {
            if (video != null) {
                strLIZ = C20737715ye.LIZIZ(str, video);
            } else {
                strLIZ = C20737715ye.LIZ(aweme, str);
            }
            if (strLIZ != null) {
                arrayList.add(strLIZ);
            }
        }
        return arrayList;
    }
}
