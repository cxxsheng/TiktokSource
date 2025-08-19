package X;

import com.ss.android.ugc.aweme.kiwi.extension.QConfig;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.HashMap;
import java.util.Vector;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tVU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1672170tVU {
    public static final HashMap<String, Vector<C2054507uW>> LIZ = new HashMap<>();
    public static final HashMap<String, QUIModule> LIZIZ = new HashMap<>();

    public static void LIZJ(Function0 block) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(block, "block");
        if (C1672760tWR.LIZLLL == null) {
            QConfig qConfigLIZ = C1672760tWR.LIZ();
            if (qConfigLIZ != null) {
                boolValueOf = Boolean.valueOf(qConfigLIZ.LJII());
            } else {
                boolValueOf = Boolean.FALSE;
            }
            C1672760tWR.LIZLLL = boolValueOf;
        }
        Boolean bool = C1672760tWR.LIZLLL;
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            block.invoke();
        }
    }

    public static void LIZ(long j, String uiManagerKey, String uiModuleKey, String type, String message) {
        Intrinsics.checkNotNullParameter(uiManagerKey, "uiManagerKey");
        Intrinsics.checkNotNullParameter(uiModuleKey, "uiModuleKey");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(message, "message");
        HashMap<String, Vector<C2054507uW>> map = LIZ;
        Vector<C2054507uW> vector = map.get(uiManagerKey);
        if (vector == null) {
            map.put(uiManagerKey, new Vector<>());
            vector = map.get(uiManagerKey);
            if (vector == null) {
                return;
            }
        }
        vector.add(new C2054507uW(j, uiManagerKey, uiModuleKey, type, message, 32));
    }
}
