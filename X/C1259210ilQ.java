package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ilQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259210ilQ {
    public static final String LIZ(Context context, String keyName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(keyName, "keyName");
        try {
            return C467990IGs.LIZJ(context).LIZ(keyName, "");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.app8.InternalKt", "getApkInfoString", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
