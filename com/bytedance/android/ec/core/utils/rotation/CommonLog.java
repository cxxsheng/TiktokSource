package com.bytedance.android.ec.core.utils.rotation;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CommonLog {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CommonLog$isDebugOrLocalTest$2) new Function0<Boolean>() { // from class: com.bytedance.android.ec.core.utils.rotation.CommonLog$isDebugOrLocalTest$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ECAppInfoService.INSTANCE.isDebugOrLocalTest());
        }
    });

    public static void LIZ(Function0 msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        try {
            if (((Boolean) LIZ.getValue()).booleanValue()) {
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("common_log_tryWaitValidActivityCreatedWithErrorMessage");
                String str = (String) msg.invoke();
                if (str == null) {
                    str = "";
                }
                eCLoggerTag.d(str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.rot.com57", "d", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }
}
