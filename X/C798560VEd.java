package X;

import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginLimitLargeFontExp;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VEd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798560VEd {
    public static final void LIZ(AppCompatTextView title) {
        Intrinsics.checkNotNullParameter(title, "title");
        if (AccountLoginLimitLargeFontExp.LIZ()) {
            return;
        }
        AhaUtil.Companion.getClass();
        float integer = C817760Vvn.LJ().getInteger(R.integer.__res_0x7f0b0092);
        if (LargeFontModeService.LIZ().getSpecialDipSize(C817760Vvn.LJ().getInteger(R.integer.__res_0x7f0b0093)) > integer) {
            title.setTextSize(1, integer);
        }
    }
}
