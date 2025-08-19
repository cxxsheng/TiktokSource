package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS833S0100000_2;

/* renamed from: X.04Nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1131204Nv {
    public DataCenter LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public int LJFF;
    public WeakReference<View> LIZ = new WeakReference<>(null);
    public int LJ = 1;

    public final void LIZLLL() {
        int i;
        View view = this.LIZ.get();
        if (view != null) {
            boolean z = false;
            if (this.LIZLLL && ((this.LJ == 1 || (PadConfigUtils.LIZLLL() && !C04R7.LIZ.getValue().booleanValue())) && !LiveInitSettingKeys.get_LIVE_PLAYER_LAYOUT_V1_ENABLE())) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = this.LIZJ;
            }
            DataCenter dataCenter = this.LIZIZ;
            if (dataCenter != null) {
                if (view.getVisibility() == 0) {
                    z = true;
                }
                dataCenter.lambda$put$1("status_bar_is_visible", Boolean.valueOf(z));
            }
        }
    }

    public final void LIZIZ(int i) {
        this.LJ = i;
        LIZLLL();
    }

    public final void LIZJ(boolean z) {
        this.LIZLLL = z;
        LIZLLL();
    }

    public final void LIZ(int i) {
        this.LJFF = i;
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS833S0100000_2(this, 67));
    }
}
