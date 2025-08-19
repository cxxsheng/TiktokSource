package X;

import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* renamed from: X.11F7, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11F7 {
    @Deprecated(message = "PopView已经全量", replaceWith = @ReplaceWith(expression = "IPopViewRegistry", imports = {}))
    public static void LIZ(boolean z) {
        C11F6.b = z;
        EventBusWrapper.post(new C998803od(z));
    }
}
