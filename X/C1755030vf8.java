package X;

import Y.ACListenerS556S0100000_34;
import android.content.DialogInterface;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFixTalkBackDetailPageSetting;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vf8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1755030vf8 extends CommonSettingSwitchBlock {
    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        LJJJ(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1755030vf8(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public static void LJJJ(C1755030vf8 c1755030vf8) {
        String strRelease;
        c1755030vf8.getClass();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1755030vf8.f3733t);
        SwitchCompat switchCompatLJJIJL = c1755030vf8.LJJIJL();
        boolean z = true;
        if (conversationLJII == null || (!conversationLJII.isMute() && !conversationLJII.isFolded())) {
            z = false;
        }
        switchCompatLJJIJL.setChecked(z);
        if (IMFixTalkBackDetailPageSetting.LIZ()) {
            View viewLJIILJJIL = c1755030vf8.LJIILJJIL();
            if (c1755030vf8.LJJIJL().isChecked()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1755030vf8.s.LIZ);
                sb.append("已开启");
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c1755030vf8.s.LIZ);
                sb2.append("已关闭");
                strRelease = StringBuilderCache.release(sb2);
            }
            C1435805cv.LIZIZ(viewLJIILJJIL, strRelease);
            return;
        }
        View viewLJIILJJIL2 = c1755030vf8.LJIILJJIL();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append((Object) c1755030vf8.LJJIL().getText());
        sb3.append(", ");
        sb3.append(C0FEA.LIZ(R.string.__res_0x7f113a90));
        sb3.append(' ');
        C1435805cv.LIZIZ(viewLJIILJJIL2, StringBuilderCache.release(sb3));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock
    public final void LJJIZ(final boolean z) {
        String strLJJJLZIJ;
        String str;
        Conversation conversationLIZIZ;
        if (!z) {
            C1754270vdu.LJI().LJIJ(this.f3733t, true);
        }
        final ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(this.f3733t);
        if (!z && (conversationLIZIZ = conversationModelImplLIZ.LIZIZ()) != null && conversationLIZIZ.isFolded()) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(LJJI());
            duxAlertDialogBuilder.title(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113b26));
            duxAlertDialogBuilder.message("接收消息，将不再折叠群聊");
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "确定", new DialogInterface.OnClickListener() { // from class: X.0vf9
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    String conversationId;
                    String strLJJJLZIJ2;
                    AbstractC1754990vf4 abstractC1754990vf4 = conversationModelImplLIZ;
                    boolean z2 = z;
                    final C1755030vf8 c1755030vf8 = this;
                    abstractC1754990vf4.LJ(z2, new IRequestListener<Conversation>() { // from class: X.0vfA
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final /* bridge */ /* synthetic */ void onSuccess(Conversation conversation) {
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
                            C1755030vf8.LJJJ(c1755030vf8);
                        }
                    });
                    C1837900xon c1837900xonLIZ = C1837890xom.LIZ();
                    Conversation conversationLIZIZ2 = conversationModelImplLIZ.LIZIZ();
                    if (conversationLIZIZ2 == null || (conversationId = conversationLIZIZ2.getConversationId()) == null) {
                        conversationId = "";
                    }
                    c1837900xonLIZ.LIZIZ(conversationId, new IRequestListener<Conversation>() { // from class: X.0Eh7
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final /* bridge */ /* synthetic */ void onSuccess(Conversation conversation) {
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, String.valueOf(iMError));
                        }
                    });
                    if (ImAbNewReportV2Experiment.LIZ()) {
                        C1754720ved c1754720ved = new C1754720ved(this.f3733t);
                        c1754720ved.LJII();
                        c1754720ved.LIZJ("to_status", "off");
                        c1754720ved.report();
                    } else {
                        new C1854550yFe();
                        String strLIZJ = conversationModelImplLIZ.LIZJ();
                        Conversation conversationLIZIZ3 = conversationModelImplLIZ.LIZIZ();
                        if (conversationLIZIZ3 != null) {
                            strLJJJLZIJ2 = ConversationExtKt.LJJJLZIJ(conversationLIZIZ3);
                        } else {
                            strLJJJLZIJ2 = null;
                        }
                        C1854550yFe.LLILLJJLI(strLIZJ, "group", "off", "chat_mute_click", "chat_setting", "click", strLJJJLZIJ2, new HashMap());
                    }
                    C1854550yFe.LLF("chat_setting", conversationModelImplLIZ.LIZJ(), "all_msg");
                }
            }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", new ACListenerS556S0100000_34(this, 2), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
            return;
        }
        conversationModelImplLIZ.LJ(z, new IRequestListener<Conversation>() { // from class: X.0vfB
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final /* bridge */ /* synthetic */ void onSuccess(Conversation conversation) {
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                C398470Fd4.LIZJ(C1740710vI2.LIZJ(), iMError, true);
                C1755030vf8.LJJJ(this.a);
            }
        });
        String str2 = "on";
        if (ImAbNewReportV2Experiment.LIZ()) {
            C1754720ved c1754720ved = new C1754720ved(this.f3733t);
            c1754720ved.LJII();
            if (!z) {
                str2 = "off";
            }
            c1754720ved.LIZJ("to_status", str2);
            c1754720ved.report();
        } else {
            new C1854550yFe();
            String str3 = conversationModelImplLIZ.LIZIZ;
            if (!z) {
                str2 = "off";
            }
            Conversation conversationLIZIZ2 = conversationModelImplLIZ.LIZIZ();
            if (conversationLIZIZ2 != null) {
                strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLIZIZ2);
            } else {
                strLJJJLZIJ = null;
            }
            C1854550yFe.LLILLJJLI(str3, "group", str2, "chat_mute_click", "chat_setting", "click", strLJJJLZIJ, new HashMap());
        }
        String str4 = conversationModelImplLIZ.LIZIZ;
        if (z) {
            str = "mute";
        } else {
            str = "all_msg";
        }
        C1854550yFe.LLF("chat_setting", str4, str);
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        LJJJ(this);
    }
}
