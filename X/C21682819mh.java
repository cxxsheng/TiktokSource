package X;

import com.bytedance.applog.priority.original.Model$EventType;

/* renamed from: X.19mh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21682819mh {
    public static Model$EventType LIZ(int i) {
        for (Model$EventType model$EventType : Model$EventType.values()) {
            if (model$EventType.getType() == i) {
                return model$EventType;
            }
        }
        return Model$EventType.Unknown;
    }
}
