package X;

import com.ss.android.ugc.aweme.o.common.logger.LoggerType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kuB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1341520kuB {
    public static C1341530kuC LIZIZ(LoggerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new C1341530kuC("unknown", type);
    }

    public static C1341530kuC LIZ(String host, LoggerType type) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(type, "type");
        return new C1341530kuC(host, type);
    }
}
