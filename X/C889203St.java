package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03St, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public class C889203St {
    public final String LIZ;
    public final String LIZIZ;

    public C889203St() {
        this((String) null, 3);
    }

    public String LIZ() {
        return this.LIZ;
    }

    public String LIZIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C889203St(String str, int i) {
        String str2;
        str = (i & 1) != 0 ? "" : str;
        if ((i & 2) != 0) {
            str2 = "read";
        } else {
            str2 = null;
        }
        this(str, str2);
    }

    public C889203St(String key, String type) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = key;
        this.LIZIZ = type;
    }
}
