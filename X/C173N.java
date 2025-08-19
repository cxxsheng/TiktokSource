package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IMultiPKModeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.173N, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C173N {
    public IBattleConfigSetting LIZ;
    public final InterfaceC20941316qO LIZIZ;
    public final InterfaceC20941316qO LIZJ;
    public final C173K LIZLLL;
    public final C173J LJ;
    public C173P LJFF;

    public static IMultiPKModeInfo LIZ() {
        InterfaceC1162704Zy<AnonymousClass1730> interfaceC1162704ZyZk1;
        AnonymousClass1730 value;
        C210076172p c210076172pLJJI = C20901916k2.LJJI();
        if (c210076172pLJJI != null && (interfaceC1162704ZyZk1 = c210076172pLJJI.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
            return value.LIZ;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.173K] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.173J] */
    public C173N() {
        InterfaceC20941316qO linkUserCenter;
        InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
        if (interfaceC20872216fFLJJII != null) {
            linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter();
        } else {
            linkUserCenter = null;
        }
        this.LIZIZ = linkUserCenter;
        InterfaceC210069172i interfaceC210069172iLJJIZ = C20901916k2.LJJIZ();
        this.LIZJ = interfaceC210069172iLJJIZ != null ? interfaceC210069172iLJJIZ.getLinkUserCenter() : null;
        this.LIZLLL = new C20868316ec() { // from class: X.173K
            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LJFF(String str) {
                C173P c173p;
                InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
                if (interfaceC20887716hkLJIILIIL != null && interfaceC20887716hkLJIILIIL.LJLJJLL(64) && (c173p = this.a.LJFF) != null) {
                    if (str == null) {
                        str = null;
                    }
                    c173p.LJFF(str);
                }
            }

            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LIZIZ(int i, List<? extends IBaseUser> list) {
                C173P c173p;
                InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
                if (interfaceC20887716hkLJIILIIL != null && interfaceC20887716hkLJIILIIL.LJLJJLL(64) && (c173p = this.a.LJFF) != null) {
                    c173p.LIZIZ(list);
                }
            }

            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LJ(int i, List<? extends IAnchorLinkUser> list) {
                C173P c173p;
                List<IBaseUser> listLLILII;
                List<IBaseUser> listLLILII2;
                List<IAnchorLinkUser> listLIZ;
                List<IAnchorLinkUser> listLLILZIL;
                if (i != 7) {
                    return;
                }
                this.a.getClass();
                IMultiPKModeInfo iMultiPKModeInfoLIZ = C173N.LIZ();
                if (iMultiPKModeInfoLIZ == null) {
                    return;
                }
                PlayMode playModeLIZ = C20918716mk.LIZ(Integer.valueOf(iMultiPKModeInfoLIZ.getModeTab()));
                C173N c173n = this.a;
                c173n.getClass();
                ArrayList arrayList = new ArrayList();
                InterfaceC20941316qO interfaceC20941316qO = c173n.LIZIZ;
                if (interfaceC20941316qO != null && (listLLILZIL = interfaceC20941316qO.LLILZIL()) != null) {
                    arrayList.addAll(listLLILZIL);
                }
                C173N c173n2 = this.a;
                c173n2.getClass();
                ArrayList arrayList2 = new ArrayList();
                InterfaceC20941316qO interfaceC20941316qO2 = c173n2.LIZIZ;
                if (interfaceC20941316qO2 != null && (listLIZ = interfaceC20941316qO2.LIZ()) != null) {
                    arrayList2.addAll(listLIZ);
                }
                if (!C210080172t.LIZ(this.a.LIZ, C210077172q.LIZ(iMultiPKModeInfoLIZ))) {
                    return;
                }
                Map<String, Long> revUserIdToTeamId = iMultiPKModeInfoLIZ.getRevUserIdToTeamId();
                String strLJIJJLI = null;
                if (playModeLIZ == PlayMode.PERSONAL_PK) {
                    C173P c173p2 = this.a.LJFF;
                    if (c173p2 != null) {
                        long version = iMultiPKModeInfoLIZ.getVersion();
                        InterfaceC20941316qO interfaceC20941316qO3 = this.a.LIZIZ;
                        if (interfaceC20941316qO3 != null) {
                            listLLILII2 = interfaceC20941316qO3.LLILII();
                        } else {
                            listLLILII2 = null;
                        }
                        InterfaceC20941316qO interfaceC20941316qO4 = this.a.LIZIZ;
                        if (interfaceC20941316qO4 != null) {
                            strLJIJJLI = interfaceC20941316qO4.LJIJJLI();
                        }
                        c173p2.LJ(version, arrayList, arrayList2, listLLILII2, strLJIJJLI);
                        return;
                    }
                    return;
                }
                if (playModeLIZ != PlayMode.TEAM_PK || revUserIdToTeamId == null || (c173p = this.a.LJFF) == null) {
                    return;
                }
                long version2 = iMultiPKModeInfoLIZ.getVersion();
                InterfaceC20941316qO interfaceC20941316qO5 = this.a.LIZIZ;
                if (interfaceC20941316qO5 != null) {
                    listLLILII = interfaceC20941316qO5.LLILII();
                } else {
                    listLLILII = null;
                }
                InterfaceC20941316qO interfaceC20941316qO6 = this.a.LIZIZ;
                if (interfaceC20941316qO6 != null) {
                    strLJIJJLI = interfaceC20941316qO6.LJIJJLI();
                }
                c173p.LJI(version2, arrayList, arrayList2, listLLILII, strLJIJJLI, revUserIdToTeamId);
            }
        };
        this.LJ = new C20868316ec() { // from class: X.173J
            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LJFF(String str) {
                C173P c173p;
                InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
                if (interfaceC20887716hkLJIILIIL != null && interfaceC20887716hkLJIILIIL.LJLJJLL(4) && (c173p = this.a.LJFF) != null) {
                    c173p.LJFF(str);
                }
            }

            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LIZIZ(int i, List<? extends IBaseUser> list) {
                C173P c173p;
                InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
                if (interfaceC20887716hkLJIILIIL != null && interfaceC20887716hkLJIILIIL.LJLJJLL(4) && (c173p = this.a.LJFF) != null) {
                    c173p.LIZIZ(list);
                }
            }

            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LIZLLL(int i, List list) {
                C173P c173p;
                List<IBaseUser> listLLILII;
                List<IBaseUser> listLLILII2;
                List<IAnchorLinkUser> listLIZ;
                List<IAnchorLinkUser> listLIZ2;
                InterfaceC20905916kg interfaceC20905916kgLJII;
                MutableLiveData mutableLiveDataR3;
                IBaseUser iBaseUser;
                String strLIZJ;
                IRoom room;
                String strLJ;
                this.a.getClass();
                IMultiPKModeInfo iMultiPKModeInfoLIZ = C173N.LIZ();
                if (iMultiPKModeInfoLIZ == null) {
                    return;
                }
                PlayMode playModeLIZ = C20918716mk.LIZ(Integer.valueOf(iMultiPKModeInfoLIZ.getModeTab()));
                C173N c173n = this.a;
                c173n.getClass();
                ArrayList arrayList = new ArrayList();
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                String strLJIJJLI = null;
                if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null) {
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
                    } else {
                        strLIZJ = null;
                    }
                    iAnchorLinkUser2.setLinkMicIdStr(strLIZJ);
                    iAnchorLinkUser2.setStatus(2);
                    arrayList.add(iAnchorLinkUser2);
                }
                InterfaceC20941316qO interfaceC20941316qO = c173n.LIZIZ;
                if (interfaceC20941316qO != null && (listLIZ2 = interfaceC20941316qO.LIZ()) != null) {
                    arrayList.addAll(listLIZ2);
                }
                C173N c173n2 = this.a;
                c173n2.getClass();
                ArrayList arrayList2 = new ArrayList();
                InterfaceC20941316qO interfaceC20941316qO2 = c173n2.LIZIZ;
                if (interfaceC20941316qO2 != null && (listLIZ = interfaceC20941316qO2.LIZ()) != null) {
                    arrayList2.addAll(listLIZ);
                }
                if (!C210080172t.LIZ(this.a.LIZ, C210077172q.LIZ(iMultiPKModeInfoLIZ))) {
                    return;
                }
                Map<String, Long> revUserIdToTeamId = iMultiPKModeInfoLIZ.getRevUserIdToTeamId();
                if (playModeLIZ == PlayMode.PERSONAL_PK) {
                    C173P c173p2 = this.a.LJFF;
                    if (c173p2 != null) {
                        long version = iMultiPKModeInfoLIZ.getVersion();
                        InterfaceC20941316qO interfaceC20941316qO3 = this.a.LIZJ;
                        if (interfaceC20941316qO3 != null) {
                            listLLILII2 = interfaceC20941316qO3.LLILII();
                        } else {
                            listLLILII2 = null;
                        }
                        InterfaceC20941316qO interfaceC20941316qO4 = this.a.LIZJ;
                        if (interfaceC20941316qO4 != null) {
                            strLJIJJLI = interfaceC20941316qO4.LJIJJLI();
                        }
                        c173p2.LJ(version, arrayList, arrayList2, listLLILII2, strLJIJJLI);
                        return;
                    }
                    return;
                }
                if (playModeLIZ != PlayMode.TEAM_PK || revUserIdToTeamId == null || (c173p = this.a.LJFF) == null) {
                    return;
                }
                long version2 = iMultiPKModeInfoLIZ.getVersion();
                InterfaceC20941316qO interfaceC20941316qO5 = this.a.LIZJ;
                if (interfaceC20941316qO5 != null) {
                    listLLILII = interfaceC20941316qO5.LLILII();
                } else {
                    listLLILII = null;
                }
                InterfaceC20941316qO interfaceC20941316qO6 = this.a.LIZJ;
                if (interfaceC20941316qO6 != null) {
                    strLJIJJLI = interfaceC20941316qO6.LJIJJLI();
                }
                c173p.LJI(version2, arrayList, arrayList2, listLLILII, strLJIJJLI, revUserIdToTeamId);
            }
        };
    }
}
