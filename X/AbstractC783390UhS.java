package X;

import com.bytedance.android.live.broadcast.corepath.TaskLevel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UhS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC783390UhS {
    public AbstractC783390UhS() {
        this(TaskLevel.Normal);
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public AbstractC783390UhS(TaskLevel level) {
        Intrinsics.checkNotNullParameter(level, "level");
    }
}
