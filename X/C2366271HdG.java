package X;

import com.bytedance.lottie.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1HdG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366271HdG implements InterfaceC2366391HdS, InterfaceC2366281HdH {
    public final List<InterfaceC2366281HdH> LIZ = new ArrayList();
    public final ShapeTrimPath.Type LIZIZ;
    public final C2366831HeA LIZJ;
    public final C2366831HeA LIZLLL;
    public final C2366831HeA LJ;

    @Override // X.InterfaceC2366391HdS
    public final void setContents(List<InterfaceC2366391HdS> list, List<InterfaceC2366391HdS> list2) {
    }

    @Override // X.InterfaceC2366281HdH
    public final void onValueChanged() {
        for (int i = 0; i < ((ArrayList) this.LIZ).size(); i++) {
            ((InterfaceC2366281HdH) ((ArrayList) this.LIZ).get(i)).onValueChanged();
        }
    }

    public final void LIZ(InterfaceC2366281HdH interfaceC2366281HdH) {
        ((ArrayList) this.LIZ).add(interfaceC2366281HdH);
    }

    public C2366271HdG(AbstractC2366631Hdq abstractC2366631Hdq, ShapeTrimPath shapeTrimPath) {
        shapeTrimPath.getClass();
        this.LIZIZ = shapeTrimPath.LIZ;
        AbstractC2367101Heb<Float, Float> abstractC2367101HebLIZ = shapeTrimPath.LIZIZ.LIZ();
        this.LIZJ = (C2366831HeA) abstractC2367101HebLIZ;
        AbstractC2367101Heb<Float, Float> abstractC2367101HebLIZ2 = shapeTrimPath.LIZJ.LIZ();
        this.LIZLLL = (C2366831HeA) abstractC2367101HebLIZ2;
        AbstractC2367101Heb<Float, Float> abstractC2367101HebLIZ3 = shapeTrimPath.LIZLLL.LIZ();
        this.LJ = (C2366831HeA) abstractC2367101HebLIZ3;
        abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ);
        abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ2);
        abstractC2366631Hdq.LIZJ(abstractC2367101HebLIZ3);
        abstractC2367101HebLIZ.LIZ(this);
        abstractC2367101HebLIZ2.LIZ(this);
        abstractC2367101HebLIZ3.LIZ(this);
    }
}
