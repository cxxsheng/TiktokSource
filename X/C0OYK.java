package X;

import android.content.Context;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OYK, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0OYK implements InterfaceC2344221Gin {
    public final boolean LIZ;
    public InterfaceC625350OXy LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public abstract boolean LIZLLL(C0OTH c0oth);

    public boolean LJ() {
        return this instanceof C2346011Glg;
    }

    public abstract void LJFF(String str, boolean z);

    public C0OYK() {
        this(false);
    }

    public final Context LIZIZ() {
        InterfaceC625350OXy interfaceC625350OXy = this.LIZIZ;
        if (interfaceC625350OXy != null) {
            return interfaceC625350OXy.getContext();
        }
        return null;
    }

    public C0OYK(boolean z) {
        this.LIZ = z;
    }

    @Override // X.InterfaceC2344221Gin
    public final <T> boolean LIZ(InterfaceC2344291Giu<T> interfaceC2344291Giu) {
        C2335311GMs c2335311GMs;
        String str;
        T message = interfaceC2344291Giu.getMessage();
        if (message instanceof C0OTH) {
            C0OTH c0oth = (C0OTH) message;
            C0OV6 c0ov6LIZLLL = ControllerCenter.LIZLLL(this.LIZJ, this.LIZLLL);
            if ((!LJ() || !c0ov6LIZLLL.LJJI() || c0ov6LIZLLL.LJJJZ()) && ((this.LIZ || (c2335311GMs = c0oth.a) == null || (str = c2335311GMs.LJ) == null || str.length() == 0 || Intrinsics.areEqual(str, this.LIZJ)) && LIZLLL(c0oth))) {
                return true;
            }
        }
        return interfaceC2344291Giu.LIZ(interfaceC2344291Giu.getMessage());
    }

    public final <R> R LIZJ(Class<R> clazz, C0OTH c0oth) {
        C2335311GMs c2335311GMs;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        String str = null;
        if (this.LIZ) {
            InterfaceC625350OXy interfaceC625350OXy = this.LIZIZ;
            if (interfaceC625350OXy == null) {
                return null;
            }
            if (c0oth != null && (c2335311GMs = c0oth.a) != null) {
                str = c2335311GMs.LJ;
            }
            return (R) C625360OXz.LIZ(interfaceC625350OXy, clazz, str);
        }
        InterfaceC625350OXy interfaceC625350OXy2 = this.LIZIZ;
        if (interfaceC625350OXy2 == null) {
            return null;
        }
        return (R) C625360OXz.LIZ(interfaceC625350OXy2, clazz, null);
    }
}
