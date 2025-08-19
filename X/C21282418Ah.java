package X;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.bytedance.timon.calendar.TimonCalendarManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Ah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21282418Ah {
    public final Context LIZ;

    public final boolean LIZ() {
        if (ContextCompat.checkSelfPermission(this.LIZ, "android.permission.WRITE_CALENDAR") == 0) {
            return true;
        }
        return false;
    }

    public C21282418Ah(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        TimonCalendarManager.INSTANCE.init(context);
    }
}
