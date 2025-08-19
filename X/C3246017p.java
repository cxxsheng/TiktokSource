package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.HashSet;
import java.util.Set;

@ABKey("ai_request_params_allow_set")
/* renamed from: X.017p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3246017p {

    @Group(isDefault = true, value = "默认")
    public static final Set<String> LIZ;
    public static final Set<String> LIZIZ;

    static {
        HashSet hashSet = new HashSet();
        LIZ = hashSet;
        Set<String> hashSet2 = (Set) ABManager.getInstance().getValueSafely(true, "ai_request_params_allow_set", 31744, Set.class, hashSet);
        if (hashSet2 == null) {
            hashSet2 = new HashSet<>();
        }
        LIZIZ = hashSet2;
    }
}
