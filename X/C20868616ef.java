package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.multianchor.scope.MultiLinkAnchorControlScope;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20868616ef implements C07VH {
    public final MultiLinkAnchorControlScope a;
    public final IRoom b;
    public final InterfaceC20941316qO c;
    public final C20868516ee d;

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC20941316qO interfaceC20941316qO = this.c;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LJIJ(this.d);
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        InterfaceC20941316qO interfaceC20941316qO = this.c;
        if (interfaceC20941316qO != null) {
            interfaceC20941316qO.LJII(this.d);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.16ee] */
    public C20868616ef(MultiLinkAnchorControlScope scope) {
        IRoom iRoomK6;
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            iRoomK6 = interfaceC1642330sjM.k6();
        } else {
            iRoomK6 = null;
        }
        this.b = iRoomK6;
        this.c = scope.getLinkUserCenter();
        this.d = new C20868316ec() { // from class: X.16ee
            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LIZJ(int i, List<? extends IAnchorLinkUser> list) {
                Intrinsics.checkNotNullParameter(list, "list");
            }

            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LIZIZ(int i, List<? extends IBaseUser> list) {
                if (i != 7) {
                    return;
                }
                this.a.LIZ(list);
            }

            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LIZLLL(int i, List list) {
                String strLIZ;
                IBaseUser owner;
                if (i != 7) {
                    return;
                }
                if (list != null) {
                    C20868616ef c20868616ef = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onWaitingListChanged list = ");
                    CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
                    sb.append(copyOnWriteArrayList.size());
                    String strLIZ2 = null;
                    C21223317um.LIZJ(4, "MultiLinkAnchorToolbarService", StringBuilderCache.release(sb), null);
                    if (copyOnWriteArrayList.size() == 1) {
                        IBaseUser user = ((IPkLinkUserInfo) copyOnWriteArrayList.get(0)).getUser();
                        if (user != null) {
                            strLIZ = C1639270seQ.LIZ(user);
                        } else {
                            strLIZ = null;
                        }
                        IRoom iRoom = c20868616ef.b;
                        if (iRoom != null && (owner = iRoom.getOwner()) != null) {
                            strLIZ2 = C1639270seQ.LIZ(owner);
                        }
                        if (Intrinsics.areEqual(strLIZ, strLIZ2)) {
                            c20868616ef.LIZ(new ArrayList());
                            return;
                        }
                    }
                }
                this.a.LIZ(list);
            }
        };
    }

    public final void LIZ(List list) {
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL;
        if (C20901916k2.LJIILIIL() != null) {
            if (C20982016wx.LIZJ() || (C20864816e3.LIZ() && C20982016wx.LIZIZ())) {
                InterfaceC20912116lg interfaceC20912116lgLJJJJ = C20901916k2.LJJJJ();
                if ((interfaceC20912116lgLJJJJ == null || interfaceC20912116lgLJJJJ.Ov0().LIZIZ()) && (interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL()) != null) {
                    interfaceC20887716hkLJIILIIL.onMultiAnchorStateChange(2);
                    return;
                }
                return;
            }
            if (!Lists.isEmpty(list)) {
                InterfaceC20887716hk interfaceC20887716hkLJIILIIL2 = C20901916k2.LJIILIIL();
                if (interfaceC20887716hkLJIILIIL2 == null) {
                    return;
                }
                interfaceC20887716hkLJIILIIL2.onMultiAnchorStateChange(1);
                return;
            }
            InterfaceC20887716hk interfaceC20887716hkLJIILIIL3 = C20901916k2.LJIILIIL();
            if (interfaceC20887716hkLJIILIIL3 == null) {
                return;
            }
            interfaceC20887716hkLJIILIIL3.onMultiAnchorStateChange(0);
        }
    }
}
