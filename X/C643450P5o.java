package X;

import com.bytedance.android.livesdk.revenue.service.livecore.IRegion;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P5o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C643450P5o implements IRegion, InterfaceC643480P5r {
    public final C641740OzZ a;

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion, X.InterfaceC406280Fpf
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public C641740OzZ LIZ() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public int LJIIJ() {
        return LIZ().LJIIL;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public boolean LJJJJIZL() {
        return LIZ().LJIIIZ;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public boolean LJJJLZIJ() {
        return LIZ().LJIIIIZZ;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public boolean LLILZLL() {
        return LIZ().LJIIJ;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public double getHeight() {
        return LIZ().LJI;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public double getWidth() {
        return LIZ().LJFF;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public double getX() {
        return LIZ().LIZLLL;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public double getY() {
        return LIZ().LJ;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public String getInteractId() {
        String str = LIZ().LIZIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public String getRoomId() {
        String str = LIZ().LJIJI;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC643480P5r
    public String getUserId() {
        String str = LIZ().LIZJ;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public IRegion.Type getMediaType() {
        int i = LIZ().LIZ;
        if (i != 1) {
            if (i != 2) {
                return IRegion.Type.UNKNOWN;
            }
            return IRegion.Type.AUDIO;
        }
        return IRegion.Type.VIDEO;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public IRegion.Status getStatus() {
        int i = LIZ().LJII;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return IRegion.Status.UNKNOWN;
                }
                return IRegion.Status.GAMEFULL;
            }
            return IRegion.Status.BACKGROUND;
        }
        return IRegion.Status.FOREGROUND;
    }

    public String toString() {
        return "MainRegion(real=" + LIZ() + ", userId=" + getUserId() + ", isTalking=" + LJJJLZIJ() + ", muteAudio=" + LLILZLL() + ", y=" + getY() + ", x=" + getX() + ", height=" + getHeight() + ", width=" + getWidth() + ", interactId='" + getInteractId() + "', status=" + getStatus() + ", mediaType=" + getMediaType() + ')';
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public IRegion LJJLI(boolean z) {
        LIZ().LJIIIZ = z;
        return this;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public IRegion LJJZ(int i) {
        LIZ().LJIIL = i;
        return this;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public void LLJZ(boolean z) {
        LIZ().LJIIJ = z;
    }

    public C643450P5o(C641740OzZ real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public void setInteractId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ().LIZIZ = value;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public void setRoomId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ().LJIJI = value;
    }

    @Override // X.InterfaceC643480P5r
    public void setUserId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LIZ().LIZJ = value;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public void LJJIJIIJIL(IRegion.Type value) {
        Intrinsics.checkNotNullParameter(value, "value");
        int i = C643460P5p.LIZIZ[value.ordinal()];
        if (i != 1) {
            if (i == 2) {
                LIZ().LIZ = 1;
                return;
            }
            return;
        }
        LIZ().LIZ = 2;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public void LLIZLLLIL(IRegion.Status value) {
        Intrinsics.checkNotNullParameter(value, "value");
        int i = C643460P5p.LIZ[value.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LIZ().LJII = 2;
                    return;
                }
                return;
            }
            LIZ().LJII = 1;
            return;
        }
        LIZ().LJII = 0;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public IRegion LJLIIL(double d, double d2) {
        C641740OzZ c641740OzZLIZ = LIZ();
        c641740OzZLIZ.LJFF = d;
        c641740OzZLIZ.LJI = d2;
        return this;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public IRegion LLLI(double d, double d2) {
        C641740OzZ c641740OzZLIZ = LIZ();
        c641740OzZLIZ.LIZLLL = d;
        c641740OzZLIZ.LJ = d2;
        return this;
    }

    @Override // X.InterfaceC643480P5r
    public InterfaceC643480P5r LJJLIIIJ(int i, int i2, int i3) {
        LIZ().LIZIZ(i, i2, i3);
        return this;
    }

    @Override // com.bytedance.android.livesdk.revenue.service.livecore.IRegion
    public void LLLFZ(double d, double d2, double d3, double d4) {
        C641730OzY c641730OzY = LIZ().LJIJJLI;
        c641730OzY.LIZ = d;
        c641730OzY.LIZIZ = d2;
        c641730OzY.LIZJ = d3;
        c641730OzY.LIZLLL = d4;
    }
}
