package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.adapter.TTCJPayToastAdapter;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0Wjv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835880Wjv implements TTCJPayToastAdapter {
    @Override // com.android.ttcjpaysdk.base.adapter.TTCJPayToastAdapter
    public final void showToast(Context context, String str, int i) {
        if (context != null && str != null && str.length() != 0) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3707, (ViewGroup) null);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text)).setText(str);
            Toast toast = new Toast(context);
            toast.setGravity(1, 0, 0);
            toast.setDuration(i);
            toast.setView(viewInflate);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toast);
        }
    }
}
