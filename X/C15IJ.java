package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush.ImContinuesChatOpenPushTipDialog;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.UnderAgeDialogServiceLogic;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.15IJ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15IJ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ UnderAgeDialogServiceLogic a;
    public final /* synthetic */ ImContinuesChatOpenPushTipDialog.EnterFrom b;

    public C15IJ(UnderAgeDialogServiceLogic underAgeDialogServiceLogic, ImContinuesChatOpenPushTipDialog.EnterFrom enterFrom) {
        this.a = underAgeDialogServiceLogic;
        this.b = enterFrom;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String secUid;
        UnderAgeDialogServiceLogic underAgeDialogServiceLogic = this.a;
        PanelApi panelApi = (PanelApi) underAgeDialogServiceLogic.h.getValue(underAgeDialogServiceLogic, UnderAgeDialogServiceLogic.n[0]);
        if (panelApi != null && !panelApi.isPanelLift()) {
            UnderAgeDialogServiceLogic underAgeDialogServiceLogic2 = this.a;
            ImContinuesChatOpenPushTipDialog.EnterFrom enterFrom = this.b;
            if (underAgeDialogServiceLogic2.d.getLoadingByHalfScreen()) {
                StringBuilder sb = StringBuilderCache.get();
                ImContinuesChatOpenPushTipDialog.Companion.getClass();
                sb.append(ImContinuesChatOpenPushTipDialog.logTag);
                sb.append(" ChatRoomRootLogic: sessionInfo.loadingByHalfScreen = ");
                sb.append(underAgeDialogServiceLogic2.d.getLoadingByHalfScreen());
                sb.append(", dialogType = ");
                sb.append(underAgeDialogServiceLogic2.c);
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return;
            }
            if (underAgeDialogServiceLogic2.c != 10) {
                StringBuilder sb2 = StringBuilderCache.get();
                ImContinuesChatOpenPushTipDialog.Companion.getClass();
                sb2.append(ImContinuesChatOpenPushTipDialog.logTag);
                sb2.append(" ChatRoomRootLogic: ImContinuesChatOpenPushDialog type is not TYPE_CONTINUES_CHAT_PUSH_GUIDE is ");
                sb2.append(underAgeDialogServiceLogic2.c);
                IMLog.LIZJ(StringBuilderCache.release(sb2));
                return;
            }
            BottomSheetDialog bottomSheetDialog = underAgeDialogServiceLogic2.e;
            if (bottomSheetDialog != null && bottomSheetDialog.isShowing()) {
                StringBuilder sb3 = StringBuilderCache.get();
                ImContinuesChatOpenPushTipDialog.Companion.getClass();
                sb3.append(ImContinuesChatOpenPushTipDialog.logTag);
                sb3.append(" ChatRoomRootLogic: ImContinuesChatOpenPushDialog is showing");
                IMLog.LIZJ(StringBuilderCache.release(sb3));
                return;
            }
            Context context = (Context) underAgeDialogServiceLogic2.getInjectionAware().get(Context.class, null);
            IMUser singleChatFromUser = underAgeDialogServiceLogic2.d.getSingleChatFromUser();
            if (singleChatFromUser != null) {
                secUid = singleChatFromUser.getSecUid();
            } else {
                secUid = null;
            }
            underAgeDialogServiceLogic2.e = new ImContinuesChatOpenPushTipDialog(context, secUid, underAgeDialogServiceLogic2.d.getConversationId(), enterFrom);
            BottomSheetDialog bottomSheetDialog2 = underAgeDialogServiceLogic2.e;
            if (bottomSheetDialog2 != null) {
                C1451405fR.LIZ(bottomSheetDialog2, 1, (LifecycleOwner) underAgeDialogServiceLogic2.getInjectionAware().LIZ(LifecycleOwner.class, null));
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog2);
            }
            underAgeDialogServiceLogic2.f = true;
            return;
        }
        IMLog.LIZIZ("ChatRoomRootLogic", "panel is lift , so the dialog will open next in");
        ImContinuesChatOpenPushTipDialog.Companion.getClass();
        IMLog.LIZIZ(ImContinuesChatOpenPushTipDialog.logTag, "panel is lift , so the dialog will open next in");
    }
}
