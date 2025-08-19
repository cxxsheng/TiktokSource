package X;

import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850980XJt {
    @JvmStatic
    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        sb.append(AppContextManager.INSTANCE.getAppId());
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static boolean LIZIZ(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        if (Intrinsics.areEqual("sslocal", str)) {
            return true;
        }
        String strLIZ = LIZ();
        if (StringUtils.isEmpty(strLIZ) || !Intrinsics.areEqual(strLIZ, str)) {
            return false;
        }
        return true;
    }
}
