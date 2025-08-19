package X;

import android.util.Log;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityTraceMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r40, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578250r40 {
    public static final C1578260r41 LIZ = new SettingKey<C1578260r41>() { // from class: X.0r42
        {
            new C1578260r41();
            new C1578260r41();
        }
    }.getValue();

    @JvmStatic
    public static final void LIZ(boolean z) {
        String str;
        if (!LIZ.LJ) {
            return;
        }
        int i = 0;
        String str2 = null;
        long j = 0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str = "yes";
        } else {
            str = "no";
        }
        linkedHashMap.put("button", str);
        C944890aaS c944890aaS = new C944890aaS(j, str2, i, linkedHashMap, 7);
        c944890aaS.LIZ(InteractivityMonitor.Event.CostConfirmWindowClick);
        c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.CostConfirmWindowClick);
    }

    public static void LIZLLL(String str, String str2) {
        if (!LIZ.LIZ) {
            return;
        }
        int i = 0;
        String str3 = null;
        long j = 0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("request_source", str);
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put(MiPushMessage.KEY_CONTENT, str2);
        C944890aaS c944890aaS = new C944890aaS(j, str3, i, linkedHashMap, 7);
        c944890aaS.LIZ(InteractivityMonitor.Event.ReceiveOpenCommentPanelEvent);
        c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.ReceiveOpenCommentPanelEvent);
    }

    @JvmStatic
    public static final void LIZIZ(Integer num, String str, boolean z) {
        String str2;
        if (!LIZ.LJFF) {
            return;
        }
        int i = 0;
        String str3 = null;
        long j = 0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        linkedHashMap.put("beforeClick", str2);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put(Scene.SCENE_SERVICE, str);
        linkedHashMap.put("tab", String.valueOf(num));
        C944890aaS c944890aaS = new C944890aaS(j, str3, i, linkedHashMap, 7);
        c944890aaS.LIZ(InteractivityMonitor.Event.DanmakuSwitchClick);
        c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.DanmakuSwitchClick);
    }

    @JvmStatic
    public static final void LJ(String sendType, String str, Throwable th) {
        String strRelease;
        String message;
        String message2;
        Throwable cause;
        String str2 = str;
        Intrinsics.checkNotNullParameter(sendType, "sendType");
        if (!LIZ.LJII) {
            return;
        }
        if (th instanceof CustomApiServerException) {
            strRelease = ((ApiServerException) th).getErrorMsg();
            if (strRelease == null) {
                strRelease = "unknown api exception";
            }
        } else if (th instanceof NetworkErrorException) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("network_error: ");
            sb.append(((NetworkErrorException) th).statusCode);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = str2;
        }
        int i = -1;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        long j = 0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("send_type", sendType);
        if (strRelease == null) {
            strRelease = "";
        }
        linkedHashMap.put("fail_reason", strRelease);
        if (th == null || (cause = th.getCause()) == null || (message = cause.getMessage()) == null) {
            message = "";
        }
        linkedHashMap.put("cause", message);
        if (th != null && (message2 = th.getMessage()) != null) {
            str3 = message2;
        }
        linkedHashMap.put("throwable_msg", str3);
        if (th != null) {
            linkedHashMap.put("stack", Log.getStackTraceString(th));
        }
        new C944890aaS(j, str2, i, linkedHashMap, 4).LIZIZ(InteractivityTraceMonitor.Event.SendIntercept);
    }

    @JvmStatic
    public static final void LIZJ(String source, String str, String str2, String str3, Integer num, boolean z) {
        int i;
        String str4 = str;
        Intrinsics.checkNotNullParameter(source, "source");
        if (!LIZ.LIZJ) {
            return;
        }
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        if (z) {
            str4 = "success";
        } else if (str4 == null) {
            str4 = "";
        }
        long j = 0;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put(Scene.SCENE_SERVICE, str3);
        linkedHashMap.put("source", source);
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("danmakuSwitchStatus", str2);
        linkedHashMap.put("tab", String.valueOf(num));
        C944890aaS c944890aaS = new C944890aaS(j, str4, i, linkedHashMap, 4);
        c944890aaS.LIZ(InteractivityMonitor.Event.InputPanelShow);
        c944890aaS.LIZIZ(InteractivityTraceMonitor.Event.InputPanelShow);
    }
}
