package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Uv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21590619Uv {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final Context LJFF;
    public final String LJI;
    public String LJII;
    public int LJIIIIZZ;
    public final InterfaceC2238708j8<C21629419e5> LJIIIZ;

    public C21590619Uv() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21590619Uv)) {
            return false;
        }
        C21590619Uv c21590619Uv = (C21590619Uv) obj;
        return this.LIZ == c21590619Uv.LIZ && Intrinsics.areEqual(this.LIZIZ, c21590619Uv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21590619Uv.LIZJ) && this.LIZLLL == c21590619Uv.LIZLLL && Intrinsics.areEqual(this.LJ, c21590619Uv.LJ) && Intrinsics.areEqual(this.LJFF, c21590619Uv.LJFF) && Intrinsics.areEqual(this.LJI, c21590619Uv.LJI) && Intrinsics.areEqual(this.LJII, c21590619Uv.LJII) && this.LJIIIIZZ == c21590619Uv.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c21590619Uv.LJIIIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31;
        Context context = this.LJFF;
        int iHashCode3 = (iHashCode2 + (context == null ? 0 : context.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJIIIIZZ) * 31;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.LJIIIZ;
        return iHashCode5 + (interfaceC2238708j8 != null ? interfaceC2238708j8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChapterListParams(chapterFrom=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(", searchParams=");
        sb.append(this.LIZJ);
        sb.append(", showChapterAbstract=");
        sb.append(this.LIZLLL);
        sb.append(", chapterPanelType=");
        sb.append(this.LJ);
        sb.append(", parentContext=");
        sb.append(this.LJFF);
        sb.append(", enterMethod=");
        sb.append(this.LJI);
        sb.append(", dialogStyle=");
        sb.append(this.LJII);
        sb.append(", outerParamIndex=");
        sb.append(this.LJIIIIZZ);
        sb.append(", onInternalEventListener=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        if (this.LIZ == 3) {
            return true;
        }
        return false;
    }

    public C21590619Uv(int i, String str, String str2, boolean z, String chapterPanelType, Context context, String str3, InterfaceC2238708j8 interfaceC2238708j8, int i2) {
        str = (i2 & 2) != 0 ? null : str;
        str2 = (i2 & 4) != 0 ? null : str2;
        z = (i2 & 8) != 0 ? false : z;
        chapterPanelType = (i2 & 16) != 0 ? LiveAudienceAvatarConfig.DEFAULT : chapterPanelType;
        context = (i2 & 32) != 0 ? null : context;
        str3 = (i2 & 64) != 0 ? null : str3;
        int i3 = (i2 & 256) != 0 ? -1 : 0;
        interfaceC2238708j8 = (i2 & 512) != 0 ? null : interfaceC2238708j8;
        Intrinsics.checkNotNullParameter(chapterPanelType, "chapterPanelType");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = z;
        this.LJ = chapterPanelType;
        this.LJFF = context;
        this.LJI = str3;
        this.LJII = null;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = interfaceC2238708j8;
    }
}
