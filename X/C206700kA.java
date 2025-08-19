package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@ABKey("live_ai_preview_auto_enter_limit_time_list")
/* renamed from: X.00kA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C206700kA {

    @Group(isDefault = true, value = "默认")
    public static final List<Integer> LIZ;
    public static final List<Integer> LIZIZ;

    static {
        List<Integer> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1180, 1380});
        LIZ = listListOf;
        LIZIZ = (List) ABManager.getInstance().getValueSafely(true, "live_ai_preview_auto_enter_limit_time_list", 31744, List.class, listListOf);
    }
}
