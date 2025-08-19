package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.ArrayList;
import java.util.List;

@ABKey("search_anniex_black_list_scene")
/* renamed from: X.0YwK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894530YwK {

    @Group(isDefault = true, value = "默认配置")
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.List] */
    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(UGCMonitor.TYPE_PHOTO);
        arrayList.add("ecommerce_shop");
        arrayList.add("music_create");
        arrayList.add(UGCMonitor.TYPE_VIDEO);
        arrayList.add("lightapp");
        LIZ = arrayList;
        ?? r0 = (List) ABManager.getInstance().getValueSafely(true, "search_anniex_black_list_scene", 31744, List.class, arrayList);
        if (r0 != 0) {
            arrayList = r0;
        }
        LIZIZ = arrayList;
    }
}
