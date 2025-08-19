package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.common.utils.GsonUtils;
import com.ss.android.message.util.ToolUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hpa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457190Hpa {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.0Hzh, java.lang.Object] */
    public static C463460Hzh LIZ(Map params) {
        C463460Hzh c463460Hzh;
        Intrinsics.checkNotNullParameter(params, "params");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("suggestion_version", "2");
        linkedHashMap.putAll(params);
        linkedHashMap.putAll(C463100Hz7.LIZ.LIZ());
        String finalUrl = ToolUtils.LIZJ(C455970Hnc.LIZ("/cloudpush/request_sys_suggestion_message"), linkedHashMap);
        C463080Hz5.LIZ("MessageBodyHelper", Intrinsics.stringPlus("request: ", finalUrl));
        String str = 0;
        try {
            C455940HnZ c455940HnZLIZLLL = C463110Hz8.LIZLLL();
            Intrinsics.checkNotNullExpressionValue(finalUrl, "finalUrl");
            c455940HnZLIZLLL.getClass();
            String str2 = c455940HnZLIZLLL.LIZ.get(finalUrl, C455940HnZ.LIZIZ(null), null);
            if (TextUtils.isEmpty(str2)) {
                C463080Hz5.LIZIZ("MessageBodyHelper", "[requestMessageBodyInternal]error, response is empty");
                return null;
            }
            C463080Hz5.LIZ("MessageBodyHelper", Intrinsics.stringPlus("[requestMessageBodyInternal]origin response is ", str2));
            try {
                str = (C463460Hzh) GsonUtils.LIZ(C463460Hzh.class, str2);
                c463460Hzh = str;
                if (str != 0) {
                    C463080Hz5.LIZ("MessageBodyHelper", Intrinsics.stringPlus("[requestMessageBodyInternal]messageResponse:", str));
                    return str;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.us.eng1.sys6.sug.se.im.MessageBodyHelper", "requestMessageBodyInternal", "java/lang/Throwable", ProfileManager.VERSION);
                C463080Hz5.LIZJ("MessageBodyHelper", "[requestMessageBodyInternal]error when parse MessageResponse ", th);
                C463640Hzz c463640Hzz = C463640Hzz.a;
                String strStringPlus = Intrinsics.stringPlus("error when parse MessageResponse", th.getMessage());
                if (strStringPlus == null) {
                    strStringPlus = "";
                }
                c463640Hzz.onSysSuggestionRequestEvent(false, strStringPlus, str);
                c463460Hzh = str;
            }
            C463080Hz5.LJ("MessageBodyHelper", Intrinsics.stringPlus("[requestMessageBodyInternal]failed parse messageResponse from response,origin response is ", str2));
            return c463460Hzh;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.us.eng1.sys6.sug.se.im.MessageBodyHelper", "requestMessageBodyInternal", "java/lang/Throwable", ProfileManager.VERSION);
            if (!(th2 instanceof CommonHttpException)) {
                C463080Hz5.LIZJ("MessageBodyHelper", "[requestMessageBodyInternal]error when request message ", th2);
                return null;
            }
            C463080Hz5.LIZJ("MessageBodyHelper", "[requestMessageBodyInternal]error when request message ", th2);
            C463640Hzz.a.onSysSuggestionRequestEvent(false, Intrinsics.stringPlus("when request message", th2.getMessage()), null);
            throw new RuntimeException(th2);
        }
    }
}
