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

/* renamed from: X.0Wqj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840100Wqj implements InterfaceC840120Wql<C840100Wqj> {
    public static final C840110Wqk LJFF = new AbsTokenHolder<C840100Wqj>() { // from class: X.0Wqk
        @Override // com.bytedance.dux.token.AbsTokenHolder
        public final DuxComponent LIZIZ() {
            return C840100Wqj.LJI;
        }

        @Override // com.bytedance.dux.token.AbsTokenHolder
        public final Map<FontModeToken, C840100Wqj> LIZJ() {
            return C840100Wqj.LJII;
        }
    };
    public static final DuxComponent LJI = DuxComponent.BADGE;
    public static final Map<FontModeToken, C840100Wqj> LJII;

    @SerializedName("dot_size")
    public final Integer LIZ;

    @SerializedName("number_size")
    public final Integer LIZIZ;

    @SerializedName("text_size")
    public final Integer LIZJ;

    @SerializedName("number_font_size")
    public final Float LIZLLL;

    @SerializedName("text_font_size")
    public final Float LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C840100Wqj)) {
            return false;
        }
        C840100Wqj c840100Wqj = (C840100Wqj) obj;
        return Intrinsics.areEqual(this.LIZ, c840100Wqj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c840100Wqj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c840100Wqj.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c840100Wqj.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c840100Wqj.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Float f = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LJ;
        return iHashCode4 + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BadgeToken(dotSize=");
        sb.append(this.LIZ);
        sb.append(", numberSize=");
        sb.append(this.LIZIZ);
        sb.append(", textSize=");
        sb.append(this.LIZJ);
        sb.append(", numberFontSize=");
        sb.append(this.LIZLLL);
        sb.append(", textFontSize=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Float LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    public final Float LJ() {
        return this.LJ;
    }

    public C840100Wqj() {
        this(null, null, null, null, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Wqk] */
    static {
        new C840100Wqj(null, null, null, null, null);
        LJII = MapsKt__MapsKt.mapOf(TuplesKt.to(FontModeToken.NORMAL, new C840100Wqj(8, 16, 16, Float.valueOf(10.0f), Float.valueOf(9.0f))), TuplesKt.to(FontModeToken.MIDDLE, new C840100Wqj(9, 18, 18, Float.valueOf(12.0f), Float.valueOf(11.0f))), TuplesKt.to(FontModeToken.LARGE, new C840100Wqj(10, 20, 20, Float.valueOf(14.0f), Float.valueOf(13.0f))));
    }

    @Override // X.InterfaceC840120Wql
    public final Object LIZ(InterfaceC840120Wql interfaceC840120Wql) {
        C840100Wqj c840100Wqj = (C840100Wqj) interfaceC840120Wql;
        if (c840100Wqj == null) {
            return this;
        }
        Integer num = c840100Wqj.LIZ;
        if (num == null) {
            num = this.LIZ;
        }
        Integer num2 = c840100Wqj.LIZIZ;
        if (num2 == null) {
            num2 = this.LIZIZ;
        }
        Integer num3 = c840100Wqj.LIZJ;
        if (num3 == null) {
            num3 = this.LIZJ;
        }
        Float f = c840100Wqj.LIZLLL;
        if (f == null) {
            f = this.LIZLLL;
        }
        Float f2 = c840100Wqj.LJ;
        if (f2 == null) {
            f2 = this.LJ;
        }
        return new C840100Wqj(num, num2, num3, f, f2);
    }

    public C840100Wqj(Integer num, Integer num2, Integer num3, Float f, Float f2) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = f;
        this.LJ = f2;
    }
}
