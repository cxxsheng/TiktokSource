package X;

import Y.AObjectS332S0100000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.revlink.api.scope.LinkScope;
import com.bytedance.android.live.revlink.impl.multianchor.player.layoutmanager.StreamLayoutManager;
import com.bytedance.android.live.revlink.impl.multianchor.service.RevLinkPreloadService;
import com.bytedance.android.live.revlink.impl.multianchor.ui.UILayout;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16k8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20902516k8 implements C175I, InterfaceC903290ZOy {
    public final HashMap<InterfaceC1647390srW, C20869416en> LIZ = new HashMap<>();

    @Override // X.InterfaceC903290ZOy
    public final C21037317Ea LJ() {
        return new C21037317Ea();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.177v] */
    @Override // X.InterfaceC903290ZOy
    public final C210212177v LJIIJ() {
        return new InterfaceC1776906qq() { // from class: X.177v
            @Override // X.InterfaceC1776906qq
            public final int LIZ() {
                return (int) (((Math.min(UIUtils.getScreenWidth(C1621630sBy.LJI()), UIUtils.getScreenHeight(C1621630sBy.LJI())) * 16) / 9) * C210215177y.LIZ);
            }

            @Override // X.InterfaceC1776906qq
            public final int getVideoWidth() {
                return (int) (Math.min(UIUtils.getScreenWidth(C1621630sBy.LJI()), UIUtils.getScreenHeight(C1621630sBy.LJI())) * 0.49583333333333335d);
            }

            @Override // X.InterfaceC1776906qq
            public final int getVideoHeight() {
                double dMin;
                double d;
                InterfaceC20941316qO linkUserCenter;
                List<IAnchorLinkUser> onlineUserList;
                InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
                if (interfaceC20872216fFLJJII != null && (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) != null && (onlineUserList = linkUserCenter.getOnlineUserList()) != null && onlineUserList.size() > 2) {
                    dMin = (Math.min(UIUtils.getScreenWidth(C1621630sBy.LJI()), UIUtils.getScreenHeight(C1621630sBy.LJI())) * 16) / 9;
                    d = 0.49583333333333335d;
                } else {
                    dMin = (Math.min(UIUtils.getScreenWidth(C1621630sBy.LJI()), UIUtils.getScreenHeight(C1621630sBy.LJI())) * 16) / 9;
                    d = 0.40286458333333336d;
                }
                return (int) (dMin * d);
            }
        };
    }

    @Override // X.InterfaceC903290ZOy
    public final RevLinkPreloadService LJIIJJI() {
        return new RevLinkPreloadService();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.17Eb] */
    @Override // X.C175I
    public final C21037417Eb LJIJI() {
        return new C17DQ() { // from class: X.17Eb
            public final C21037917Eg LIZ = new C21037917Eg();
            public boolean LIZIZ;
            public long LIZJ;
            public C21037717Ee LIZLLL;
            public C21038017Eh LJ;
            public C21037617Ed LJFF;

            @Override // X.C17DQ
            public final void LIZIZ() {
                this.LIZIZ = false;
                this.LIZLLL = null;
                this.LJFF = null;
                this.LJ = null;
            }

            @Override // X.C17DQ
            public final void LIZ() {
                this.LIZIZ = true;
                this.LIZLLL = null;
                this.LJFF = null;
                this.LJ = new C21038017Eh(System.currentTimeMillis());
            }

            /* JADX WARN: Removed duplicated region for block: B:100:0x0217  */
            /* JADX WARN: Removed duplicated region for block: B:108:0x024f  */
            @Override // X.C17DQ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ(X.C17CO r30) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 924
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C21037417Eb.LIZJ(X.17CO):void");
            }
        };
    }

    @Override // X.InterfaceC903290ZOy
    public final List<IAnchorLinkUserBridge> LJFF() {
        InterfaceC20941316qO interfaceC20941316qOLJ = C20901916k2.LJ();
        if (interfaceC20941316qOLJ != null) {
            return interfaceC20941316qOLJ.LLILZIL();
        }
        return null;
    }

    @Override // X.InterfaceC1647310srO
    public final String LJIJJ() {
        InterfaceC20912116lg interfaceC20912116lgLJJJJ = C20901916k2.LJJJJ();
        if (interfaceC20912116lgLJJJJ != null) {
            return interfaceC20912116lgLJJJJ.TD();
        }
        return null;
    }

    @Override // X.C17GD
    public final void LLJJIJI() {
        InterfaceC20902416k7 interfaceC20902416k7LJJ = C20901916k2.LJJ();
        if (interfaceC20902416k7LJJ != null) {
            interfaceC20902416k7LJJ.LLJJIJI();
        }
    }

    @Override // X.C17GD
    public final int LIZIZ() {
        InterfaceC20902616k9 interfaceC20902616k9W90 = ((InterfaceC20897016jF) C1486800ogV.LIZ(InterfaceC20897016jF.class)).W90();
        if (interfaceC20902616k9W90 != null) {
            return interfaceC20902616k9W90.LIZIZ();
        }
        return 0;
    }

    @Override // X.C17GD
    public final InterfaceC304850BqS LJI() {
        C20898916jY c20898916jYLJJIJLIJ = C20901916k2.LJJIJLIJ();
        if (c20898916jYLJJIJLIJ != null) {
            InterfaceC20908616l7 interfaceC20908616l7LIZ = c20898916jYLJJIJLIJ.LIZ();
            if (interfaceC20908616l7LIZ instanceof InterfaceC304850BqS) {
                return (InterfaceC304850BqS) interfaceC20908616l7LIZ;
            }
            return null;
        }
        return null;
    }

    @Override // X.C17GD
    public final List<IAnchorLinkUser> LJII() {
        InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
        if (interfaceC20872216fFLJJII == null) {
            return new ArrayList();
        }
        return interfaceC20872216fFLJJII.getLinkUserCenter().getOnlineUserList();
    }

    @Override // X.C17GD
    public final void LJIIIIZZ() {
        InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
        if (interfaceC20872216fFLJJII == null) {
            return;
        }
        Intrinsics.checkNotNull("close_icon_disconnect");
        interfaceC20872216fFLJJII.Fg(7, null, false, "close_icon_disconnect", true);
    }

    @Override // X.InterfaceC1647310srO
    public final InterfaceC20898516jU LJIILL() {
        C20898916jY c20898916jYLJJIJLIJ = C20901916k2.LJJIJLIJ();
        if (c20898916jYLJJIJLIJ != null) {
            InterfaceC20908616l7 interfaceC20908616l7LIZ = c20898916jYLJJIJLIJ.LIZ();
            if (interfaceC20908616l7LIZ instanceof InterfaceC20898516jU) {
                return (InterfaceC20898516jU) interfaceC20908616l7LIZ;
            }
        }
        return null;
    }

    @Override // X.InterfaceC903290ZOy
    public final int currentRoomLayoutType() {
        UILayout uILayoutLIZIZ;
        C20902216k5 c20902216k5LJJIIZ = C20901916k2.LJJIIZ();
        if (c20902216k5LJJIIZ == null || (uILayoutLIZIZ = c20902216k5LJJIIZ.LIZIZ()) == null) {
            uILayoutLIZIZ = UILayout.Normal;
        }
        return uILayoutLIZIZ.ordinal();
    }

    @Override // X.C17GD
    public final boolean blockDigg() {
        C20913816lx c20913816lxLJJIII;
        if (C20901916k2.LJJ() == null || (c20913816lxLJJIII = C20901916k2.LJJIII()) == null || !c20913816lxLJJIII.LIZ(7)) {
            return false;
        }
        C20952016s7 c20952016s7 = C20952016s7.LIZ;
        c20952016s7.getClass();
        if (!((Boolean) C20952016s7.LJII.getValue(c20952016s7, C20952016s7.LIZIZ[5])).booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // X.C175I
    public final boolean LJIIIZ() {
        int iLIZJ;
        AbstractC20930516oe abstractC20930516oeOv0;
        InterfaceC20887716hk interfaceC20887716hkO;
        C20903316kG c20903316kGLJJJJIZL = C20901916k2.LJJJJIZL();
        AbstractC20930616of abstractC20930616ofLJFF = null;
        if (c20903316kGLJJJJIZL != null) {
            InterfaceC20901816k1 interfaceC20901816k1 = c20903316kGLJJJJIZL.LIZIZ;
            if (interfaceC20901816k1 != null && (interfaceC20887716hkO = interfaceC20901816k1.O()) != null) {
                iLIZJ = interfaceC20887716hkO.LIZJ();
            } else {
                iLIZJ = 0;
            }
            if (C20863616dr.LIZ(iLIZJ, 64)) {
                C21000716zy c21000716zy = C21000716zy.LIZ;
                c21000716zy.getClass();
                if (!((Boolean) C21000716zy.LJJIL.getValue(c21000716zy, C21000716zy.LIZIZ[36])).booleanValue()) {
                    return AnonymousClass1768.LIZLLL();
                }
                InterfaceC20912116lg interfaceC20912116lgLJJJJ = C20901916k2.LJJJJ();
                if (interfaceC20912116lgLJJJJ != null && (abstractC20930516oeOv0 = interfaceC20912116lgLJJJJ.Ov0()) != null && C20901916k2.LJIIZILJ() != null) {
                    abstractC20930616ofLJFF = C20915516mE.LJFF(abstractC20930516oeOv0);
                }
                if (!Intrinsics.areEqual(abstractC20930616ofLJFF, C20930816oh.LIZIZ) && !Intrinsics.areEqual(abstractC20930616ofLJFF, C20931116ok.LIZIZ)) {
                    return AnonymousClass1768.LIZLLL();
                }
                return AnonymousClass1768.LJIILL();
            }
        }
        return false;
    }

    @Override // X.InterfaceC903290ZOy
    public final C21028917Au LJIILIIL(DataCenter dataCenter) {
        return new C21028917Au(dataCenter, Boolean.FALSE);
    }

    @Override // X.C17GD
    public final boolean LIZ(String str) {
        InterfaceC20902616k9 interfaceC20902616k9W90 = ((InterfaceC20897016jF) C1486800ogV.LIZ(InterfaceC20897016jF.class)).W90();
        if (interfaceC20902616k9W90 != null) {
            return interfaceC20902616k9W90.LIZ(str);
        }
        return false;
    }

    @Override // X.InterfaceC903290ZOy
    public final StreamLayoutManager LJIIL(Function1 requestLayout) {
        Intrinsics.checkNotNullParameter(requestLayout, "requestLayout");
        return new StreamLayoutManager(new AObjectS332S0100000_43(requestLayout, 159));
    }

    @Override // X.C17GD
    public final void LIZJ(Observer<Long> newObserver) {
        C20885516hO c20885516hO;
        MutableLiveData<Long> mutableLiveData;
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        ScopeManager.LIZ.getClass();
        InterfaceC1530005s7 interfaceC1530005s7LIZJ = ScopeManager.LIZJ(ScopeManager.LJ, LinkScope.class);
        if (interfaceC1530005s7LIZJ != null && (c20885516hO = (C20885516hO) ScopeManager.LJFF(interfaceC1530005s7LIZJ, C20885516hO.class)) != null && (mutableLiveData = c20885516hO.d) != null) {
            mutableLiveData.removeObserver(newObserver);
        }
    }

    @Override // X.C17GD
    public final void LIZLLL(Observer<Long> newObserver) {
        C20885516hO c20885516hO;
        MutableLiveData<Long> mutableLiveData;
        Intrinsics.checkNotNullParameter(newObserver, "newObserver");
        ScopeManager.LIZ.getClass();
        InterfaceC1530005s7 interfaceC1530005s7LIZJ = ScopeManager.LIZJ(ScopeManager.LJ, LinkScope.class);
        if (interfaceC1530005s7LIZJ != null && (c20885516hO = (C20885516hO) ScopeManager.LJFF(interfaceC1530005s7LIZJ, C20885516hO.class)) != null && (mutableLiveData = c20885516hO.d) != null) {
            mutableLiveData.observeForever(newObserver);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0srX] */
    @Override // X.InterfaceC1647310srO
    public final void LJIILLIIL(final C1647330srQ callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZ.containsKey(callback)) {
            return;
        }
        final ?? r0 = new InterfaceC1647410srY() { // from class: X.0srX
            @Override // X.InterfaceC1647410srY
            public final void LIZ(int i, List<? extends IAnchorLinkUser> list) {
                callback.LJIIJ(list);
            }
        };
        C20868316ec c20868316ec = new C20868316ec(r0) { // from class: X.16en
            public final InterfaceC1647410srY a;

            {
                this.a = r0;
            }

            @Override // X.C20868316ec, X.InterfaceC20939616q7
            public final void LIZJ(int i, List<? extends IAnchorLinkUser> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                InterfaceC1647410srY interfaceC1647410srY = this.a;
                if (interfaceC1647410srY != null) {
                    interfaceC1647410srY.LIZ(i, list);
                }
            }
        };
        InterfaceC20941316qO interfaceC20941316qOLJ = C20901916k2.LJ();
        if (interfaceC20941316qOLJ == null) {
            return;
        }
        interfaceC20941316qOLJ.LJIJ(c20868316ec);
        this.LIZ.put(callback, c20868316ec);
    }

    @Override // X.InterfaceC1647310srO
    public final void LJIJ(C1647330srQ callback) {
        InterfaceC20941316qO linkUserCenter;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.LIZ.containsKey(callback)) {
            return;
        }
        C20869416en c20869416en = this.LIZ.get(callback);
        this.LIZ.remove(callback);
        InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
        if (interfaceC20872216fFLJJII != null && (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) != null) {
            linkUserCenter.LJII(c20869416en);
        }
    }

    @Override // X.InterfaceC1647310srO
    public final boolean LJIIZILJ(IRoom iRoom) {
        C20875616fn c20875616fnLJJJJLI = C20901916k2.LJJJJLI();
        boolean z = false;
        if (c20875616fnLJJJJLI == null || !c20875616fnLJJJJLI.Zk1() || (iRoom != null && iRoom.isLiveTypeAudio())) {
            return false;
        }
        AbstractC20930516oe abstractC20930516oeLJ = null;
        AbstractC20930616of abstractC20930616ofLIZ = null;
        if (C20982016wx.LIZLLL()) {
            C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
            if (c20905416kbLJJJJL != null) {
                abstractC20930616ofLIZ = c20905416kbLJJJJL.LIZ();
            }
            return abstractC20930616ofLIZ instanceof C20931016oj;
        }
        if (C20982016wx.LIZJ()) {
            C20898916jY c20898916jYLJJIJLIJ = C20901916k2.LJJIJLIJ();
            if (c20898916jYLJJIJLIJ != null) {
                abstractC20930516oeLJ = c20898916jYLJJIJLIJ.LJ();
            }
            if (abstractC20930516oeLJ != null && abstractC20930516oeLJ.LIZ()) {
                z = true;
            }
            return true ^ z;
        }
        return false;
    }

    @Override // X.InterfaceC903290ZOy
    public final C21031917By LJIILJJIL(DataCenter dataCenter, Function0 playerViewProducer) {
        IRoom iRoomMiddlewareRoom;
        Intrinsics.checkNotNullParameter(playerViewProducer, "playerViewProducer");
        if (dataCenter != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) != null) {
            iRoomMiddlewareRoom.getId();
        }
        return new C21031917By(playerViewProducer);
    }
}
