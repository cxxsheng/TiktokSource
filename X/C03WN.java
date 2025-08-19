package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

@ABKey("skylight_section_sort")
/* renamed from: X.03WN, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03WN {

    @Group(isDefault = true, value = "最近看过 - 直播 - 未读 - 直播预告")
    public static final List<String> LIZ;

    @Group("最近看过 - 直播 - 直播预告 - 未读")
    public static final List<String> LIZIZ;
    public static final List<String> LIZJ;

    static {
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"recent_watch", "live", "unread", "live_announcement"});
        LIZ = listListOf;
        LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"recent_watch", "live", "live_announcement", "unread"});
        LIZJ = (List) ABManager.getInstance().getValueSafely(true, "skylight_section_sort", 31744, List.class, listListOf);
    }
}
