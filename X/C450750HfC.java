package X;

import android.content.Context;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.push.PushExternalService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.message.util.ToolUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HfC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450750HfC {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Context context) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("in_");
        PushServiceManager pushServiceManager = PushServiceManager.get();
        Intrinsics.checkExpressionValueIsNotNull(pushServiceManager, "PushServiceManager.get()");
        PushExternalService pushExternalService = pushServiceManager.getPushExternalService();
        Intrinsics.checkExpressionValueIsNotNull(pushExternalService, "PushServiceManager.get().pushExternalService");
        String str2 = "open";
        if (pushExternalService.isAppNotifyOpen()) {
            str = "open";
        } else {
            str = "close";
        }
        sb.append(str);
        sb.append("-out_");
        if (ToolUtils.LIZLLL(context) != 1) {
            str2 = "close";
        }
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }
}
