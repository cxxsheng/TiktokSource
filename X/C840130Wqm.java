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

/* renamed from: X.0Wqm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840130Wqm implements InterfaceC840120Wql<C840130Wqm> {
    public static final C840140Wqn LJFF = new AbsTokenHolder<C840130Wqm>() { // from class: X.0Wqn
        @Override // com.bytedance.dux.token.AbsTokenHolder
        public final DuxComponent LIZIZ() {
            return C840130Wqm.LJI;
        }

        @Override // com.bytedance.dux.token.AbsTokenHolder
        public final Map<FontModeToken, C840130Wqm> LIZJ() {
            return C840130Wqm.LJII;
        }
    };
    public static final DuxComponent LJI = DuxComponent.TITLE_BAR;
    public static final Map<FontModeToken, C840130Wqm> LJII;

    @SerializedName("title_font_size")
    public final Float LIZ;

    @SerializedName("subtitle_font_size")
    public final Float LIZIZ;

    @SerializedName("drop_down_icon_size")
    public final Integer LIZJ;

    @SerializedName("icon_button_size")
    public final Integer LIZLLL;

    @SerializedName("text_button_font_size")
    public final Float LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C840130Wqm)) {
            return false;
        }
        C840130Wqm c840130Wqm = (C840130Wqm) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c840130Wqm.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c840130Wqm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c840130Wqm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c840130Wqm.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c840130Wqm.LJ);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f3 = this.LJ;
        return iHashCode4 + (f3 != null ? f3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleBarToken(titleFontSize=");
        sb.append(this.LIZ);
        sb.append(", subtitleFontSize=");
        sb.append(this.LIZIZ);
        sb.append(", dropDownIconSize=");
        sb.append(this.LIZJ);
        sb.append(", iconButtonSize=");
        sb.append(this.LIZLLL);
        sb.append(", textButtonFontSize=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final Float LIZJ() {
        return this.LJ;
    }

    public final Float LIZLLL() {
        return this.LIZ;
    }

    public C840130Wqm() {
        this(null, null, null, null, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Wqn] */
    static {
        new C840130Wqm(null, null, null, null, null);
        FontModeToken fontModeToken = FontModeToken.NORMAL;
        Float fValueOf = Float.valueOf(17.0f);
        LJII = MapsKt__MapsKt.mapOf(TuplesKt.to(fontModeToken, new C840130Wqm(fValueOf, Float.valueOf(10.0f), 12, 24, Float.valueOf(15.0f))), TuplesKt.to(FontModeToken.MIDDLE, new C840130Wqm(Float.valueOf(19.0f), Float.valueOf(12.0f), 14, 26, fValueOf)), TuplesKt.to(FontModeToken.LARGE, new C840130Wqm(Float.valueOf(20.0f), Float.valueOf(13.0f), 16, 28, Float.valueOf(18.0f))));
    }

    @Override // X.InterfaceC840120Wql
    public final Object LIZ(InterfaceC840120Wql interfaceC840120Wql) {
        C840130Wqm c840130Wqm = (C840130Wqm) interfaceC840120Wql;
        if (c840130Wqm == null) {
            return this;
        }
        Float f = c840130Wqm.LIZ;
        if (f == null) {
            f = this.LIZ;
        }
        Float f2 = c840130Wqm.LIZIZ;
        if (f2 == null) {
            f2 = this.LIZIZ;
        }
        Integer num = c840130Wqm.LIZJ;
        if (num == null) {
            num = this.LIZJ;
        }
        Integer num2 = c840130Wqm.LIZLLL;
        if (num2 == null) {
            num2 = this.LIZLLL;
        }
        Float f3 = c840130Wqm.LJ;
        if (f3 == null) {
            f3 = this.LJ;
        }
        return new C840130Wqm(f, f2, num, num2, f3);
    }

    public C840130Wqm(Float f, Float f2, Integer num, Integer num2, Float f3) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = f3;
    }
}
