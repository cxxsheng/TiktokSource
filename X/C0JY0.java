package X;

import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "待删除，后续统一迁移到 ITicketGuardLogger 接口，因为有模块还在用目前先保留", replaceWith = @ReplaceWith(expression = "ITicketGuardLogger", imports = {}))
/* renamed from: X.0JY0, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0JY0 {
    void log(String str, String str2);
}
