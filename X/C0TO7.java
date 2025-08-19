package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.ugc.aweme.creative.ShootModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TO7, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TO7 {
    public static ShootModel LIZ(AwemeDraft draft) {
        String strLJJJLIIL;
        List<String> arrayList;
        List listFilterNotNull;
        Intrinsics.checkNotNullParameter(draft, "draft");
        ShootModel shootModel = new ShootModel(new ArrayList(), null, 0, null, null, new ArrayList(), null, null, new ArrayList(), null, null, null, null, new ArrayList(), new ArrayList(), null, null, null, null, null, null);
        shootModel.setVideoSegmentsdesc(draft.LLILII());
        shootModel.setLastCameraPosition(draft.LJIJI());
        shootModel.setStickerId(draft.LLFII());
        C750150TNy c750150TNyLJJJJI = draft.LJJJJI();
        Intrinsics.checkNotNull(c750150TNyLJJJJI);
        ArrayList<String> arrayListLJIIL = c750150TNyLJJJJI.LJIIL();
        if (arrayListLJIIL == null) {
            arrayListLJIIL = new ArrayList<>();
        }
        shootModel.setCameraLensInfo(arrayListLJIIL);
        C750150TNy c750150TNyLJJJJI2 = draft.LJJJJI();
        Intrinsics.checkNotNull(c750150TNyLJJJJI2);
        shootModel.setSupportRetake(Boolean.valueOf(c750150TNyLJJJJI2.LLJ()));
        C750150TNy c750150TNyLJJJJI3 = draft.LJJJJI();
        Intrinsics.checkNotNull(c750150TNyLJJJJI3);
        shootModel.setPic2videoSource(c750150TNyLJJJJI3.LL());
        C750150TNy c750150TNyLJJJJI4 = draft.LJJJJI();
        Intrinsics.checkNotNull(c750150TNyLJJJJI4);
        ArrayList<Integer> arrayListLJJI = c750150TNyLJJJJI4.LJJI();
        if (arrayListLJJI == null) {
            arrayListLJJI = new ArrayList<>();
        }
        shootModel.setCountDownModes(arrayListLJJI);
        shootModel.setCurFilerLabels(draft.LJJJJZI());
        C750150TNy c750150TNyLJJJJI5 = draft.LJJJJI();
        if (c750150TNyLJJJJI5 != null) {
            strLJJJLIIL = c750150TNyLJJJJI5.LJJJLIIL();
        } else {
            strLJJJLIIL = null;
        }
        shootModel.setCurFilterIds(strLJJJLIIL);
        shootModel.setVideoSpeed(draft.LLILL());
        C750150TNy c750150TNyLJJJJI6 = draft.LJJJJI();
        Intrinsics.checkNotNull(c750150TNyLJJJJI6);
        shootModel.setCameraIds(c750150TNyLJJJJI6.LJIIJJI());
        C750150TNy c750150TNyLJJJJI7 = draft.LJJJJI();
        Intrinsics.checkNotNull(c750150TNyLJJJJI7);
        List<String> listLJLIIL = c750150TNyLJJJJI7.LJLIIL();
        if (listLJLIIL == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listLJLIIL)) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listFilterNotNull)) == null) {
            arrayList = new ArrayList<>();
        }
        shootModel.setMessageBubbleText(arrayList);
        return shootModel;
    }
}
