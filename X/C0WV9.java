package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.ContextThemeWrapper;
import com.ss.android.ugc.aweme.ability.IAppMonitorAbility;
import com.ss.android.ugc.aweme.common.ability.AppMonitorAbility;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WV9, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WV9 {
    public static final Activity LIZ(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextThemeWrapper) {
            ContextWrapper contextWrapper = (ContextWrapper) context;
            if (contextWrapper.getBaseContext() instanceof Activity) {
                Context baseContext = contextWrapper.getBaseContext();
                Intrinsics.checkNotNull(baseContext, "null cannot be cast to non-null type android.app.Activity");
                return (Activity) baseContext;
            }
        }
        IAppMonitorAbility iAppMonitorAbilityLIZJ = AppMonitorAbility.LIZJ();
        Intrinsics.checkNotNull(iAppMonitorAbilityLIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ability.IAppMonitorAbility");
        return iAppMonitorAbilityLIZJ.getCurrentActivity();
    }
}
