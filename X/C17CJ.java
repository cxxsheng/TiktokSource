package X;

import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17CJ, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17CJ {
    public final HSImageView LIZ;
    public final HSImageView LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;

    public C17CJ(HSImageView hSImageView, HSImageView hSImageView2) {
        this.LIZ = hSImageView;
        this.LIZIZ = hSImageView2;
    }

    public final void LIZ(String str, String str2) {
        if (AnonymousClass1703.LIZ.LIZ() && Intrinsics.areEqual(str, this.LJ) && Intrinsics.areEqual(str2, this.LJFF)) {
            return;
        }
        ImageLoader.LJIIJ(this.LIZ, str);
        ImageLoader.LJIIJ(this.LIZIZ, str2);
        this.LJ = str;
        this.LJFF = str2;
    }
}
