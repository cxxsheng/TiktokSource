package X;

import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0pzO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1536950pzO {
    @JvmStatic
    public static final String LIZIZ() {
        String str;
        if (!C1482800oa3.LJI || (str = C1482800oa3.LIZIZ().LIZIZ.LIZIZ) == null) {
            return "test";
        }
        StringsKt__StringsKt.isBlank(str);
        return str;
    }

    @JvmStatic
    public static final String LIZJ() {
        String absolutePath;
        String strN2 = ((InterfaceC1429010nBI) Annie.LJIIIZ(InterfaceC1429010nBI.class, "host")).N2();
        if (strN2 != null && !StringsKt__StringsKt.isBlank(strN2)) {
            return strN2;
        }
        StringBuilder sb = StringBuilderCache.get();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1482800oa3.LIZ());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir != null) {
            absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath();
        } else {
            absolutePath = null;
        }
        sb.append(absolutePath);
        sb.append(File.separator);
        sb.append("offlineX");
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final String LIZ(C1540290q4m c1540290q4m) {
        String str = "";
        if (c1540290q4m != null && !StringsKt__StringsKt.isBlank("")) {
            if (c1540290q4m == null) {
                str = null;
            }
            Intrinsics.checkNotNull(str);
            return str;
        }
        Pair pairLIZ = C1223230hpO.LIZ();
        boolean zBooleanValue = ((Boolean) pairLIZ.getFirst()).booleanValue();
        if (((Boolean) pairLIZ.getSecond()).booleanValue()) {
            return "68f927652a5370ec9f4ae1dbaf56fd85";
        }
        if (zBooleanValue) {
            return "36723dc3e85a23e701d1697d57de07ed";
        }
        return "5fb33cde3ebff01c8433ddc22aac0816";
    }
}
