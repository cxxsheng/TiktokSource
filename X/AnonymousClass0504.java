package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenDialogController;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.SetTimeLockActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0504, reason: invalid class name */
/* loaded from: classes23.dex */
public final class AnonymousClass0504 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, Object thisClazz, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(thisClazz, "thisClazz");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (Intrinsics.areEqual(enterFrom, "")) {
            C1315250kDo.LJIILJJIL("teen_mode_alert");
        } else {
            C1315250kDo.LJIILJJIL(enterFrom);
        }
        TeenDialogController.LIZ.getClass();
        Integer num = TeenDialogController.LIZJ;
        if (num != null && num.intValue() == 4) {
            C1315250kDo.LJIIIIZZ("teen_mode", "appeal");
            return;
        }
        if (TeenDialogController.LIZIZ()) {
            String name = thisClazz.getClass().getName();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AbsNewUpdatedTeenGuideDialog jumpToTeenMode className=");
            sb.append(name);
            C020P.LIZ(StringBuilderCache.release(sb));
            Intrinsics.checkNotNull(name);
            TeenDialogController.LIZ(context, name);
            return;
        }
        SetTimeLockActivity.a4(1, context, null);
    }
}
