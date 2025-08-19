package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.specificbiz.scene.AiContainerScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hOb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1206620hOb {
    public final boolean LIZ;
    public final AiContainerScene LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1206620hOb)) {
            return false;
        }
        C1206620hOb c1206620hOb = (C1206620hOb) obj;
        return this.LIZ == c1206620hOb.LIZ && this.LIZIZ == c1206620hOb.LIZIZ && this.LIZJ == c1206620hOb.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1206620hOb.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTSConfig(isAutoplayOnNewRound=");
        sb.append(this.LIZ);
        sb.append(", aiContainerScene=");
        sb.append(this.LIZIZ);
        sb.append(", showAudioToast=");
        sb.append(this.LIZJ);
        sb.append(", pageId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1206620hOb(boolean z, AiContainerScene aiContainerScene) {
        this(z, aiContainerScene, true, null);
    }

    public C1206620hOb(boolean z, AiContainerScene aiContainerScene, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(aiContainerScene, "aiContainerScene");
        this.LIZ = z;
        this.LIZIZ = aiContainerScene;
        this.LIZJ = z2;
        this.LIZLLL = str;
    }
}
