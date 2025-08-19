package X;

import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.fakeicon.ActionType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05p1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1510805p1 extends PopupWindow {
    public final Activity LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1510805p1(ActionType type, Activity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        setContentView(activity.getLayoutInflater().inflate(R.layout.__res_0x7f0d0864, (ViewGroup) null));
        setWidth(UIUtils.getScreenWidth(activity));
        setHeight(-2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        setBackgroundDrawable(new ColorDrawable(0));
        setAnimationStyle(R.style.__res_0x7f1206f4);
        ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(C817760Vvn.LJFF(R.string.__res_0x7f111a7c));
        textView.setText(C817760Vvn.LJFF(R.string.__res_0x7f111a78));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 2075));
        setOutsideTouchable(true);
    }
}
