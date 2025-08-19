package com.android.ttcjpaysdk.base.ktextension;

import android.util.Log;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ICJTagKt {
    public static final void i(ICJTag iCJTag, String str) {
        Intrinsics.checkNotNullParameter(iCJTag, "<this>");
        ALogService aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
        if (aLogService != null) {
            String strCJTag = iCJTag.CJTag();
            if (strCJTag == null) {
                strCJTag = "";
            }
            aLogService.i(strCJTag, str);
        }
    }

    public static final void e(ICJTag iCJTag, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(iCJTag, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('\n');
        sb.append(Log.getStackTraceString(th));
        String strRelease = StringBuilderCache.release(sb);
        ALogService aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
        if (aLogService != null) {
            String strCJTag = iCJTag.CJTag();
            if (strCJTag == null) {
                strCJTag = "";
            }
            aLogService.e(strCJTag, strRelease);
        }
    }
}
