package X;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zv7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919260Zv7 {
    public final long LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;

    public final String LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String str = this.LIZJ.get(key);
        if (str == null) {
            return "";
        }
        return str;
    }

    public C919260Zv7(long j, String enterFrom) {
        HashMap map = new HashMap();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = j;
        this.LIZIZ = enterFrom;
        this.LIZJ = map;
    }
}
