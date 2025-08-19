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

/* renamed from: X.1CMO, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CMO implements InterfaceC840120Wql<C1CMO> {
    public static final C1CMP LJFF = new AbsTokenHolder<C1CMO>() { // from class: X.1CMP
        @Override // com.bytedance.dux.token.AbsTokenHolder
        public final DuxComponent LIZIZ() {
            return C1CMO.LJI;
        }

        @Override // com.bytedance.dux.token.AbsTokenHolder
        public final Map<FontModeToken, C1CMO> LIZJ() {
            return C1CMO.LJII;
        }
    };
    public static final DuxComponent LJI = DuxComponent.ACTION_SHEET;
    public static final Map<FontModeToken, C1CMO> LJII;

    @SerializedName("extension_title_font_size")
    public final Float LIZ;

    @SerializedName("extension_desc_font_size")
    public final Float LIZIZ;

    @SerializedName("item_title_font_size")
    public final Float LIZJ;

    @SerializedName("item_desc_font_size")
    public final Float LIZLLL;

    @SerializedName("icon_size")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1CMO)) {
            return false;
        }
        C1CMO c1cmo = (C1CMO) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c1cmo.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c1cmo.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c1cmo.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c1cmo.LIZLLL) && Intrinsics.areEqual(this.LJ, c1cmo.LJ);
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
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionSheetToken(extTitleFontSize=");
        sb.append(this.LIZ);
        sb.append(", extDescFontSize=");
        sb.append(this.LIZIZ);
        sb.append(", itemTitleFontSize=");
        sb.append(this.LIZJ);
        sb.append(", itemDescFontSize=");
        sb.append(this.LIZLLL);
        sb.append(", iconSize=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZJ() {
        return this.LIZIZ;
    }

    public final Float LIZLLL() {
        return this.LIZ;
    }

    public final Float LJ() {
        return this.LIZLLL;
    }

    public final Float LJFF() {
        return this.LIZJ;
    }

    public C1CMO() {
        this(null, null, null, null, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1CMP] */
    static {
        C1CMO c1cmo = new C1CMO(null, null, null, null, 32);
        FontModeToken fontModeToken = FontModeToken.NORMAL;
        Float fValueOf = Float.valueOf(15.0f);
        Float fValueOf2 = Float.valueOf(13.0f);
        Float fValueOf3 = Float.valueOf(17.0f);
        FontModeToken fontModeToken2 = FontModeToken.LARGE;
        Float fValueOf4 = Float.valueOf(18.0f);
        Float fValueOf5 = Float.valueOf(16.0f);
        LJII = MapsKt__MapsKt.mapOf(TuplesKt.to(fontModeToken, LIZIZ(c1cmo, fValueOf, fValueOf2, fValueOf3, fValueOf2)), TuplesKt.to(FontModeToken.MIDDLE, LIZIZ(c1cmo, fValueOf3, fValueOf, Float.valueOf(19.0f), fValueOf)), TuplesKt.to(fontModeToken2, LIZIZ(c1cmo, fValueOf4, fValueOf5, Float.valueOf(20.0f), fValueOf5)));
    }

    @Override // X.InterfaceC840120Wql
    public final Object LIZ(InterfaceC840120Wql interfaceC840120Wql) {
        C1CMO c1cmo = (C1CMO) interfaceC840120Wql;
        if (c1cmo == null) {
            return this;
        }
        Float f = c1cmo.LIZ;
        if (f == null) {
            f = this.LIZ;
        }
        Float f2 = c1cmo.LIZIZ;
        if (f2 == null) {
            f2 = this.LIZIZ;
        }
        Float f3 = c1cmo.LIZJ;
        if (f3 == null) {
            f3 = this.LIZJ;
        }
        Float f4 = c1cmo.LIZLLL;
        if (f4 == null) {
            f4 = this.LIZLLL;
        }
        Integer num = c1cmo.LJ;
        if (num == null) {
            num = this.LJ;
        }
        return new C1CMO(f, f2, f3, f4, num);
    }

    public C1CMO(Float f, Float f2, Float f3, Float f4, Integer num) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = num;
    }

    public static C1CMO LIZIZ(C1CMO c1cmo, Float f, Float f2, Float f3, Float f4) {
        return new C1CMO(f, f2, f3, f4, c1cmo.LJ);
    }
}
