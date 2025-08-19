package X;

import android.os.CountDownTimer;
import com.ss.android.ugc.aweme.setting.ui.SettingNestedScrollView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;

/* renamed from: X.1Cy1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2251741Cy1 {
    public final /* synthetic */ SettingNestedScrollView LIZ;

    public C2251741Cy1(SettingNestedScrollView settingNestedScrollView) {
        this.LIZ = settingNestedScrollView;
    }

    public final void LIZ(boolean z) {
        SettingNestedScrollView settingNestedScrollView = this.LIZ;
        settingNestedScrollView.d = z;
        if (z) {
            if (!settingNestedScrollView.c) {
                settingNestedScrollView.c = true;
                settingNestedScrollView.getScrollCountTimer().cancel();
                this.LIZ.setScrollSate(1);
                return;
            }
            return;
        }
        if (!settingNestedScrollView.c) {
            return;
        }
        settingNestedScrollView.c = false;
        CountDownTimer scrollCountTimer = settingNestedScrollView.getScrollCountTimer();
        if (scrollCountTimer != null) {
            CallbackContextCarrier.captureAndSet(scrollCountTimer);
        }
        scrollCountTimer.start();
    }
}
