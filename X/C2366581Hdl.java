package X;

import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.ContentGroup;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.1Hdl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366581Hdl implements C1HXO {
    public final String LIZ;
    public final List<C1HXO> LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShapeGroup{name='");
        sb.append(this.LIZ);
        sb.append("' Shapes: ");
        sb.append(Arrays.toString(this.LIZIZ.toArray()));
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2366581Hdl(String str, List<C1HXO> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }

    @Override // X.C1HXO
    public final Content LIZ(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp) {
        return new ContentGroup(lottieDrawable, abstractC2366621Hdp, this);
    }
}
