package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.Collections;
import java.util.HashSet;

@ABKey("img_progress_update_filter")
/* renamed from: X.01By, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C335901By {
    public static final HashSet<String> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object[]] */
    static {
        HashSet<String> hashSet = new HashSet<>();
        LIZ = hashSet;
        String[] strArr = {"ChatRoomActivity"};
        ?? r0 = (Object[]) ABManager.getInstance().getValueSafely(true, "img_progress_update_filter", 31744, strArr);
        if (r0 != 0) {
            strArr = r0;
        }
        Collections.addAll(hashSet, strArr);
    }
}
