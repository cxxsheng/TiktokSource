package com.bytedance.android.livesdk.interactivity.comment.frequentchat.view;

import X.C1621630sBy;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class SaveRepeatedChatConfirmDialog extends FrequentChatConfirmDialog {
    @Override // com.bytedance.android.livesdk.interactivity.comment.frequentchat.view.FrequentChatConfirmDialog
    public void setViewText(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.b5b)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f113322));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.d5y)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a087));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.title)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f113331));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveRepeatedChatConfirmDialog(Context context, Function0<Unit> cancelOperation, Function0<Unit> confirmOperation) {
        super(context, cancelOperation, confirmOperation);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cancelOperation, "cancelOperation");
        Intrinsics.checkNotNullParameter(confirmOperation, "confirmOperation");
    }
}
