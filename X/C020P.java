package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.020P, reason: invalid class name */
/* loaded from: classes.dex */
public final class C020P {
    @JvmStatic
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.i("NewComplianceProtectionLog", msg);
        boolean z = C332001Al.LIZ;
        if (C332001Al.LIZ) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("compliance_protection_path", msg);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("new_compliance_protection_log", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.common.utils.ComplianceProtectionLog", "com.ss.android.ugc.aweme.compliance.common.utils.ComplianceProtectionLog", "pathLog", "(Ljava/lang/String;)V", ProfileManager.VERSION);
        }
    }
}
