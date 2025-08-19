package X;

import com.bytedance.ug.sdk.luckybird.incentive.component.pendant.PendantAnimationViewType;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fW4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134370fW4 {
    public static final C1134720fWd LIZ(C1133690fUy c1133690fUy) {
        String strLIZ;
        C1133050fTw c1133050fTwLJFF;
        C1135700fYD c1135700fYDLIZ;
        C1134280fVv c1134280fVvLIZJ;
        C1134320fVz c1134320fVzLIZLLL;
        C1134380fW5 c1134380fW5LJFF;
        long j;
        C1134410fW8 c1134410fW8;
        String str;
        C1134320fVz c1134320fVzLIZLLL2;
        C1134380fW5 c1134380fW5LJFF2;
        C1134320fVz c1134320fVzLIZLLL3;
        C1134280fVv c1134280fVvLIZJ2 = c1133690fUy.LIZJ();
        if (c1134280fVvLIZJ2 != null && (c1134320fVzLIZLLL3 = c1134280fVvLIZJ2.LIZLLL()) != null) {
            strLIZ = c1134320fVzLIZLLL3.LIZ();
        } else {
            strLIZ = null;
        }
        if (Intrinsics.areEqual(strLIZ, "count_down") && ((c1134280fVvLIZJ = c1133690fUy.LIZJ()) == null || (c1134320fVzLIZLLL2 = c1134280fVvLIZJ.LIZLLL()) == null || (c1134380fW5LJFF2 = c1134320fVzLIZLLL2.LJFF()) == null || c1134380fW5LJFF2.LIZJ() == null)) {
            if (c1133690fUy.LJI() == null) {
                c1133690fUy.LJIIIZ(new C1133810fVA(false, null));
            } else {
                C1133810fVA c1133810fVALJI = c1133690fUy.LJI();
                if (c1133810fVALJI != null) {
                    c1133810fVALJI.LIZIZ(false);
                }
            }
            C1134280fVv c1134280fVvLIZJ3 = c1133690fUy.LIZJ();
            if (c1134280fVvLIZJ3 != null && (c1134320fVzLIZLLL = c1134280fVvLIZJ3.LIZLLL()) != null && (c1134380fW5LJFF = c1134320fVzLIZLLL.LJFF()) != null) {
                Map map = (Map) GsonUtil.fromJson(c1133690fUy.LIZ(), new TypeToken<Map<String, ? extends String>>() { // from class: X.088H
                }.getType());
                if (map != null && (str = (String) map.get("capsule_count_down")) != null) {
                    j = Long.parseLong(str);
                } else {
                    j = 0;
                }
                c1134380fW5LJFF.LJIILJJIL(new C780390Ucc(Long.valueOf(j * 1000)));
                List<C1134410fW8> listLJIIJJI = c1134380fW5LJFF.LJIIJJI();
                if (listLJIIJJI != null && (c1134410fW8 = (C1134410fW8) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI)) != null) {
                    c1134380fW5LJFF.LJIILL(Integer.valueOf((int) c1134410fW8.LJ()));
                    c1134380fW5LJFF.LJIILIIL(c1134410fW8.LIZLLL());
                    c1134380fW5LJFF.LJIILLIIL(Boolean.valueOf(c1134410fW8.LIZIZ()));
                }
                c1134380fW5LJFF.LJIJI();
            }
        }
        ArrayList arrayList = new ArrayList();
        C1134350fW2 c1134350fW2LJ = c1133690fUy.LJ();
        if (c1134350fW2LJ != null && (c1133050fTwLJFF = c1134350fW2LJ.LJFF()) != null && (c1135700fYDLIZ = c1133050fTwLJFF.LIZ()) != null) {
            arrayList.add(new C1134810fWm(PendantAnimationViewType.CENTER_LOTTIE.getViewType(), new C1135710fYE(new C1135880fYV(c1135700fYDLIZ, null, 30), null, null, false, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR)));
        }
        return new C1134720fWd(c1133690fUy, arrayList, 4);
    }
}
