package X;

import Y.ACListenerS9S0300000_8;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.list.IMRemoveMemberItem;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FXc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395810FXc extends C395820FXd {
    public static final /* synthetic */ int b = 0;
    public IMRemoveMemberItem a;

    @Override // X.C395820FXd
    public final void h2(IMMember member) {
        Intrinsics.checkNotNullParameter(member, "member");
        this.a = (IMRemoveMemberItem) member;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C395810FXc(View itemView, C395840FXf config, Function0<Unit> callback) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ob2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS9S0300000_8(this, itemView, callback, 7));
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        layoutParams.width = config.LIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        itemView.setPadding(0, UExKt.LIZIZ(5), 0, UExKt.LIZIZ(8));
        IMViewExtKt.setTopMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, UExKt.LIZIZ(1));
    }
}
