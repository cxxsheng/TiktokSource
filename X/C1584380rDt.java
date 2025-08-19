package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1584380rDt {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String scene, C941030aUE response) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(response, "response");
        RequestError requestError = response.error;
        if (requestError != null) {
            str = requestError.prompts;
        } else {
            str = null;
        }
        ToastUtil.centerToast(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scene);
        sb.append(" status code error, ");
        RequestError requestError2 = response.error;
        if (requestError2 == null || (str2 = requestError2.prompts) == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append(", log id: ");
        sb.append(response.logId);
        ALogger.e("FrequentChatApi", StringBuilderCache.release(sb));
    }

    public static void LIZ(String scene, String defaultPrompt, Throwable th) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(defaultPrompt, "defaultPrompt");
        if (th != null && (strLIZ = C1780906rU.LIZ(th)) != null) {
            defaultPrompt = strLIZ;
        }
        ToastUtil.centerToast(defaultPrompt);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scene);
        sb.append(" Api Error: ");
        sb.append(defaultPrompt);
        ALogger.e("FrequentChatApi", StringBuilderCache.release(sb));
    }
}
