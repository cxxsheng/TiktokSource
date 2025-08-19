package X;

import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WgT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C833740WgT {
    public final String LIZ;
    public final Keva LIZIZ;

    public C833740WgT(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = Keva.getRepo(name);
    }
}
