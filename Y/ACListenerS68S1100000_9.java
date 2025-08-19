package Y;

import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch.LoraMultiPortraitSaveImgActivity;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch.LoraMultiPortraitSaveImgActivity$deleteAIPortraitModel$1;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.scene.AIProfilePortraitArchivesScene;
import com.ss.android.ugc.gamora.recorder.aicreation.AIGCMobUtils;
import com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIScene;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitManagerUIScene;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes2.dex */
public class ACListenerS68S1100000_9 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS68S1100000_9(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }

    public static final void onClick$1(ACListenerS68S1100000_9 aCListenerS68S1100000_9, DialogInterface dialogInterface, int i) {
        ((AIProfilePortraitArchivesScene) aCListenerS68S1100000_9.l1).LLJJJ();
        AIGCMobUtils.LJJJ(aCListenerS68S1100000_9.s0, "create_more");
    }

    public static final void onClick$3(ACListenerS68S1100000_9 aCListenerS68S1100000_9, DialogInterface dialogInterface, int i) {
        ((LoraMultiPortraitManagerUIScene) aCListenerS68S1100000_9.l1).LLJJIJIIJIL();
        AIGCMobUtils.LJJJ(aCListenerS68S1100000_9.s0, "create_more");
    }

    public static final void onClick$4(ACListenerS68S1100000_9 aCListenerS68S1100000_9, DialogInterface dialogInterface, int i) {
        ((LoraPortraitManagerUIScene) aCListenerS68S1100000_9.l1).getUiActions().LIZ.invoke();
        AIGCMobUtils.LJJLIIIJJIZ(aCListenerS68S1100000_9.s0, "confirm");
    }

    public static final void onClick$5(ACListenerS68S1100000_9 aCListenerS68S1100000_9, DialogInterface dialogInterface, int i) {
        ((LoraPortraitManagerUIScene) aCListenerS68S1100000_9.l1).getUiActions().LIZJ.invoke(Boolean.TRUE);
        AIGCMobUtils.LJJLIIIJLLLLLLLZ(aCListenerS68S1100000_9.s0, "confirm");
    }

    public static final void onClick$0(ACListenerS68S1100000_9 aCListenerS68S1100000_9, DialogInterface dialogInterface, int i) {
        LoraMultiPortraitSaveImgActivity loraMultiPortraitSaveImgActivity = (LoraMultiPortraitSaveImgActivity) aCListenerS68S1100000_9.l1;
        String str = aCListenerS68S1100000_9.s0;
        loraMultiPortraitSaveImgActivity.getClass();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new LoraMultiPortraitSaveImgActivity$deleteAIPortraitModel$1(str, System.currentTimeMillis(), loraMultiPortraitSaveImgActivity, null), 3, null);
        AIGCMobUtils.LJJJ("ai_record", "delete");
        AIGCMobUtils.LJJLIIIJJIZ("ai_record", "confirm");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$2(Y.ACListenerS68S1100000_9 r5, android.content.DialogInterface r6, int r7) {
        /*
            java.lang.Object r1 = r5.l1
            com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent r1 = (com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent) r1
            java.lang.String r0 = "[dealUpdateClips] click panel ok"
            r1.I0(r0)
            java.lang.Object r3 = r5.l1
            com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent r3 = (com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent) r3
            X.0QfL r2 = r3.p
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent.F
            r0 = 7
            r0 = r1[r0]
            java.lang.Object r1 = r2.getValue(r3, r0)
            X.0Tn9 r1 = (X.InterfaceC761440Tn9) r1
            if (r1 == 0) goto L2b
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent r0 = (com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent) r0
            com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi r0 = r0.A0()
            X.0SwN r0 = r0.r5()
            r1.DT(r0)
        L2b:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent r0 = (com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent) r0
            r0.U0()
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent r0 = (com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.getCreationData()
            java.lang.String r4 = X.C0TMK.LIZIZ(r0)
            com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum r0 = com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum.LivePhoto
            java.lang.String r3 = r0.getValue()
            java.lang.String r2 = r5.s0
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent r0 = (com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJJIIJ(r0)
            if (r0 == 0) goto L60
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getEffect()
            if (r0 == 0) goto L60
            java.lang.String r0 = r0.getEffectId()
            if (r0 != 0) goto Lac
        L60:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent r0 = (com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent) r0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r0.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r1 = r0.getEditPageEffectData()
            if (r1 == 0) goto Lb0
            com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel r0 = r1.getAigcInfoModel()
            if (r0 == 0) goto L96
            com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams r0 = r0.getAigcMobParams()
            if (r0 == 0) goto L96
            com.ss.android.ugc.aweme.aigc.model.monitor.AIGCCoreMobParams r0 = r0.getCoreMobParams()
            if (r0 == 0) goto L96
            java.lang.String r0 = r0.getStickerId()
            if (r0 != 0) goto Lac
        L96:
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r1.getEditPageSlideEffectMobModel()
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r0.getAiCreationEditModel()
            if (r0 == 0) goto Lb0
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r0.getBackupEffect()
            if (r0 == 0) goto Lb0
            java.lang.String r0 = r0.getEffectId()
        Lac:
            com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerMobExtKt.LJIIJ(r4, r3, r2, r0)
            return
        Lb0:
            r0 = 0
            goto Lac
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS68S1100000_9.onClick$2(Y.ACListenerS68S1100000_9, android.content.DialogInterface, int):void");
    }
}
