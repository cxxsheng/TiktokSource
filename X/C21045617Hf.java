package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Hf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21045617Hf extends AbstractC21067417Pp {
    public static final C21045617Hf a = new C21045617Hf();
    public static final boolean b = true;

    @Override // X.AbstractC21067417Pp
    public final Boolean LJIIJ() {
        return Boolean.valueOf(b);
    }

    @Override // X.AbstractC21067417Pp
    public final String LJIIIZ(String path, String originPath) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        super.LJIIIZ(path, originPath);
        return path;
    }
}
