package X;

import androidx.core.content.ContextCompat;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0xnk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837250xnk {
    public static final /* synthetic */ int LIZJ = 0;
    public final DmtTextView LIZ;
    public final Function0<Unit> LIZIZ;

    public C1837250xnk(DmtTextView dmtTextView, Function0 function0) {
        this.LIZ = dmtTextView;
        this.LIZIZ = function0;
    }

    public final void LIZIZ(boolean z, String str) {
        DmtTextView dmtTextView = this.LIZ;
        if (dmtTextView != null) {
            dmtTextView.setEnabled(z);
            dmtTextView.setText(str);
            dmtTextView.setBackgroundResource(R.drawable.im_group_enter_confirm_button_bg);
            dmtTextView.setTextColor(ContextCompat.getColorStateList(dmtTextView.getContext(), R.color.__res_0x7f060faf));
        }
    }

    public static int LIZ(int i, Integer num) {
        if (num != null) {
            if (num.intValue() != 7515 && num.intValue() != 7516 && num.intValue() != 7517) {
                if (num.intValue() == 7519) {
                    return 12;
                }
                if (num.intValue() == 7507) {
                    return 4;
                }
                if (num.intValue() == 7520) {
                    return 8;
                }
                if (num.intValue() != 7521 && num.intValue() != 7522) {
                    if (num.intValue() == 7602) {
                        return 9;
                    }
                    if (num.intValue() == 7601) {
                        return 10;
                    }
                    if (num.intValue() != 7534 && num.intValue() != 7541 && num.intValue() != 7834 && num.intValue() != 7803) {
                        if (num.intValue() != 7700) {
                            return i;
                        }
                        return 7700;
                    }
                    return 11;
                }
                return 7;
            }
            return 2;
        }
        return i;
    }
}
