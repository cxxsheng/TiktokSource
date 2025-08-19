package X;

import android.content.Context;
import com.ss.android.ugc.aweme.im.business.chat.feature.menu.InputMenuApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718770uie {
    public static DisplayTiming LIZ(Context context, InterfaceC1728110uxi ripsContext, SingleSessionInfo singleSessionInfo) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        InputMenuApi.Companion.getClass();
        boolean zLIZIZ = C1717860uhB.LIZIZ(context, singleSessionInfo);
        if (!Intrinsics.areEqual(ripsContext.LJI().LIZ(Boolean.TYPE, "showStrangerBar"), Boolean.TRUE) && !zLIZIZ) {
            return DisplayTiming.WithFirstFrame;
        }
        return DisplayTiming.Lazy;
    }
}
