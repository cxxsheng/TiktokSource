package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uiy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1718970uiy implements InterfaceC1864180yVB {
    public abstract void LIZIZ(Context context, InterfaceC1721500un3 interfaceC1721500un3, InterfaceC1728110uxi interfaceC1728110uxi);

    public abstract String LIZJ();

    public abstract boolean LIZLLL(InterfaceC1728110uxi interfaceC1728110uxi);

    @Override // X.InterfaceC1864180yVB
    public final boolean LIZ(Context context, InterfaceC1721500un3 ripsJoin, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsJoin, "ripsJoin");
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        if (!LIZLLL(ripsContext)) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doBindPage by ");
        sb.append(LIZJ());
        sb.append(", class:");
        sb.append(getClass().getName());
        IMLog.i(StringBuilderCache.release(sb));
        LIZIZ(context, ripsJoin, ripsContext);
        return true;
    }
}
