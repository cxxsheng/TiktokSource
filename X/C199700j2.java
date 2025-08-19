package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@ABKey("live_hot_refresh_trigger_events_config")
/* renamed from: X.00j2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C199700j2 {

    @Group(isDefault = true, value = "默认")
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;

    static {
        List<String> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        LIZ = listEmptyList;
        LIZIZ = (List) ABManager.getInstance().getValueSafely(true, "live_hot_refresh_trigger_events_config", 31744, List.class, listEmptyList);
    }
}
