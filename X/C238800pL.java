package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import java.util.List;

@ABKey("live_detail_black_list_eventpage_list")
/* renamed from: X.00pL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C238800pL {
    public static final C238800pL LIZ = new C238800pL();

    @Group(isDefault = true, value = "默认配置")
    public static final List<String> LIZIZ;
    public static final List<String> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    static {
        ArrayList arrayList = new ArrayList();
        LIZIZ = arrayList;
        ?? r0 = (List) ABManager.getInstance().getValueSafely(true, "live_detail_black_list_eventpage_list", 31744, List.class, arrayList);
        if (r0 != 0) {
            arrayList = r0;
        }
        LIZJ = arrayList;
    }
}
