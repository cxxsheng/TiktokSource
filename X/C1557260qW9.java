package X;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.webkit.WebView;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qW9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557260qW9 implements InterfaceC1524250peu {
    @Override // X.InterfaceC1524250peu
    public final void LIZ(WebView webView, C1557280qWB c1557280qWB) {
        if (webView != null && c1557280qWB != null) {
            ActivityUtil activityUtil = ActivityUtil.INSTANCE;
            Context context = webView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ComponentCallbacks2 activityByContext = activityUtil.getActivityByContext(context);
            if (activityByContext instanceof InterfaceC1557270qWA) {
                ((InterfaceC1557270qWA) activityByContext).LLLLJI(c1557280qWB);
            }
            SecurityServiceImpl.LJIIIIZZ().LIZLLL();
            C1236000i9z c1236000i9z = C1236000i9z.LIZ;
            if (c1236000i9z.LIZJ() && c1236000i9z.LJII()) {
                String str = c1557280qWB.LIZ;
                Intrinsics.checkNotNullExpressionValue(str, "getOriginUrl(...)");
                c1236000i9z.LJIIJJI(c1557280qWB.LIZJ, str, c1557280qWB.LIZLLL);
            }
        }
    }
}
