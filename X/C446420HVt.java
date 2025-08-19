package X;

import com.bytedance.alliance.bean.PassData;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.0HVt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446420HVt {
    public static PassData LIZ(List<String> list) {
        PassData passData;
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                if (!str.startsWith("android.") && (passData = (PassData) C0HW1.LIZ(PassData.class, StringUtils.decryptWithXor(str, Boolean.TRUE))) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[isValid]find valid passData:");
                    sb.append(C0HW1.LIZIZ(passData));
                    C0HTH.LIZ("MrDepthsConfig", StringBuilderCache.release(sb));
                    return passData;
                }
            }
        }
        return null;
    }
}
