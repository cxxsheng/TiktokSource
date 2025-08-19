package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.model.WelfareActivity;
import com.ss.android.ugc.aweme.tools_detail.common.utils.ToolsDetailCache;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.Lazy;

/* renamed from: X.0kpi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338750kpi {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(WelfareActivity welfareActivity, String str) {
        long jLongValue;
        boolean z;
        if (str != null && StringUtilsKt.isNonNullOrEmpty(str) && welfareActivity != null) {
            Lazy lazy = ToolsDetailCache.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("welfare_");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            Long donateMoney = welfareActivity.getDonateMoney();
            long jLongValue2 = 0;
            if (donateMoney != null) {
                jLongValue = donateMoney.longValue();
            } else {
                jLongValue = 0;
            }
            Long usedDonateMoney = welfareActivity.getUsedDonateMoney();
            if (usedDonateMoney != null) {
                jLongValue2 = usedDonateMoney.longValue();
            }
            if (jLongValue > jLongValue2) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            if (boolValueOf instanceof Integer) {
                ((Keva) ToolsDetailCache.LIZ.getValue()).storeInt(strRelease, ((Number) boolValueOf).intValue());
            } else {
                ((Keva) ToolsDetailCache.LIZ.getValue()).storeBoolean(strRelease, boolValueOf.booleanValue());
            }
        }
    }
}
