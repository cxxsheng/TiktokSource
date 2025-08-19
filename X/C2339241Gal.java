package X;

import com.bytedance.android.ec.host.api.alog.IECHostALogService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gal, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339241Gal {
    public static final IECHostALogService LIZ;

    static {
        IECHostALogService iECHostALogService;
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        if (iECHostService != null) {
            iECHostALogService = iECHostService.getIECHostALogService();
        } else {
            iECHostALogService = null;
        }
        LIZ = iECHostALogService;
    }

    public static void LIZ(String str) {
        IECHostALogService iECHostALogService = LIZ;
        if (iECHostALogService != null) {
            iECHostALogService.log(4, "ECMarketing", str);
        }
    }

    public static void LIZIZ(String str) {
        IECHostALogService iECHostALogService = LIZ;
        if (iECHostALogService != null) {
            iECHostALogService.log(4, "ECMarketing", str);
        }
    }

    public static void LIZLLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[CROSS][JSB]");
        sb.append(str);
        LIZIZ(StringBuilderCache.release(sb));
    }

    public static void LJFF(Object obj, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LIZIZ("[CROSS][EVENT]");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("eventName ==>  ");
        sb.append(eventName);
        LIZIZ(StringBuilderCache.release(sb));
        if (obj != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("params ==>  ");
            sb2.append(obj);
            LIZIZ(StringBuilderCache.release(sb2));
        }
    }

    public static void LIZJ(long j, String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rit ==> ");
        if (str == null) {
            str = " ";
        }
        sb.append(str);
        LIZIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("compname ==> ");
        if (str2 == null) {
            str2 = " ";
        }
        sb2.append(str2);
        LIZIZ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("pageid ==> ");
        if (str3 == null) {
            str3 = " ";
        }
        sb3.append(str3);
        LIZIZ(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("timestamp ==> ");
        sb4.append(j);
        LIZIZ(StringBuilderCache.release(sb4));
    }

    public static void LJ(String schema, String rit, String component, String message) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(rit, "rit");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(message, "message");
        LIZ("[LYNXLIFECYCLE][LOADFAILURE]");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema ==>  ");
        sb.append(schema);
        LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("rit ==>  ");
        sb2.append(rit);
        LIZ(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("component ==>  ");
        sb3.append(component);
        LIZ(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("message ==>  ");
        sb4.append(message);
        LIZ(StringBuilderCache.release(sb4));
    }
}
