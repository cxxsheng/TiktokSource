package X;

import Y.AConsumerS97S0100000_9;
import Y.AObjectS112S0000000_18;
import Y.AObjectS329S0200000_17;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.CreativeDraftConstant;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.setting.EnableNativeTextUpgrade;
import com.ss.android.ugc.aweme.setting.LegacyDraftEnterInfiniConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.upload.speedprobe.UploadSpeedProbe;
import com.ss.android.ugc.aweme.shortvideo.xbiz.XBizEvent;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.tools.draft.service.DraftMobService;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.ReportModel;
import com.ss.ugc.aweme.creative.VideoModel;
import com.ss.ugc.aweme.live.LiveModel;
import io.reactivex.functions.Action;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TRz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751200TRz {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new ArrayList();
    }

    public static String LJ(int i, String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        if (i != 3 && i != 4 && i != 7) {
            if (i != 20) {
                return "personal_homepage";
            }
            return "album_panel";
        }
        return "shoot";
    }

    public static String LJIIIZ(VideoPublishEditModel videoPublishEditModel, String str) {
        if (videoPublishEditModel.musicId != null && videoPublishEditModel.getMusicPath() != null && videoPublishEditModel.getMusicPath().startsWith("http") && TextUtils.isEmpty(C730780Sen.LIZ.LJFF(videoPublishEditModel.getMusicPath(), "")) && videoPublishEditModel.getAdvanceEditorModel().getMusicList().isEmpty()) {
            NLEEditor nLEEditor = new NLEEditor();
            nLEEditor.LJIILIIL(str);
            HashMap map = new HashMap();
            map.put(videoPublishEditModel.getMusicPath(), "");
            C714170Rt6.LIZ(nLEEditor, map, new AObjectS112S0000000_18(7));
            videoPublishEditModel.getEditMusicModel().setLazyGetStreamMusicUrl(true);
            return nLEEditor.LJIIZILJ();
        }
        return str;
    }

    public static C0TS2 LIZ(Context context, AwemeDraft awemeDraft, boolean z) {
        IAVPublishService iAVPublishServicePublishService;
        VideoModel video = awemeDraft.LJJIJ().getVideo();
        if (awemeDraft.LLJILLL()) {
            return new C0TS2(3, true);
        }
        if (awemeDraft.LJJJJI().LJJLI()) {
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iAVPublishServicePublishService = orNull.publishService()) != null && (iAVPublishServicePublishService.isPublishing() || iAVPublishServicePublishService.getPublishTaskSize() >= 1)) {
                if (z) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1105cc, context);
                }
                return null;
            }
            return new C0TS2(2, true);
        }
        if (video != null && video.isDynamicRecorder()) {
            return new C0TS2(0, true);
        }
        if (TextUtils.equals(awemeDraft.LJLZ(), "comment_page") && awemeDraft.LLJILJILJ()) {
            return new C0TS2(1, false);
        }
        if (awemeDraft.LLJILJILJ()) {
            return new C0TS2(1, false);
        }
        return new C0TS2(0, false);
    }

    public static Intent LIZJ(AwemeDraft awemeDraft, VideoPublishEditModel videoPublishEditModel, int i, long j) {
        Intent intent = new Intent();
        LJI(intent, awemeDraft, videoPublishEditModel, i, j);
        if (i == 9) {
            intent.putExtra("fromDraft", 1);
        }
        return intent;
    }

    public static Intent LIZLLL(Context context, AwemeDraft awemeDraft, VideoPublishEditModel videoPublishEditModel, int i, long j) {
        videoPublishEditModel.uploadSpeedInfo = UploadSpeedProbe.LIZIZ();
        LiveModel liveModel = videoPublishEditModel.livePublishModel;
        if (liveModel != null) {
            videoPublishEditModel.setType(C748290TGu.LIZIZ(liveModel));
        }
        videoPublishEditModel.setFromDraft(true);
        Intent intentLIZ = ((InterfaceC709090Rku) ServiceManager.get().getService(InterfaceC709090Rku.class)).LIZ(context, videoPublishEditModel, i);
        LJI(intentLIZ, awemeDraft, videoPublishEditModel, i, j);
        return intentLIZ;
    }

    public static void LJI(Intent intent, AwemeDraft awemeDraft, VideoPublishEditModel videoPublishEditModel, int i, long j) {
        C715310Ruw.LJ("nle_restore_draft", new AObjectS329S0200000_17(intent, videoPublishEditModel, 7));
        intent.putExtra("translation_type", 3);
        videoPublishEditModel.setFromDraft(true);
        intent.putExtra("args", (Serializable) videoPublishEditModel);
        C1G59.LIZJ(C0GFS.LIZIZ, "GoPublishActivity from draft");
        if (!TextUtils.isEmpty(awemeDraft.LJJ())) {
            intent.putExtra("content_source", awemeDraft.LJJ());
        }
        if (!TextUtils.isEmpty(awemeDraft.LJJI())) {
            intent.putExtra("content_type", awemeDraft.LJJI());
        }
        intent.putExtra("isFromDraft", true);
        intent.putExtra("draft_to_edit_from", i);
        intent.putExtra("edit_publish_session_end_together", true);
        intent.putExtra("draft_to_edit_start_time", j);
        intent.putExtra("draft_modify_time", awemeDraft.LIZLLL());
        intent.putExtra("shoot_way", awemeDraft.LJLZ());
        if (videoPublishEditModel.getImageTemplateModel() != null) {
            intent.putExtra("image_template", (Serializable) videoPublishEditModel.getImageTemplateModel());
        }
        C424420Gdp.LIZ = new C424410Gdo("edit_draft", awemeDraft.LJJIII(), "fromDraft");
        intent.putStringArrayListExtra("tts_voice_ids", videoPublishEditModel.getTtsVoiceIDs());
        intent.putStringArrayListExtra("tts_voice_ref_ids", videoPublishEditModel.getTtsVoiceRefIDs());
        intent.putStringArrayListExtra("vc_voice_ids", videoPublishEditModel.getVcVoiceIDs());
        intent.putStringArrayListExtra("vc_voice_ref_ids", videoPublishEditModel.getVcVoiceRefIDs());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x017c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(final com.ss.android.ugc.aweme.draft.model.AwemeDraft r13, android.content.Context r14, com.ss.android.ugc.aweme.draft.model.DraftLoadFrom r15, java.lang.String r16, java.lang.String r17, long r18) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C751200TRz.LJFF(com.ss.android.ugc.aweme.draft.model.AwemeDraft, android.content.Context, com.ss.android.ugc.aweme.draft.model.DraftLoadFrom, java.lang.String, java.lang.String, long):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:206:0x04cb, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0, r2) == false) goto L129;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0142  */
    /* JADX WARN: Type inference failed for: r0v166, types: [X.0TS0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(final long r25, final android.content.Context r27, final com.ss.android.ugc.aweme.draft.model.AwemeDraft r28, final com.ss.android.ugc.aweme.draft.model.DraftLoadFrom r29, final X.InterfaceC429150GlS r30, final java.lang.String r31, final java.lang.String r32) {
        /*
            Method dump skipped, instructions count: 1331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C751200TRz.LIZIZ(long, android.content.Context, com.ss.android.ugc.aweme.draft.model.AwemeDraft, com.ss.android.ugc.aweme.draft.model.DraftLoadFrom, X.0GlS, java.lang.String, java.lang.String):void");
    }

    public static void LJIIIIZZ(final long j, final Context context, final AwemeDraft awemeDraft, final DraftLoadFrom draftLoadFrom, final InterfaceC429150GlS interfaceC429150GlS, final String str, final String str2, boolean z) throws Throwable {
        if (context == null) {
            DraftMobUtils.LJIIL(awemeDraft, "null_context");
            DraftMobService.LJI(draftLoadFrom, -10002, awemeDraft, j, null, null, null);
            return;
        }
        Lazy lazy = DraftMonitorLog.LJ;
        DraftMonitorLog.LIZ = System.currentTimeMillis();
        boolean z2 = false;
        C0TS2 c0ts2LIZ = LIZ(context, awemeDraft, false);
        if (c0ts2LIZ != null && !c0ts2LIZ.LIZIZ) {
            z2 = true;
        }
        C2317371Fga.LJJIII.LJLL().LIZIZ().LJ(draftLoadFrom, awemeDraft, z2, context, j, interfaceC429150GlS, z).subscribe(new Action() { // from class: X.0TS1
            @Override // io.reactivex.functions.Action
            public final void run() {
                InterfaceC429150GlS interfaceC429150GlS2 = interfaceC429150GlS;
                AwemeDraft awemeDraft2 = awemeDraft;
                Context context2 = context;
                DraftLoadFrom draftLoadFrom2 = draftLoadFrom;
                String str3 = str;
                String str4 = str2;
                long j2 = j;
                if (interfaceC429150GlS2 != null) {
                    interfaceC429150GlS2.onSuccess(awemeDraft2);
                } else {
                    C751200TRz.LJFF(awemeDraft2, context2, draftLoadFrom2, str3, str4, j2);
                }
            }
        }, new AConsumerS97S0100000_9(awemeDraft, 111));
        C0GFS c0gfs = C0GFS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("editDraft() called with: view = [");
        sb.append(awemeDraft);
        sb.append("]");
        C1G59.LIZJ(c0gfs, StringBuilderCache.release(sb));
    }

    public static void LJII(C0TS2 c0ts2, Context context, final AwemeDraft awemeDraft, VideoPublishEditModel videoPublishEditModel, DraftLoadFrom draftLoadFrom, final String str, String str2, long j) {
        final String enterEditMethod = str2;
        if (c0ts2 == null) {
            return;
        }
        int editDraftFrom = draftLoadFrom.getEditDraftFrom();
        if (TextUtils.isEmpty(enterEditMethod)) {
            enterEditMethod = CreativeDraftConstant.getEnterEditMethod(editDraftFrom);
        }
        final int editDraftFrom2 = draftLoadFrom.getEditDraftFrom();
        CreativeMonitorExperiment.LJII("edit_draft", new Function1() { // from class: X.0TO5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String contentType;
                String liveType;
                LiveModel live;
                String contentSource;
                String contentSource2;
                AwemeDraft awemeDraft2 = awemeDraft;
                int i = editDraftFrom2;
                String str3 = str;
                String str4 = enterEditMethod;
                EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
                eventMapBuilder.appendParam("creation_id", awemeDraft2.LJJIII());
                eventMapBuilder.appendParam("shoot_way", awemeDraft2.LJLZ());
                eventMapBuilder.appendParam("draft_id", awemeDraft2.LJJIIZI());
                eventMapBuilder.appendParam("last_save_time", awemeDraft2.LIZLLL());
                eventMapBuilder.appendParam("is_redpacket_video", awemeDraft2.LLJJJJ() ? 1 : 0);
                eventMapBuilder.appendParam("edit_time", System.currentTimeMillis());
                eventMapBuilder.appendParam("enter_from", C751200TRz.LJ(i, str3));
                eventMapBuilder.appendParamIfNotNull("restore_crash_source", awemeDraft2.LJJIJ().getReport().getRestoreCrashSource());
                eventMapBuilder.appendParam("enter_edit_method", str4);
                if ("album_panel".equals(str3)) {
                    i = 20;
                }
                C19781212Kx.LIZ = i;
                int i2 = 0;
                if (awemeDraft2.LLJJJJ()) {
                    eventMapBuilder.appendParam("is_over_24hour", 0);
                }
                ReportModel report = awemeDraft2.LJJIJ().getReport();
                if (report != null) {
                    contentType = report.getContentType();
                } else {
                    contentType = null;
                }
                if (contentType != null) {
                    AwemeDraftModel awemeDraftModelLJJIJ = awemeDraft2.LJJIJ();
                    Intrinsics.checkNotNull(awemeDraftModelLJJIJ);
                    ReportModel report2 = awemeDraftModelLJJIJ.getReport();
                    Intrinsics.checkNotNull(report2);
                    liveType = report2.getContentType();
                    Intrinsics.checkNotNull(liveType);
                } else if (!awemeDraft2.LJJLIIIJJIZ() && awemeDraft2.LJLIIL() != 2) {
                    if (awemeDraft2.LLJJJ()) {
                        liveType = "mv";
                    } else if (awemeDraft2.LLJJI() && (live = awemeDraft2.LJJIJ().getLive()) != null && live.getLiveType() != null) {
                        LiveModel live2 = awemeDraft2.LJJIJ().getLive();
                        if (live2 == null || (liveType = live2.getLiveType()) == null) {
                            liveType = "";
                        }
                    } else {
                        liveType = UGCMonitor.TYPE_VIDEO;
                    }
                } else {
                    liveType = "slideshow";
                }
                eventMapBuilder.appendParam("content_type", liveType);
                ReportModel report3 = awemeDraft2.LJJIJ().getReport();
                if (report3 != null) {
                    contentSource = report3.getContentSource();
                } else {
                    contentSource = null;
                }
                if (contentSource != null) {
                    AwemeDraftModel awemeDraftModelLJJIJ2 = awemeDraft2.LJJIJ();
                    Intrinsics.checkNotNull(awemeDraftModelLJJIJ2);
                    ReportModel report4 = awemeDraftModelLJJIJ2.getReport();
                    Intrinsics.checkNotNull(report4);
                    contentSource2 = report4.getContentSource();
                    Intrinsics.checkNotNull(contentSource2);
                } else if (!awemeDraft2.LLJJJ() && awemeDraft2.LJJJLIIL() != 1 && awemeDraft2.LJJJLIIL() != 0 && awemeDraft2.LJLIIL() != 2) {
                    contentSource2 = "shoot";
                } else {
                    contentSource2 = "upload";
                }
                eventMapBuilder.appendParam("content_source", contentSource2);
                if (awemeDraft2.LJJIJIL() != 1051 || awemeDraft2.LJJIJIL() != 1050) {
                    i2 = 1;
                }
                eventMapBuilder.appendParam("is_multi_content", i2);
                eventMapBuilder.appendParam("is_from_save_draft", C19781212Kx.LIZIZ ? 1 : 0);
                C0GYL c0gyl = DraftSaveFrom.Companion;
                int iLJJIJIIJIL = awemeDraft2.LJJIJIIJIL();
                c0gyl.getClass();
                eventMapBuilder.appendParam("draft_save_from", C0GYL.LIZ(iLJJIJIIJIL));
                return null;
            }
        });
        videoPublishEditModel.getRapidEditReportModel().setEnterMethod(enterEditMethod);
        if (awemeDraft.LJJZ() != null) {
            C701690RXo.LJ().LJI(awemeDraft.LJJZ(), false);
        }
        if (awemeDraft.LJJIJ().getOriginTextModel() != null && !Boolean.TRUE.equals(awemeDraft.LJJIJ().getOriginTextModel().isAiText()) && !EnableNativeTextUpgrade.enable()) {
            C756900Tfp.LIZ().LJIIIZ(context, LIZLLL(context, awemeDraft, videoPublishEditModel, draftLoadFrom.getEditDraftFrom(), j), true, false);
            return;
        }
        int i = c0ts2.LIZ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        C2268221DjV.LIZ().LJIJ();
                        CreationXBizServiceImpl.LIZ.LIZIZ(new C0TS5(awemeDraft) { // from class: X.0TS4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                new XBizEvent(awemeDraft) { // from class: X.0TS5
                                    {
                                        super(awemeDraft.LIZIZ());
                                    }
                                };
                                Intrinsics.checkNotNullParameter(awemeDraft, "draft");
                            }
                        });
                        C2268221DjV.LIZ().LJJIIJ().LJJIII(context, awemeDraft, draftLoadFrom, enterEditMethod);
                        return;
                    }
                    return;
                }
                C756900Tfp.LIZ().LIZ((Activity) context, LIZJ(awemeDraft, videoPublishEditModel, draftLoadFrom.getEditDraftFrom(), j));
                return;
            }
            if (c0ts2.LIZIZ) {
                C756900Tfp.LIZ().LIZJ(context, LIZJ(awemeDraft, videoPublishEditModel, draftLoadFrom.getEditDraftFrom(), j));
                return;
            }
            if (C2268221DjV.LIZ().LJJIIJ().LJJIII(context, awemeDraft, draftLoadFrom, enterEditMethod)) {
                return;
            }
            String strFailedToast = LegacyDraftEnterInfiniConfig.INSTANCE.failedToast();
            if (!TextUtils.isEmpty(strFailedToast)) {
                CreativeStyleToastFactory.LIZJ(C765500Tth.LIZIZ(), strFailedToast);
                return;
            } else {
                C2268221DjV.LIZ().LJJLI().LJIIJ(context, awemeDraft, videoPublishEditModel, draftLoadFrom.getEditDraftFrom());
                return;
            }
        }
        if (c0ts2.LIZIZ) {
            C756900Tfp.LIZ().LJIJJ(context, LIZJ(awemeDraft, videoPublishEditModel, draftLoadFrom.getEditDraftFrom(), j));
            return;
        }
        if (C2268221DjV.LIZ().LJJIIJ().LJJIII(context, awemeDraft, draftLoadFrom, enterEditMethod)) {
            return;
        }
        String strFailedToast2 = LegacyDraftEnterInfiniConfig.INSTANCE.failedToast();
        if (!TextUtils.isEmpty(strFailedToast2)) {
            CreativeStyleToastFactory.LIZJ(C765500Tth.LIZIZ(), strFailedToast2);
        } else {
            C756900Tfp.LIZ().LJIIZILJ(context, LIZLLL(context, awemeDraft, videoPublishEditModel, draftLoadFrom.getEditDraftFrom(), j));
        }
    }
}
