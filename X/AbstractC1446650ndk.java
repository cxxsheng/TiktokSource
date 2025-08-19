package X;

import com.bytedance.android.live.broadcast.corepath.TaskLevel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ndk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1446650ndk extends AbstractC783390UhS {
    public final int hashCode() {
        if (this instanceof C1446730nds) {
            return ((C1446730nds) this).LIZ.hashCode() + getClass().hashCode();
        }
        return getClass().hashCode();
    }

    @Override // X.AbstractC783390UhS
    public final String toString() {
        if (this instanceof C1446730nds) {
            return ((C1446730nds) this).LIZ;
        }
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public AbstractC1446650ndk(TaskLevel taskLevel) {
        super(taskLevel);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        if (!(this instanceof C1446730nds) || !(obj instanceof C1446730nds)) {
            return true;
        }
        return Intrinsics.areEqual(((C1446730nds) this).LIZ, ((C1446730nds) obj).LIZ);
    }
}
