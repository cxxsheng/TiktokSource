package X;

import Y.ACListenerS6S0300000_4;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.model.WechatCALink;
import com.ss.android.ugc.exview.ExTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08TB, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08TB extends RecyclerView.ViewHolder {
    public final DuxTextView a;
    public final ExTextView b;
    public final RemoteImageView c;
    public WechatCALink d;
    public boolean e;

    public final void h2() {
        if (this.e) {
            ExTextView exTextView = this.b;
            if (exTextView != null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadius(UExKt.dp(4));
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.BGInput));
                exTextView.setBackground(gradientDrawable);
            }
            ExTextView exTextView2 = this.b;
            if (exTextView2 != null) {
                exTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060187));
            }
            ExTextView exTextView3 = this.b;
            if (exTextView3 != null) {
                exTextView3.setText("已发送");
                return;
            }
            return;
        }
        ExTextView exTextView4 = this.b;
        if (exTextView4 != null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(UExKt.dp(4));
            gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060156));
            exTextView4.setBackground(gradientDrawable2);
        }
        ExTextView exTextView5 = this.b;
        if (exTextView5 != null) {
            exTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.ConstTextInverse));
        }
        ExTextView exTextView6 = this.b;
        if (exTextView6 == null) {
            return;
        }
        exTextView6.setText("发送");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08TB(View item, Function2<? super WechatCALink, ? super C08TB, Unit> callback) {
        super(item);
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.ov__res_0x7f0a6348);
        ExTextView exTextView = (ExTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.d9w);
        this.b = exTextView;
        this.c = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(item, R.id.avatar_iv);
        if (exTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(exTextView, new ACListenerS6S0300000_4(exTextView, this, callback, 40));
        }
    }
}
