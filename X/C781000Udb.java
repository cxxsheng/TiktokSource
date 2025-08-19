package X;

import android.net.Uri;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0Udb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781000Udb {
    public static final ConcurrentHashMap<String, CommonLifecycle> LIZ = new ConcurrentHashMap<>();

    public static CommonLifecycle LIZ(String str) {
        Uri uri;
        if (str == null) {
            return null;
        }
        try {
            uri = Uri.parse(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.uti.ecp15", "gandremlif1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (uri != null) {
            String queryParameter = uri.getQueryParameter("ec_register_lynx_lifecycle");
            ConcurrentHashMap<String, CommonLifecycle> concurrentHashMap = LIZ;
            CommonLifecycle commonLifecycle = (CommonLifecycle) TypeIntrinsics.asMutableMap(concurrentHashMap).remove(queryParameter);
            concurrentHashMap.clear();
            return commonLifecycle;
        }
        Result.m1866constructorimpl(null);
        LIZ.clear();
        return null;
    }
}
