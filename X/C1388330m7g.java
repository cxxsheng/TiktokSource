package X;

import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.model.Music;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1388330m7g {
    public final NLETemplateModel LIZ;
    public final Music LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1388330m7g)) {
            return false;
        }
        C1388330m7g c1388330m7g = (C1388330m7g) obj;
        return Intrinsics.areEqual(this.LIZ, c1388330m7g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1388330m7g.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Music music = this.LIZIZ;
        return iHashCode + (music == null ? 0 : music.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NLETemplateModelWrapper(nleTemplateModel=");
        sb.append(this.LIZ);
        sb.append(", music=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1388330m7g(NLETemplateModel nleTemplateModel, Music music) {
        Intrinsics.checkNotNullParameter(nleTemplateModel, "nleTemplateModel");
        this.LIZ = nleTemplateModel;
        this.LIZIZ = music;
    }
}
