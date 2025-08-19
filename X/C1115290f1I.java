package X;

import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f1I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115290f1I {
    public final ExceptionResult LIZ;

    public final String LIZ() {
        String msg = this.LIZ.getMsg();
        Intrinsics.checkNotNullExpressionValue(msg, "getMsg(...)");
        return msg;
    }

    public C1115290f1I(ExceptionResult original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.LIZ = original;
    }
}
