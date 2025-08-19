package X;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10pB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19405010pB {
    public static WeakReference<Context> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public static final Context LIZIZ(Context context) {
        Context contextThemeWrapper;
        Context contextLIZ;
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (context instanceof InterfaceC19404810p9) {
            InterfaceC19404810p9 interfaceC19404810p9 = (InterfaceC19404810p9) context;
            boolean zI3 = interfaceC19404810p9.I3();
            boolean zF0 = interfaceC19404810p9.F0();
            if (!zI3) {
                WeakReference<Context> weakReference = LIZ;
                if (weakReference == null || (contextThemeWrapper = weakReference.get()) == null) {
                    if (zF0) {
                        contextLIZ = ThemeHelperKt.LIZIZ(context);
                    } else {
                        contextLIZ = ThemeHelperKt.LIZ(context);
                    }
                    contextThemeWrapper = new ContextThemeWrapper(contextLIZ, R.style.AppTheme);
                    LIZ = new WeakReference<>(contextThemeWrapper);
                }
                return contextThemeWrapper;
            }
        }
        return context;
    }

    public static final void LIZ(Query query, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(query, "<this>");
        query.view().setContentDescription(charSequence);
    }

    public static final View LIZJ(int i, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(LIZIZ(context)), i, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
