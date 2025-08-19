package X;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BH0, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BH0 {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Drawable LIZLLL;

    public C0BH0(Drawable iconDrawable, String platform, String platformPkg, String title) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(platformPkg, "platformPkg");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(iconDrawable, "iconDrawable");
        this.LIZ = platform;
        this.LIZIZ = platformPkg;
        this.LIZJ = title;
        this.LIZLLL = iconDrawable;
    }
}
