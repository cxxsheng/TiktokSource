package X;

import com.bytedance.android.live.core.utils.DrawerHistoryErrorReporter;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BQl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C292160BQl {
    public static final Boolean LIZ = new SSettingKey<Boolean>() { // from class: X.0BQm
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();

    @JvmStatic
    public static final void LIZ(String method, Throwable error) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(error, "error");
        if (LIZ.booleanValue()) {
            DrawerHistoryErrorReporter drawerHistoryErrorReporter = DrawerHistoryErrorReporter.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DrawerHistoryExpCollect->");
            sb.append(method);
            drawerHistoryErrorReporter.reportException(StringBuilderCache.release(sb), error);
        }
    }
}
