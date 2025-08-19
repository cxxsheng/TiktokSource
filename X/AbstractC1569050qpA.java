package X;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Deprecated;

@Deprecated(message = "loki后续用xBridge方式注册")
/* renamed from: X.0qpA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1569050qpA implements InterfaceC1519340pWz {
    public C1567810qnA LIZ;

    @Override // X.InterfaceC1519340pWz
    public void destroy() {
    }

    public final Aweme LIZJ() {
        C1567810qnA c1567810qnA = this.LIZ;
        if (c1567810qnA != null) {
            return c1567810qnA.LIZIZ();
        }
        return null;
    }

    public final Context LIZLLL() {
        C1567810qnA c1567810qnA = this.LIZ;
        if (c1567810qnA != null) {
            return c1567810qnA.LIZJ();
        }
        return null;
    }

    @Override // X.InterfaceC1519340pWz
    public void LIZ(Object obj) {
        if (obj instanceof C1567810qnA) {
            this.LIZ = (C1567810qnA) obj;
            return;
        }
        if (!(obj instanceof C1569060qpB)) {
            return;
        }
        C1567810qnA c1567810qnA = new C1567810qnA();
        C1569060qpB c1569060qpB = (C1569060qpB) obj;
        c1567810qnA.LIZ = c1569060qpB.LIZIZ;
        c1567810qnA.LIZLLL = c1569060qpB.LIZJ;
        c1567810qnA.LIZJ = c1569060qpB.LIZLLL;
        c1567810qnA.LJFF = c1569060qpB.LJ;
        c1567810qnA.LJI = c1569060qpB.LJFF;
        c1567810qnA.LIZIZ = c1569060qpB.LJI;
        this.LIZ = c1567810qnA;
    }
}
