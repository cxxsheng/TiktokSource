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

/* renamed from: X.1CMM, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CMM implements InterfaceC840120Wql<C1CMM> {
    public static final C1CMN LJFF = new AbsTokenHolder<C1CMM>() { // from class: X.1CMN
        @Override // com.bytedance.dux.token.AbsTokenHolder
        public final DuxComponent LIZIZ() {
            return C1CMM.LJI;
        }

        @Override // com.bytedance.dux.token.AbsTokenHolder
        public final Map<FontModeToken, C1CMM> LIZJ() {
            return C1CMM.LJII;
        }
    };
    public static final DuxComponent LJI = DuxComponent.TOAST;
    public static final Map<FontModeToken, C1CMM> LJII;

    @SerializedName("font_size")
    public final Float LIZ;

    @SerializedName("state_icon_size")
    public final Float LIZIZ;

    @SerializedName("maxWidth")
    public final Integer LIZJ;

    @SerializedName("dual_color_ball_size")
    public final Float LIZLLL;

    @SerializedName("close_icon_size")
    public final Float LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1CMM)) {
            return false;
        }
        C1CMM c1cmm = (C1CMM) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c1cmm.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c1cmm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1cmm.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c1cmm.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c1cmm.LJ);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Float f3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.LJ;
        return iHashCode4 + (f4 != null ? f4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToastToken(fontSize=");
        sb.append(this.LIZ);
        sb.append(", stateIconSize=");
        sb.append(this.LIZIZ);
        sb.append(", maxWidth=");
        sb.append(this.LIZJ);
        sb.append(", dualColorBallSize=");
        sb.append(this.LIZLLL);
        sb.append(", closeIconSize=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZJ() {
        return this.LJ;
    }

    public final Float LIZLLL() {
        return this.LIZLLL;
    }

    public final Float LJ() {
        return this.LIZ;
    }

    public final Float LJFF() {
        return this.LIZIZ;
    }

    public C1CMM() {
        this(null, null, null, null, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1CMN] */
    static {
        C1CMM c1cmm = new C1CMM(null, Float.valueOf(28.0f), 280, Float.valueOf(32.0f), null);
        FontModeToken fontModeToken = FontModeToken.NORMAL;
        Float fValueOf = Float.valueOf(14.0f);
        FontModeToken fontModeToken2 = FontModeToken.MIDDLE;
        Float fValueOf2 = Float.valueOf(16.0f);
        LJII = MapsKt__MapsKt.mapOf(TuplesKt.to(fontModeToken, LIZIZ(c1cmm, fValueOf, Float.valueOf(12.0f))), TuplesKt.to(fontModeToken2, LIZIZ(c1cmm, fValueOf2, fValueOf)), TuplesKt.to(FontModeToken.LARGE, LIZIZ(c1cmm, Float.valueOf(18.0f), fValueOf2)));
    }

    @Override // X.InterfaceC840120Wql
    public final Object LIZ(InterfaceC840120Wql interfaceC840120Wql) {
        C1CMM c1cmm = (C1CMM) interfaceC840120Wql;
        if (c1cmm == null) {
            return this;
        }
        Float f = c1cmm.LIZ;
        if (f == null) {
            f = this.LIZ;
        }
        Float f2 = c1cmm.LIZIZ;
        if (f2 == null) {
            f2 = this.LIZIZ;
        }
        Integer num = c1cmm.LIZJ;
        if (num == null) {
            num = this.LIZJ;
        }
        Float f3 = c1cmm.LIZLLL;
        if (f3 == null) {
            f3 = this.LIZLLL;
        }
        Float f4 = c1cmm.LJ;
        if (f4 == null) {
            f4 = this.LJ;
        }
        return new C1CMM(f, f2, num, f3, f4);
    }

    public static C1CMM LIZIZ(C1CMM c1cmm, Float f, Float f2) {
        return new C1CMM(f, c1cmm.LIZIZ, c1cmm.LIZJ, c1cmm.LIZLLL, f2);
    }

    public C1CMM(Float f, Float f2, Integer num, Float f3, Float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = num;
        this.LIZLLL = f3;
        this.LJ = f4;
    }
}
