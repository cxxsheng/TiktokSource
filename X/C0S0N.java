package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@ABKey("text_panel_tab_index_config")
/* renamed from: X.0S0N, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S0N {

    @Group(isDefault = true)
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"KEYBOARD", "TEXT_TEMPLATE", "FONT", "STYLE"});

    public static int LIZ(String tab, List list) {
        List list2 = list;
        Intrinsics.checkNotNullParameter(tab, "tab");
        if (list2 == null) {
            ABManager aBManager = ABManager.getInstance();
            list2 = LIZ;
            List list3 = (List) aBManager.getValueSafely(true, "text_panel_tab_index_config", 31744, List.class, list2);
            if (list3 != null) {
                list2 = list3;
            }
        }
        Integer numValueOf = Integer.valueOf(list2.indexOf(tab));
        if (numValueOf.intValue() == -1) {
            return 0;
        }
        return numValueOf.intValue();
    }
}
