package X;

import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02TR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02TR {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZJ(String str) {
        if (str == null || !StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        return true;
    }

    public static String LJ(Object obj) {
        try {
            return C337620D5h.LJIJJ(obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.abscontainer.arc.pla.abi.PlatformOperation", "tjstr", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @JvmStatic
    public static final Map<String, Object> LIZLLL(String str) {
        if (str != null) {
            try {
                return (Map) GsonHelper.get().fromJson(str, new TypeToken<Map<String, Object>>() { // from class: X.01lC
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.abscontainer.arc.pla.abi.PlatformOperation", "tma", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    @JvmStatic
    public static final Object LIZIZ(Map map, String str) {
        List listSplit$default;
        if (str != null) {
            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        } else {
            listSplit$default = null;
        }
        Object objLIZ = C02TS.LIZ(0, listSplit$default, map);
        if (objLIZ == null) {
            return null;
        }
        return objLIZ;
    }

    @JvmStatic
    public static final String LIZ(String schema, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(params, "params");
        String strLIZ = schema;
        for (Map.Entry<String, String> entry : params.entrySet()) {
            strLIZ = C5804027z.LIZ(schema, entry.getKey(), entry.getValue());
        }
        return strLIZ;
    }
}
