package com.bytedance.android.ec.sdk.helper;

import android.util.Log;
import com.bytedance.android.ec.local.api.IECLocalLogApi;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes44.dex */
public final class DLog {
    public static final DLog INSTANCE = new DLog();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DLog$printer$2) new Function0<IECLocalLogApi>() { // from class: com.bytedance.android.ec.sdk.helper.DLog$printer$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ IECLocalLogApi invoke() {
            IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
            if (eCLocalService != null) {
                return eCLocalService.localLog();
            }
            return null;
        }
    });

    public static IECLocalLogApi LIZ() {
        return (IECLocalLogApi) LIZ.getValue();
    }

    public final void d(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IECLocalLogApi iECLocalLogApiLIZ = LIZ();
        if (iECLocalLogApiLIZ != null) {
            iECLocalLogApiLIZ.log(3, tag, msg);
        }
    }

    public final void e(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IECLocalLogApi iECLocalLogApiLIZ = LIZ();
        if (iECLocalLogApiLIZ != null) {
            iECLocalLogApiLIZ.log(6, tag, msg);
        }
    }

    public final void i(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IECLocalLogApi iECLocalLogApiLIZ = LIZ();
        if (iECLocalLogApiLIZ != null) {
            iECLocalLogApiLIZ.log(4, tag, msg);
        }
    }

    public final void v(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IECLocalLogApi iECLocalLogApiLIZ = LIZ();
        if (iECLocalLogApiLIZ != null) {
            iECLocalLogApiLIZ.log(2, tag, msg);
        }
    }

    public final void w(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IECLocalLogApi iECLocalLogApiLIZ = LIZ();
        if (iECLocalLogApiLIZ != null) {
            iECLocalLogApiLIZ.log(5, tag, msg);
        }
    }

    public final void e(String tag, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IECLocalLogApi iECLocalLogApiLIZ = LIZ();
        if (iECLocalLogApiLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("\n            ");
            sb.append(msg);
            sb.append("\n            ");
            sb.append(Log.getStackTraceString(th));
            sb.append("\n            ");
            iECLocalLogApiLIZ.log(6, tag, StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
        }
    }

    public final void w(String tag, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IECLocalLogApi iECLocalLogApiLIZ = LIZ();
        if (iECLocalLogApiLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("\n            ");
            sb.append(msg);
            sb.append("\n            ");
            sb.append(Log.getStackTraceString(th));
            sb.append("\n            ");
            iECLocalLogApiLIZ.log(5, tag, StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
        }
    }
}
