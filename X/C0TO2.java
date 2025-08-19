package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.ugc.aweme.creative.BeautyModel;
import com.ss.ugc.aweme.creative.ChallengeModel;
import com.ss.ugc.aweme.creative.ImportModel;
import com.ss.ugc.aweme.creative.MVModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.ShootModel;
import com.ss.ugc.aweme.creative.VideoModel;
import com.ss.ugc.aweme.poi.POIModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TO2, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TO2 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(AwemeDraft draft) {
        List<String> arrayList;
        List listFilterNotNull;
        MvCreateVideoData mvCreateVideoDataLJLJLLL;
        List<AVChallenge> arrayList2;
        List<String> arrayList3;
        List listFilterNotNull2;
        List<String> arrayList4;
        List listFilterNotNull3;
        Intrinsics.checkNotNullParameter(draft, "draft");
        POIModel poi = draft.LJJIJ().getPoi();
        if (poi != null) {
            C750150TNy c750150TNyLJJJJI = draft.LJJJJI();
            Intrinsics.checkNotNull(c750150TNyLJJJJI);
            poi.setPoiId(c750150TNyLJJJJI.LLF());
        }
        BeautyModel beauty = draft.LJJIJ().getBeauty();
        if (beauty != null) {
            C750150TNy c750150TNyLJJJJI2 = draft.LJJJJI();
            Intrinsics.checkNotNull(c750150TNyLJJJJI2);
            String strLJJJJIZL = c750150TNyLJJJJI2.LJJJJIZL();
            if (strLJJJJIZL == null) {
                strLJJJJIZL = "";
            }
            beauty.setEditPageBeautyInfo(strLJJJJIZL);
        }
        ImportModel importModel = draft.LJJIJ().getImport();
        if (importModel != null) {
            C750150TNy c750150TNyLJJJJI3 = draft.LJJJJI();
            Intrinsics.checkNotNull(c750150TNyLJJJJI3);
            importModel.setStickPointMode(c750150TNyLJJJJI3.LLLIZZ());
        }
        ImportModel importModel2 = draft.LJJIJ().getImport();
        if (importModel2 != null) {
            C750150TNy c750150TNyLJJJJI4 = draft.LJJJJI();
            Intrinsics.checkNotNull(c750150TNyLJJJJI4);
            importModel2.setMusicSyncMode(c750150TNyLJJJJI4.LJLJL());
        }
        PublishModel publish = draft.LJJIJ().getPublish();
        if (publish != null) {
            C750150TNy c750150TNyLJJJJI5 = draft.LJJJJI();
            Intrinsics.checkNotNull(c750150TNyLJJJJI5);
            List<String> listLJLIIIL = c750150TNyLJJJJI5.LJLIIIL();
            if (listLJLIIIL == null || (listFilterNotNull3 = CollectionsKt___CollectionsKt.filterNotNull(listLJLIIIL)) == null || (arrayList4 = CollectionsKt___CollectionsKt.toMutableList((Collection) listFilterNotNull3)) == null) {
                arrayList4 = new ArrayList<>();
            }
            publish.setMentionTextList(arrayList4);
        }
        PublishModel publish2 = draft.LJJIJ().getPublish();
        if (publish2 != null) {
            C750150TNy c750150TNyLJJJJI6 = draft.LJJJJI();
            Intrinsics.checkNotNull(c750150TNyLJJJJI6);
            List<String> listLJJLIIIJLJLI = c750150TNyLJJJJI6.LJJLIIIJLJLI();
            if (listLJJLIIIJLJLI == null || (listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(listLJJLIIIJLJLI)) == null || (arrayList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) listFilterNotNull2)) == null) {
                arrayList3 = new ArrayList<>();
            }
            publish2.setHashtagTextList(arrayList3);
        }
        ChallengeModel challenge = draft.LJJIJ().getChallenge();
        if (challenge != null) {
            C750060TNp c750060TNpLJIIZILJ = draft.LJIIZILJ();
            if (c750060TNpLJIIZILJ == null || (arrayList2 = c750060TNpLJIIZILJ.LIZIZ()) == null) {
                arrayList2 = new ArrayList<>();
            }
            challenge.setChallengeList(arrayList2);
        }
        MVModel mv = draft.LJJIJ().getMv();
        if (mv != null) {
            C750150TNy c750150TNyLJJJJI7 = draft.LJJJJI();
            if (c750150TNyLJJJJI7 != null) {
                mvCreateVideoDataLJLJLLL = c750150TNyLJJJJI7.LJLJLLL();
            } else {
                mvCreateVideoDataLJLJLLL = null;
            }
            mv.setMvCreateVideoData(mvCreateVideoDataLJLJLLL);
        }
        VideoModel video = draft.LJJIJ().getVideo();
        if (video != null) {
            video.setHardEncode(draft.LJJJZ());
        }
        ShootModel shoot = draft.LJJIJ().getShoot();
        if (shoot != null) {
            shoot.setStickerId(draft.LLFII());
        }
        ShootModel shoot2 = draft.LJJIJ().getShoot();
        if (shoot2 != null) {
            C750150TNy c750150TNyLJJJJI8 = draft.LJJJJI();
            Intrinsics.checkNotNull(c750150TNyLJJJJI8);
            ArrayList<String> arrayListLJIIL = c750150TNyLJJJJI8.LJIIL();
            if (arrayListLJIIL == null) {
                arrayListLJIIL = new ArrayList<>();
            }
            shoot2.setCameraLensInfo(arrayListLJIIL);
        }
        ShootModel shoot3 = draft.LJJIJ().getShoot();
        if (shoot3 != null) {
            C750150TNy c750150TNyLJJJJI9 = draft.LJJJJI();
            Intrinsics.checkNotNull(c750150TNyLJJJJI9);
            shoot3.setSupportRetake(Boolean.valueOf(c750150TNyLJJJJI9.LLJ()));
        }
        ShootModel shoot4 = draft.LJJIJ().getShoot();
        if (shoot4 != null) {
            C750150TNy c750150TNyLJJJJI10 = draft.LJJJJI();
            Intrinsics.checkNotNull(c750150TNyLJJJJI10);
            shoot4.setPic2videoSource(c750150TNyLJJJJI10.LL());
        }
        ShootModel shoot5 = draft.LJJIJ().getShoot();
        if (shoot5 != null) {
            C750150TNy c750150TNyLJJJJI11 = draft.LJJJJI();
            Intrinsics.checkNotNull(c750150TNyLJJJJI11);
            ArrayList<Integer> arrayListLJJI = c750150TNyLJJJJI11.LJJI();
            if (arrayListLJJI == null) {
                arrayListLJJI = new ArrayList<>();
            }
            shoot5.setCountDownModes(arrayListLJJI);
        }
        ShootModel shoot6 = draft.LJJIJ().getShoot();
        if (shoot6 != null) {
            shoot6.setCurFilerLabels(draft.LJJJJZI());
        }
        ShootModel shoot7 = draft.LJJIJ().getShoot();
        if (shoot7 != null) {
            C750150TNy c750150TNyLJJJJI12 = draft.LJJJJI();
            Intrinsics.checkNotNull(c750150TNyLJJJJI12);
            shoot7.setCurFilterIds(c750150TNyLJJJJI12.LJJJLIIL());
        }
        ShootModel shoot8 = draft.LJJIJ().getShoot();
        if (shoot8 != null) {
            shoot8.setVideoSpeed(draft.LLILL());
        }
        ShootModel shoot9 = draft.LJJIJ().getShoot();
        if (shoot9 != null) {
            C750150TNy c750150TNyLJJJJI13 = draft.LJJJJI();
            Intrinsics.checkNotNull(c750150TNyLJJJJI13);
            shoot9.setCameraIds(c750150TNyLJJJJI13.LJIIJJI());
        }
        ShootModel shoot10 = draft.LJJIJ().getShoot();
        if (shoot10 != null) {
            C750150TNy c750150TNyLJJJJI14 = draft.LJJJJI();
            Intrinsics.checkNotNull(c750150TNyLJJJJI14);
            List<String> listLJLIIL = c750150TNyLJJJJI14.LJLIIL();
            if (listLJLIIL == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listLJLIIL)) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) listFilterNotNull)) == null) {
                arrayList = new ArrayList<>();
            }
            shoot10.setMessageBubbleText(arrayList);
        }
        if (!draft.LLILZIL()) {
            draft.LJJIJ().setCutsame(null);
        }
    }
}
