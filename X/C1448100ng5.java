package X;

import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;

/* renamed from: X.0ng5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1448100ng5 {
    public final ViewGroup LIZ;
    public final LiveSwitchButton LIZIZ;

    public final void LIZ(boolean z) {
        LiveSwitchButton liveSwitchButton;
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            LiveSwitchButton liveSwitchButton2 = this.LIZIZ;
            if ((liveSwitchButton2 != null && liveSwitchButton2.isChecked() == z) || (liveSwitchButton = this.LIZIZ) == null) {
                return;
            }
            liveSwitchButton.LJ(false, false);
        }
    }

    public final void LIZIZ(boolean z) {
        if (z) {
            ViewGroup viewGroup = this.LIZ;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.LIZ;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(8);
    }

    public C1448100ng5(ConstraintLayout constraintLayout, LiveSwitchButton liveSwitchButton) {
        this.LIZ = constraintLayout;
        this.LIZIZ = liveSwitchButton;
    }
}
