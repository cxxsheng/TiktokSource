package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.geckox.net.Response;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0qch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561320qch {
    public static byte[] LIZ(INetWork iNetWork, C1561400qcp preloadItem) {
        Intrinsics.checkNotNullParameter(preloadItem, "preloadItem");
        String strLIZLLL = preloadItem.LIZLLL();
        if (strLIZLLL != null && iNetWork != null) {
            try {
                Response responseDoGet = iNetWork.doGet(strLIZLLL);
                if (responseDoGet == null || responseDoGet.code != 200) {
                    return null;
                }
                String str = responseDoGet.body;
                str.toString();
                byte[] bytes = str.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                preloadItem.LJFF = bytes;
                return bytes;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ad.pre1.ses.AdPreloadSession$Companion", "preloadTcc", "java/lang/Exception", ProfileManager.VERSION);
                C1561240qcZ.LIZ("Gecko", Intrinsics.stringPlus("preloadHtml getHtml error:", e.getMessage()));
            }
        }
        return null;
    }
}
