package bytekn.foundation.logger;

import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "无效的系统类封装，请改为导入系统的包名")
/* loaded from: classes.dex */
public final class Log {
    public static final Log INSTANCE = new Log();

    @Deprecated(message = "无效的系统方法封装，请改为导入系统的包名", replaceWith = @ReplaceWith(expression = "Log.d(tag, message)", imports = {"android.util.Log"}))
    public final void d(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
