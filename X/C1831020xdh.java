package X;

import com.ss.android.ugc.aweme.im.business.chat.feature.publish.GroupMsgPublishHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.GroupValidateInfoResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0xdh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1831020xdh implements InterfaceC1831030xdi {
    public final /* synthetic */ C1831010xdg LIZ;
    public final /* synthetic */ Function1<Boolean, Unit> LIZIZ;

    @Override // X.InterfaceC1831030xdi
    public final void LIZ(GroupValidateInfoResponse groupValidateInfoResponse) {
        C1831010xdg c1831010xdg = this.LIZ;
        GroupMsgPublishHelper.LIZLLL(new C1830900xdV(c1831010xdg.LIZJ, c1831010xdg.LIZLLL, c1831010xdg.LJ, c1831010xdg.LJFF, groupValidateInfoResponse, this.LIZIZ));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1831020xdh(C1831010xdg c1831010xdg, Function1<? super Boolean, Unit> function1) {
        this.LIZ = c1831010xdg;
        this.LIZIZ = function1;
    }
}
