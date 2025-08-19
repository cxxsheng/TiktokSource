package X;

import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS11S2101000_50;
import kotlin.jvm.internal.ALambdaS137S1000000_50;
import org.json.JSONObject;

/* renamed from: X.1EyG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2302851EyG {
    public static final C2303151Eyk LIZ;

    static {
        C2303151Eyk c2303151EykLJII = BtmSetting.LIZLLL.LIZIZ().LIZJ().LJII();
        LIZ = c2303151EykLJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config switch:");
        sb.append(c2303151EykLJII.LIZIZ());
        sb.append(" error_codes:");
        sb.append(c2303151EykLJII.LIZ());
        ALogger.INSTANCE.btm("QualityCenter", false, new ALambdaS137S1000000_50(StringBuilderCache.release(sb), 42));
    }

    public static void LIZ(int i, String str, Map map) {
        if (LIZ.LIZIZ() == 1) {
            BtmSDK.INSTANCE.getThreadExecutor().submitIOTask(new RunnableC1353280lD9(new ALambdaS11S2101000_50(str, i, "", map, 1)), true);
        }
    }

    public static void LIZIZ(int i, String str, JSONObject jSONObject) {
        C2303151Eyk c2303151Eyk = LIZ;
        if (c2303151Eyk.LIZIZ() == 1 && c2303151Eyk.LIZ().contains(Integer.valueOf(i))) {
            BtmSDK.INSTANCE.getThreadExecutor().submitIOTask(new RunnableC1353280lD9(new ALambdaS11S2101000_50(str, i, "", jSONObject, 2)), true);
        }
    }
}
