package X;

import Y.AObjectS16S0000000_6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Axu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283990Axu {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS16S0000000_6(4));
    public static final LinkedHashMap<Integer, JSONObject> LIZIZ;

    static {
        C21000716zy c21000716zy = C21000716zy.LIZ;
        c21000716zy.getClass();
        LIZIZ = new LinkedHashMap<>(((Number) C21000716zy.LJLIIL.getValue(c21000716zy, C21000716zy.LIZIZ[76])).intValue());
    }

    public static JSONObject LIZ(String rawJson) {
        boolean z;
        Intrinsics.checkNotNullParameter(rawJson, "rawJson");
        if (rawJson.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return new JSONObject();
        }
        try {
            if (((Boolean) LIZ.getValue()).booleanValue()) {
                JSONObject jSONObject = LIZIZ.get(Integer.valueOf(rawJson.hashCode()));
                if (jSONObject == null) {
                    return new JSONObject(rawJson);
                }
                return jSONObject;
            }
            return new JSONObject(rawJson);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.com.pl.ut.liv287", "graseijob", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }
}
