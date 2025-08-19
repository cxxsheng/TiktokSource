package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* renamed from: X.0Fmb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404380Fmb {
    public static final String LJFF(boolean z) {
        return z ? ProfileManager.VERSION : "0";
    }

    public static final boolean LIZJ(String str) {
        if (str == null || str.length() == 0) {
            return true;
        }
        return false;
    }

    public static final <T> boolean LIZLLL(Collection<? extends T> collection) {
        if (collection != null && !collection.isEmpty()) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static final List<Object> LIZ(Object obj) {
        if (obj == null) {
            return null;
        }
        C679750Qeg c679750Qeg = new C679750Qeg();
        GsonProtectorUtils.toJson(C09E0.LIZ(), obj, obj.getClass(), c679750Qeg);
        Object obj2 = c679750Qeg.c;
        if (!(obj2 instanceof List)) {
            return null;
        }
        return (List) obj2;
    }

    public static final Map<String, Object> LIZIZ(Object obj) {
        if (obj == null) {
            return null;
        }
        C679750Qeg c679750Qeg = new C679750Qeg();
        GsonProtectorUtils.toJson(C09E0.LIZ(), obj, obj.getClass(), c679750Qeg);
        Object obj2 = c679750Qeg.c;
        if (!(obj2 instanceof Map)) {
            return null;
        }
        return (Map) obj2;
    }
}
