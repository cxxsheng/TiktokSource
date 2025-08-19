package X;

import android.view.View;
import android.widget.TextView;
import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.chatroom.vs_base.toolbar.widget.ReplayScheduleCloseTimeManager;
import com.bytedance.android.livesdkapi.model.VSFoldFixConfig;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.06b1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1678806b1 extends AbstractC1711206gF {
    public final void LJIILL(View view, TextView textView) {
        String strLIZIZ;
        int iLJ;
        SettingKey<VSFoldFixConfig> settingKey = LiveSettingKeys.LIVE_VS_FOLD_FIX_CONFIG;
        if ((!settingKey.getValue().getEnable() || !LIZIZ()) && (LJII() || LJ())) {
            if (ReplayScheduleCloseTimeManager.LJ == -2) {
                if (LJFF() && !LJII()) {
                    if (view != null) {
                        view.setBackgroundResource(R.drawable.__res_0x7f08731e);
                        view.setAlpha(1.0f);
                    }
                } else if (view != null) {
                    view.setBackgroundResource(R.drawable.__res_0x7f08731f);
                    view.setAlpha(0.7f);
                }
            } else if (LJFF() && !LJII()) {
                if (view != null) {
                    view.setBackgroundResource(R.drawable.__res_0x7f08731c);
                }
            } else if (view != null) {
                view.setBackgroundResource(R.drawable.__res_0x7f08731d);
            }
        }
        long j = ReplayScheduleCloseTimeManager.LJ;
        if (j == -2) {
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b327));
                if (!settingKey.getValue().getEnable() || !LIZIZ()) {
                    if (LJII() || LJ()) {
                        if (!LJIIIZ() && !LJII()) {
                            iLJ = C1621630sBy.LJ(R.color.__res_0x7f062228);
                        } else {
                            iLJ = C1621630sBy.LJ(R.color.__res_0x7f062229);
                        }
                        textView.setTextColor(iLJ);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if ((!settingKey.getValue().getEnable() || !LIZIZ()) && (LJII() || LJ())) {
            if (textView == null) {
                return;
            } else {
                textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062390));
            }
        } else if (textView == null) {
            return;
        }
        if (j == -1) {
            strLIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11b32d);
        } else {
            strLIZIZ = C1719606hb.LIZIZ(j);
        }
        textView.setText(strLIZIZ);
    }
}
