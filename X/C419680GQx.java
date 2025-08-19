package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.model.vo.AIFusionKeywordType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GQx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419680GQx {
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public final AIFusionKeywordType LJ;
    public boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C419680GQx)) {
            return false;
        }
        C419680GQx c419680GQx = (C419680GQx) obj;
        return Intrinsics.areEqual(this.LIZ, c419680GQx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c419680GQx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c419680GQx.LIZJ) && this.LIZLLL == c419680GQx.LIZLLL && this.LJ == c419680GQx.LJ && this.LJFF == c419680GQx.LJFF;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendPrompts(shortWord=");
        sb.append(this.LIZ);
        sb.append(", fullWord=");
        sb.append(this.LIZIZ);
        sb.append(", shortWordWithEmoji=");
        sb.append(this.LIZJ);
        sb.append(", isSelected=");
        sb.append(this.LIZLLL);
        sb.append(", type=");
        sb.append(this.LJ);
        sb.append(", hasShown=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendPrompts(shortWord=");
        sb.append(this.LIZ);
        sb.append(", isSelected=");
        sb.append(this.LIZLLL);
        sb.append(" hasShown=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C419680GQx LIZ(C419680GQx c419680GQx) {
        String shortWord = c419680GQx.LIZ;
        String fullWord = c419680GQx.LIZIZ;
        String str = c419680GQx.LIZJ;
        boolean z = c419680GQx.LIZLLL;
        AIFusionKeywordType type = c419680GQx.LJ;
        boolean z2 = c419680GQx.LJFF;
        c419680GQx.getClass();
        Intrinsics.checkNotNullParameter(shortWord, "shortWord");
        Intrinsics.checkNotNullParameter(fullWord, "fullWord");
        Intrinsics.checkNotNullParameter(type, "type");
        return new C419680GQx(shortWord, fullWord, str, z, type, z2);
    }

    public /* synthetic */ C419680GQx(String str, String str2, String str3, AIFusionKeywordType aIFusionKeywordType, int i) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? null : str3, false, (i & 16) != 0 ? AIFusionKeywordType.SERVER : aIFusionKeywordType, false);
    }

    public C419680GQx(String shortWord, String fullWord, String str, boolean z, AIFusionKeywordType type, boolean z2) {
        Intrinsics.checkNotNullParameter(shortWord, "shortWord");
        Intrinsics.checkNotNullParameter(fullWord, "fullWord");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = shortWord;
        this.LIZIZ = fullWord;
        this.LIZJ = str;
        this.LIZLLL = z;
        this.LJ = type;
        this.LJFF = z2;
    }
}
