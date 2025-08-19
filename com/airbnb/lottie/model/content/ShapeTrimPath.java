package com.airbnb.lottie.model.content;

import X.AbstractC2366621Hdp;
import X.C1HXO;
import X.C2366901HeH;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.content.Content;
import com.airbnb.lottie.animation.content.TrimPathContent;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes49.dex */
public final class ShapeTrimPath implements C1HXO {
    public final String LIZ;
    public final Type LIZIZ;
    public final C2366901HeH LIZJ;
    public final C2366901HeH LIZLLL;
    public final C2366901HeH LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Trim Path: {start: ");
        sb.append(this.LIZJ);
        sb.append(", end: ");
        sb.append(this.LIZLLL);
        sb.append(", offset: ");
        sb.append(this.LJ);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    /* loaded from: classes36.dex */
    public enum Type {
        Simultaneously,
        Individually;

        public static Type forId(int i) {
            if (i != 1) {
                if (i == 2) {
                    return Individually;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unknown trim path type ");
                sb.append(i);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            return Simultaneously;
        }
    }

    @Override // X.C1HXO
    public final Content LIZ(LottieDrawable lottieDrawable, AbstractC2366621Hdp abstractC2366621Hdp) {
        return new TrimPathContent(abstractC2366621Hdp, this);
    }

    public ShapeTrimPath(String str, Type type, C2366901HeH c2366901HeH, C2366901HeH c2366901HeH2, C2366901HeH c2366901HeH3) {
        this.LIZ = str;
        this.LIZIZ = type;
        this.LIZJ = c2366901HeH;
        this.LIZLLL = c2366901HeH2;
        this.LJ = c2366901HeH3;
    }
}
