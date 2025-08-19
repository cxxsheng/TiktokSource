package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallBubbleMessage;
import com.ss.android.ugc.aweme.commerce.mall.homepage.model.CompensationSource;
import com.ss.android.ugc.aweme.commerce.mall.homepage.model.RequestSource;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FAx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2306761FAx {
    public final MallBubbleMessage LIZ;
    public final AbstractC1022410cbU LIZIZ;
    public final InterfaceC1005100c9Z LIZJ;
    public final CompensationSource LIZLLL;
    public final InterfaceC2306641FAl LJ;
    public final RequestSource LJFF;
    public final long LJI;
    public int LJII;

    public final String LIZ() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("compensationSource=");
        sb.append(this.LIZLLL.getSource());
        sb.append(", requestSource=");
        sb.append(this.LJFF.getSource());
        sb.append(", has listener=");
        boolean z2 = true;
        if (this.LIZJ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", has compensateListener=");
        if (this.LJ == null) {
            z2 = false;
        }
        sb.append(z2);
        sb.append(", bubbleId=");
        sb.append(this.LIZ.hashCode());
        sb.append(", requestId=");
        sb.append(this.LJI);
        return StringBuilderCache.release(sb);
    }

    public C2306761FAx(MallBubbleMessage bubbleMessage, AbstractC1022410cbU baseBubble, InterfaceC1005100c9Z interfaceC1005100c9Z, CompensationSource compensationSource, InterfaceC2306641FAl interfaceC2306641FAl, RequestSource requestSource, int i) {
        long jCurrentTimeMillis;
        int i2;
        interfaceC2306641FAl = (i & 16) != 0 ? null : interfaceC2306641FAl;
        if ((i & 64) != 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        if ((i & 128) != 0) {
            i2 = UserPublishActiveness.INVALID_VALUE;
        } else {
            i2 = 0;
        }
        Intrinsics.checkNotNullParameter(bubbleMessage, "bubbleMessage");
        Intrinsics.checkNotNullParameter(baseBubble, "baseBubble");
        Intrinsics.checkNotNullParameter(compensationSource, "compensationSource");
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        this.LIZ = bubbleMessage;
        this.LIZIZ = baseBubble;
        this.LIZJ = interfaceC1005100c9Z;
        this.LIZLLL = compensationSource;
        this.LJ = interfaceC2306641FAl;
        this.LJFF = requestSource;
        this.LJI = jCurrentTimeMillis;
        this.LJII = i2;
    }
}
