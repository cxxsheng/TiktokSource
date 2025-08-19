package X;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.room.api.playopt.topspeed.TopSpeedModeManager;
import com.bytedance.android.live.room.api.playopt.topspeed.TopSpeedModeUtils;
import com.bytedance.android.live.room.api.playopt.topspeed.base.LivePrefStatus;
import com.bytedance.android.live.room.api.playopt.topspeed.base.LiveRiskStatus;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;

/* renamed from: X.0sBP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621280sBP {
    public View LIZ;
    public View LIZIZ;
    public TextView LIZJ;
    public TextView LIZLLL;
    public LinearLayout LJ;
    public LiveSwitchButton LJFF;
    public LiveSwitchButton LJI;
    public LiveSwitchButton LJII;
    public boolean LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(View view, TextView textView) {
        String str;
        if (textView != null) {
            if (((Boolean) C1621250sBM.LIZJ.c).booleanValue()) {
                textView.setVisibility(8);
                if (view != null) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            textView.setVisibility(0);
            if (view != null) {
                view.setVisibility(0);
            }
            Lazy lazy = TopSpeedModeUtils.LIZ;
            TopSpeedModeManager topSpeedModeManager = TopSpeedModeManager.LJIIIZ;
            int iIntValue = topSpeedModeManager.LIZLLL.c.intValue();
            int iIntValue2 = topSpeedModeManager.LJ.c.intValue();
            LivePrefStatus livePrefStatus = LivePrefStatus.PREF_NORMAL;
            if (iIntValue == livePrefStatus.getCode()) {
                if (!TopSpeedModeUtils.LIZLLL().LIZLLL() && iIntValue2 == LiveRiskStatus.HIGH_RISK.getCode()) {
                    str = "卡顿发热耗电风险大，建议提前开启功能";
                } else {
                    str = "当前性能状态良好，暂时无需开启";
                }
            } else if (iIntValue != LivePrefStatus.PREF_MEDIUM.getCode() && iIntValue != LivePrefStatus.PREF_SERIOUS.getCode()) {
                str = "";
            } else {
                str = "检测到轻微卡顿，开启后流畅看播";
            }
            textView.setText(str);
            if (topSpeedModeManager.LIZLLL.c.intValue() == livePrefStatus.getCode() && topSpeedModeManager.LJ.c.intValue() == LiveRiskStatus.LOW_RISK.getCode()) {
                textView.setTextColor(KtvUtilsKt.LJFF(R.color.__res_0x7f061e78));
            } else {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
            }
        }
    }
}
