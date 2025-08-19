package X;

import android.view.View;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import java.util.Map;

/* renamed from: X.0E63, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E63 {
    public final C363390E6k LIZ(IYaTaInstance iYaTaInstance, View view, String str, String str2, Map<String, ? extends Object> map, String str3) {
        return LIZIZ(this, iYaTaInstance, view, str, str2, map, "biz", str3, false, 384);
    }

    public static C363390E6k LIZIZ(C0E63 c0e63, IYaTaInstance iYaTaInstance, View view, String str, String str2, Map map, String str3, String str4, boolean z, int i) {
        boolean z2 = z;
        String str5 = str4;
        String str6 = str3;
        if ((i & 32) != 0) {
            str6 = "yata";
        }
        if ((i & 64) != 0) {
            str5 = "sdkBuild";
        }
        if ((i & 128) != 0) {
            z2 = false;
        }
        c0e63.getClass();
        YaTaLog.INSTANCE.getClass();
        YaTaLog.LIZ("EventInput.consumeData", map);
        return new C363390E6k(iYaTaInstance, view, str, str2, map, str6, str5, z2, null);
    }
}
