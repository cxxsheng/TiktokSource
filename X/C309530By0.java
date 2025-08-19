package X;

import android.text.TextUtils;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0By0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309530By0 extends C310000Byl {
    public final IRoom a;
    public final ILinkUserInfoCenter<ILinkPlayerInfoBridge> b;
    public final InterfaceC309540By1 c;
    public final List<AbstractC309520Bxz> d = new ArrayList();

    @Override // X.C310000Byl, X.C0CAI
    public final void LJIIJ(List<ILinkPlayerInfoBridge> list) {
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            AbstractC309520Bxz abstractC309520Bxz = (AbstractC309520Bxz) it.next();
            ILinkPlayerInfoBridge iLinkPlayerInfoBridgeZ = this.b.z(String.valueOf(abstractC309520Bxz.LJFF()), abstractC309520Bxz.LIZJ());
            if (iLinkPlayerInfoBridgeZ != null) {
                abstractC309520Bxz.LJIIIIZZ(iLinkPlayerInfoBridgeZ);
            }
        }
    }

    public final AbstractC309520Bxz LIZ(String str, String str2) {
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            AbstractC309520Bxz abstractC309520Bxz = (AbstractC309520Bxz) it.next();
            if ((TextUtils.isEmpty(str) && Objects.equals(abstractC309520Bxz.LJFF(), str)) || (!TextUtils.isEmpty(str2) && TextUtils.equals(abstractC309520Bxz.LIZJ(), str2))) {
                return abstractC309520Bxz;
            }
        }
        return null;
    }

    @Override // X.C310000Byl, X.C0CAI
    public final void LJIIIIZZ(String str, String str2) {
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            AbstractC309520Bxz abstractC309520Bxz = (AbstractC309520Bxz) it.next();
            if ((!TextUtils.isEmpty(str) && Objects.equals(abstractC309520Bxz.LJFF(), str)) || (!TextUtils.isEmpty(str2) && TextUtils.equals(abstractC309520Bxz.LIZJ(), str2))) {
                ((ArrayList) this.d).remove(abstractC309520Bxz);
                return;
            }
        }
    }

    @Override // X.C310000Byl, X.C0CAI
    public final void LJIIJJI(String str, String str2, boolean z) {
        AbstractC309520Bxz abstractC309520BxzLIZ = LIZ(str, str2);
        if (abstractC309520BxzLIZ != null) {
            abstractC309520BxzLIZ.LJIIIZ(!z ? 1 : 0);
        }
    }

    @Override // X.C310000Byl, X.C0CAI
    public final void LJIIZILJ(List<ILinkPlayerInfoBridge> list, long j, IWaitingListUser iWaitingListUser) {
        InterfaceC309540By1 interfaceC309540By1 = this.c;
        ((CopyOnWriteArrayList) list).size();
        ((C309570By4) interfaceC309540By1).LJJIIJ();
    }

    public C309530By0(IRoom iRoom, LinkUserInfoCenterV2 linkUserInfoCenterV2, InterfaceC309540By1 interfaceC309540By1) {
        this.a = iRoom;
        this.b = linkUserInfoCenterV2;
        this.c = interfaceC309540By1;
    }

    @Override // X.C310000Byl, X.C0CAI
    public final void LJIILL(String str, long j, String str2, ILinkMicQuickInteract iLinkMicQuickInteract) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            AbstractC309520Bxz abstractC309520Bxz = (AbstractC309520Bxz) it.next();
            if (Objects.equals(abstractC309520Bxz.LJFF(), str)) {
                abstractC309520Bxz.LJIIJ(j, str2);
                return;
            }
        }
    }
}
