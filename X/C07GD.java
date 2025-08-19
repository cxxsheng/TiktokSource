package X;

import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;

/* renamed from: X.07GD, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07GD extends C07GG {
    public final int a;
    public final RoomAuthStatus.Style b;

    @Override // X.C07GG
    public final C07GF LIZJ() {
        C07GF c07gf = C07GF.LIZIZ;
        return C07GF.LIZJ;
    }

    @Override // X.C07GG
    public final C1873007Fd LIZIZ() {
        int i = this.a;
        String str = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    RoomAuthStatus.Style style = this.b;
                    if (style != null) {
                        str = style.content;
                    }
                    return new C1873007Fd(0, str, style);
                }
                RoomAuthStatus.Style style2 = this.b;
                if (style2 != null && style2.unableStyle == 1) {
                    RoomAuthStatus.Style style3 = this.b;
                    return new C1873007Fd(3, style3.content, style3);
                }
                RoomAuthStatus.Style style4 = this.b;
                if (style4 != null) {
                    str = style4.content;
                }
                return new C1873007Fd(2, str, style4);
            }
            RoomAuthStatus.Style style5 = this.b;
            if (style5 != null) {
                str = style5.content;
            }
            return new C1873007Fd(1, str, style5);
        }
        RoomAuthStatus.Style style6 = this.b;
        if (style6 != null) {
            str = style6.content;
        }
        return new C1873007Fd(0, str, style6);
    }

    public C07GD(int i, RoomAuthStatus.Style style) {
        this.a = i;
        this.b = style;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C07GD(boolean z, RoomAuthStatus.Style style) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 2;
        }
        this(i, style);
    }
}
