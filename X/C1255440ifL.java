package X;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ifL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255440ifL {
    public static final InterfaceC1254220idN LIZ;

    static {
        InterfaceC1254220idN interfaceC1254220idN;
        if (C01AH.LIZIZ.LIZ()) {
            CrashlyticsWrapper.log(4, "HookActivityManagerGetter", "backStrategy.openAndroidQCompat = true, return HookActivityManagerNew");
            interfaceC1254220idN = C1255470ifO.LIZ;
            Intrinsics.checkNotNull(interfaceC1254220idN);
        } else {
            CrashlyticsWrapper.log(4, "HookActivityManagerGetter", "backStrategy.openAndroidQCompat = false, return HookActivityManager");
            interfaceC1254220idN = C1255460ifN.LIZ;
            Intrinsics.checkNotNull(interfaceC1254220idN);
        }
        LIZ = interfaceC1254220idN;
    }
}
