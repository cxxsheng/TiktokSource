package X;

import com.ss.android.ugc.aweme.utils.OneTimeEnum;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.12ng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19905312ng {
    public final ConcurrentHashMap<String, Boolean> LIZ = new ConcurrentHashMap<>();

    public final boolean LIZ(OneTimeEnum oneTimeEnum) {
        if (this.LIZ.get(oneTimeEnum.getName()) != null && this.LIZ.get(oneTimeEnum.getName()).booleanValue()) {
            return false;
        }
        this.LIZ.put(oneTimeEnum.getName(), Boolean.TRUE);
        return true;
    }
}
