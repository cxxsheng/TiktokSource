package X;

import com.bytedance.helios.sdk.region.FixSizeLinkedList;
import com.bytedance.helios.sdk.utils.GsonUtils;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iT5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247840iT5 {
    public static final FixSizeLinkedList<Map<String, Object>> LIZ;
    public static final Type LIZIZ;

    static {
        FixSizeLinkedList<Map<String, Object>> fixSizeLinkedList;
        String string;
        Type type = new TypeToken<List<? extends HashMap<String, Object>>>() { // from class: X.0eeg
        }.getType();
        Intrinsics.checkExpressionValueIsNotNull(type, "object : TypeToken<List<…String, Any?>>>() {}.type");
        LIZIZ = type;
        InterfaceC1247890iTA interfaceC1247890iTA = C1248000iTL.LIZ;
        String str = "";
        if (interfaceC1247890iTA != null && (string = interfaceC1247890iTA.getString("region", "")) != null) {
            str = string;
        }
        InterfaceC1248050iTQ<Map<String, ? extends Object>> interfaceC1248050iTQ = new InterfaceC1248050iTQ<Map<String, ? extends Object>>() { // from class: X.0iT8
            @Override // X.InterfaceC1248050iTQ
            public final void LIZ() {
            }

            @Override // X.InterfaceC1248050iTQ
            public final void LIZIZ(Object obj, boolean z) {
                if (z) {
                    String strLIZJ = GsonUtils.LIZJ(C1247840iT5.LIZ);
                    InterfaceC1247890iTA interfaceC1247890iTA2 = C1248000iTL.LIZ;
                    InterfaceC1247890iTA interfaceC1247890iTA3 = C1248000iTL.LIZ;
                    if (interfaceC1247890iTA3 != null) {
                        interfaceC1247890iTA3.putString("region", strLIZJ);
                    }
                }
            }
        };
        if (str.length() == 0) {
            fixSizeLinkedList = new FixSizeLinkedList<>(20, interfaceC1248050iTQ, CollectionsKt__CollectionsKt.emptyList());
        } else {
            List listEmptyList = (List) GsonUtils.LIZIZ(str, type);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            fixSizeLinkedList = new FixSizeLinkedList<>(20, interfaceC1248050iTQ, listEmptyList);
        }
        LIZ = fixSizeLinkedList;
    }
}
