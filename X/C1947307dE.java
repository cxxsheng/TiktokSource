package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.ui.AudienceResolutionItemInfo;
import com.bytedance.android.livesdk.chatroom.ui.PaidInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07dE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1947307dE extends RecyclerView.ViewHolder {
    public final C07G5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1947307dE(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = C07G4.LIZ.getValue();
    }

    public final void h2(AudienceResolutionItemInfo audienceResolutionItemInfo) {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CharSequence text;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        CharSequence text2;
        int i2;
        CharSequence text3;
        PaidInfo paidInfo;
        boolean z = false;
        if (audienceResolutionItemInfo != null && (paidInfo = audienceResolutionItemInfo.getPaidInfo()) != null && paidInfo.isPaid()) {
            z = true;
            i = R.color.__res_0x7f061d73;
        } else {
            i = R.color.__res_0x7f0623a8;
        }
        int iLJ = C1621630sBy.LJ(i);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.u_b_res_0x7f0a8bb2)).setTextColor(iLJ);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.stt)).setTextColor(iLJ);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xld)).setTextColor(iLJ);
        View view = this.itemView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("已选中 ");
        View view2 = this.itemView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.u_b_res_0x7f0a8bb2);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CharSequence charSequence = "";
        if (textView == null || (text = textView.getText()) == null) {
            text = "";
        }
        sb.append((Object) text);
        View view3 = this.itemView;
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.stt);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (textView2 == null || (text2 = textView2.getText()) == null) {
            text2 = "";
        }
        sb.append((Object) text2);
        View view4 = this.itemView;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.xld);
        }
        TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (textView3 != null && (text3 = textView3.getText()) != null) {
            charSequence = text3;
        }
        sb.append((Object) charSequence);
        sb.append("按钮");
        view.setContentDescription(StringBuilderCache.release(sb));
        if (z) {
            i2 = R.drawable.__res_0x7f0864d9;
        } else {
            i2 = R.drawable.__res_0x7f0864d8;
        }
        this.itemView.setBackgroundResource(i2);
    }
}
