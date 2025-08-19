package X;

import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import java.util.List;

/* renamed from: X.0rjh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1604100rjh implements InterfaceC1604430rkE {
    public final List<InterfaceC1604230rju> LIZ;
    public final InterfaceC1593240rSB LIZIZ;
    public final int LIZJ;

    public final boolean LIZ(BaseEnterUserMessage baseEnterUserMessage) {
        if (this.LIZJ < this.LIZ.size()) {
            int i = this.LIZJ;
            List<InterfaceC1604230rju> list = this.LIZ;
            return list.get(i).LIZ(new C1604100rjh(i + 1, list, this.LIZIZ), baseEnterUserMessage);
        }
        return false;
    }

    public C1604100rjh(int i, List<InterfaceC1604230rju> list, InterfaceC1593240rSB interfaceC1593240rSB) {
        this.LIZJ = i;
        this.LIZ = list;
        this.LIZIZ = interfaceC1593240rSB;
    }
}
