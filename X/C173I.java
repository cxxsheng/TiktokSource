package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.173I, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C173I {
    public final InterfaceC20941316qO LIZ = C20901916k2.LJ();
    public final InterfaceC20941316qO LIZIZ;
    public final C173M LIZJ;
    public final C173L LIZLLL;
    public C173Q LJ;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.173M] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.173L] */
    public C173I() {
        InterfaceC20941316qO linkUserCenter;
        InterfaceC210069172i interfaceC210069172iLJJIZ = C20901916k2.LJJIZ();
        if (interfaceC210069172iLJJIZ != null) {
            linkUserCenter = interfaceC210069172iLJJIZ.getLinkUserCenter();
        } else {
            linkUserCenter = null;
        }
        this.LIZIZ = linkUserCenter;
        this.LIZJ = new C20868316ec() { // from class: X.173M
            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LIZIZ(int i, List<? extends IBaseUser> list) {
                C173Q c173q = this.a.LJ;
                if (c173q != null) {
                    c173q.LIZIZ(list);
                }
            }

            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LJII(int i, int i2) {
                List<IBaseUser> listLLILII;
                List<IAnchorLinkUser> listLIZ;
                if (i != 1) {
                    return;
                }
                ArrayList<IAnchorLinkUser> arrayListLIZ = this.a.LIZ();
                C173I c173i = this.a;
                c173i.getClass();
                ArrayList arrayList = new ArrayList();
                InterfaceC20941316qO interfaceC20941316qO = c173i.LIZIZ;
                if (interfaceC20941316qO != null && (listLIZ = interfaceC20941316qO.LIZ()) != null) {
                    arrayList.addAll(listLIZ);
                }
                C173I c173i2 = this.a;
                C173Q c173q = c173i2.LJ;
                if (c173q != null) {
                    InterfaceC20941316qO interfaceC20941316qO2 = c173i2.LIZ;
                    if (interfaceC20941316qO2 != null) {
                        listLLILII = interfaceC20941316qO2.LLILII();
                    } else {
                        listLLILII = null;
                    }
                    InterfaceC20941316qO interfaceC20941316qO3 = this.a.LIZ;
                    if (interfaceC20941316qO3 != null) {
                        interfaceC20941316qO3.LJIJJLI();
                    }
                    c173q.LIZJ(arrayListLIZ, arrayList, listLLILII);
                }
            }

            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LJ(int i, List<? extends IAnchorLinkUser> list) {
                List<IAnchorLinkUser> listLIZ;
                List<IAnchorLinkUser> listLLILZIL;
                if (i != 7) {
                    return;
                }
                C173I c173i = this.a;
                c173i.getClass();
                ArrayList arrayList = new ArrayList();
                InterfaceC20941316qO interfaceC20941316qO = c173i.LIZ;
                if (interfaceC20941316qO != null && (listLLILZIL = interfaceC20941316qO.LLILZIL()) != null) {
                    arrayList.addAll(listLLILZIL);
                }
                C173I c173i2 = this.a;
                c173i2.getClass();
                ArrayList arrayList2 = new ArrayList();
                InterfaceC20941316qO interfaceC20941316qO2 = c173i2.LIZ;
                if (interfaceC20941316qO2 != null && (listLIZ = interfaceC20941316qO2.LIZ()) != null) {
                    arrayList2.addAll(listLIZ);
                }
                List<IBaseUser> listLLILII = null;
                C21223317um.LJ("ttlive_anchor_link_panel", "anchorCallback onUserStatusFetch", null);
                C173I c173i3 = this.a;
                C173Q c173q = c173i3.LJ;
                if (c173q != null) {
                    InterfaceC20941316qO interfaceC20941316qO3 = c173i3.LIZ;
                    if (interfaceC20941316qO3 != null) {
                        listLLILII = interfaceC20941316qO3.LLILII();
                    }
                    InterfaceC20941316qO interfaceC20941316qO4 = this.a.LIZ;
                    if (interfaceC20941316qO4 != null) {
                        interfaceC20941316qO4.LJIJJLI();
                    }
                    c173q.LIZJ(arrayList, arrayList2, listLLILII);
                }
            }
        };
        this.LIZLLL = new C20868316ec() { // from class: X.173L
            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LIZIZ(int i, List<? extends IBaseUser> list) {
                C173Q c173q;
                InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
                if (interfaceC20887716hkLJIILIIL != null && interfaceC20887716hkLJIILIIL.LJLJJLL(4) && (c173q = this.a.LJ) != null) {
                    c173q.LIZIZ(list);
                }
            }

            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LIZLLL(int i, List list) {
                List<IAnchorLinkUser> listLIZ;
                ArrayList<IAnchorLinkUser> arrayListLIZ = this.a.LIZ();
                C173I c173i = this.a;
                c173i.getClass();
                ArrayList arrayList = new ArrayList();
                InterfaceC20941316qO interfaceC20941316qO = c173i.LIZIZ;
                if (interfaceC20941316qO != null && (listLIZ = interfaceC20941316qO.LIZ()) != null) {
                    arrayList.addAll(listLIZ);
                }
                List<IBaseUser> listLLILII = null;
                C21223317um.LJ("ttlive_anchor_link_panel", "pkCallback onUserStatusFetch", null);
                C173I c173i2 = this.a;
                C173Q c173q = c173i2.LJ;
                if (c173q != null) {
                    InterfaceC20941316qO interfaceC20941316qO2 = c173i2.LIZIZ;
                    if (interfaceC20941316qO2 != null) {
                        listLLILII = interfaceC20941316qO2.LLILII();
                    }
                    InterfaceC20941316qO interfaceC20941316qO3 = this.a.LIZIZ;
                    if (interfaceC20941316qO3 != null) {
                        interfaceC20941316qO3.LJIJJLI();
                    }
                    c173q.LIZJ(arrayListLIZ, arrayList, listLLILII);
                }
            }
        };
    }

    public final ArrayList<IAnchorLinkUser> LIZ() {
        List<IAnchorLinkUser> listLIZ;
        InterfaceC20905916kg interfaceC20905916kgLJII;
        MutableLiveData mutableLiveDataR3;
        IBaseUser iBaseUser;
        IRoom room;
        String strLJ;
        ArrayList<IAnchorLinkUser> arrayList = new ArrayList<>();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        String strLIZJ = null;
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null) {
            IAnchorLinkUser iAnchorLinkUser = (IAnchorLinkUser) ((FlexModel) C21248617yr.LIZLLL(IAnchorLinkUser.class));
            iAnchorLinkUser.setUser(room.getOwner());
            C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
            if (c20903816kLLJIIIZ != null) {
                strLJ = c20903816kLLJIIIZ.LJ();
            } else {
                strLJ = null;
            }
            iAnchorLinkUser.setLinkMicIdStr(strLJ);
            iAnchorLinkUser.setStatus(2);
            arrayList.add(iAnchorLinkUser);
        }
        C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL != null && (interfaceC20905916kgLJII = c20905416kbLJJJJL.LJII()) != null && (mutableLiveDataR3 = interfaceC20905916kgLJII.R3()) != null && (iBaseUser = (IBaseUser) mutableLiveDataR3.getValue()) != null) {
            IAnchorLinkUser iAnchorLinkUser2 = (IAnchorLinkUser) ((FlexModel) C21248617yr.LIZLLL(IAnchorLinkUser.class));
            iAnchorLinkUser2.setUser(iBaseUser);
            C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
            if (c20903316kGLJJJJIZL != null) {
                strLIZJ = c20903316kGLJJJJIZL.LIZJ();
            }
            iAnchorLinkUser2.setLinkMicIdStr(strLIZJ);
            iAnchorLinkUser2.setStatus(2);
            arrayList.add(iAnchorLinkUser2);
        }
        InterfaceC20941316qO interfaceC20941316qO = this.LIZIZ;
        if (interfaceC20941316qO != null && (listLIZ = interfaceC20941316qO.LIZ()) != null) {
            arrayList.addAll(listLIZ);
        }
        return arrayList;
    }
}
