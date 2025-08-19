package X;

import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.token.AbsTokenHolder;
import com.bytedance.dux.token.ButtonShape;
import com.bytedance.dux.token.ButtonSize;
import com.bytedance.dux.token.FontModeToken;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CMF, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CMF implements InterfaceC840120Wql<C1CMF> {
    public static final C1CMH LJFF = new AbsTokenHolder<C1CMF>() { // from class: X.1CMH
        @Override // com.bytedance.dux.token.AbsTokenHolder
        public final DuxComponent LIZIZ() {
            return C1CMF.LJI;
        }

        @Override // com.bytedance.dux.token.AbsTokenHolder
        public final Map<FontModeToken, C1CMF> LIZJ() {
            return C1CMF.LJII;
        }
    };
    public static final DuxComponent LJI = DuxComponent.BUTTON;
    public static final Map<FontModeToken, C1CMF> LJII;

    @SerializedName("rectangle_config")
    public final C1CME LIZ;

    @SerializedName("floating_config")
    public final C1CME LIZIZ;

    @SerializedName("capsule_config")
    public final C1CME LIZJ;

    @SerializedName("text_config")
    public final C1CME LIZLLL;

    @SerializedName("large_icon_size")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1CMF)) {
            return false;
        }
        C1CMF c1cmf = (C1CMF) obj;
        return Intrinsics.areEqual(this.LIZ, c1cmf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1cmf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1cmf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1cmf.LIZLLL) && Intrinsics.areEqual(this.LJ, c1cmf.LJ);
    }

    public final int hashCode() {
        C1CME c1cme = this.LIZ;
        int iHashCode = (c1cme == null ? 0 : c1cme.hashCode()) * 31;
        C1CME c1cme2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1cme2 == null ? 0 : c1cme2.hashCode())) * 31;
        C1CME c1cme3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1cme3 == null ? 0 : c1cme3.hashCode())) * 31;
        C1CME c1cme4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1cme4 == null ? 0 : c1cme4.hashCode())) * 31;
        Integer num = this.LJ;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ButtonToken(rectangleConfig=");
        sb.append(this.LIZ);
        sb.append(", floatingConfig=");
        sb.append(this.LIZIZ);
        sb.append(", capsuleConfig=");
        sb.append(this.LIZJ);
        sb.append(", textConfig=");
        sb.append(this.LIZLLL);
        sb.append(", largeIconSize=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public C1CMF() {
        this(null, null, null, null, null);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1CMH] */
    static {
        FontModeToken fontModeToken = FontModeToken.NORMAL;
        Float fValueOf = Float.valueOf(15.0f);
        C1CMD c1cmd = new C1CMD(fValueOf, 16, 44);
        C1CMD c1cmd2 = new C1CMD(fValueOf, 16, 36);
        Float fValueOf2 = Float.valueOf(13.0f);
        C1CMD c1cmd3 = new C1CMD(fValueOf2, 12, 28);
        Float fValueOf3 = Float.valueOf(12.0f);
        C1CME c1cme = new C1CME(c1cmd, c1cmd2, c1cmd3, new C1CMD(fValueOf3, 12, 24));
        C1CME c1cme2 = new C1CME(new C1CMD(fValueOf, 16, 48), new C1CMD(fValueOf2, 12, 32), null, null);
        C1CME c1cme3 = new C1CME(null, null, null, new C1CMD(fValueOf3, 12, 24));
        C1CMD c1cmd4 = new C1CMD(fValueOf, null, null);
        Float fValueOf4 = Float.valueOf(14.0f);
        FontModeToken fontModeToken2 = FontModeToken.MIDDLE;
        Float fValueOf5 = Float.valueOf(17.0f);
        C1CME c1cme4 = new C1CME(new C1CMD(fValueOf5, 18, 44), new C1CMD(fValueOf5, 18, 39), new C1CMD(fValueOf, 14, 31), new C1CMD(fValueOf4, 14, 27));
        C1CME c1cme5 = new C1CME(new C1CMD(fValueOf5, 18, 48), new C1CMD(fValueOf, 14, 35), null, null);
        C1CME c1cme6 = new C1CME(null, null, null, new C1CMD(fValueOf4, 14, 27));
        C1CMD c1cmd5 = new C1CMD(fValueOf5, null, null);
        Float fValueOf6 = Float.valueOf(16.0f);
        FontModeToken fontModeToken3 = FontModeToken.LARGE;
        Float fValueOf7 = Float.valueOf(19.0f);
        LJII = MapsKt__MapsKt.mapOf(TuplesKt.to(fontModeToken, new C1CMF(c1cme, c1cme2, c1cme3, new C1CME(c1cmd4, new C1CMD(fValueOf4, null, null), new C1CMD(fValueOf2, null, null), new C1CMD(fValueOf3, null, null)), 20)), TuplesKt.to(fontModeToken2, new C1CMF(c1cme4, c1cme5, c1cme6, new C1CME(c1cmd5, new C1CMD(fValueOf6, null, null), new C1CMD(fValueOf, null, null), new C1CMD(fValueOf4, null, null)), 22)), TuplesKt.to(fontModeToken3, new C1CMF(new C1CME(new C1CMD(fValueOf7, 20, 44), new C1CMD(fValueOf7, 20, 42), new C1CMD(fValueOf5, 16, 34), new C1CMD(fValueOf6, 16, 29)), new C1CME(new C1CMD(fValueOf7, 20, 48), new C1CMD(fValueOf5, 16, 38), null, null), new C1CME(null, null, null, new C1CMD(fValueOf6, 16, 29)), new C1CME(new C1CMD(fValueOf7, null, null), new C1CMD(Float.valueOf(18.0f), null, null), new C1CMD(fValueOf5, null, null), new C1CMD(fValueOf6, null, null)), 24)));
    }

    @Override // X.InterfaceC840120Wql
    public final Object LIZ(InterfaceC840120Wql interfaceC840120Wql) {
        C1CME c1cmeLIZ;
        C1CME c1cmeLIZ2;
        C1CME c1cmeLIZ3;
        C1CMF c1cmf = (C1CMF) interfaceC840120Wql;
        if (c1cmf == null) {
            return this;
        }
        C1CME c1cme = this.LIZ;
        C1CME c1cmeLIZ4 = null;
        if (c1cme != null) {
            c1cmeLIZ = c1cme.LIZ(c1cmf.LIZ);
        } else {
            c1cmeLIZ = null;
        }
        C1CME c1cme2 = this.LIZIZ;
        if (c1cme2 != null) {
            c1cmeLIZ2 = c1cme2.LIZ(c1cmf.LIZIZ);
        } else {
            c1cmeLIZ2 = null;
        }
        C1CME c1cme3 = this.LIZJ;
        if (c1cme3 != null) {
            c1cmeLIZ3 = c1cme3.LIZ(c1cmf.LIZJ);
        } else {
            c1cmeLIZ3 = null;
        }
        C1CME c1cme4 = this.LIZLLL;
        if (c1cme4 != null) {
            c1cmeLIZ4 = c1cme4.LIZ(c1cmf.LIZLLL);
        }
        Integer num = c1cmf.LJ;
        if (num == null) {
            num = this.LJ;
        }
        return new C1CMF(c1cmeLIZ, c1cmeLIZ2, c1cmeLIZ3, c1cmeLIZ4, num);
    }

    public final C1CMD LIZJ(int i, int i2) {
        ButtonShape buttonShape;
        C1CME c1cme;
        ButtonSize buttonSize;
        if (i < 0 || i2 < 0) {
            return null;
        }
        ButtonShape.Companion.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        buttonShape = ButtonShape.TEXT;
                    }
                    return null;
                }
                buttonShape = ButtonShape.CAPSULE;
            } else {
                buttonShape = ButtonShape.FLOATING;
            }
        } else {
            buttonShape = ButtonShape.RECTANGLE;
        }
        if (buttonShape != null) {
            int i3 = C1CMG.LIZ[buttonShape.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 == 4) {
                            c1cme = this.LIZLLL;
                        }
                    } else {
                        c1cme = this.LIZJ;
                    }
                } else {
                    c1cme = this.LIZIZ;
                }
            } else {
                c1cme = this.LIZ;
            }
            if (c1cme != null) {
                ButtonSize.Companion.getClass();
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                return null;
                            }
                            buttonSize = ButtonSize.TINY;
                        } else {
                            buttonSize = ButtonSize.SMALL;
                        }
                    } else {
                        buttonSize = ButtonSize.MIDDLE;
                    }
                } else {
                    buttonSize = ButtonSize.LARGE;
                }
                if (buttonSize == null) {
                    return null;
                }
                int i4 = C1CMG.LIZIZ[buttonSize.ordinal()];
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 != 3) {
                            if (i4 != 4) {
                                return null;
                            }
                            return c1cme.LJ();
                        }
                        return c1cme.LIZLLL();
                    }
                    return c1cme.LIZJ();
                }
                return c1cme.LIZIZ();
            }
        }
        return null;
    }

    public C1CMF(C1CME c1cme, C1CME c1cme2, C1CME c1cme3, C1CME c1cme4, Integer num) {
        this.LIZ = c1cme;
        this.LIZIZ = c1cme2;
        this.LIZJ = c1cme3;
        this.LIZLLL = c1cme4;
        this.LJ = num;
    }
}
