package X;

import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vz8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C819830Vz8 {
    public static final List<String> LIZ = CollectionsKt__CollectionsJVMKt.listOf(BottomBarName.RELATED_SEARCH.getNameValue());

    public static boolean LIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (C19452010wl.LIZIZ.LIZLLL().LJIIIZ(Integer.valueOf(videoItemParams.LJI()), Integer.valueOf(videoItemParams.getPageType()), videoItemParams.getEventType()) && C21629519e6.LJJJJLL(videoItemParams.getAweme()) && C21629519e6.LJJIJL(videoItemParams.getAweme())) {
            return true;
        }
        return false;
    }
}
