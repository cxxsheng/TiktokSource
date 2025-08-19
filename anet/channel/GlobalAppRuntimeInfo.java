package anet.channel;

import android.content.Context;
import com.taobao.accs.client.GlobalClientInfo;

/* loaded from: classes3.dex */
public class GlobalAppRuntimeInfo {
    public static volatile boolean a = true;

    public static boolean isAppBackground() {
        return a;
    }

    public static Context getContext() {
        return GlobalClientInfo.getContext();
    }

    public static void setBackground(boolean z) {
        a = z;
    }
}
