package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.shortvideo.config.RecordTabStructureNewSplitToolbarIcon;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.views.BaseRecordToolbarPrompt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QxX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C691440QxX extends BaseRecordToolbarPrompt {
    public static final C691440QxX LIZJ = new C691440QxX();
    public static final String LIZLLL = "split_shoot_duration";
    public static final String LJ = "split_shoot_duration_prompt_shown";

    @Override // com.ss.android.ugc.aweme.views.BaseRecordToolbarPrompt
    public final String LJ() {
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.views.BaseRecordToolbarPrompt
    public final String LJFF() {
        return LIZLLL;
    }

    @Override // X.AbstractC425590Gfi
    public final void LIZJ(FragmentActivity activity, View icon, View view, String guideText) {
        int i;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(guideText, "guideText");
        InterfaceC1386040m3z interfaceC1386040m3z = this.LIZ;
        if (interfaceC1386040m3z != null) {
            interfaceC1386040m3z.LIZ();
        }
        C1386130m48 c1386130m48 = new C1386130m48();
        C1386110m46 c1386110m46 = c1386130m48.LIZ;
        c1386110m46.LIZLLL = true;
        c1386110m46.LJJII = false;
        c1386110m46.LJIIZILJ = true;
        c1386110m46.LJ = false;
        c1386110m46.LIZIZ = PageSessionHandleDelay.DEFAULT;
        c1386130m48.LIZ(-1);
        if (((Boolean) RecordTabStructureNewSplitToolbarIcon.LIZ.getValue()).booleanValue()) {
            i = R.string.__res_0x7f117152;
        } else {
            i = R.string.__res_0x7f117151;
        }
        c1386130m48.LIZ.LJIIL = activity.getString(i);
        c1386130m48.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.TextReverse));
        c1386130m48.LIZ.LJFF = true;
        int i2 = -((int) UIUtils.dip2Px(activity, 4.0f));
        C1386110m46 c1386110m462 = c1386130m48.LIZ;
        c1386110m462.LJI = i2;
        c1386110m462.LJJ = new InterfaceC1386190m4E() { // from class: X.0QxV
            @Override // X.InterfaceC1386190m4E
            public final void bubbleDismiss() {
                C691440QxX.LIZJ.LIZ = null;
            }
        };
        InterfaceC1386040m3z interfaceC1386040m3zLIZ = CreativeStylePopoverFactory.LIZ(activity, 1119, c1386130m48);
        interfaceC1386040m3zLIZ.LJIILIIL(icon, 3, true);
        this.LIZ = interfaceC1386040m3zLIZ;
        LJI();
    }
}
