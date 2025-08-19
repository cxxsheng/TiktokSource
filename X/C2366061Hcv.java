package X;

import android.graphics.Path;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.FillContent;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hcv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366061Hcv implements C1HXO {
    public final boolean LIZ;
    public final Path.FillType LIZIZ;
    public final String LIZJ;
    public final C2367011HeS LIZLLL;
    public final C2366921HeJ LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShapeFill{color=, fillEnabled=");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1HXO
    public final Content LIZ(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp) {
        return new FillContent(lottieDrawable, abstractC2366621Hdp, this);
    }

    public C2366061Hcv(String str, boolean z, Path.FillType fillType, C2367011HeS c2367011HeS, C2366921HeJ c2366921HeJ) {
        this.LIZJ = str;
        this.LIZ = z;
        this.LIZIZ = fillType;
        this.LIZLLL = c2367011HeS;
        this.LJ = c2366921HeJ;
    }
}
