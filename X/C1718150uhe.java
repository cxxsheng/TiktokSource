package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uhe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718150uhe {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(InputPanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (ImInputDrawerExp.LIZ(Integer.valueOf(params.LIZ.getChatType()))) {
            return R.drawable.im_selector_input_multi_panel_ui_opt2;
        }
        return R.drawable.im_selector_input_multi_panel_ui_opt;
    }
}
