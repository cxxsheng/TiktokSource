package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1842150xve implements InterfaceC1838630xpy {
    public final UrlModel LIZ;
    public final C1838640xpz LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final C1838600xpv LJ;
    public final String LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C1842150xve() {
        this((UrlModel) null, (C1838640xpz) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), (C1838600xpv) (0 == true ? 1 : 0), 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1842150xve)) {
            return false;
        }
        C1842150xve c1842150xve = (C1842150xve) obj;
        return Intrinsics.areEqual(this.LIZ, c1842150xve.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1842150xve.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1842150xve.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1842150xve.LIZLLL) && Intrinsics.areEqual(this.LJ, c1842150xve.LJ) && Intrinsics.areEqual(this.LJFF, c1842150xve.LJFF);
    }

    public final int hashCode() {
        UrlModel urlModel = this.LIZ;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        C1838640xpz c1838640xpz = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1838640xpz == null ? 0 : c1838640xpz.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1838600xpv c1838600xpv = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1838600xpv == null ? 0 : c1838600xpv.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PickerItemState(avatar=");
        sb.append(this.LIZ);
        sb.append(", avatarRoundParams=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", subtitle=");
        sb.append(this.LIZLLL);
        sb.append(", highlightInfo=");
        sb.append(this.LJ);
        sb.append(", titleSuffix=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1838630xpy
    public final String LIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1838630xpy
    public final C1838600xpv LIZIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1838630xpy
    public final C1838640xpz LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1838630xpy
    public final UrlModel getAvatar() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1838630xpy
    public final String getSubtitle() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1838630xpy
    public final String getTitle() {
        return this.LIZJ;
    }

    public C1842150xve(UrlModel urlModel, C1838640xpz c1838640xpz, String str, String str2, C1838600xpv c1838600xpv, String str3) {
        this.LIZ = urlModel;
        this.LIZIZ = c1838640xpz;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = c1838600xpv;
        this.LJFF = str3;
    }

    public /* synthetic */ C1842150xve(UrlModel urlModel, C1838640xpz c1838640xpz, String str, String str2, C1838600xpv c1838600xpv, int i) {
        this((i & 1) != 0 ? null : urlModel, (i & 2) != 0 ? null : c1838640xpz, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : c1838600xpv, (String) null);
    }
}
