package X;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.ShapeContent;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hcu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366051Hcu implements C1HXO {
    public final String LIZ;
    public final int LIZIZ;
    public final C2366891HeG LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShapePath{name=");
        sb.append(this.LIZ);
        sb.append(", index=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1HXO
    public final Content LIZ(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp) {
        return new ShapeContent(lottieDrawable, abstractC2366621Hdp, this);
    }

    public C2366051Hcu(String str, int i, C2366891HeG c2366891HeG) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = c2366891HeG;
    }
}
