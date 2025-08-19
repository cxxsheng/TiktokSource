package X;

import com.bytedance.sonic.base.utils.Log;

/* renamed from: X.0wcv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final /* synthetic */ class C1792100wcv {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Log.LogLevel.values().length];
        LIZ = iArr;
        iArr[Log.LogLevel.LOG_DEBUG.ordinal()] = 1;
        iArr[Log.LogLevel.LOG_INFO.ordinal()] = 2;
        iArr[Log.LogLevel.LOG_WARN.ordinal()] = 3;
        iArr[Log.LogLevel.LOG_ERROR.ordinal()] = 4;
        iArr[Log.LogLevel.LOG_FATAL.ordinal()] = 5;
    }
}
