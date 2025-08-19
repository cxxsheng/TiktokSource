package X;

import Y.ACListenerS42S0100000_4;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.ui.TeenAvatarImageWithVerify;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08cd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2198408cd extends RecyclerView.ViewHolder {
    public User a;
    public final TeenAvatarImageWithVerify b;
    public final DmtTextView c;
    public final DmtTextView d;

    public final void h2() {
        User user = this.a;
        if (user == null) {
            Intrinsics.throwUninitializedPropertyAccessException("user");
            user = null;
        }
        if (ModelExtKt.LJIIIZ(user)) {
            this.d.setText(R.string.__res_0x7f118802);
            this.d.setBackgroundResource(R.drawable.__res_0x7f085e7c);
            this.d.setTextColor(UiExtKt.LJII(R.color.TextPrimary));
        } else {
            this.d.setBackgroundResource(R.drawable.__res_0x7f085e7a);
            this.d.setTextColor(UiExtKt.LJII(R.color.white));
            DmtTextView subscribeView = this.d;
            Intrinsics.checkNotNullExpressionValue(subscribeView, "subscribeView");
            C2190108bI.LIZ(subscribeView);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2198408cd(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.roundAsCircle(true);
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder.build(), "build(...)");
        this.b = (TeenAvatarImageWithVerify) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.user_avatar);
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.user_name);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.btn_subscribe);
        this.d = dmtTextView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 558));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS42S0100000_4(this, 559));
    }
}
