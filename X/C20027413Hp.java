package X;

import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Hp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20027413Hp {
    public final String LIZ;
    public final long LIZIZ;
    public final Map<String, String> LIZJ;

    public C20027413Hp() {
        throw null;
    }

    public C20027413Hp(String adAction, long j, int i) {
        Map<String, String> virtualProperties;
        j = (i & 2) != 0 ? -1L : j;
        if ((i & 4) != 0) {
            virtualProperties = MapsKt__MapsKt.emptyMap();
        } else {
            virtualProperties = null;
        }
        Intrinsics.checkNotNullParameter(adAction, "adAction");
        Intrinsics.checkNotNullParameter(virtualProperties, "virtualProperties");
        this.LIZ = adAction;
        this.LIZIZ = j;
        this.LIZJ = virtualProperties;
    }
}
