package X;

import android.content.Context;
import com.bytedance.common.support.PushCommonSupport;

/* renamed from: X.0Hdk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449850Hdk implements InterfaceC449570HdI {
    public static volatile C449850Hdk LJI;
    public final Context LIZ = C0HAY.LIZ;
    public C449790Hde LIZIZ;
    public C449800Hdf LIZJ;
    public C449770Hdc LIZLLL;
    public C449560HdH LJ;
    public C449740HdZ LJFF;

    public static InterfaceC449570HdI LIZLLL() {
        if (LJI == null) {
            synchronized (PushCommonSupport.class) {
                if (LJI == null) {
                    LJI = new C449850Hdk();
                }
            }
        }
        return LJI;
    }

    public final InterfaceC449750Hda LIZ() {
        if (this.LJFF == null) {
            synchronized (this) {
                if (this.LJFF == null) {
                    this.LJFF = new C449740HdZ(this.LIZ);
                }
            }
        }
        return this.LJFF;
    }

    public final InterfaceC449890Hdo LIZIZ() {
        if (this.LIZJ == null) {
            synchronized (this) {
                if (this.LIZJ == null) {
                    this.LIZJ = new C449800Hdf(this.LIZ);
                }
            }
        }
        return this.LIZJ;
    }

    public final InterfaceC449580HdJ LIZJ() {
        if (this.LIZLLL == null) {
            synchronized (this) {
                if (this.LIZLLL == null) {
                    this.LIZLLL = new C449770Hdc(this.LIZ);
                }
            }
        }
        return this.LIZLLL;
    }
}
