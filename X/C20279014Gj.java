package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14Gj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20279014Gj {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC20278614Gf LIZ(String key, List source) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(source, "source");
        InterfaceC20278614Gf interfaceC20278614Gf = (InterfaceC20278614Gf) C2304261F1h.LIZIZ(5, key);
        if (interfaceC20278614Gf != null) {
            return interfaceC20278614Gf;
        }
        return C20278714Gg.LIZ(key, (JSONObject) C2304261F1h.LIZ(1, key, source, true));
    }
}
