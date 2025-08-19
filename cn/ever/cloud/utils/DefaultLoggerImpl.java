package cn.ever.cloud.utils;

import cn.ever.cloud.utils.LogHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DefaultLoggerImpl implements LogHelper.ILogger {
    public static final DefaultLoggerImpl INSTANCE = new DefaultLoggerImpl();

    @Override // cn.ever.cloud.utils.LogHelper.ILogger
    public void print(int i, String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
