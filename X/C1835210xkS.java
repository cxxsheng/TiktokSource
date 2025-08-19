package X;

import Y.ACListenerS558S0100000_36;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xkS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1835210xkS extends CommonSettingSwitchBlock {
    public ConversationModelImpl y;

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock, X.AbstractC1755130vfI
    public final void LJJIIZI() {
        super.LJJIIZI();
        this.y = C1754620veT.LIZ(this.f3733t);
        LJJJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJ() {
        /*
            r3 = this;
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r3.f3733t
            com.bytedance.im.core.model.Conversation r0 = r1.LJII(r0)
            androidx.appcompat.widget.SwitchCompat r2 = r3.LJJIJL()
            if (r0 == 0) goto L5b
            boolean r1 = r0.isFolded()
            r0 = 1
            if (r1 != r0) goto L5b
        L17:
            r2.setChecked(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMFixTalkBackDetailPageSetting.LIZ()
            if (r0 == 0) goto L45
            android.view.View r2 = r3.LJIILJJIL()
            androidx.appcompat.widget.SwitchCompat r0 = r3.LJJIJL()
            boolean r0 = r0.isChecked()
            if (r0 == 0) goto L46
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            X.0FQ7 r0 = r3.s
            java.lang.String r0 = r0.LIZ
            r1.append(r0)
            java.lang.String r0 = "已开启"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L42:
            X.C1435805cv.LIZIZ(r2, r0)
        L45:
            return
        L46:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            X.0FQ7 r0 = r3.s
            java.lang.String r0 = r0.LIZ
            r1.append(r0)
            java.lang.String r0 = "已关闭"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L42
        L5b:
            r0 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1835210xkS.LJJJ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1835210xkS(C0FQ7 data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingSwitchBlock
    public final void LJJIZ(boolean z) {
        if (z) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(LJJI());
            duxAlertDialogBuilder.title("折叠群聊");
            duxAlertDialogBuilder.message("折叠后将关闭全部通知消息，可在折叠的群聊中找到");
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "折叠", new ACListenerS558S0100000_36(this, 4), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, "取消", new ACListenerS558S0100000_36(this, 5), (ButtonStyleController.TextColorType) null, 4, (Object) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.build());
            return;
        }
        C1837890xom.LIZ().LIZIZ(this.f3733t, new IRequestListener<Conversation>() { // from class: X.0xkT
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                this.a.LJJJ();
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                this.a.LJJJ();
            }
        });
        C1854550yFe.LJJJJLL("chat_setting", this.f3733t, "off");
    }

    @Override // X.AbstractC1755130vfI, X.InterfaceC1755150vfK
    public final void onUpdateConversation(Conversation conversation, int i) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (!conversation.isFolded()) {
            LJJIJL().setChecked(false);
        }
    }
}
