package X;

import Y.ACListenerS71S0100000_34;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vCa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737330vCa extends RecyclerView.ViewHolder {
    public final EmojiChooseParams a;
    public final View b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1737330vCa(Context ctx, EmojiChooseParams params, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = params;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hk__res_0x7f0a3504);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.opq);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v_x_res_0x7f0a91f3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v_w_res_0x7f0a91f2);
        AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hmf);
        if (params.lightDarkMode && TiktokSkinHelper.isNightMode()) {
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ctx, R.color.__res_0x7f060198));
            }
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ctx, R.color.__res_0x7f060198));
            }
            if (appCompatTextView != null) {
                appCompatTextView.setBackgroundResource(R.drawable.__res_0x7f081c0e);
            }
        }
        C1474605jB.LIZIZ(textView, "精灵表情");
        C1474605jB.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "更新表情");
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS71S0100000_34(this, 0));
        }
    }
}
