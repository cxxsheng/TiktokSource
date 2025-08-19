package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatusStyle;

/* renamed from: X.07Fd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1873007Fd {
    public static final C1873007Fd LIZLLL;
    public static final C1873007Fd LJ;
    public final int LIZ;
    public final String LIZIZ;
    public final IRoomAuthStatusStyle LIZJ;

    public C1873007Fd() {
        this(0, 7);
    }

    public final boolean LIZ() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (this.LIZ == 2) {
            return true;
        }
        return false;
    }

    static {
        int i = 6;
        LIZLLL = new C1873007Fd(0, i);
        LJ = new C1873007Fd(1, i);
    }

    public /* synthetic */ C1873007Fd(int i, int i2) {
        this((i2 & 1) != 0 ? 0 : i, null, null);
    }

    public C1873007Fd(int i, String str, IRoomAuthStatusStyle iRoomAuthStatusStyle) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = iRoomAuthStatusStyle;
    }
}
