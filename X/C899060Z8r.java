package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_tab_config_in_container_test")
/* renamed from: X.0Z8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899060Z8r {
    public static final List<TabFeedModel> LIZ;

    static {
        Object valueSafely = ABManager.getInstance().getValueSafely(true, "search_tab_config_in_container_test", 31744, List.class, null);
        SearchJson.LIZ.getClass();
        String strLJI = SearchJson.LJI(valueSafely);
        Type type = new TypeToken<List<? extends TabFeedModel>>() { // from class: X.0Z8s
        }.getType();
        Intrinsics.checkNotNull(type);
        LIZ = (List) SearchJson.LIZJ(strLJI, type);
    }
}
