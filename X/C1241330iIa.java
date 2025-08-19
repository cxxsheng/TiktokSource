package X;

import com.bytedance.squirtle.security.network.config.NetBaseOptions;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0iIa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241330iIa {
    public static NetBaseOptions LIZ;
    public static Map<String, ? extends Object> LIZIZ;

    public static NetBaseOptions LIZ() {
        NetBaseOptions netBaseOptions = LIZ;
        if (netBaseOptions == null) {
            return new NetBaseOptions(SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.emptySet(), SetsKt__SetsKt.emptySet(), MapsKt__MapsKt.emptyMap(), 100000, 168);
        }
        return netBaseOptions;
    }
}
