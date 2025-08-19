package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aCX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930060aCX {
    public static SharedPreferences LIZ;
    public static SharedPreferences.Editor LIZIZ;
    public static final Gson LIZJ = new Gson();
    public static final Type LIZLLL;

    static {
        Type type = new TypeToken<ArrayList<Long>>() { // from class: X.0aCY
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        LIZLLL = type;
    }

    public static ArrayList LIZ() {
        String string;
        try {
            SharedPreferences sharedPreferences = LIZ;
            if (sharedPreferences != null) {
                string = sharedPreferences.getString("shared_room_id", "");
            } else {
                string = null;
            }
            return (ArrayList) LIZJ.fromJson(string, LIZLLL);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.sha168", "gsha1roids", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LIZIZ(Context context) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit = null;
        if (LIZ == null) {
            if (context != null) {
                sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "shared_long_press_panel", 0);
            } else {
                sharedPreferences = null;
            }
            LIZ = sharedPreferences;
        }
        if (LIZIZ == null) {
            SharedPreferences sharedPreferences2 = LIZ;
            if (sharedPreferences2 != null) {
                editorEdit = sharedPreferences2.edit();
            }
            LIZIZ = editorEdit;
        }
    }
}
