package X;

import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eL0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1089070eL0 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NarrowScreenUtils screentWidth ");
        sb.append(UIUtils.getScreenWidth(context));
        sb.append("  screenHeight ");
        sb.append(UIUtils.getScreenHeight(context));
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        if (UIUtils.getScreenWidth(context) > C689430QuI.LIZ(360) && UIUtils.getScreenHeight(context) > C689430QuI.LIZ(725)) {
            return false;
        }
        return true;
    }
}
