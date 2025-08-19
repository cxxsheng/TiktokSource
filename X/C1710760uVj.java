package X;

import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeShowActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0uVj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710760uVj {
    @JvmStatic
    public static C1705300uMv LIZ(Context context) {
        Activity activityLIZ;
        String str;
        if (context != null) {
            activityLIZ = IMExtensionsKt.LIZ(context);
        } else {
            activityLIZ = null;
        }
        if (activityLIZ instanceof ShareMergeShowActivity) {
            str = "share";
        } else if (activityLIZ != null) {
            str = "chatRoom";
        } else {
            str = "other";
        }
        ConcurrentHashMap<String, C1705300uMv> concurrentHashMap = C1705300uMv.LIZIZ;
        if (concurrentHashMap.containsKey(str)) {
            C1705300uMv c1705300uMv = concurrentHashMap.get(str);
            if (c1705300uMv == null) {
                return new C1705300uMv();
            }
            return c1705300uMv;
        }
        C1705300uMv c1705300uMv2 = new C1705300uMv();
        concurrentHashMap.put(str, c1705300uMv2);
        return c1705300uMv2;
    }
}
