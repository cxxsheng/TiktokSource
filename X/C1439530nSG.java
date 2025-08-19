package X;

import com.bytedance.android.annie.param.UtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nSG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1439530nSG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (!C1482700oZt.LIZIZ.LIZIZ()) {
            block.invoke();
        }
    }

    public static Map LIZIZ(Object obj) {
        if (obj != null && (obj instanceof C2399231IpK)) {
            try {
                JsonElement jsonTree = new Gson().toJsonTree(obj);
                Intrinsics.checkNotNull(jsonTree, "null cannot be cast to non-null type com.google.gson.JsonObject");
                return UtilsKt.LJIIIIZZ((JsonObject) jsonTree);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.par1.ann37", "con1ptma", "java/lang/Throwable", ProfileManager.VERSION);
                return new LinkedHashMap();
            }
        }
        return new LinkedHashMap();
    }
}
