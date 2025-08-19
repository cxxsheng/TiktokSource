package X;

import com.bytedance.im.core.model.Message;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yO3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859760yO3 {
    public static final boolean LIZIZ(Message message) {
        if (message == null || message.getSvrStatus() != 0 || message.getReadStatus() != 0 || message.getDeleted() != 0) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ(Message message) {
        if (message == null) {
            return false;
        }
        if (!Intrinsics.areEqual("44", message.getExt().get("a:hint_type")) && !Intrinsics.areEqual("60", message.getExt().get("a:hint_type")) && !Intrinsics.areEqual("62", message.getExt().get("a:hint_type")) && !Intrinsics.areEqual("64", message.getExt().get("a:hint_type")) && !Intrinsics.areEqual("61", message.getExt().get("a:hint_type")) && !Intrinsics.areEqual("63", message.getExt().get("a:hint_type")) && !Intrinsics.areEqual("65", message.getExt().get("a:hint_type"))) {
            return false;
        }
        return true;
    }
}
