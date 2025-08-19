package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpplatform.service.ui.dialog.ModalDialog;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1CDu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class RunnableC2231071CDu implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Activity a;
    public final /* synthetic */ BdpModalConfig b;
    public final /* synthetic */ BdpShowModalCallback c;

    @Override // java.lang.Runnable
    public final void run() {
        ModalDialog.Builder builder = ModalDialog.Builder.builder(this.a);
        builder.title(this.b.title);
        builder.titleSize(this.b.titleSize);
        builder.titleBold(this.b.titleBold);
        builder.content(this.b.content);
        builder.contentSize(this.b.contentSize);
        builder.contentBold(this.b.contentBold);
        builder.contentMaxLine(this.b.contentMaxLine.intValue());
        builder.showCancel(this.b.showCancel);
        builder.cancelable(this.b.cancelable);
        builder.negativeBtnText(this.b.cancelText);
        builder.positiveBtnText(this.b.confirmText);
        builder.negativeBtnTextColor(this.b.cancelColor);
        builder.positiveBtnTextColor(this.b.confirmColor);
        builder.editable(this.b.editable);
        builder.placeholderText(this.b.placeholderText);
        builder.imageSrc(this.b.imageBitmap);
        builder.onNegativeBtnClickListener(new ModalDialog.OnNegativeBtnClickListener() { // from class: X.1CDy
            @Override // com.bytedance.bdp.bdpplatform.service.ui.dialog.ModalDialog.OnNegativeBtnClickListener
            public final void onClick() {
                this.LIZ.c.onCancelClick();
            }
        });
        builder.onPositiveBtnClickListener(new ModalDialog.OnPositiveBtnClickListener() { // from class: X.1CDw
            @Override // com.bytedance.bdp.bdpplatform.service.ui.dialog.ModalDialog.OnPositiveBtnClickListener
            public final void onClick() {
                this.LIZ.c.onConfirmClick();
            }

            @Override // com.bytedance.bdp.bdpplatform.service.ui.dialog.ModalDialog.OnPositiveBtnClickListener
            public final void onClickWithContent(String str) {
                this.LIZ.c.onConfirmClickWithContent(str);
            }
        });
        builder.onModalStatusListener(this.b.onModalStatusListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.build());
    }

    public RunnableC2231071CDu(Activity activity, BdpModalConfig bdpModalConfig, BdpShowModalCallback bdpShowModalCallback) {
        this.a = activity;
        this.b = bdpModalConfig;
        this.c = bdpShowModalCallback;
    }
}
