package X;

import com.bytedance.ies.ugc.aweme.dito.data.DitoActionModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zkC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1911930zkC {
    public static C1911940zkD LIZ(String type, Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(type, "type");
        return new C1911940zkD(new DitoActionModel(type, map, null), null, null, linkedHashMap, null);
    }
}
