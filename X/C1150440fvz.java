package X;

import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.sdk.bridge.Logger;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fvz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1150440fvz {
    public static boolean LIZ() {
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        int appId = luckyCatConfigManager.getAppId();
        if (appId != 1128 && appId != 2329 && appId != 8663) {
            return false;
        }
        return true;
    }

    public static SsResponse LIZIZ(String str) {
        Logger.INSTANCE.d("NetworkColorManager", "requestWithColor url: " + str);
        try {
            ArrayList arrayList = new ArrayList();
            Pair<String, String> requestTagHeader = LuckyCatConfigManager.getInstance().getRequestTagHeader(true);
            if (requestTagHeader != null) {
                arrayList.add(new Header((String) requestTagHeader.first, (String) requestTagHeader.second));
            }
            return C1161520gDr.LIZJ(str, arrayList);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.n.NetworkColorManager", "requestWithColor", "java/lang/Throwable", ProfileManager.VERSION);
            C1160410gC4.LIZIZ("NetworkColorManager", "requestWithColor error: " + th);
            return null;
        }
    }
}
