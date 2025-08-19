package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.tools.beauty.env.BeautyContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RcF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703720RcF {
    public static final SharedPreferences LIZ;

    static {
        SharedPreferences sharedPreferences;
        Context context = BeautyContext.INSTANCE.getContext();
        if (context != null) {
            sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "beauty_params", 0);
        } else {
            sharedPreferences = null;
        }
        LIZ = sharedPreferences;
    }

    @JvmStatic
    public static final float LIZIZ(int i) {
        SharedPreferences sharedPreferences = LIZ;
        if (sharedPreferences != null) {
            float f = sharedPreferences.getFloat(LIZ(i, "2"), -1.0f);
            if (f != -1.0f) {
                return f;
            }
        }
        if (!Intrinsics.areEqual("2", "0")) {
            if (sharedPreferences == null) {
                return -1.0f;
            }
            return sharedPreferences.getFloat(LIZ(i, "0"), -1.0f);
        }
        if (sharedPreferences == null) {
            return -1.0f;
        }
        return sharedPreferences.getFloat(LIZ(i, "2"), -1.0f);
    }

    public static String LIZ(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("beauty_params_max");
        sb.append(i);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
