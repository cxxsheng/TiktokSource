package Y;

import X.C0S13;
import X.C0S1H;
import X.C0S6W;
import X.C0SXI;
import X.C0SZP;
import X.C0TIK;
import X.C0TMS;
import X.C1776250wDM;
import X.C1AOH;
import X.C1FTD;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C23642098b;
import X.C715290Ruu;
import X.C717510RyU;
import X.C720280S7b;
import X.C727060SXd;
import X.C747830TFa;
import X.C748930TJg;
import X.C760360TlP;
import X.InterfaceC1347030l34;
import X.InterfaceC679930Qey;
import X.InterfaceC717520RyV;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import bolts.Continuation;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.port.internal.ShareMsgParam;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.MiniAppShareBgmViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.story.shootvideo.send.IMStoryPublisher;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.NextStepType;
import com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import dmt.av.video.VEPreviewMusicParams;
import dmt.av.video.editorfactory.VEVideoEditorMvImpl;
import java.util.LinkedList;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AContinuationS303S0200000_17 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            default:
                return null;
        }
    }

    public static final Object then$2(AContinuationS303S0200000_17 aContinuationS303S0200000_17, Task task) {
        String string;
        Function1 function1 = (Function1) aContinuationS303S0200000_17.l0;
        if (function1 != null) {
            RecCoverTitleBean value = ((EffectTextMgr) aContinuationS303S0200000_17.l1).LJIJ.d.getValue();
            if (value == null || (string = Long.valueOf(value.getId()).toString()) == null) {
                string = "default";
            }
            function1.invoke(string);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object then$3(AContinuationS303S0200000_17 aContinuationS303S0200000_17, Task task) {
        C0S6W c0s6wShareMsgService = AVServiceImpl.LIZIZ().shareMsgService();
        Activity activityRequireActivity = ((EditRootScene) aContinuationS303S0200000_17.l0).requireActivity();
        Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
        ((C760360TlP) c0s6wShareMsgService).LIZ(activityRequireActivity, (ShareMsgParam) aContinuationS303S0200000_17.l1);
        return Unit.INSTANCE;
    }

    public static final Object then$5(AContinuationS303S0200000_17 aContinuationS303S0200000_17, Task task) {
        VEVideoEditorMvImpl vEVideoEditorMvImpl = (VEVideoEditorMvImpl) aContinuationS303S0200000_17.l0;
        InterfaceC679930Qey interfaceC679930Qey = vEVideoEditorMvImpl.LJJIIZI;
        if (interfaceC679930Qey != null) {
            interfaceC679930Qey.dismiss();
        }
        vEVideoEditorMvImpl.LJJIIZI = null;
        MutableLiveData<C715290Ruu> mutableLiveData = ((VEVideoEditorMvImpl) aContinuationS303S0200000_17.l0).LJJIIJZLJL;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(C715290Ruu.LIZLLL(((VEPreviewMusicParams) aContinuationS303S0200000_17.l1).b));
            mutableLiveData.setValue(C715290Ruu.LIZ());
        }
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS303S0200000_17 aContinuationS303S0200000_17, Task task) {
        if (task != null && !TextUtils.isEmpty((CharSequence) task.getResult())) {
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request music detail , id is ");
            sb.append((String) task.getResult());
            C1G59.LIZLLL(c1776250wDM, "MiniAppShareBgmViewModel", StringBuilderCache.release(sb));
            C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
            Object result = task.getResult();
            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
            final MiniAppShareBgmViewModel miniAppShareBgmViewModel = (MiniAppShareBgmViewModel) aContinuationS303S0200000_17.l0;
            final Context context = (Context) aContinuationS303S0200000_17.l1;
            c1aohLJLJLLL.LJIIIIZZ((String) result, new InterfaceC1347030l34() { // from class: X.0S9U
                @Override // X.InterfaceC1347030l34
                public final void LIZ(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    miniAppShareBgmViewModel.cl1(500001);
                }

                @Override // X.InterfaceC1347030l34
                public final void LIZIZ(final AVMusic music) {
                    Intrinsics.checkNotNullParameter(music, "music");
                    final MiniAppShareBgmViewModel miniAppShareBgmViewModel2 = miniAppShareBgmViewModel;
                    Context context2 = context;
                    miniAppShareBgmViewModel2.getClass();
                    if (!music.isPgc()) {
                        miniAppShareBgmViewModel2.cl1(500002);
                    } else {
                        if (context2 == null) {
                            return;
                        }
                        C2268221DjV.LIZ().LJLJLLL().LJJJLIIL(context2, music, 6, true, new C1DR4() { // from class: com.ss.android.ugc.aweme.shortvideo.cut.scene.MiniAppShareBgmViewModel$updateMusicInfo$1$1
                            @Override // X.C1DR4
                            public final void onProgress(int i) {
                            }

                            @Override // X.C1DR4
                            public final void onStart() {
                                C1G59.LIZLLL(C1776250wDM.LIZIZ, "MiniAppShareBgmViewModel", "download onStart");
                            }

                            @Override // X.C1DR4
                            public final void LIZIZ(Integer num, String str) {
                                miniAppShareBgmViewModel2.cl1(500003);
                            }

                            @Override // X.C1DR4
                            public final void LIZ(String musicFile, MusicWaveBean musicWaveBean) {
                                Intrinsics.checkNotNullParameter(musicFile, "musicFile");
                                C1G59.LIZLLL(C1776250wDM.LIZIZ, "MiniAppShareBgmViewModel", "download success");
                                miniAppShareBgmViewModel2.setState(new ALambdaS142S1100000_17(music, musicFile, 8));
                                miniAppShareBgmViewModel2.cl1(500000);
                            }
                        });
                    }
                }
            }, null);
            return null;
        }
        ((MiniAppShareBgmViewModel) aContinuationS303S0200000_17.l0).cl1(500004);
        return null;
    }

    public static final Object then$4(AContinuationS303S0200000_17 aContinuationS303S0200000_17, Task task) {
        C717510RyU c717510RyUB01;
        boolean z;
        Boolean boolValueOf;
        AVPerformance aVPerformance = AVPerformance.a;
        aVPerformance.step("av_video_publish_first_frame", "generateVideoCoverTaskStart");
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        EditContextModel editContextModel = ((EditRootScene) aContinuationS303S0200000_17.l0).LLLLIILL().getEditContextModel();
        EditRootScene editRootScene = (EditRootScene) aContinuationS303S0200000_17.l0;
        NextStepType nextStepType = (NextStepType) aContinuationS303S0200000_17.l1;
        InterfaceC717520RyV interfaceC717520RyV = (InterfaceC717520RyV) editRootScene.y.getValue();
        if (interfaceC717520RyV != null) {
            c717510RyUB01 = interfaceC717520RyV.b01(nextStepType);
        } else {
            c717510RyUB01 = null;
        }
        if (c717510RyUB01 != null) {
            z = c717510RyUB01.LIZ;
        } else {
            z = false;
        }
        editContextModel.setSkipEditExtractCover(z);
        if (c717510RyUB01 != null) {
            boolValueOf = Boolean.valueOf(c717510RyUB01.LIZIZ);
        } else {
            boolValueOf = null;
        }
        editContextModel.setPublishExtractCoverNeedUsVe(boolValueOf);
        if (VideoPublishEditModelExtKt.LJLJLLL(((EditRootScene) aContinuationS303S0200000_17.l0).LLLLIILL())) {
            ((EditRootScene) aContinuationS303S0200000_17.l0).LLLLIILL().setVideoCoverPath(((EditRootScene) aContinuationS303S0200000_17.l0).LLLLIILL().getVideoCoverPath());
            taskCompletionSource.LIZJ(null);
        } else if (((EditRootScene) aContinuationS303S0200000_17.l0).LLLLIILL().getEditContextModel().isSkipEditExtractCover()) {
            C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "generateVideoCoverTask", "skip_extract_cover");
            taskCompletionSource.LIZJ(null);
            C2268221DjV.LIZ().getPublishService().LJII(((EditRootScene) aContinuationS303S0200000_17.l0).LLLLIILL());
            C23642098b.LIZ(jCurrentTimeMillis, true, true);
        } else {
            C1G59.LJIILJJIL(C1776250wDM.LIZIZ, "generateVideoCoverTask", "extract_cover");
            NextStepType nextStepType2 = (NextStepType) aContinuationS303S0200000_17.l1;
            VideoPublishEditModel videoPublishEditModelLLLLIILL = ((EditRootScene) aContinuationS303S0200000_17.l0).LLLLIILL();
            C0S1H c0s1hLLLJIL = ((EditRootScene) aContinuationS303S0200000_17.l0).LLLJIL();
            final EditRootScene editRootScene2 = (EditRootScene) aContinuationS303S0200000_17.l0;
            C720280S7b.LIZ(nextStepType2, videoPublishEditModelLLLLIILL, c0s1hLLLJIL, new C0S13() { // from class: X.0S8J
                @Override // X.C0S13
                public final void onFailed() {
                    taskCompletionSource.LIZJ(null);
                    C23642098b.LIZ(jCurrentTimeMillis, false, false);
                }

                @Override // X.C0S13
                public final void onSuccess() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("edit extractCoverAsync end ");
                    sb.append(editRootScene2.LLLLIILL().getPublishModel().getCoverImagePath());
                    C03I7.LIZ(StringBuilderCache.release(sb));
                    taskCompletionSource.LIZJ(null);
                    C23642098b.LIZ(jCurrentTimeMillis, false, true);
                }
            });
        }
        aVPerformance.step("av_video_publish_first_frame", "generateVideoCoverTaskEnd");
        return Task.whenAny(CollectionsKt__CollectionsKt.listOf((Object[]) new Task[]{Task.delay(5000L), taskCompletionSource.getTask()})).continueWithTask((Continuation<Task<?>, Task<TContinuationResult>>) new Continuation() { // from class: X.0S8K
            @Override // bolts.Continuation
            public final Object then(Task task2) {
                AVPerformance.a.step("av_video_publish_first_frame", "requestRecommendCoverStart");
                return Task.forResult(null);
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public static final Object then$1(AContinuationS303S0200000_17 aContinuationS303S0200000_17, Task task) {
        UploadSaveModel uploadSaveModelLJJ;
        TextStickerInputLayout textStickerInputLayout;
        C0SXI c0sxi = (C0SXI) aContinuationS303S0200000_17.l0;
        InterfaceC679930Qey interfaceC679930Qey = (InterfaceC679930Qey) aContinuationS303S0200000_17.l1;
        if (task != null) {
            c0sxi.getClass();
            task.isFaulted();
        }
        C0SZP c0szp = c0sxi.LJIIJ;
        if (c0szp != null && (textStickerInputLayout = c0szp.r) != null) {
            textStickerInputLayout.LIZJ();
        }
        if (c0sxi.LJIL != null) {
            if (c0sxi.LJJ == null) {
                c0sxi.LJJ = new LinkedList();
            }
            InteractStickerStruct interactStickerStructZf0 = c0sxi.LJIL.zf0(c0sxi.LIZLLL);
            if (interactStickerStructZf0 != null) {
                ((LinkedList) c0sxi.LJJ).add(interactStickerStructZf0);
            }
            c0sxi.LIZLLL.setMainBusinessData(C0TMS.LJIJI(c0sxi.LIZLLL.getMainBusinessContext(), c0sxi.LJJ, InteractTrackPage.TRACK_PAGE_EDIT));
        }
        C727060SXd c727060SXd = c0sxi.LJIILIIL;
        boolean z = c0sxi.LJIIL.LIZ.d;
        Objects.requireNonNull(interfaceC679930Qey);
        ARunnableS353S0100000_17 aRunnableS353S0100000_17 = new ARunnableS353S0100000_17(interfaceC679930Qey, 12);
        c727060SXd.getClass();
        C747830TFa.LIZ(0);
        String creationId = c727060SXd.LIZ.getEditContextModel().getCreationId();
        EditPermissionModel editPermissionModel = c727060SXd.LIZ.getEditPermissionModel();
        AwemePermissionModifierTag awemePermissionModifierTag = AwemePermissionModifierTag.OLD_IM_START_PUBLISH;
        String city = "";
        if (creationId == null) {
            creationId = "";
        }
        C748930TJg.LJIIJ(0, new C1FTD(awemePermissionModifierTag, creationId, null), editPermissionModel);
        c727060SXd.LIZ.getEditPermissionModel().setCommentSetting(0);
        c727060SXd.LIZ.setChallenges(null);
        c727060SXd.LIZ.reactDuetSetting = 0;
        C0TIK currentUser = C2317371Fga.LJIJI.getCurrentUser();
        VideoPublishEditModel videoPublishEditModel = c727060SXd.LIZ;
        if (currentUser != null) {
            city = currentUser.getCity();
        }
        videoPublishEditModel.city = city;
        if (z) {
            uploadSaveModelLJJ = C2268221DjV.LIZ().LJIIJJI().LJJ(c727060SXd.LIZ.getPublishModel().getSaveModel());
        } else {
            uploadSaveModelLJJ = null;
        }
        c727060SXd.LIZ.getPublishModel().setSaveModel(uploadSaveModelLJJ);
        if (uploadSaveModelLJJ != null) {
            uploadSaveModelLJJ.setWaterMark(false);
            if ("im_album".equals(c727060SXd.LIZ.getEditReportModel().getShootWay())) {
                uploadSaveModelLJJ.setSaveLocal(false);
            }
        }
        new IMStoryPublisher(c727060SXd.LIZIZ, c727060SXd.LIZ).LJIIJ(aRunnableS353S0100000_17, null);
        if (TextUtils.equals(c0sxi.LIZLLL.getEditReportModel().getEnterFrom(), "from_chat")) {
            C2268221DjV.LIZ().LJIIJJI().LJIJ(c0sxi.LJII, c0sxi.LIZLLL, new AObjectS308S0100000_17(c0sxi, 31));
        }
        return null;
    }

    public AContinuationS303S0200000_17(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
