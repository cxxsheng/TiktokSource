package com.bytedance.android.ec.sdk.helper;

import com.bytedance.android.ec.local.api.ErrorType;
import com.bytedance.android.ec.local.api.IECLocalService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECLocalError {
    public static final ECLocalError INSTANCE = new ECLocalError();

    public final void d(String tag, String msg, Map<String, String> map, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null) {
            eCLocalService.LIZJ(tag, msg, ErrorType.DEFAULT);
        }
    }

    public final void e(String tag, String msg, Map<String, String> map, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null) {
            eCLocalService.LIZJ(tag, msg, ErrorType.ERROR);
        }
    }

    public final void w(String tag, String msg, Map<String, String> map, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null) {
            eCLocalService.LIZJ(tag, msg, ErrorType.WARING);
        }
    }

    public static void i$default(ECLocalError eCLocalError, String tag, String msg, Map map, Throwable th, int i, Object obj) {
        eCLocalError.getClass();
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null) {
            eCLocalService.LIZJ(tag, msg, ErrorType.NOTIFY);
        }
    }
}
