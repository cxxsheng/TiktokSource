package X;

import android.util.Log;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0r3z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578240r3z {
    public static final InteractivityMonitor.Event LIZ = InteractivityMonitor.Event.CommentUserSend;
    public static final InteractivityMonitor.Event LIZIZ = InteractivityMonitor.Event.CommentIntercept;
    public static final LiveTracingMonitor.EventModule LIZJ = LiveTracingMonitor.EventModule.common;

    @JvmStatic
    public static final void LIZJ(String sendType) {
        Intrinsics.checkNotNullParameter(sendType, "sendType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("send_type", sendType);
        jSONObject.put("send_status", "start_send");
        InteractivityMonitor.Event event = LIZ;
        LiveTracingMonitor.LJ(event.getEventName(), event.getEventModule(), jSONObject, new JSONObject(), new JSONObject());
    }

    @JvmStatic
    public static final void LJFF(String sendType) throws JSONException {
        Intrinsics.checkNotNullParameter(sendType, "sendType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("send_type", sendType);
        jSONObject.put("send_status", "send_success");
        InteractivityMonitor.Event event = LIZ;
        LiveTracingMonitor.LJ(event.getEventName(), event.getEventModule(), jSONObject, new JSONObject(), new JSONObject());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @JvmStatic
    public static final String LIZ(IBaseLiveMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String messageMethod = message.getMessageMethod();
        if (messageMethod != null) {
            switch (messageMethod.hashCode()) {
                case -1142270555:
                    if (messageMethod.equals("WebcastPrivilegeScreenChatMessage")) {
                        return "privilege";
                    }
                    break;
                case 41447196:
                    if (messageMethod.equals("WebcastChatMessage")) {
                        return "admin";
                    }
                    break;
                case 1163169388:
                    if (messageMethod.equals("WebcastAudioChatMessage")) {
                        return "audio";
                    }
                    break;
                case 1906410492:
                    if (messageMethod.equals("WebcastEmojiChatMessage")) {
                        return "subscribe";
                    }
                    break;
                case 2129329488:
                    if (messageMethod.equals("WebcastScreenChatMessage")) {
                        return "admin";
                    }
                    break;
            }
        }
        return "unknow";
    }

    @JvmStatic
    public static final void LIZLLL(String sendType, String str) {
        Intrinsics.checkNotNullParameter(sendType, "sendType");
        LJ(sendType, str, null);
    }

    @JvmStatic
    public static final void LIZIZ(int i, Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg", "send comment message");
        jSONObject.put("cause", t2.getCause());
        jSONObject.put("throwable_msg", t2.getMessage());
        jSONObject.put("stack", Log.getStackTraceString(t2));
        C944720aaB c944720aaB = new C944720aaB("ttlive_comment_monitor", LIZJ);
        c944720aaB.LJIILIIL(i);
        c944720aaB.LIZJ("live");
        c944720aaB.LJ = jSONObject;
        c944720aaB.LIZ().LIZ();
    }

    @JvmStatic
    public static final void LJ(String sendType, String str, Throwable th) {
        String str2;
        JSONObject jSONObject;
        String message;
        Intrinsics.checkNotNullParameter(sendType, "sendType");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("send_type", sendType);
        jSONObject2.put("send_status", "send_fail");
        if (th instanceof CustomApiServerException) {
            String errorMsg = ((ApiServerException) th).getErrorMsg();
            if (errorMsg == null) {
                errorMsg = "unknown api exception";
            }
            jSONObject2.put(MiPushCommandMessage.KEY_REASON, errorMsg);
        } else if (th instanceof NetworkErrorException) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("network_error: ");
            sb.append(((NetworkErrorException) th).statusCode);
            jSONObject2.put(MiPushCommandMessage.KEY_REASON, StringBuilderCache.release(sb));
        } else {
            if (str == null) {
                str2 = "unknown";
            } else {
                str2 = str;
            }
            jSONObject2.put(MiPushCommandMessage.KEY_REASON, str2);
        }
        if (th != null) {
            jSONObject = new JSONObject();
            jSONObject.put("send_type", sendType);
            if (str == null) {
                str = "unknown";
            }
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
            Throwable cause = th.getCause();
            if (cause != null) {
                message = cause.getMessage();
            } else {
                message = null;
            }
            jSONObject.put("cause", message);
            jSONObject.put("throwable_msg", th.getMessage());
            jSONObject.put("stack", Log.getStackTraceString(th));
        } else {
            jSONObject = new JSONObject();
        }
        InteractivityMonitor.Event event = LIZ;
        LiveTracingMonitor.LJ(event.getEventName(), event.getEventModule(), jSONObject2, new JSONObject(), jSONObject);
    }
}
