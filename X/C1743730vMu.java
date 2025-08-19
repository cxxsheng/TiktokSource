package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* renamed from: X.0vMu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743730vMu {
    public static final List<String> LIZ = new ArrayList();

    public static String LIZ(IMContact iMContact) {
        Object extra;
        if (iMContact != null && (extra = iMContact.getExtra("insert_type")) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("zyh ttt SharePanelInsertMobHelper getInsertType ");
            sb.append(iMContact.getDisplayName());
            sb.append(' ');
            sb.append(extra);
            IMLog.LIZ(StringBuilderCache.release(sb));
            return extra.toString();
        }
        return null;
    }

    public static Float LIZIZ(IMContact iMContact) {
        Object extra;
        if (iMContact != null && (extra = iMContact.getExtra("3_sides_prob")) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("zyh ttt SharePanelInsertMobHelper getThridRecScore ");
            sb.append(iMContact.getDisplayName());
            sb.append(" 3_sides_prob ");
            sb.append(extra);
            IMLog.LIZ(StringBuilderCache.release(sb));
            return StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(extra.toString());
        }
        return null;
    }
}
