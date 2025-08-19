package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.profile.tab.ProfileTabManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10So, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19291510So implements InterfaceC1326440kVr {
    public final C10TZ a;
    public C19291610Sp b;

    public final void LIZ() {
        C19291610Sp c19291610Sp = this.b;
        if (c19291610Sp != null) {
            ((ArrayList) c19291610Sp.LIZIZ).clear();
            TransmitHandler transmitHandler = c19291610Sp.LIZ;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            }
            c19291610Sp.LIZ = null;
            c19291610Sp.LIZJ = false;
        }
        this.b = null;
    }

    public AbstractC19291510So(C10TZ pandaZoo) {
        Intrinsics.checkNotNullParameter(pandaZoo, "pandaZoo");
        this.a = pandaZoo;
    }

    @Override // X.InterfaceC1326440kVr
    public final int C40(int i) {
        ProfileTabManager profileTabManagerLJIILJJIL = this.a.LJIILJJIL();
        if (profileTabManagerLJIILJJIL != null) {
            return profileTabManagerLJIILJJIL.LJIIJJI(i);
        }
        return 0;
    }

    public final <T extends C10TV> T LIZIZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) this.a.LIZLLL(clazz);
    }
}
