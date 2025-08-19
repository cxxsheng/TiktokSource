package com.bytedance.android.live.broadcast.view;

import X.C059M;
import X.C1621630sBy;
import android.content.Context;
import android.text.Html;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class BanHistoryDialog extends CompanionPermissionDialog {
    @Override // com.bytedance.android.live.broadcast.view.CompanionPermissionDialog
    public int paddingTop() {
        return C1621630sBy.LIZJ(16.0f);
    }

    @Override // com.bytedance.android.live.broadcast.view.CompanionPermissionDialog
    /* renamed from: getTitle */
    public String mo293getTitle() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1193e7);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BanHistoryDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.live.broadcast.view.CompanionPermissionDialog
    public void loadContentLayout(FrameLayout frameLayout) {
        TextView textView = new TextView(getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new FrameLayout.LayoutParams(-2, -2));
        textView.setText(Html.fromHtml(C059M.LIZ.getValue().LIZ()));
        textView.setTextSize(14.0f);
        if (frameLayout != null) {
            frameLayout.addView(textView);
        }
    }
}
