package X;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.familiar.story.consumers.FamiliarSaveDraftInRecordByIntentWorker$saveDraft$1;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.services.recording.IRecordPageFragmentService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0S8k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C720630S8k extends AbstractC683410Qka<C0RXK> implements InterfaceC680210QfQ {
    public final ObjectContainer a;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public C720630S8k(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
    }

    @Override // X.AbstractC683410Qka
    public final boolean LIZ(InterfaceC683390QkY interfaceC683390QkY) {
        C0RXK event = (C0RXK) interfaceC683390QkY;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!(event.LIZIZ instanceof FragmentActivity) || event.LIZ == null) {
            return false;
        }
        C2268221DjV.LIZ().LJJIIZ();
        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        Pair pairLJIIL = draftServiceOld.LJIIL(event.LIZ);
        final Activity activity = event.LIZIZ;
        final AwemeDraft awemeDraft = (AwemeDraft) pairLJIIL.getFirst();
        final VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) pairLJIIL.getSecond();
        if (awemeDraft != null) {
            awemeDraft.LLLLLLZ(0);
            awemeDraft.LJIIJ(System.currentTimeMillis());
            if (awemeDraft.LJJZ() == null) {
                awemeDraft.LLLLL(null);
            }
            DraftSaveFrom draftSaveFrom = DraftSaveFrom.CLICK_SAVE_IN_BEGGING_FOR_STAY_RECORD;
            videoPublishEditModel.setMainBusinessData(MainBusinessContext.updateSDKShareContextWhenSaveOrPost(videoPublishEditModel.fromDraft(), videoPublishEditModel.getMainBusinessData()));
            final ShareContext shareContext = (ShareContext) GsonProtectorUtils.fromJson(C2317371Fga.LIZIZ, MainBusinessContext.getShareContext(videoPublishEditModel.getMainBusinessContext()), ShareContext.class);
            C2268221DjV.LIZ().LJJIIZ();
            draftServiceOld.LJIJ(videoPublishEditModel, draftSaveFrom);
            String propSearchParams = videoPublishEditModel.getPropSearchParams();
            if (propSearchParams != null) {
                CreativeMonitorExperiment.LJII("prop_save_draft", new ALambdaS141S1100000_16(videoPublishEditModel, propSearchParams, 15));
            }
            if (!C416000GCt.LIZ()) {
                C426320Ggt<VideoPublishEditModel> c426320Ggt = new C426320Ggt<>(draftSaveFrom, awemeDraft, videoPublishEditModel, DraftVisibility.VISIBLE);
                C2268221DjV.LIZ().LJJIIZ();
                draftServiceOld.LJIJJLI(true, c426320Ggt, new IDraftSaveCallback() { // from class: X.0GCy
                    @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                    public final void onDraftSaveSuccess() {
                        C2268221DjV.LIZ().LJJLL();
                        C0TQ4 c0tq4 = C0TQ4.LIZ;
                        if (c0tq4.LJII(videoPublishEditModel, shareContext)) {
                            C2268221DjV.LIZ().LJJLL();
                            c0tq4.LJIIIZ(activity, awemeDraft, videoPublishEditModel, 0);
                            return;
                        }
                        Activity activity2 = activity;
                        CreativeStyleToastFactory.LIZJ(activity2, activity2.getString(R.string.__res_0x7f117741));
                        C720630S8k c720630S8k = this;
                        Activity activity3 = activity;
                        VideoPublishEditModel videoPublishEditModel2 = videoPublishEditModel;
                        ShareContext shareContext2 = shareContext;
                        c720630S8k.getClass();
                        C720630S8k.LIZIZ(activity3, videoPublishEditModel2, shareContext2);
                    }

                    @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                    public final void onDraftSaveFailed(String str) {
                        Activity activity2 = activity;
                        CreativeStyleToastFactory.LIZJ(activity2, activity2.getString(R.string.__res_0x7f112674));
                    }
                });
            } else {
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new FamiliarSaveDraftInRecordByIntentWorker$saveDraft$1(awemeDraft, draftSaveFrom, videoPublishEditModel, shareContext, activity, this, null), 2, null);
            }
        }
        return true;
    }

    public static void LIZIZ(Activity activity, VideoPublishEditModel videoPublishEditModel, ShareContext shareContext) {
        InterfaceC765520Ttj interfaceC765520TtjLJJLJLI;
        IRecordPageFragmentService iRecordPageFragmentServiceLJJIFFI;
        InterfaceC765020Tsv interfaceC765020TsvLIZ;
        IRecordPageFragmentService iRecordPageFragmentServiceLJJIFFI2;
        Intent intent = new Intent();
        intent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_DRAFT", true);
        if (shareContext != null && !videoPublishEditModel.fromDraft()) {
            intent.putExtra("com.ss.android.ugc.aweme.intent.extra.EXTRA_SHOW_OPEN_SHARE_DIALOG", shareContext);
        }
        boolean zLJII = ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LJII();
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaveDraft publishContainerActivityClassAlive:");
        sb.append(zLJII);
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        if (!zLJII) {
            intent.putExtra("enable_optimize_main_not_in_stack", true);
        }
        if (shareContext != null) {
            intent.addFlags(335544320);
            intent.setClass(activity, ((C20786516Fo) C2268221DjV.LIZ().getApplicationService()).LJ());
            if (Intrinsics.areEqual(videoPublishEditModel.getRecordModel().isFromFragmentRecordPage(), Boolean.TRUE) && (interfaceC765020TsvLIZ = C2268221DjV.LIZ()) != null && (iRecordPageFragmentServiceLJJIFFI2 = interfaceC765020TsvLIZ.LJJIFFI()) != null) {
                iRecordPageFragmentServiceLJJIFFI2.exitRecordFragment(false, false);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        } else if (Intrinsics.areEqual(videoPublishEditModel.getRecordModel().isFromFragmentRecordPage(), Boolean.TRUE)) {
            InterfaceC765020Tsv interfaceC765020TsvLIZ2 = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ2 != null && (iRecordPageFragmentServiceLJJIFFI = interfaceC765020TsvLIZ2.LJJIFFI()) != null) {
                iRecordPageFragmentServiceLJJIFFI.exitRecordFragment(true, false);
            }
        } else {
            InterfaceC765020Tsv interfaceC765020TsvLIZ3 = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ3 != null && (interfaceC765520TtjLJJLJLI = interfaceC765020TsvLIZ3.LJJLJLI()) != null) {
                interfaceC765520TtjLJJLJLI.finishVideoRecordNewActivityCompat(activity);
            }
        }
        activity.overridePendingTransition(0, R.anim.bottom_out);
    }
}
