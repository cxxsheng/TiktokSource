package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautyMetadata;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordScene;
import com.ss.ugc.aweme.creative.BeautyModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RXh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701620RXh {
    public static final /* synthetic */ int LIZ = 0;

    public static EditPermissionModel LIZLLL(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        shortVideoContext.getClass();
        EditPermissionModel editPermissionModel = new EditPermissionModel();
        AwemePermissionModifierTag awemePermissionModifierTag = AwemePermissionModifierTag.CAMERA_INIT;
        String str = shortVideoContext.F;
        Intrinsics.checkNotNullExpressionValue(str, "getCreationId(...)");
        C1FTD c1ftd = new C1FTD(awemePermissionModifierTag, str, null);
        C748930TJg.LJIIJ(shortVideoContext.V0, c1ftd, editPermissionModel);
        String str2 = shortVideoContext.F;
        Intrinsics.checkNotNullExpressionValue(str2, "getCreationId(...)");
        C747830TFa.LIZIZ(editPermissionModel, str2);
        List arrayList = shortVideoContext.b1;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        C748930TJg.LJII(c1ftd, editPermissionModel, arrayList);
        List arrayList2 = shortVideoContext.g1;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        C748930TJg.LJIIIZ(c1ftd, editPermissionModel, arrayList2);
        editPermissionModel.setAllowRecommend(shortVideoContext.p1);
        return editPermissionModel;
    }

    public static BeautyModel LIZ(ShortVideoContext shortVideoContext, ShortVideoSegments durings) {
        Intrinsics.checkNotNullParameter(durings, "durings");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        BeautyModel beautyModel = new BeautyModel(null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, new ArrayList(), 0, 0, -1, new ArrayList(), null);
        beautyModel.setFaceBeauty(com.ss.android.ugc.aweme.property.BeautyModel.LIZ());
        ArrayList<BeautyMetadata> arrayListLIZIZ = RecordScene.LIZIZ(durings);
        Intrinsics.checkNotNullExpressionValue(arrayListLIZIZ, "getBeautyMetadatas(...)");
        beautyModel.setBeautyMetaData(arrayListLIZIZ);
        beautyModel.setBeautyType(shortVideoContext.b.H);
        return beautyModel;
    }

    public static EditChallengeModel LIZIZ(ShortVideoContext shortVideoContext, ShortVideoSegments durings) {
        Intrinsics.checkNotNullParameter(durings, "durings");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        EditChallengeModel editChallengeModel = new EditChallengeModel();
        List<AVChallenge> listLIZIZ = C701920RYl.LIZIZ(shortVideoContext, durings);
        Intrinsics.checkNotNull(listLIZIZ);
        editChallengeModel.setChallengeList(listLIZIZ);
        ChallengeCenter challengeCenter = shortVideoContext.P0;
        if (challengeCenter != null) {
            Iterator<AVChallenge> it = challengeCenter.getChallenges(IChallengeCenter.Type.EFFECT).iterator();
            while (it.hasNext()) {
                challengeCenter.removeChallenge(it.next());
            }
            challengeCenter.offerChallenges(IChallengeCenter.Type.EFFECT, IChallengeCenter.Status.SHOOT, listLIZIZ);
            editChallengeModel.setChallengeCenter(challengeCenter);
        }
        AVChallenge aVChallengeLJIJ = shortVideoContext.LJIJ();
        if (aVChallengeLJIJ == null) {
            aVChallengeLJIJ = C701580RXd.LIZ;
        }
        editChallengeModel.setChallengeFromChallengePage(aVChallengeLJIJ);
        return editChallengeModel;
    }

    public static EditMusicModel LIZJ(ShortVideoContext shortVideoContext, ShortVideoSegments durings) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(durings, "durings");
        EditMusicModel editMusicModel = new EditMusicModel();
        editMusicModel.setSelectedFrom(shortVideoContext.g);
        editMusicModel.setPropPageMusic(shortVideoContext.g7);
        editMusicModel.setFirstStickerMusicIds(RecordScene.LJIIIIZZ(durings));
        editMusicModel.setUseMusicBeforeEdit(shortVideoContext.LJJJ());
        editMusicModel.setEnableMusicLoop(shortVideoContext.b.E);
        editMusicModel.setDisableMusicModule(shortVideoContext.B5);
        editMusicModel.setImportMusicId(shortVideoContext.A5);
        editMusicModel.setMMusicRecType(shortVideoContext.l);
        if (shortVideoContext.LJJJ()) {
            editMusicModel.setEditMusicFrom(shortVideoContext.z5);
            editMusicModel.setRecommendClip(shortVideoContext.s5);
        }
        if (!TextUtils.isEmpty(shortVideoContext.r)) {
            editMusicModel.setSimilarMusicId(shortVideoContext.r);
        }
        return editMusicModel;
    }
}
