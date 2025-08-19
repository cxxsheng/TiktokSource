package X;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.common.utils.app.AppUtils;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.util.Date;
import java.util.UUID;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Xci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856890Xci {
    public static C856920Xcl LIZ;

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Xcl] */
    public static void LIZ() {
        String string;
        String packageName;
        LIZ = new Object() { // from class: X.0Xcl

            @SerializedName("id")
            public String LIZ;

            @SerializedName("startedAt")
            public String LIZIZ;

            public final void LIZ(String str) {
                this.LIZ = str;
            }

            public final void LIZIZ(String str) {
                this.LIZIZ = str;
            }
        };
        AppUtils appUtils = AppUtils.LJII;
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "UUID.randomUUID().toString()");
        appUtils.getClass();
        KProperty[] kPropertyArr = AppUtils.LIZ;
        C856920Xcl c856920Xcl = LIZ;
        if (c856920Xcl != null) {
            c856920Xcl.LIZ(string2);
        }
        C856920Xcl c856920Xcl2 = LIZ;
        if (c856920Xcl2 != null) {
            c856920Xcl2.LIZIZ(C0WTM.LIZ(new Date()));
        }
        LLog lLog = LLog.LJIIIZ;
        C856920Xcl c856920Xcl3 = LIZ;
        lLog.getClass();
        String str = "";
        if (LLog.LIZ) {
            C856900Xcj c856900Xcj = LLog.LJII;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OSCAR_");
            sb.append("Session");
            String strRelease = StringBuilderCache.release(sb);
            try {
                string = C464360I2t.LIZ.toJson(c856920Xcl3);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.gs.GsonUtils", "saf1tj", "java/lang/Throwable", ProfileManager.VERSION);
                string = "";
            }
            c856900Xcj.getClass();
            if (string != null) {
                try {
                    if (StringsKt__StringsJVMKt.startsWith$default(string, "{", false, 2, null)) {
                        string = new JSONObject(string).toString(4);
                    } else {
                        if (StringsKt__StringsJVMKt.startsWith$default(string, "[", false, 2, null)) {
                            string = new JSONArray(string).toString(4);
                        }
                        str = string;
                        string = str;
                    }
                    if (string != null) {
                        str = string;
                    }
                    string = str;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.os.log3.LLog$mDebugLog$1", "printJson", "org/json/JSONException", ProfileManager.VERSION);
                }
            } else {
                string = str;
            }
            LLog.LJIIIZ.getClass();
            LLog.LJI(strRelease, true);
            StringBuilder sb2 = new StringBuilder("start a new session:");
            String LINE_SEPARATOR = LLog.LJIIIIZZ;
            sb2.append(LINE_SEPARATOR);
            sb2.append(string);
            String string3 = sb2.toString();
            if (!TextUtils.isEmpty(LINE_SEPARATOR)) {
                Intrinsics.checkExpressionValueIsNotNull(LINE_SEPARATOR, "LINE_SEPARATOR");
                Object[] array = StringsKt__StringsKt.split$default((CharSequence) string3, new String[]{LINE_SEPARATOR}, false, 0, 6, (Object) null).toArray(new String[0]);
                if (array != null) {
                    for (String str2 : (String[]) array) {
                        LLog lLog2 = LLog.LJIIIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        lLog2.getClass();
                        sb3.append(LLog.LIZJ.LIZ(System.currentTimeMillis()));
                        sb3.append(' ');
                        sb3.append(Process.myPid());
                        sb3.append('-');
                        sb3.append(Process.myTid());
                        sb3.append('/');
                        Context context = LLog.LIZIZ;
                        if (context != null) {
                            packageName = context.getPackageName();
                        } else {
                            packageName = null;
                        }
                        sb3.append(packageName);
                        sb3.append(" E/");
                        sb3.append(strRelease);
                        sb3.append(": \"║ ");
                        sb3.append(str2);
                        sb3.append("\"\n");
                        LLog.LJIIIZ(StringBuilderCache.release(sb3));
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
            LLog.LJIIIZ.getClass();
            LLog.LJI(strRelease, false);
        }
    }
}
