package X;

import androidx.lifecycle.LifecycleOwner;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.text.Regex;

/* renamed from: X.0Axq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283950Axq {
    public static final C283950Axq LIZIZ = new C283950Axq();
    public final Map<LifecycleOwner, C283880Axj> LIZ = new LinkedHashMap();

    static {
        new Regex("(server_time=[^&]*)");
    }

    public final C283880Axj LIZ(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner != null) {
            return (C283880Axj) ((LinkedHashMap) this.LIZ).get(lifecycleOwner);
        }
        return null;
    }
}
