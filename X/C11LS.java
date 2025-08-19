package X;

import android.util.Log;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11LS, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11LS {
    public static String LIZ(String defaultMsg, Throwable t2) {
        Intrinsics.checkNotNullParameter(defaultMsg, "defaultMsg");
        Intrinsics.checkNotNullParameter(t2, "t");
        JSONObject jSONObjectLJFF = GameCenterBase.LJIIIIZZ().LJFF();
        boolean z = true;
        if (jSONObjectLJFF != null && jSONObjectLJFF.optInt("game_order_download_exception_opt", 1) != 1) {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前是否开启异常优化上报堆栈信息 = ");
        sb.append(z);
        StringBuilderCache.release(sb);
        if (!z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(defaultMsg);
            sb2.append((char) 65306);
            sb2.append(t2.getMessage());
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(defaultMsg);
        sb3.append((char) 65306);
        sb3.append(Log.getStackTraceString(t2));
        return StringBuilderCache.release(sb3);
    }
}
