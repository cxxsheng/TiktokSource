package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

@ABKey("live_ai_preview_auto_enter_from_list")
/* renamed from: X.00of, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C234600of {

    @Group(isDefault = true, value = "默认")
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;

    static {
        List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf("homepage_hot");
        LIZ = listListOf;
        LIZIZ = (List) ABManager.getInstance().getValueSafely(true, "live_ai_preview_auto_enter_from_list", 31744, List.class, listListOf);
    }
}
