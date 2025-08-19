package X;

import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.token.AbsTokenHolder;
import com.bytedance.dux.token.FontModeToken;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CMK, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CMK implements InterfaceC840120Wql<C1CMK> {
    public static final C1CML LJIIIIZZ = new AbsTokenHolder<C1CMK>() { // from class: X.1CML
        @Override // com.bytedance.dux.token.AbsTokenHolder
        public final DuxComponent LIZIZ() {
            return C1CMK.LJIIIZ;
        }

        @Override // com.bytedance.dux.token.AbsTokenHolder
        public final Map<FontModeToken, C1CMK> LIZJ() {
            return C1CMK.LJIIJ;
        }
    };
    public static final DuxComponent LJIIIZ = DuxComponent.DIALOG;
    public static final Map<FontModeToken, C1CMK> LJIIJ;

    @SerializedName("title_font")
    public final Float LIZ;

    @SerializedName("body_font")
    public final Float LIZIZ;

    @SerializedName("action_font")
    public final Float LIZJ;

    @SerializedName("link_font")
    public final Float LIZLLL;

    @SerializedName("close_button_size")
    public final Integer LJ;

    @SerializedName("close_icon_size")
    public final Integer LJFF;

    @SerializedName("link_icon_size")
    public final Integer LJI;

    @SerializedName("bottom_link_font")
    public final Integer LJII;

    public static C1CMK LIZIZ(Float f, Float f2, Float f3, Float f4, Integer num, Integer num2, Integer num3, Integer num4) {
        return new C1CMK(f, f2, f3, f4, num, num2, num3, num4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1CMK)) {
            return false;
        }
        C1CMK c1cmk = (C1CMK) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c1cmk.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c1cmk.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c1cmk.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c1cmk.LIZLLL) && Intrinsics.areEqual(this.LJ, c1cmk.LJ) && Intrinsics.areEqual(this.LJFF, c1cmk.LJFF) && Intrinsics.areEqual(this.LJI, c1cmk.LJI) && Intrinsics.areEqual(this.LJII, c1cmk.LJII);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJII;
        return iHashCode7 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogToken(titleFont=");
        sb.append(this.LIZ);
        sb.append(", bodyFont=");
        sb.append(this.LIZIZ);
        sb.append(", actionFont=");
        sb.append(this.LIZJ);
        sb.append(", linkFont=");
        sb.append(this.LIZLLL);
        sb.append(", closeButtonSize=");
        sb.append(this.LJ);
        sb.append(", closeIconSize=");
        sb.append(this.LJFF);
        sb.append(", linkIconSize=");
        sb.append(this.LJI);
        sb.append(", bottomLinkFont=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZJ() {
        return this.LIZJ;
    }

    public final Float LIZLLL() {
        return this.LIZIZ;
    }

    public final Integer LJ() {
        return this.LJ;
    }

    public final Integer LJFF() {
        return this.LJFF;
    }

    public final Float LJI() {
        return this.LIZLLL;
    }

    public final Integer LJII() {
        return this.LJI;
    }

    public final Float LJIIIIZZ() {
        return this.LIZ;
    }

    public C1CMK() {
        this(null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1CML] */
    static {
        new C1CMK(null, null, null, null, null, null, null, null);
        FontModeToken fontModeToken = FontModeToken.NORMAL;
        Float fValueOf = Float.valueOf(17.0f);
        Float fValueOf2 = Float.valueOf(14.0f);
        FontModeToken fontModeToken2 = FontModeToken.MIDDLE;
        Float fValueOf3 = Float.valueOf(19.0f);
        Float fValueOf4 = Float.valueOf(16.0f);
        FontModeToken fontModeToken3 = FontModeToken.LARGE;
        Float fValueOf5 = Float.valueOf(20.0f);
        Float fValueOf6 = Float.valueOf(18.0f);
        LJIIJ = MapsKt__MapsKt.mapOf(TuplesKt.to(fontModeToken, LIZIZ(fValueOf, fValueOf2, Float.valueOf(15.0f), fValueOf2, 28, 16, 12, 12)), TuplesKt.to(fontModeToken2, LIZIZ(fValueOf3, fValueOf4, fValueOf, fValueOf4, 29, 17, 13, 14)), TuplesKt.to(fontModeToken3, LIZIZ(fValueOf5, fValueOf6, fValueOf3, fValueOf6, 30, 18, 14, 16)));
    }

    @Override // X.InterfaceC840120Wql
    public final Object LIZ(InterfaceC840120Wql interfaceC840120Wql) {
        C1CMK c1cmk = (C1CMK) interfaceC840120Wql;
        if (c1cmk == null) {
            return this;
        }
        Float f = c1cmk.LIZ;
        if (f == null) {
            f = this.LIZ;
        }
        Float f2 = c1cmk.LIZIZ;
        if (f2 == null) {
            f2 = this.LIZIZ;
        }
        Float f3 = c1cmk.LIZJ;
        if (f3 == null) {
            f3 = this.LIZJ;
        }
        Float f4 = c1cmk.LIZLLL;
        if (f4 == null) {
            f4 = this.LIZLLL;
        }
        Integer num = c1cmk.LJ;
        if (num == null) {
            num = this.LJ;
        }
        Integer num2 = c1cmk.LJFF;
        if (num2 == null) {
            num2 = this.LJFF;
        }
        Integer num3 = c1cmk.LJI;
        if (num3 == null) {
            num3 = this.LJI;
        }
        Integer num4 = c1cmk.LJII;
        if (num4 == null) {
            num4 = this.LJII;
        }
        return LIZIZ(f, f2, f3, f4, num, num2, num3, num4);
    }

    public C1CMK(Float f, Float f2, Float f3, Float f4, Integer num, Integer num2, Integer num3, Integer num4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = num;
        this.LJFF = num2;
        this.LJI = num3;
        this.LJII = num4;
    }
}
