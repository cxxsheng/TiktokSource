package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Uu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public abstract class AbstractC20316514Uu implements InterfaceC20316614Uv {
    public final String LIZ;

    public abstract boolean LIZIZ(String str);

    public AbstractC20316514Uu(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
    }

    @Override // X.InterfaceC20316614Uv
    public final boolean LIZ(Map<String, String> ext) {
        Intrinsics.checkNotNullParameter(ext, "ext");
        String str = ext.get(this.LIZ);
        if (str != null) {
            return LIZIZ(str);
        }
        return false;
    }
}
