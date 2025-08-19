package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.global.config.settings.pojo.LottieStruct;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FPn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2310561FPn {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public int LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayLottieConfig(onlyOnce=");
        sb.append(this.LIZ);
        sb.append(", showEnterLottie=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public LottieStruct LIZ(ResourceMaterial resourceMaterial) {
        Intrinsics.checkNotNullParameter(resourceMaterial, "resourceMaterial");
        return resourceMaterial.getLottieStruct();
    }

    public C2310561FPn(boolean z, boolean z2, boolean z3, int i) {
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? false : z2;
        z3 = (i & 4) != 0 ? false : z3;
        int i2 = (i & 8) != 0 ? 2 : 0;
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = i2;
    }
}
