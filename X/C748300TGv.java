package X;

import android.os.Bundle;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.ugc.aweme.live.LiveModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TGv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748300TGv implements InterfaceC746200T8t {
    public final CreationData LIZ;
    public final Bundle LIZIZ;

    @Override // X.InterfaceC746200T8t
    public final Bundle build() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC746200T8t
    public final InterfaceC746200T8t LIZ(Parcelable parcelable) {
        this.LIZIZ.putParcelable("extra_recommend_hash_tags_data", parcelable);
        return this;
    }

    public C748300TGv(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = creationData;
        this.LIZIZ = new Bundle();
    }

    @Override // X.InterfaceC746200T8t
    public final InterfaceC746200T8t LIZIZ(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZIZ.putBoolean(key, z);
        return this;
    }

    @Override // X.InterfaceC746200T8t
    public final InterfaceC746200T8t LIZLLL(MicroAppModel microAppModel, int i, AVMusic aVMusic, int i2, EditGameModel editGameModel) {
        Intrinsics.checkNotNullParameter(editGameModel, "editGameModel");
        this.LIZIZ.putSerializable("micro_app_info", microAppModel);
        this.LIZIZ.putInt("activity_task_id", i);
        if (aVMusic != null && Long.valueOf(aVMusic.id) != null) {
            long j = aVMusic.id;
            if (j != 0) {
                this.LIZIZ.putString("miniapp_share_douyin_bgm_music", String.valueOf(j));
            }
        }
        this.LIZIZ.putInt("miniapp_share_douyin_bgm_status_code", i2);
        this.LIZIZ.putSerializable("extra_edit_game_model", editGameModel);
        return this;
    }

    @Override // X.InterfaceC746200T8t
    public final InterfaceC746200T8t LIZJ(boolean z, int i, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        boolean z6;
        boolean z7;
        CommentVideoModel commentVideoModel;
        LiveModel liveModel;
        this.LIZIZ.putInt("video_type", C749690TMe.LIZ(this.LIZ));
        this.LIZIZ.putParcelable("extra_infini_publish_args", this.LIZ);
        this.LIZIZ.putString("shoot_way", this.LIZ.getEditReportModel().getShootWay());
        this.LIZIZ.putInt("extra_stick_point_type", i);
        this.LIZIZ.putString("extra_sticker_id", CreationReviewerExtKt.LJJJLL(this.LIZ));
        this.LIZIZ.putParcelable("extra_social_data", this.LIZ.getSocialData());
        this.LIZIZ.putBoolean("enter_record_from_other_platform", z);
        this.LIZIZ.putBoolean("extra_enter_from_live", z2);
        Bundle bundle = this.LIZIZ;
        boolean z8 = false;
        if (z2 && (liveModel = this.LIZ.getLiveModel()) != null && C748290TGu.LIZJ(liveModel)) {
            z5 = true;
        } else {
            z5 = false;
        }
        bundle.putBoolean(EnterInfiniBlockUtil.LIVE_HIGHLIGHT, z5);
        Bundle bundle2 = this.LIZIZ;
        LiveModel liveModel2 = this.LIZ.getLiveModel();
        if (liveModel2 != null && C748290TGu.LIZLLL(liveModel2)) {
            z6 = true;
        } else {
            z6 = false;
        }
        bundle2.putBoolean("live_duet", z6);
        Bundle bundle3 = this.LIZIZ;
        EditPermissionModel editPermissionModel = this.LIZ.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        AwemePermissionDependScene awemePermissionDependScene = AwemePermissionDependScene.PUBLISH_APPEND_BASE_PARAM;
        String creationId = this.LIZ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        bundle3.putInt("publish_private_state", C748930TJg.LJ(new C745360T5n(awemePermissionDependScene, creationId), editPermissionModel));
        this.LIZIZ.putBoolean("publish_is_story", this.LIZ.getPublishModel().isFromShortCutPublish());
        Bundle bundle4 = this.LIZIZ;
        if (!CreationReviewerExtKt.LLLLZLLIL(this.LIZ) && !CreationReviewerExtKt.LLLZ(this.LIZ)) {
            z7 = false;
        } else {
            z7 = true;
        }
        bundle4.putBoolean("extra_is_note", z7);
        Bundle bundle5 = this.LIZIZ;
        C2268221DjV.LIZ().LIZLLL().LIZLLL();
        bundle5.putInt("publish_story_ttl", 0);
        this.LIZIZ.putBoolean("parallel_synthesize_upload", true);
        this.LIZIZ.putBoolean("silent_publish", z3);
        Bundle bundle6 = this.LIZIZ;
        if (!this.LIZ.fromDraft() && (commentVideoModel = this.LIZ.getCommentVideoModel()) != null && commentVideoModel.getPublishInCommentPanel()) {
            z8 = true;
        }
        bundle6.putBoolean("publish_in_comment_panel", z8);
        this.LIZIZ.putBoolean("image_album_story", z4);
        this.LIZIZ.putString("text", this.LIZ.getPublishModel().getText());
        this.LIZIZ.putInt("aweme_type", CreationReviewerExtKt.LJJIJIL(this.LIZ));
        return this;
    }
}
