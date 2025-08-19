package com.aweme.storage;

import X.C471740IVd;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public final class StorageCleanTaskIntervalTimeManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(1));

    public static C471740IVd LIZ() {
        String string;
        Keva keva = (Keva) LIZ.getValue();
        if (keva == null || (string = keva.getString("download_sdk_clean", "")) == null || string.length() == 0) {
            return null;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 4) {
            return null;
        }
        try {
            return new C471740IVd(Long.parseLong((String) listSplit$default.get(0)), Long.parseLong((String) listSplit$default.get(1)), Long.parseLong((String) listSplit$default.get(2)), Long.parseLong((String) listSplit$default.get(3)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.aw.sto1.StorageCleanTaskIntervalTimeManager", "getCleanExpiredTime", "java/lang/Throwable", ProfileManager.VERSION);
            Keva keva2 = (Keva) LIZ.getValue();
            if (keva2 != null) {
                keva2.erase("download_sdk_clean");
            }
            return null;
        }
    }
}
