package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Evb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384480Evb {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public C384480Evb() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C384480Evb)) {
            return false;
        }
        C384480Evb c384480Evb = (C384480Evb) obj;
        return Intrinsics.areEqual(this.LIZ, c384480Evb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c384480Evb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c384480Evb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c384480Evb.LIZLLL) && Intrinsics.areEqual(this.LJ, c384480Evb.LJ);
    }

    public final int hashCode() {
        return (((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkyLightMobCoreParams(enterMethod='");
        sb.append(this.LIZ);
        sb.append("', guideScene='");
        sb.append(this.LIZIZ);
        sb.append("', guideType='");
        sb.append(this.LIZJ);
        sb.append("', guideContent='");
        sb.append(this.LIZLLL);
        sb.append("', preEnterFrom='");
        sb.append(this.LJ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C384480Evb(int i) {
        this("", "", "", "", "");
    }

    public C384480Evb(String enterMethod, String guideScene, String guideType, String guideContent, String preEnterFrom) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(guideScene, "guideScene");
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        Intrinsics.checkNotNullParameter(guideContent, "guideContent");
        Intrinsics.checkNotNullParameter(preEnterFrom, "preEnterFrom");
        this.LIZ = enterMethod;
        this.LIZIZ = guideScene;
        this.LIZJ = guideType;
        this.LIZLLL = guideContent;
        this.LJ = preEnterFrom;
    }
}
