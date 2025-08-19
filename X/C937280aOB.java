package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0aOB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937280aOB {
    public static final Map<String, Long> LIZ = new LinkedHashMap();

    public static Long LIZIZ() {
        Long l = (Long) ((LinkedHashMap) LIZ).get("ColdStrategy_gson");
        if (l != null) {
            return Long.valueOf(System.currentTimeMillis() - l.longValue());
        }
        return null;
    }

    public static void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC937080aNr interfaceC937080aNr = C937100aNt.LIZ;
        if (interfaceC937080aNr != null) {
            interfaceC937080aNr.e(msg);
        }
    }

    public static void LJ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        LIZ.put(tag, Long.valueOf(System.currentTimeMillis()));
    }

    public static void LIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Long l = (Long) ((LinkedHashMap) LIZ).get(tag);
        if (l != null) {
            long jLongValue = l.longValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tag);
            sb.append(" 耗时计时：");
            sb.append(System.currentTimeMillis() - jLongValue);
            LIZLLL("_MAIN", StringBuilderCache.release(sb));
        }
    }

    @JvmStatic
    public static final void LIZLLL(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!StringsKt__StringsKt.contains$default((CharSequence) msg, (CharSequence) "keva_remote_config_setting_keys", false, 2, (Object) null)) {
            if (!Intrinsics.areEqual(tag, "_VALUE") || C937100aNt.LIZIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SettingReportMonitor");
                sb.append(tag);
                C937090aNs.LIZJ(StringBuilderCache.release(sb), msg);
            }
        }
    }
}
