package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H7G, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H7G {
    public static final HashMap<String, Object> LIZ = new HashMap<>();

    public static Object LIZ(Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, Object> map = LIZ;
        if (!map.containsKey(key)) {
            try {
                ActivityInfo receiverInfo = context.getPackageManager().getReceiverInfo(new ComponentName(context, (Class<?>) C0I3B.class), 128);
                Intrinsics.checkNotNullExpressionValue(receiverInfo, "context.packageManager.g…ageManager.GET_META_DATA)");
                Bundle bundle = receiverInfo.metaData;
                Intrinsics.checkNotNullExpressionValue(bundle, "activityInfo.metaData");
                Object obj = bundle.get(key);
                if (obj != null) {
                    map.put(key, obj);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.shoppingIconwidget.ECMetaInfoHelper", "gva", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return LIZ.get(key);
    }
}
