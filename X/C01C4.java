package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.Collections;
import java.util.HashSet;

@ABKey("jemalloc_allocator_scene_list")
/* renamed from: X.01C4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01C4 {
    public static final HashSet<String> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object[]] */
    static {
        HashSet<String> hashSet = new HashSet<>();
        LIZ = hashSet;
        String[] strArr = {"homepage_hot", "homepage_follow", "homepage_familiar", "main_tab_slide", "system_launch"};
        ?? r0 = (Object[]) ABManager.getInstance().getValueSafely(true, "jemalloc_allocator_scene_list", 31744, strArr);
        if (r0 != 0) {
            strArr = r0;
        }
        Collections.addAll(hashSet, strArr);
    }
}
