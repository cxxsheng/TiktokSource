package X;

import com.bytedance.ies.argus.bean.ArgusVerifyAction;
import com.bytedance.ies.argus.util.ArgusGsonUtils;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524050pea extends AbstractC1523690pe0 {
    public InterfaceC1524250peu LIZIZ;

    public final String LJI() {
        Object obj = ((LinkedHashMap) this.LIZ).get("sec_link_scene");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final String LJII() {
        Object obj = ((LinkedHashMap) this.LIZ).get("url");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZLLL(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Lazy lazy = ArgusGsonUtils.LIZ;
        return ArgusGsonUtils.LIZ(this.LIZ);
    }
}
