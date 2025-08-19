package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey(preciseExperiment = true, value = "notice_detail_inflate_opt")
/* renamed from: X.15AJ, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C15AJ {
    public static final boolean LIZ = ABManager.getInstance().getBooleanValue(true, "notice_detail_inflate_opt", 31744, false);

    public static View LIZ(Activity activity, int i, Function0 function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(function0, "default");
        if (!TiktokSkinHelper.isNightMode() && LIZ) {
            Nita nita = Nita.INSTANCE;
            if (nita.hasNitaView("notification_detail")) {
                return AbsGlobalNitaView.getReuseViewWithActvity$default((AbsGlobalNitaView) nita.getNitaView("notification_detail"), i, activity, false, 4, null);
            }
        }
        return (View) function0.invoke();
    }
}
