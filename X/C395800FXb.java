package X;

import Y.ACListenerS9S0300000_8;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.list.IMAddMemberItem;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FXb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395800FXb extends C395820FXd {
    public static final /* synthetic */ int b = 0;
    public IMAddMemberItem a;

    @Override // X.C395820FXd
    public final void h2(IMMember member) {
        IMAddMemberItem iMAddMemberItem;
        Intrinsics.checkNotNullParameter(member, "member");
        if (member instanceof IMAddMemberItem) {
            iMAddMemberItem = (IMAddMemberItem) member;
        } else {
            iMAddMemberItem = null;
        }
        this.a = iMAddMemberItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C395800FXb(View itemView, C395840FXf config, String str, Function0<Unit> callback) {
        Map mapLIZLLL;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ob2);
        if (str != null && (mapLIZLLL = C1833720xi3.LIZLLL(str, "7")) != null) {
            String str2 = (String) mapLIZLLL.get(MiPushMessage.KEY_TITLE);
            textView.setText(str2 == null ? C817760Vvn.LJFF(R.string.__res_0x7f11433b) : str2);
            Object obj = mapLIZLLL.get("icon");
            if (Intrinsics.areEqual(obj, "public_invite_icon")) {
                imageView.setImageResource(R.drawable.im_icon_group_member_invite);
            } else if (Intrinsics.areEqual(obj, "social_invite_icon")) {
                imageView.setImageResource(R.drawable.im_icon_group_member_add);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS9S0300000_8(this, itemView, callback, 6));
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        layoutParams.width = config.LIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        itemView.setPadding(0, UExKt.LIZIZ(5), 0, UExKt.LIZIZ(8));
        IMViewExtKt.setTopMargin(textView, UExKt.LIZIZ(1));
    }
}
