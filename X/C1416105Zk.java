package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.05Zk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1416105Zk {
    public static final C1416105Zk LIZ = new C1416105Zk();

    public static void LIZ(View view, TextView textView, LiveSwitchButton liveSwitchButton, boolean z) {
        String strLJJIII;
        String str;
        CharSequence text;
        LiveAccessibilityHelper.LJIIJJI(liveSwitchButton);
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(liveSwitchButton, 653));
        }
        view.setImportantForAccessibility(1);
        StringBuilder sb = new StringBuilder();
        if (textView == null || (text = textView.getText()) == null || (strLJJIII = text.toString()) == null) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119728);
        }
        sb.append(strLJJIII);
        sb.append(' ');
        if (z) {
            str = "开启";
        } else {
            str = "关闭";
        }
        sb.append(str);
        view.setContentDescription(sb.toString());
    }
}
