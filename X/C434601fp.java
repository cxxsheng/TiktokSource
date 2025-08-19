package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@ABKey("eventbus_register_preload_config")
/* renamed from: X.01fp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C434601fp {
    public static final List<C1257580iin> LIZ;

    static {
        C1257580iin[] c1257580iinArr = (C1257580iin[]) ABManager.getInstance().getValueSafely(true, "eventbus_register_preload_config", 31744, C1257580iin[].class, new C1257580iin[0]);
        if (c1257580iinArr != null && c1257580iinArr.length != 0) {
            LIZ = Arrays.asList(c1257580iinArr);
        } else {
            LIZ = Collections.emptyList();
        }
    }
}
