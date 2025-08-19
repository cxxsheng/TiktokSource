package X;

import android.content.Context;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SWg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726830SWg {
    public static final /* synthetic */ int LIZ = 0;

    public static C728340Sar LIZ(Context context) {
        float fDip2Px;
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC726820SWf interfaceC726820SWf = C0T31.LIZJ;
        if (interfaceC726820SWf != null && interfaceC726820SWf.LIZIZ() > 0) {
            fDip2Px = UIUtils.dip2Px(context, -52.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(context, 10.0f);
        }
        return C0SX6.LIZ(context, (int) fDip2Px, AFLambdaS315S0000000_17.get$arr$(31));
    }
}
