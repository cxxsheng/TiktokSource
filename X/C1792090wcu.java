package X;

import com.bytedance.sonic.base.utils.LoggerUtil;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wcu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1792090wcu {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String tag, String messages) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(messages, "messages");
        String strLIZ = LoggerUtil.LIZ(messages);
        if (ALog.isInitSuccess()) {
            ALog.e(tag, strLIZ);
        }
    }

    @JvmStatic
    public static final void LIZIZ(String tag, String messages) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(messages, "messages");
        String strLIZ = LoggerUtil.LIZ(messages);
        if (ALog.isInitSuccess()) {
            ALog.i(tag, strLIZ);
        }
    }
}
