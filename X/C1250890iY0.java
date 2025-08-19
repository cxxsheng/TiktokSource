package X;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0iY0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250890iY0 {
    public static final boolean LJFF() {
        if (Build.VERSION.SDK_INT >= 28) {
            if (LIZ(AFLambdaS385S0000000_27.get$arr$(104)) != null) {
                return true;
            }
            return false;
        }
        if (LIZ(AFLambdaS385S0000000_27.get$arr$(105)) != null) {
            return true;
        }
        return false;
    }

    public static final String LJ(Intent intent) {
        String stringExtra;
        if (intent != null && (stringExtra = intent.getStringExtra("___route_in_monitor_session___")) != null) {
            return stringExtra;
        }
        return "";
    }

    public static final Message LIZ(Function1<? super Message, Boolean> function1) {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        MessageQueue queue = looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper.getQueue();
        if (queue != null) {
            Message message = (Message) LIZJ(queue, "mMessages");
            while (message != null && function1.invoke(message).booleanValue()) {
                message = (Message) LIZJ(message, "next");
            }
            return message;
        }
        return null;
    }

    public static final Object LIZLLL(Message message) {
        if (message != null) {
            Object obj = message.obj;
            Intrinsics.checkExpressionValueIsNotNull(obj, "message.obj");
            List list = (List) LIZJ(obj, "mActivityCallbacks");
            if (list != null) {
                for (Object obj2 : list) {
                    if (Intrinsics.areEqual("android.app.servertransaction.LaunchActivityItem", obj2.getClass().getName())) {
                        return obj2;
                    }
                }
            }
        }
        return null;
    }

    public static final String LJII(boolean z) {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(RouteMonitorManager.LJIIJJI.LJ().LJIIIIZZ());
            sb2.append('_');
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        sb.append(String.valueOf(SystemClock.elapsedRealtimeNanos()));
        sb.append('_');
        sb.append(new Object());
        return StringBuilderCache.release(sb);
    }

    public static final JSONObject LJI(Intent intent) {
        Object string;
        JSONObject jSONObject = new JSONObject();
        if (intent == null) {
            return jSONObject;
        }
        Uri data = intent.getData();
        Object obj = "";
        if (data == null || (string = data.toString()) == null) {
            string = "";
        }
        jSONObject.put("uri", string);
        jSONObject.put("intentData", string);
        Object action = intent.getAction();
        if (action != null) {
            obj = action;
        }
        jSONObject.put("intentAction", obj);
        JSONArray jSONArray = new JSONArray();
        jSONObject.put("intentCategory", jSONArray);
        Set<String> categories = intent.getCategories();
        if (categories != null) {
            for (String str : categories) {
                if (str != null && str.length() != 0) {
                    jSONArray.put(str);
                }
            }
        }
        if (RouteMonitorManager.LJIIJJI.LJ().LJIILL().LJFF) {
            JSONObject jSONObject2 = new JSONObject();
            Bundle extras = intent.getExtras();
            if (extras != null) {
                for (String str2 : extras.keySet()) {
                    jSONObject2.put(str2, extras.get(str2));
                }
            }
            jSONObject.put("intentExtra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        }
        jSONObject.put("intentComponent", String.valueOf(intent.getComponent()));
        return jSONObject;
    }

    public static final <T> T LIZJ(Object obj, String str) {
        try {
            Field fieldLIZIZ = LIZIZ(obj.getClass(), str);
            if (fieldLIZIZ != null) {
                fieldLIZIZ.setAccessible(true);
                return (T) fieldLIZIZ.get(obj);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.ut.RouteMonitorUtilsKt", "getFieldValueRecursion", "java/lang/Throwable", ProfileManager.VERSION);
            Logger logger = Logger.LIZJ;
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            logger.e("RouteMonitorUtils", message, th);
            return null;
        }
    }

    public static final void LJIIIIZZ(Intent intent, String str) {
        if (intent != null) {
            intent.putExtra("___route_in_monitor_session___", str);
        }
        C1250900iY1.LIZ().getClass();
        Intent intentPutExtra = null;
        if (intent != null) {
            try {
                Intent intent2 = (Intent) intent.getParcelableExtra("target_intent");
                if (intent2 != null) {
                    intent2.putExtra("___route_in_monitor_session___", str);
                }
                if (intent != null) {
                    intentPutExtra = intent.putExtra("target_intent", intent2);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.api.IHostAbility", "putSessionToTargetIntentForPlugin", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(intentPutExtra);
    }

    public static final Field LIZIZ(Class<?> cls, String str) {
        Field field = null;
        while (cls != null && (!Intrinsics.areEqual(cls.getName(), Object.class.getName()))) {
            try {
                field = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredField", String.class), cls, new Object[]{str});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.route_monitor.ut.RouteMonitorUtilsKt", "gfie", "java/lang/Exception", ProfileManager.VERSION);
                field = null;
            }
            if (field != null) {
                break;
            }
            cls = cls.getSuperclass();
        }
        return field;
    }
}
