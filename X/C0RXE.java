package X;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.wave.core.WaveNode;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.draft.model.DefaultSelectStickerPoi;
import com.ss.android.ugc.aweme.draft.model.DraftEditTransferModel;
import com.ss.android.ugc.aweme.editframe.InfiniRecordVideoDisableFakeFrame;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.familiar.EditUiConfig;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.familiar.QuickPublishBtnConfig;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.ktv.ReverberationData;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.ClientCherEffectParam;
import com.ss.android.ugc.aweme.shortvideo.DuetContext;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.RetakeVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPerformanceMonitorModel;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.AnchorNoteModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraEffectFrameItem;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraMentionUserModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.RecordScene;
import com.ss.android.ugc.aweme.shortvideo.model.StickerPoiUtilsKt;
import com.ss.android.ugc.aweme.shortvideo.model.StoryFestivalModel;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.jumper.tasks.single.VideoIntentBuildTask$buildEditIntentByArgument$2;
import com.ss.android.ugc.aweme.shortvideo.ui.StickerPoi;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.tools.extension.Scene;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.check.JumpProgressRuntimeException;
import com.ss.ugc.aweme.creative.AspectRatioData;
import com.ss.ugc.aweme.creative.CreativeRecommendEffectMobModel;
import com.ss.ugc.aweme.creative.CreativeRecommendMobModel;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.RecordSegmentStickerModel;
import com.ss.ugc.aweme.creative.RecordStickerModel;
import com.ss.ugc.aweme.live.LiveModel;
import com.xiaomi.mipush.sdk.Constants;
import dmt.av.video.SingleImageCoverBitmapData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* renamed from: X.0RXE, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RXE extends AbstractC753930Tb2 {
    public final FragmentActivity a;
    public final Function0<RecordRatioApiComponent> b;
    public final Function0<InterfaceC688630Qt0> c;

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        String string;
        boolean z;
        AVMusic aVMusic;
        boolean z2;
        ExtraEffectFrameItem firstFrameWithEffect;
        Map<String, AVMusic> mapInvoke;
        AVMusic aVMusic2;
        CreativeRecommendMobModel creativeRecommendmobModel;
        CreativeRecommendMobModel creativeRecommendmobModel2;
        InterfaceC1393240mFb interfaceC1393240mFbZ5;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof ShortVideoContext) {
                if (next != null) {
                    final ShortVideoContext shortVideoContext = (ShortVideoContext) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof C0R8M) {
                            if (next2 != null) {
                                C0R8M c0r8m = (C0R8M) next2;
                                Iterator<T> it3 = args.LIZ.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    Object next3 = it3.next();
                                    if (next3 instanceof InfiniPerformanceMonitorModel) {
                                        if (next3 != null) {
                                            InfiniPerformanceMonitorModel infiniPerformanceMonitorModel = (InfiniPerformanceMonitorModel) next3;
                                            AbstractC695140R8j<?> abstractC695140R8j = c0r8m.LIZLLL;
                                            if (abstractC695140R8j == null) {
                                                ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-50009, new JumpProgressRuntimeException.BuildPageActionError("pageAction is null"));
                                                return;
                                            }
                                            if (abstractC695140R8j instanceof C0R8N) {
                                                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(new C694660R6n(true), true);
                                                return;
                                            }
                                            if (!(abstractC695140R8j instanceof C695120R8h)) {
                                                ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-50010, new JumpProgressRuntimeException.BuildPageActionError("pageAction is not editAction"));
                                                return;
                                            }
                                            RecordRatioApiComponent recordRatioApiComponentInvoke = this.b.invoke();
                                            C695120R8h c695120R8h = (C695120R8h) abstractC695140R8j;
                                            C0RXF c0rxf = c695120R8h.LIZ;
                                            InterfaceC690940Qwj interfaceC690940Qwj = c695120R8h.LIZIZ;
                                            c0rxf.getClass();
                                            Intent intent = c0rxf.LJ;
                                            int intExtra = intent.getIntExtra("friend_label", 0);
                                            C0R5C c0r5c = c0rxf.LIZIZ;
                                            ShortVideoContext shortVideoContext2 = c0rxf.LIZLLL;
                                            AVMusicWaveBean aVMusicWaveBean = c0rxf.LJI;
                                            MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = c0rxf.LJII;
                                            long j = c0rxf.LIZJ;
                                            int i = c0rxf.LJFF;
                                            String str = c0rxf.LJIIIIZZ;
                                            String str2 = c0rxf.LJIIIZ;
                                            boolean z3 = c0rxf.LJIIJ;
                                            String str3 = shortVideoContext2.b.s.r;
                                            if (str3 == null || StringsKt__StringsKt.isBlank(str3)) {
                                                shortVideoContext2.b.s.r = intent.getStringExtra("duet_origin");
                                            }
                                            DuetContext duetContext = shortVideoContext2.b.s;
                                            if (duetContext != null) {
                                                duetContext.f12349t = false;
                                                duetContext.u = 0;
                                            }
                                            C0RYO.LIZJ(shortVideoContext2, "shoot");
                                            shortVideoContext2.LJJJJ();
                                            Workspace workspace = shortVideoContext2.b.j;
                                            ShortVideoSegments shortVideoSegmentsLIZLLL = shortVideoContext2.LIZLLL();
                                            final Intent intent2 = new Intent();
                                            intent2.putExtra("tools_intent_session_start_time", System.currentTimeMillis());
                                            intent2.putExtra("shoot_previous_page", shortVideoContext2.b4);
                                            intent2.putExtra("extra_plus_icon_type", shortVideoContext2.d5);
                                            intent2.putExtra("extra_camera_type", shortVideoContext2.e5);
                                            intent2.putExtra("workspace", workspace);
                                            if (shortVideoContext2.LJJJ()) {
                                                intent2.putExtra("music_start", shortVideoContext2.b.f12347t);
                                            }
                                            intent2.putExtra("extra_record_video_selected_filter_index", shortVideoContext2.M4);
                                            intent2.putExtra("extra_record_video_selected_filter_intensity", shortVideoContext2.N4);
                                            intent2.putExtra("com.ss.android.ugc.aweme.intent.extra.RECORD_FILTER", true);
                                            intent2.putExtra("video_segment", C701490RWu.LIZIZ(shortVideoSegmentsLIZLLL));
                                            intent2.putExtra("hard_encode", shortVideoContext2.b.f);
                                            intent2.putExtra("restore", shortVideoContext2.b.a);
                                            intent2.putExtra("camera", i);
                                            ShareContext shareContext = shortVideoContext2.f12355O;
                                            if (shareContext != null) {
                                                intent2.putExtra("extra_share_context", shareContext);
                                            }
                                            intent2.putExtra("prop_search_params", shortVideoContext2.T4);
                                            intent2.putExtra("filter_lables", shortVideoContext2.b.N.a.toString());
                                            intent2.putExtra("filter_ids", shortVideoContext2.b.N.b.toString());
                                            intent2.putExtra("record_filter_enter_method", shortVideoContext2.b.N.d.toString());
                                            intent2.putExtra("smooth_skin_labels", shortVideoContext2.b.N.e.toString());
                                            intent2.putExtra("smooth_reshape_labels", shortVideoContext2.b.N.f.toString());
                                            intent2.putExtra("smooth_tanning_labels", shortVideoContext2.b.N.h.toString());
                                            intent2.putExtra("smooth_eyes_labels", shortVideoContext2.b.N.g.toString());
                                            intent2.putExtra("extra_aweme_speed", RecordScene.LJIIJJI(shortVideoSegmentsLIZLLL));
                                            intent2.putExtra("extra_av_camera_ids", RecordScene.LIZJ(shortVideoSegmentsLIZLLL));
                                            intent2.putExtra("extra_video_record_metadata", C01ZR.LIZJ(shortVideoContext2.b.K));
                                            intent2.putExtra("extra_is_change_speed", RecordScene.LJIILLIIL(shortVideoSegmentsLIZLLL));
                                            intent2.putExtra("sticker_id", RecordScene.LJIIL(shortVideoSegmentsLIZLLL));
                                            intent2.putExtra("extra_key_sticker_tab_type_mob", RecordScene.LJIILL(shortVideoSegmentsLIZLLL));
                                            intent2.putExtra("customized_prop_info", RecordScene.LJFF(shortVideoSegmentsLIZLLL));
                                            intent2.putExtra("sticker_info", RecordScene.LJIILIIL(shortVideoSegmentsLIZLLL));
                                            intent2.putExtra("provider", RecordScene.LJIIIZ(shortVideoSegmentsLIZLLL));
                                            intent2.putExtra("zip_size", RecordScene.LJIIJ(shortVideoSegmentsLIZLLL));
                                            intent2.putExtra("effect_ugc_data_path", RecordScene.LJII(shortVideoSegmentsLIZLLL));
                                            intent2.putExtra("extra_sticker_mention", RecordScene.LJIILJJIL(shortVideoSegmentsLIZLLL));
                                            int iLJI = shortVideoContext2.G;
                                            if (iLJI == 0) {
                                                iLJI = RecordScene.LJI(shortVideoSegmentsLIZLLL);
                                            }
                                            intent2.putExtra("edit_page_button_style", iLJI);
                                            intent2.putExtra("creation_params_config", shortVideoContext2.H);
                                            intent2.putExtra("contribution_hot_spot", shortVideoContext2.Z4);
                                            intent2.putExtra("creation_id", shortVideoContext2.F);
                                            Intrinsics.checkNotNull(shortVideoSegmentsLIZLLL);
                                            StickerPoi stickerPoiLIZ = StickerPoiUtilsKt.LIZ(shortVideoSegmentsLIZLLL);
                                            intent2.putExtra("default_select_sticker_poi", stickerPoiLIZ != null ? new DefaultSelectStickerPoi(stickerPoiLIZ) : null);
                                            C702490RaG.LIZ(intent2, new C702460RaD(shortVideoContext2), Scene.RECORD, Scene.EDIT);
                                            intent2.putExtra("max_duration", shortVideoContext2.b.b);
                                            EditReportModel editReportModel = shortVideoContext2.getEditReportModel();
                                            editReportModel.setContentType(UGCMonitor.TYPE_VIDEO);
                                            editReportModel.setContentSource("shoot");
                                            if (interfaceC690940Qwj == null || (interfaceC1393240mFbZ5 = interfaceC690940Qwj.z5()) == null) {
                                                string = null;
                                            } else {
                                                String string2 = C2317371Fga.LIZ.getString(R.string.__res_0x7f110cfc);
                                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                                string = Integer.valueOf(interfaceC1393240mFbZ5.LJJIII(string2)).toString();
                                            }
                                            editReportModel.setBeautify(string);
                                            if (recordRatioApiComponentInvoke != null) {
                                                editReportModel.setShootRatio(Integer.valueOf(recordRatioApiComponentInvoke.M40() == Ratio.RATIO_3_TO_4 ? 34 : 916));
                                            }
                                            intent2.putExtra("wav_form", (Serializable) shortVideoContext2.c);
                                            intent2.putExtra("origin", 1);
                                            intent2.putExtra("task_id", shortVideoContext2.V1);
                                            intent2.putExtra("tag_id", shortVideoContext2.v2);
                                            intent2.putExtra("challenge_names", shortVideoContext2.b2);
                                            if (!C410370FwG.LIZ(shortVideoContext2.p2)) {
                                                List<TaskMentionedUser> list = shortVideoContext2.p2;
                                                intent2.putExtra("task_mentioned_users", list instanceof Serializable ? (Serializable) list : null);
                                            }
                                            intent2.putExtra("shoot_mode", shortVideoContext2.x2);
                                            intent2.putExtra("duration_mode", shortVideoContext2.b.x);
                                            intent2.putExtra("record_mode", shortVideoContext2.b.y);
                                            if (C701330RWe.LJJLIIIJJI(shortVideoContext2)) {
                                                intent2.putExtra("is_muted", false);
                                            } else if (shortVideoContext2.LJLLLL()) {
                                                intent2.putExtra("is_muted", shortVideoContext2.isMuted());
                                            } else {
                                                intent2.putExtra("is_muted", shortVideoContext2.isMuted() && shortVideoContext2.b.y != 1);
                                            }
                                            intent2.putExtra("music_origin", shortVideoContext2.g);
                                            int i2 = shortVideoContext2.l;
                                            if (i2 > -1) {
                                                intent2.putExtra("music_rec_type", i2);
                                            }
                                            intent2.putExtra("extract_model", shortVideoContext2.b.B);
                                            intent2.putExtra("micro_app_info", shortVideoContext2.k4);
                                            intent2.putExtra("enter_record_from_other_platform", shortVideoContext2.l4);
                                            intent2.putExtra("back_to_main_after_publish", shortVideoContext2.k4 == null);
                                            C0R5D c0r5d = c0r5c.LIZ;
                                            intent2.putExtra("extra_import_compile_cost_time", c0r5d.LIZ - c0r5d.LIZIZ);
                                            intent2.putExtra("extra_start_enter_edit_page", c0r5c.LIZ.LIZIZ);
                                            String prePage = shortVideoContext2.LJIILJJIL().getPrePage();
                                            if (prePage != null) {
                                                intent2.putExtra("extra_perf_pre_page", prePage);
                                            }
                                            intent2.putExtra("extra_start_enter_edit_reason", c0r5c.LIZ.LIZJ);
                                            StoryFestivalModel storyFestivalModel = shortVideoContext2.u4;
                                            if (storyFestivalModel != null) {
                                                Intrinsics.checkNotNull(storyFestivalModel, "null cannot be cast to non-null type android.os.Parcelable");
                                                intent2.putExtra("story_festival_model", (Parcelable) storyFestivalModel);
                                            }
                                            C701920RYl.LIZJ(shortVideoContext2);
                                            if (!C676810QZw.LIZ(shortVideoContext2.x4)) {
                                                intent2.putStringArrayListExtra("extra_ar_text", shortVideoContext2.x4);
                                            }
                                            if (!C676810QZw.LIZ(shortVideoContext2.C4)) {
                                                intent2.putStringArrayListExtra("extra_sticker_text", shortVideoContext2.C4);
                                            }
                                            if (!C676810QZw.LIZ(shortVideoContext2.K4)) {
                                                intent2.putIntegerArrayListExtra("extra_countdown_mode", shortVideoContext2.K4);
                                            }
                                            ExtraMentionUserModel extraMentionUserModel = shortVideoContext2.v4;
                                            if (extraMentionUserModel != null) {
                                                intent2.putExtra("extra_mention_user_model", extraMentionUserModel);
                                            }
                                            intent2.putExtra("im_entrance", shortVideoContext2.I);
                                            intent2.putExtra("finish_activity", shortVideoContext2.f12354J);
                                            intent2.putExtra("is_need_share_complete", shortVideoContext2.K);
                                            intent2.putExtra("aid", shortVideoContext2.L);
                                            intent2.putExtra("reply_user_uid", shortVideoContext2.M);
                                            intent2.putExtra("reply_comment_id", shortVideoContext2.N);
                                            intent2.putExtra("send_to_user_head", (Serializable) shortVideoContext2.w4);
                                            intent2.putExtra("conversation_show_name", shortVideoContext2.v5);
                                            intent2.putExtra("red_packet_open_msg_id", shortVideoContext2.w5);
                                            intent2.putExtra("conversation_id", shortVideoContext2.t5);
                                            intent2.putExtra("to_user_id", shortVideoContext2.u5);
                                            DraftEditTransferModel draftEditTransferModel = shortVideoContext2.E4;
                                            if (draftEditTransferModel != null) {
                                                Intrinsics.checkNotNull(draftEditTransferModel, "null cannot be cast to non-null type android.os.Parcelable");
                                                intent2.putExtra("extra_draft_transform_model", (Parcelable) draftEditTransferModel);
                                            }
                                            ClientCherEffectParam clientCherEffectParam = shortVideoContext2.b.r;
                                            if (clientCherEffectParam != null) {
                                                Intrinsics.checkNotNull(clientCherEffectParam, "null cannot be cast to non-null type android.os.Parcelable");
                                                intent2.putExtra("extra_ve_cher_effect_param", (Parcelable) clientCherEffectParam);
                                            }
                                            StringBuilder sb = new StringBuilder();
                                            if (!C676810QZw.LIZ(shortVideoContext2.P4)) {
                                                Iterator<String> it4 = shortVideoContext2.P4.iterator();
                                                Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
                                                while (it4.hasNext()) {
                                                    String next4 = it4.next();
                                                    if (!TextUtils.isEmpty(sb)) {
                                                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                                    }
                                                    sb.append(next4);
                                                }
                                            }
                                            intent2.putExtra("picture_source", sb.toString());
                                            intent2.putExtra("contain_backgroundvideo", shortVideoContext2.LIZ());
                                            shortVideoContext2.O4 = 0;
                                            Iterator<TimeSpeedModelExtension> it5 = shortVideoSegmentsLIZLLL.iterator();
                                            Intrinsics.checkNotNullExpressionValue(it5, "iterator(...)");
                                            while (true) {
                                                if (!it5.hasNext()) {
                                                    z = true;
                                                    break;
                                                }
                                                TimeSpeedModelExtension next5 = it5.next();
                                                Intrinsics.checkNotNullExpressionValue(next5, "next(...)");
                                                if (!next5.isSupportRetake()) {
                                                    z = false;
                                                    break;
                                                }
                                            }
                                            intent2.putExtra("support_retake", z);
                                            intent2.putExtra("comment_video_model", shortVideoContext2.s);
                                            QuestionInfoModel questionInfoModel = shortVideoContext2.f12359t;
                                            if (questionInfoModel != null) {
                                                intent2.putExtra("extra_video_question_answer", questionInfoModel);
                                            }
                                            intent2.putStringArrayListExtra("extra_camera_lens_info", RecordScene.LIZLLL(shortVideoSegmentsLIZLLL));
                                            if (shortVideoContext2.x2 == 13) {
                                                AVUploadMiscInfoStruct aVUploadMiscInfoStruct = new AVUploadMiscInfoStruct();
                                                aVUploadMiscInfoStruct.greenScreen = 1;
                                                intent2.putExtra("av_upload_struct", aVUploadMiscInfoStruct);
                                            }
                                            PublishExternalModel publishExternalModel = shortVideoContext2.j5;
                                            if (publishExternalModel != null) {
                                                intent2.putExtra("EXTRA_PUBLISH_EXTERNAL_MODEL", (Parcelable) publishExternalModel);
                                            }
                                            if (shortVideoContext2.LJJIJ()) {
                                                LiveModel liveModel = new LiveModel("live_record", null, "", false, new ArrayList(), null, null, "", "", "", "", null, "", new LinkedHashMap(), "", null, 0, null, null, null, 0, 0, null, null);
                                                liveModel.setLiveType("live_duet");
                                                intent2.putExtra("live_publish_model", (Parcelable) liveModel);
                                                intent2.putExtra("extra_enter_from_live", true);
                                            }
                                            intent2.putExtra("extra_is_simple_shoot_mode", shortVideoContext2.a5);
                                            AspectRatioData aspectRatioData = shortVideoContext2.l5;
                                            if (!(aspectRatioData instanceof Parcelable)) {
                                                aspectRatioData = null;
                                            }
                                            intent2.putExtra("extra_aspect_ratio_data", (Parcelable) aspectRatioData);
                                            intent2.putExtra("from_prop_effect_id", shortVideoContext2.m5);
                                            intent2.putExtra("from_customized_id", shortVideoContext2.n5);
                                            intent2.putExtra("from_prop_effect_parent_id", shortVideoContext2.o5);
                                            intent2.putExtra("is_default_prop", Intrinsics.areEqual(C0RXB.LIZ(shortVideoContext2, shortVideoSegmentsLIZLLL), Boolean.TRUE) ? ProfileManager.VERSION : "0");
                                            intent2.putExtra("is_default_content", shortVideoContext2.q5);
                                            intent2.putExtra("is_from_diy_prop", shortVideoContext2.r5);
                                            intent2.putExtra("extra_audio_aec_delay_time", shortVideoContext2.D5);
                                            intent2.putExtra("extra_current_zoom_value", shortVideoContext2.E5);
                                            intent2.putExtra("aigc_sync_effect_mode", shortVideoContext2.R4 ? ProfileManager.VERSION : "0");
                                            intent2.putExtra("aigc_sync_effect_photo_path", shortVideoContext2.S4);
                                            intent2.putExtra("recommend_sticker_according_to_music_id", (String) null);
                                            MultiSegmentPropExtra multiSegmentPropExtra = shortVideoContext2.S5;
                                            if (!(multiSegmentPropExtra instanceof Parcelable)) {
                                                multiSegmentPropExtra = null;
                                            }
                                            intent2.putExtra("extra_multi_segment_prop_clips_info", (Parcelable) multiSegmentPropExtra);
                                            String str4 = shortVideoContext2.C;
                                            if (str4 != null) {
                                                intent2.putExtra("dynamic_record_activity_info", str4);
                                            }
                                            String str5 = shortVideoContext2.D;
                                            if (str5 != null) {
                                                intent2.putExtra("dynamic_record_activity_id", str5);
                                            }
                                            String str6 = shortVideoContext2.E;
                                            if (str6 != null) {
                                                intent2.putExtra("dynamic_record_schema_mode_id", str6);
                                            }
                                            intent2.putExtra("enter_from_sing_song_and_is_image_beat", shortVideoContext2.q4);
                                            intent2.putExtra("groot_sticker_model", shortVideoContext2.Y5);
                                            intent2.putExtra("live_notice_struct", (Serializable) shortVideoContext2.v);
                                            intent2.putExtra("smart_scan_params", shortVideoContext2.Z5);
                                            intent2.putExtra("smart_scan_camera_recognition", shortVideoContext2.c6);
                                            intent2.putExtra("smart_scan_record_treated_as_groot_data", shortVideoContext2.d6);
                                            intent2.putExtra("record_groot_data", shortVideoContext2.b6);
                                            C701330RWe.LJJJJZ(intent2, shortVideoContext2);
                                            C702680RaZ.LJIIJ(intent2, shortVideoContext2.getSocialData());
                                            C702680RaZ.LJII(intent2, shortVideoContext2.L0);
                                            C702680RaZ.LJIIIZ(intent2, shortVideoContext2.k5);
                                            C702560RaN.LJIJJLI(intent2, C0TO8.LIZIZ(shortVideoContext2));
                                            C702560RaN.LJIJI(intent2, C701620RXh.LIZ(shortVideoContext2, shortVideoSegmentsLIZLLL));
                                            C702560RaN.LJJIIZ(intent2, shortVideoContext2.LJJIFFI());
                                            C702560RaN.LJJIII(intent2, C701620RXh.LIZLLL(shortVideoContext2));
                                            EditMusicModel editMusicModelLIZJ = C701620RXh.LIZJ(shortVideoContext2, shortVideoSegmentsLIZLLL);
                                            if (shortVideoContext2.p != null && shortVideoContext2.q != null) {
                                                AVMusic aVMusic3 = C701690RXo.LJ().LIZ;
                                                String musicId = aVMusic3 != null ? aVMusic3.getMusicId() : null;
                                                Music music = shortVideoContext2.q;
                                                if (Intrinsics.areEqual(musicId, music != null ? music.getMid() : null)) {
                                                    editMusicModelLIZJ.setSingleSongMusic(shortVideoContext2.p);
                                                    editMusicModelLIZJ.setSingleSongMergedMusic(shortVideoContext2.q);
                                                }
                                            }
                                            C702560RaN.LJJIFFI(intent2, editMusicModelLIZJ);
                                            C702560RaN.LJIJJ(intent2, C701620RXh.LIZIZ(shortVideoContext2, shortVideoSegmentsLIZLLL));
                                            C702560RaN.LJJIIJZLJL(intent2, shortVideoContext2.LJIJJ());
                                            if (shortVideoContext2.P3 == null) {
                                                shortVideoContext2.P3 = new EditGameModel();
                                            }
                                            C702560RaN.LJJ(intent2, shortVideoContext2.P3);
                                            PublishModel publishModel = shortVideoContext2.getPublishModel();
                                            Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
                                            C702560RaN.LJJIIJ(intent2, new C755540Tdd(publishModel).LIZIZ(shortVideoContext2));
                                            EditUiConfig editUiConfig = new EditUiConfig();
                                            QuickPublishBtnConfig quickPublishBtnConfig = new QuickPublishBtnConfig();
                                            quickPublishBtnConfig.setVisibility(shortVideoContext2.y5 ? 8 : 0);
                                            editUiConfig.setQuickPublishBtnConfig(quickPublishBtnConfig);
                                            intent2.putExtra("extra_ui_config", editUiConfig);
                                            intent2.putExtra("extra_audio_algorithm_data", (Parcelable) C701330RWe.LIZJ(shortVideoContext2));
                                            IntentExtKt.putComposerCreationData(intent2, shortVideoContext2.U6);
                                            intent2.putStringArrayListExtra("showed_effects_ids_in_record_page", shortVideoContext2.V2);
                                            intent2.putStringArrayListExtra("tts_voice_ids", shortVideoContext2.Z6);
                                            intent2.putStringArrayListExtra("tts_voice_ref_ids", shortVideoContext2.a7);
                                            intent2.putStringArrayListExtra("vc_voice_ids", shortVideoContext2.b7);
                                            intent2.putStringArrayListExtra("vc_voice_ref_ids", shortVideoContext2.c7);
                                            intent2.putExtra("extra_edit_start_activity_time", System.currentTimeMillis());
                                            EditInsertPropParam editInsertPropParam = shortVideoContext2.Y6;
                                            if (editInsertPropParam != null) {
                                                intent2.putExtra("edit_page_insert_prop", (Parcelable) editInsertPropParam);
                                            }
                                            InterfaceC688630Qt0 interfaceC688630Qt0Invoke = this.c.invoke();
                                            Effect currentEffect = interfaceC688630Qt0Invoke != null ? interfaceC688630Qt0Invoke.getCurrentEffect() : null;
                                            ShortVideoContext shortVideoContext3 = C701330RWe.LJJLIIIJILLIZJL(shortVideoContext2) ? shortVideoContext2 : null;
                                            if (shortVideoContext3 != null) {
                                                intent2.putExtra("extra_ai_creation_model", (Parcelable) new AICreationModel(true, currentEffect, C701330RWe.LJIIL(shortVideoContext3), new ArrayList(), currentEffect != null ? GsonUtil.toJson(currentEffect) : null, null, null, null, null, null, null, currentEffect != null ? C418540GMn.LJIIJ(currentEffect) : null, null, null, null, null, "record", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null));
                                            } else {
                                                RecordStickerModel recordStickerModelLJIJJLI = shortVideoContext2.LJIJJLI();
                                                if (recordStickerModelLJIJJLI.getSegmentStickerModels().size() > 0 && Intrinsics.areEqual(((RecordSegmentStickerModel) CollectionsKt___CollectionsKt.last((List) recordStickerModelLJIJJLI.getSegmentStickerModels())).getStickerType(), "ai_music_prop") && (aVMusic = C701690RXo.LJ().LIZ) != null) {
                                                    intent2.putExtra("extra_ai_creation_model", (Parcelable) new AICreationModel(false, currentEffect, C701330RWe.LJIIL(shortVideoContext2), new ArrayList(), currentEffect != null ? GsonUtil.toJson(currentEffect) : null, null, null, null, null, null, null, currentEffect != null ? C418540GMn.LJIIJ(currentEffect) : null, null, null, null, null, "record", null, null, null, null, null, null, null, null, null, null, null, aVMusic, null, null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null, null, null));
                                                }
                                            }
                                            EditReportModel editReportModel2 = shortVideoContext2.getEditReportModel();
                                            C425330GfI.LIZLLL((editReportModel2 == null || (creativeRecommendmobModel2 = editReportModel2.getCreativeRecommendmobModel()) == null) ? null : creativeRecommendmobModel2.getEffectRecommendModel(), "", "", true);
                                            ShortVideoSegments shortVideoSegmentsLIZLLL2 = shortVideoContext2.LIZLLL();
                                            if (shortVideoSegmentsLIZLLL2 != null) {
                                                Iterator<TimeSpeedModelExtension> it6 = shortVideoSegmentsLIZLLL2.iterator();
                                                while (it6.hasNext()) {
                                                    TimeSpeedModelExtension next6 = it6.next();
                                                    EditReportModel editReportModel3 = shortVideoContext2.getEditReportModel();
                                                    CreativeRecommendEffectMobModel effectRecommendModel = (editReportModel3 == null || (creativeRecommendmobModel = editReportModel3.getCreativeRecommendmobModel()) == null) ? null : creativeRecommendmobModel.getEffectRecommendModel();
                                                    String stickerId = next6.getStickerId();
                                                    StickerInfo stickerInfo = next6.getStickerInfo();
                                                    C425330GfI.LIZLLL(effectRecommendModel, stickerId, stickerInfo != null ? stickerInfo.getBizExtra() : null, false);
                                                }
                                            }
                                            intent2.putExtra("friend_label", intExtra);
                                            try {
                                                JSONObject jSONObject = new JSONObject();
                                                jSONObject.put("duration", System.currentTimeMillis() - j);
                                                jSONObject.put("type", "record");
                                                jSONObject.put("abParam", true);
                                                TerminalMonitor.monitorDuration("type_av_record_concat_time", new JSONObject().put("duration", 0), jSONObject);
                                                Result.m1866constructorimpl(Unit.INSTANCE);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.rec12.jum2.tas.sin.vid223", "buedint2barg3", "java/lang/Throwable", ProfileManager.VERSION);
                                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                                            }
                                            if (aVMusicWaveBean != null) {
                                                intent2.putExtra("music_wave_data", aVMusicWaveBean);
                                            }
                                            Bitmap underlyingBitmap = null;
                                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new VideoIntentBuildTask$buildEditIntentByArgument$2(shortVideoContext2, null), 3, null);
                                            if (multiEditVideoStatusRecordData != null) {
                                                ShortVideoSegments shortVideoSegmentsLIZLLL3 = shortVideoContext2.LIZLLL();
                                                Intrinsics.checkNotNullExpressionValue(shortVideoSegmentsLIZLLL3, "getAllShootingSegments(...)");
                                                if (shortVideoContext2.b.k) {
                                                    multiEditVideoStatusRecordData.editSegments = shortVideoSegmentsLIZLLL3;
                                                    multiEditVideoStatusRecordData.setMultiEditRetake(true);
                                                    RetakeVideoContext retakeVideoContext = shortVideoContext2.b.C;
                                                    if (retakeVideoContext != null && retakeVideoContext.g) {
                                                        intent2.putExtra("enable_music_path_check", false);
                                                        intent2.putExtra("extra_retake_from_advanced", true);
                                                    }
                                                } else {
                                                    multiEditVideoStatusRecordData.originalSegments = shortVideoSegmentsLIZLLL3;
                                                    multiEditVideoStatusRecordData.setMultiEditRetake(false);
                                                    multiEditVideoStatusRecordData.recordMusic = C701690RXo.LJ().LIZ;
                                                    multiEditVideoStatusRecordData.originalMusicStart = shortVideoContext2.b.f12347t;
                                                }
                                                intent2.putExtra("extra_multi_edit_video_data", (Parcelable) multiEditVideoStatusRecordData);
                                            } else {
                                                intent2.putExtra("extra_record_data_error", true);
                                            }
                                            intent2.putExtra("extra_record_to_edit_frame_optimize", z3);
                                            EditPreviewInfo editPreviewInfoLIZ = C701920RYl.LIZ(shortVideoContext2, multiEditVideoStatusRecordData, str, str2, recordRatioApiComponentInvoke != null ? Float.valueOf(recordRatioApiComponentInvoke.Au()) : null);
                                            Intrinsics.checkNotNull(editPreviewInfoLIZ, "null cannot be cast to non-null type android.os.Parcelable");
                                            intent2.putExtra("extra_edit_preview_info", (Parcelable) editPreviewInfoLIZ);
                                            RuntimeBehaviorManager.LIZ.getClass();
                                            if (!RuntimeBehaviorManager.LJ || RuntimeBehaviorManager.LIZJ) {
                                                z2 = false;
                                            } else {
                                                z2 = false;
                                                RuntimeBehaviorManager.LJ = false;
                                                RuntimeBehaviorManager.LJIIIIZZ("record_success");
                                            }
                                            intent2.putExtra("extra_edit_start_activity_time", System.currentTimeMillis());
                                            intent2.putExtra("InfiniPerformanceMonitorModel", infiniPerformanceMonitorModel);
                                            Function0<Map<String, AVMusic>> function0 = c695120R8h.LIZJ;
                                            if (RecordScene.LJIIIIZZ(shortVideoContext.LIZLLL()) == null) {
                                                FamiliarRecordPageUtil familiarRecordPageUtil = FamiliarRecordPageUtil.LIZJ;
                                                int i3 = shortVideoContext.x2;
                                                familiarRecordPageUtil.getClass();
                                                if (FamiliarRecordPageUtil.LJIIIIZZ(i3) && (mapInvoke = function0.invoke()) != null && (!mapInvoke.isEmpty())) {
                                                    ShortVideoSegments shortVideoSegmentsLIZLLL4 = shortVideoContext.LIZLLL();
                                                    if (shortVideoSegmentsLIZLLL4 != null) {
                                                        Iterator<TimeSpeedModelExtension> it7 = shortVideoSegmentsLIZLLL4.iterator();
                                                        aVMusic2 = null;
                                                        while (it7.hasNext()) {
                                                            TimeSpeedModelExtension next7 = it7.next();
                                                            if (next7.isBusiSticker()) {
                                                                break;
                                                            }
                                                            if (aVMusic2 == null && next7.getStickerId() != null && mapInvoke.get(next7.getStickerId()) != null) {
                                                                aVMusic2 = mapInvoke.get(next7.getStickerId());
                                                            }
                                                        }
                                                    } else {
                                                        aVMusic2 = null;
                                                    }
                                                    intent2.putExtra("extra_auto_edit_music_object", aVMusic2);
                                                }
                                            }
                                            ExtractFramesModel extractFramesModel = shortVideoContext.b.B;
                                            if (extractFramesModel != null && (firstFrameWithEffect = extractFramesModel.getFirstFrameWithEffect()) != null) {
                                                if (!((Boolean) InfiniRecordVideoDisableFakeFrame.LIZ.getValue()).booleanValue()) {
                                                    Uri uri = Uri.parse(firstFrameWithEffect.getPath());
                                                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                                                    CloseableReference<CloseableImage> closeableReference = Fresco.getImagePipelineFactory().getBitmapMemoryCache().get(DefaultCacheKeyFactory.getInstance().getBitmapCacheKey(ImageRequest.fromUri(uri), null));
                                                    if (closeableReference != null) {
                                                        CloseableImage closeableImage = closeableReference.get();
                                                        Intrinsics.checkNotNull(closeableImage, "null cannot be cast to non-null type com.facebook.imagepipeline.image.CloseableBitmap");
                                                        underlyingBitmap = ((CloseableBitmap) closeableImage).getUnderlyingBitmap();
                                                    }
                                                    InfiniComposer.Companion.setFirstFrameUltraBitmap("video_intent_build_task", underlyingBitmap);
                                                }
                                                C0RXM c0rxm = C0RXM.LIZIZ;
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("InfiniComposer.firstFrameUltraBitmap fetch result: ");
                                                if (InfiniComposer.Companion.getFirstFrameUltraBmpData().getBitmap() != null) {
                                                    z2 = true;
                                                }
                                                sb2.append(z2);
                                                C1G59.LIZJ(c0rxm, StringBuilderCache.release(sb2));
                                                String path = firstFrameWithEffect.getPath();
                                                if (path == null) {
                                                    path = new String();
                                                }
                                                intent2.putExtra("key_choose_media_item_cover_bitmap_data", (Parcelable) new SingleImageCoverBitmapData(path, firstFrameWithEffect.getWidth(), -1, System.currentTimeMillis(), firstFrameWithEffect.getMimeType(), firstFrameWithEffect.getWidth(), firstFrameWithEffect.getHeight(), firstFrameWithEffect.getPath(), LiveAudienceAvatarConfig.DEFAULT, null));
                                            }
                                            IntentExtKt.handleCreationEditCallback(intent2);
                                            if (recordRatioApiComponentInvoke != null) {
                                                recordRatioApiComponentInvoke.Bn();
                                            }
                                            if (!shortVideoContext.LJJIIJ()) {
                                                LIZLLL(shortVideoContext, intent2, nodeCallback);
                                                return;
                                            } else {
                                                final WaveNode.StartNodeCallback startNodeCallback = (WaveNode.StartNodeCallback) nodeCallback;
                                                C2268221DjV.LIZ().LJFF().LIZJ(new InterfaceC739700StB() { // from class: X.0R8o
                                                    @Override // X.InterfaceC739700StB
                                                    public final void onFail() {
                                                        C423330Gc4 c423330Gc4 = C423330Gc4.LIZIZ;
                                                        StringBuilder sb3 = StringBuilderCache.get();
                                                        sb3.append("fetch failed, msg=");
                                                        sb3.append("fetch resource failed");
                                                        C1G59.LIZJ(c423330Gc4, StringBuilderCache.release(sb3));
                                                        LIZ(null);
                                                    }

                                                    @Override // X.InterfaceC739700StB
                                                    public final void LIZ(ReverberationData reverberationData) {
                                                        intent2.putExtra("tuning_reverberation_data", reverberationData);
                                                        C0RXE.LIZLLL(shortVideoContext, intent2, startNodeCallback);
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                    }
                                }
                                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.InfiniPerformanceMonitorModel");
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.recordcontrol.jumper.tasks.multi.HandleMultiSegmentEventRecordStateTask.ContactResult");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0RXE(FragmentActivity activity, Function0<? extends RecordRatioApiComponent> recordRatioApi, Function0<? extends InterfaceC688630Qt0> stickerApi) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(recordRatioApi, "recordRatioApi");
        Intrinsics.checkNotNullParameter(stickerApi, "stickerApi");
        this.a = activity;
        this.b = recordRatioApi;
        this.c = stickerApi;
    }

    public static void LIZLLL(ShortVideoContext shortVideoContext, Intent intent, C0R93 c0r93) {
        IntentExtKt.putComposerCreationData(intent, shortVideoContext.U6);
        IntentExtKt.handleCreationEditCallback(intent);
        AnchorNoteModel anchorNoteModel = null;
        C0TKI.LIZ(shortVideoContext, AnchorStage.ON_RECORD, "mix", null);
        AnchorNoteModel anchorNoteModelLJ = shortVideoContext.LJ();
        if (anchorNoteModelLJ instanceof Parcelable) {
            anchorNoteModel = anchorNoteModelLJ;
        }
        intent.putExtra("anchor_monitor_model", (Parcelable) anchorNoteModel);
        intent.putExtra("extra_edit_start_activity_time", System.currentTimeMillis());
        AVExternalServiceImpl.LIZ().publishService().anchorMonitoringMob(shortVideoContext.F, shortVideoContext.getEditReportModel().getEnterFrom(), shortVideoContext.getEditReportModel().getShootWay(), shortVideoContext.L0, shortVideoContext.k4, shortVideoContext.P, shortVideoContext.getEditReportModel().getNonCommerceAnchor(), "exit_record");
        c0r93.LIZIZ(intent, false);
    }
}
