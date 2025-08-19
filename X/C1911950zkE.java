package X;

import com.bytedance.locallife.dito.data.DitoActionModel;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zkE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1911950zkE {
    public static C1911960zkF LIZ(String type, Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(type, "type");
        return new C1911960zkF(new DitoActionModel(type, map, null), (String) null, (BaseDitoModel<?>) null, linkedHashMap, (Function1<? super C1917600ztL<Object>, Unit>) null);
    }
}
