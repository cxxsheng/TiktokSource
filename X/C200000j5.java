package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@ABKey("privacy_map_migrate_to_uc_white_list")
/* renamed from: X.00j5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C200000j5 {

    @Group(isDefault = true, value = "默认")
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;

    static {
        List<String> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        LIZ = listEmptyList;
        LIZIZ = (List) ABManager.getInstance().getValueSafely(true, "privacy_map_migrate_to_uc_white_list", 31744, List.class, listEmptyList);
    }
}
