package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.028Q, reason: invalid class name */
/* loaded from: classes.dex */
public final class C028Q {
    public static final String LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Pair<String, String> pairLIZIZ = HunterUtilsKt.LIZIZ(uri);
            if (pairLIZIZ == null) {
                pairLIZIZ = TuplesKt.to("", "");
            }
            return pairLIZIZ.getFirst() + '&' + pairLIZIZ.getSecond();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.hu.ca.HunterCachePoolKt", "getKeyFromSchema", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
