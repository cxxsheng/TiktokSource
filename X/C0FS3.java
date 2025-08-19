package X;

import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;

/* renamed from: X.0FS3, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0FS3 implements InterfaceC396620Fa5 {
    public CheckMsgInfo LIZ;

    @Override // X.InterfaceC396620Fa5
    public boolean LIZ(List<? extends IMUser> list) {
        return false;
    }

    @Override // X.InterfaceC396620Fa5
    public final CheckMsgInfo LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC396620Fa5
    public final void LIZJ(CheckMsgInfo checkMsgInfo) {
        this.LIZ = checkMsgInfo;
    }
}
