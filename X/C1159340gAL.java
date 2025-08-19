package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.tools.check.api.CheckToolSDK;

/* renamed from: X.0gAL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1159340gAL {
    public static void onCheckErrorEvent(String str, String str2, int i, String str3) {
        C1146870fqE.LIZ.getClass();
        if (!LuckyDogApiConfigManager.INSTANCE.isDebug()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        CheckToolSDK.checkFailed("LuckyDog", StringBuilderCache.release(sb), -1, str3);
    }

    public static void onCheckStaticEvent(String str, String str2, int i, String str3) {
        C1146870fqE.LIZ.getClass();
        if (!LuckyDogApiConfigManager.INSTANCE.isDebug()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        CheckToolSDK.checkSuccess("LuckyDog", StringBuilderCache.release(sb), str3);
    }
}
