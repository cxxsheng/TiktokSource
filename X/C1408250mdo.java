package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mdo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1408250mdo {
    public final HashMap<String, String> LIZ;

    public final void LIZ(String str) {
        this.LIZ.put("param1", str);
    }

    public C1408250mdo(String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        HashMap<String, String> map = new HashMap<>();
        this.LIZ = map;
        map.put("action_type", actionType);
    }
}
