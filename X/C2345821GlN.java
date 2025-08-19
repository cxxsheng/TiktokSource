package X;

import Y.ACListenerS14S0500000_51;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.model.response.action.ECBizActionData;
import com.bytedance.android.ec.model.response.action.ECDialogAction;
import com.bytedance.android.ec.model.response.action.ECDialogButton;
import com.bytedance.android.ec.model.response.action.ECDialogContent;
import com.bytedance.android.ec.model.response.action.ECDialogData;
import com.bytedance.android.ec.model.response.action.ECDialogTextItem;
import com.bytedance.android.livesdk.livecommerce.dynamiccontext.LiveDynamicContext;
import com.bytedance.android.ui.ec.widget.dialog.ECAlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GlN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345821GlN extends AbstractC624930OWi<ECDialogData> {
    public static void LIZJ(Context context, ECDialogAction eCDialogAction, Object obj) {
        C0OSP c0osp;
        if (eCDialogAction != null) {
            int actionType = eCDialogAction.getActionType();
            if (actionType != 1) {
                if (actionType == 4) {
                    String strLIZJ = C0OSF.LIZJ(eCDialogAction.getActionType(), null);
                    c0osp = new C0OSP("LiveList", strLIZJ, C0OSF.LIZIZ(strLIZJ, eCDialogAction));
                } else {
                    return;
                }
            } else {
                ECBizActionData bizAction = eCDialogAction.getBizAction();
                if (bizAction == null) {
                    return;
                }
                String strLIZJ2 = C0OSF.LIZJ(eCDialogAction.getActionType(), bizAction.getActionName());
                c0osp = new C0OSP("LiveList", strLIZJ2, C0OSF.LIZIZ(strLIZJ2, eCDialogAction));
            }
            Lazy<LiveDynamicContext> lazy = LiveDynamicContext.LIZJ;
            C623880OSh.LIZ().LIZ().LIZ(context, c0osp, obj, null, null);
        }
    }

    @Override // X.AbstractC624930OWi
    public final void LIZ(Context context, ECDialogData eCDialogData, Object obj, InterfaceC623520OQx interfaceC623520OQx, InterfaceC2346711Gmo interfaceC2346711Gmo) {
        List<ECDialogTextItem> textContent;
        ECDialogData eCDialogData2 = eCDialogData;
        if (context != null && eCDialogData2 != null) {
            ECAlertDialog eCAlertDialog = new ECAlertDialog(context);
            String title = eCDialogData2.getTitle();
            if (title != null && title.length() > 0) {
                eCAlertDialog.setTitle(title);
            }
            ECDialogContent content = eCDialogData2.getContent();
            if (content != null && (textContent = content.getTextContent()) != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int i = 0;
                for (ECDialogTextItem eCDialogTextItem : textContent) {
                    String text = eCDialogTextItem.getText();
                    if (text != null && text.length() > 0) {
                        spannableStringBuilder.append((CharSequence) text);
                        int length = text.length() + i;
                        ECColorUtils eCColorUtils = ECColorUtils.INSTANCE;
                        String color = eCDialogTextItem.getColor();
                        eCColorUtils.getClass();
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(ECColorUtils.LIZ(color, 0)), i, length, 17);
                        i = length;
                    }
                }
                eCAlertDialog.setMessage(spannableStringBuilder);
            }
            ECDialogButton confirmButton = eCDialogData2.getConfirmButton();
            CharSequence charSequence = "";
            if (confirmButton != null) {
                CharSequence text2 = confirmButton.getText();
                if (text2 == null) {
                    text2 = "";
                }
                eCAlertDialog.setPositiveButton(text2, new ACListenerS14S0500000_51(this, eCDialogData2, context, confirmButton, obj, 0));
            }
            ECDialogButton cancelButton = eCDialogData2.getCancelButton();
            if (cancelButton != null) {
                CharSequence text3 = cancelButton.getText();
                if (text3 != null) {
                    charSequence = text3;
                }
                eCAlertDialog.setNegativeButton(charSequence, new ACListenerS14S0500000_51(this, eCDialogData2, context, cancelButton, obj, 1));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(eCAlertDialog);
            final String dialogName = eCDialogData2.getDialogName();
            final Map<String, String> eventParam = eCDialogData2.getEventParam();
            AsyncTaskKt.asyncEventWithoutLibra("ECAlertDialogShowEvent", new Runnable() { // from class: X.15er
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str = dialogName;
                    if (str == null) {
                        str = "";
                    }
                    AbstractC621950OKw abstractC621950OKw = new AbstractC621950OKw(str) { // from class: X.15eq
                        /* JADX WARN: Illegal instructions before constructor call */
                        {
                            Intrinsics.checkNotNullParameter(str, "dialogName");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("livesdk_");
                            sb.append(str);
                            sb.append("_dialog_show");
                            super(StringBuilderCache.release(sb));
                        }
                    };
                    abstractC621950OKw.LJ(eventParam);
                    abstractC621950OKw.LJII();
                }
            });
            if (interfaceC2346711Gmo != null) {
                interfaceC2346711Gmo.onSuccess();
                return;
            }
            return;
        }
        if (interfaceC2346711Gmo != null) {
            interfaceC2346711Gmo.onFail(0, null);
        }
    }
}
