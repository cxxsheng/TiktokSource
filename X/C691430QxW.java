package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.property.ToolsLivePhotoName;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.views.BaseRecordToolbarPrompt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QxW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C691430QxW extends BaseRecordToolbarPrompt {
    public static final C691430QxW LIZJ = new C691430QxW();
    public static String LIZLLL = "";
    public static final String LJ = "live_photo_keva";
    public static Function0<Unit> LJFF;

    @Override // com.ss.android.ugc.aweme.views.BaseRecordToolbarPrompt
    public final String LJFF() {
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.views.BaseRecordToolbarPrompt
    public final String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live_photo_prompt_shown_");
        sb.append(LIZLLL);
        sb.append(C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC425590Gfi
    public final void LIZJ(FragmentActivity activity, View icon, View view, String guideText) {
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
        c1386130m48.LIZ.LJIIL = activity.getString(R.string.__res_0x7f1152cc, ToolsLivePhotoName.LIZ());
        c1386130m48.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.TextReverse));
        c1386130m48.LIZ.LJFF = true;
        int i = -((int) UIUtils.dip2Px(activity, 4.0f));
        C1386110m46 c1386110m462 = c1386130m48.LIZ;
        c1386110m462.LJI = i;
        c1386110m462.LJJ = new InterfaceC1386190m4E() { // from class: X.0QxU
            @Override // X.InterfaceC1386190m4E
            public final void bubbleDismiss() {
                Function0<Unit> function0 = C691430QxW.LJFF;
                if (function0 != null) {
                    function0.invoke();
                }
                C691430QxW.LIZJ.LIZ = null;
            }
        };
        InterfaceC1386040m3z interfaceC1386040m3zLIZ = CreativeStylePopoverFactory.LIZ(activity, 1118, c1386130m48);
        interfaceC1386040m3zLIZ.LJIILIIL(icon, 3, true);
        this.LIZ = interfaceC1386040m3zLIZ;
        LJI();
    }
}
