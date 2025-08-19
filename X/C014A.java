package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

@ABKey("tempo_high_priority_to_main")
/* renamed from: X.014A, reason: invalid class name */
/* loaded from: classes.dex */
public final class C014A {

    @Group(isDefault = true, value = "默认值")
    public static final Map<String, ArrayList<String>> LIZ;
    public static final Map<String, ArrayList<String>> LIZIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        LIZIZ = (Map) ABManager.getInstance().getValueSafely(true, "tempo_high_priority_to_main", 31744, Map.class, linkedHashMap);
    }
}
