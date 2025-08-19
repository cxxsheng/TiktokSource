package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.nativetext.NativeTextContentData;
import com.ss.android.ugc.aweme.services.composer.editor.NativeTextTemplate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tlb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760480Tlb {
    public final NativeTextContentData LIZ;
    public final float LIZIZ;
    public final NativeTextTemplate LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C760480Tlb)) {
            return false;
        }
        C760480Tlb c760480Tlb = (C760480Tlb) obj;
        return Intrinsics.areEqual(this.LIZ, c760480Tlb.LIZ) && Float.compare(this.LIZIZ, c760480Tlb.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, c760480Tlb.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + Float.floatToIntBits(this.LIZIZ)) * 31;
        NativeTextTemplate nativeTextTemplate = this.LIZJ;
        return iHashCode + (nativeTextTemplate == null ? 0 : nativeTextTemplate.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativeTextData(text=");
        sb.append(this.LIZ);
        sb.append(", textSize=");
        sb.append(this.LIZIZ);
        sb.append(", template=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C760480Tlb(NativeTextContentData text, float f, NativeTextTemplate nativeTextTemplate) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = f;
        this.LIZJ = nativeTextTemplate;
    }
}
