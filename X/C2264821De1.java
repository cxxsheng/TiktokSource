package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1De1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264821De1 {
    public static final ICastService LIZ = ICastService.LIZ.getInstance();

    public static boolean LJ() {
        Boolean value = C2264801Ddz.LIZIZ.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool) && !Intrinsics.areEqual(C2264801Ddz.LJIIIZ.getValue(), bool)) {
            return false;
        }
        return true;
    }

    public static boolean LIZ() {
        if (!Intrinsics.areEqual(C2264801Ddz.LJIIIZ.getValue(), Boolean.TRUE)) {
            C20848816bT<Integer> c20848816bT = C2264801Ddz.LJIIJ;
            Integer value = c20848816bT.getValue();
            if (value == null || value.intValue() != 5) {
                Integer value2 = c20848816bT.getValue();
                if (value2 != null && value2.intValue() == 4) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public static List LIZIZ(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Aweme aweme = (Aweme) obj;
            ICastService iCastService = LIZ;
            if (iCastService.LJIIIIZZ(aweme) && iCastService.LJIILLIIL(aweme)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public static String LIZLLL(Aweme aweme) {
        VideoUrlModel playAddr;
        String originUri;
        if (aweme == null) {
            return "";
        }
        if (aweme.isCopyRightLongVideo()) {
            return C20123913hq.LIZ(aweme);
        }
        Video video = aweme.getVideo();
        if (video == null || (playAddr = video.getPlayAddr()) == null || (originUri = playAddr.getOriginUri()) == null) {
            return "";
        }
        return originUri;
    }

    public static boolean LJFF(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return CollectionsKt__CollectionsKt.mutableListOf("homepage_hot", "landscape_mode", "personal_homepage", "personal_homepage_landscape_mode", "others_homepage", "others_homepage_landscape_mode", "compilation_play", "compilation_play_landscape_mode", "search_result", "general_search").contains(enterFrom);
    }

    public static C2264901De9 LIZJ(Long l, Aweme aweme) {
        return C1671140tTp.LIZ(aweme, new ALambdaS520S0200000_48(l, aweme, 105));
    }
}
