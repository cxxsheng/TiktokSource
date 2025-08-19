package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongWidget;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.playmode.SceneType;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.core.LinkRoomFightContext;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.dialog.CrossRoomLinkmicOperationDialog;
import com.bytedance.android.live.liveinteract.revenue.paid.widget.BasePaidLinkMicWidget;
import com.bytedance.android.live.liveinteract.revenue.paid.widget.PaidLinkMicAudioWidget;
import com.bytedance.android.live.liveinteract.revenue.paid.widget.PaidLinkMicVideoWidget;
import com.bytedance.android.live.liveinteract.revenuebase.PaidWidgetType;
import com.bytedance.android.live.liveinteract.wrds.LinkWRDSHelper;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo;
import com.bytedance.android.livesdk.interactivity.service.wrds.WRDSSettingItem;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.message.IRoomLinkMicSyncData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.live.datacontext.ConstantKt;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Bt5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C306480Bt5 extends C1627510sLS {
    public static final C306470Bt4 h;
    public static final /* synthetic */ KProperty<Object>[] i;
    public final C951570alE b = ConstantKt.LIZ(this, new InterfaceC308290Bw0() { // from class: X.0Bvy
        @Override // X.InterfaceC308310Bw2
        public final ILinkMicTeamFightInfo LLIIL() {
            LinkRoomFightContext.i.getClass();
            InterfaceC308280Bvz interfaceC308280BvzLIZIZ = C308710Bwg.LIZIZ();
            if (interfaceC308280BvzLIZIZ != null) {
                return interfaceC308280BvzLIZIZ.LLIIL();
            }
            return null;
        }

        @Override // X.InterfaceC308310Bw2
        public final boolean LLLLIL() {
            if (C309430Bxq.LJ() != 16) {
                LinkRoomFightContext.i.getClass();
                InterfaceC308280Bvz interfaceC308280BvzLIZIZ = C308710Bwg.LIZIZ();
                if (interfaceC308280BvzLIZIZ == null || !interfaceC308280BvzLIZIZ.LLLLIL()) {
                    return false;
                }
            }
            return true;
        }

        @Override // X.InterfaceC308310Bw2
        public final boolean LLLZI() {
            LinkRoomFightContext.i.getClass();
            InterfaceC308280Bvz interfaceC308280BvzLIZIZ = C308710Bwg.LIZIZ();
            if (interfaceC308280BvzLIZIZ != null) {
                return interfaceC308280BvzLIZIZ.LLLZI();
            }
            return false;
        }

        @Override // X.InterfaceC308310Bw2
        public final boolean n() {
            boolean z;
            boolean zN;
            if (C309430Bxq.LJ() == 16) {
                z = true;
            } else {
                z = false;
            }
            LinkRoomFightContext.i.getClass();
            InterfaceC308280Bvz interfaceC308280BvzLIZIZ = C308710Bwg.LIZIZ();
            if (interfaceC308280BvzLIZIZ != null) {
                zN = interfaceC308280BvzLIZIZ.n();
            } else {
                zN = true;
            }
            if (!z || !zN) {
                return false;
            }
            return true;
        }

        @Override // X.InterfaceC308290Bw0
        public final CrossRoomLinkmicOperationDialog LIZ(Context mContext, ILinkPlayerInfoBridge userInfo) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            Intrinsics.checkNotNullParameter(userInfo, "userInfo");
            CrossRoomLinkmicOperationDialog crossRoomLinkmicOperationDialog = new CrossRoomLinkmicOperationDialog(mContext, userInfo, true);
            crossRoomLinkmicOperationDialog.setParams("seat");
            return crossRoomLinkmicOperationDialog;
        }

        @Override // X.InterfaceC297440BeV
        public final void LJLLL(C0CAT action, Object obj) {
            AbstractC307930BvQ abstractC307930BvQ;
            InterfaceC307540Bun store;
            Intrinsics.checkNotNullParameter(action, "action");
            LinkRoomFightContext.i.getClass();
            Object objLIZIZ = C308710Bwg.LIZIZ();
            if (objLIZIZ != null && (objLIZIZ instanceof AbstractC307930BvQ) && (abstractC307930BvQ = (AbstractC307930BvQ) objLIZIZ) != null && (store = abstractC307930BvQ.getStore()) != null) {
                store.LJLLL(action, obj);
            }
        }
    }, AFLambdaS390S0000000_32.get$arr$(328));
    public final C951570alE c = ConstantKt.LIZ(this, new InterfaceC306640BtL() { // from class: X.0BtI
        @Override // X.InterfaceC308780Bwn
        public final ILinkMicTeamFightInfo LLJLILLLLZIIL() {
            InterfaceC306620BtJ interfaceC306620BtJLJFF = LJFF();
            if (interfaceC306620BtJLJFF != null) {
                return interfaceC306620BtJLJFF.LLJLILLLLZIIL();
            }
            return null;
        }

        @Override // X.InterfaceC308780Bwn
        public final C0C6Q LLJZIJLIL() {
            InterfaceC306620BtJ interfaceC306620BtJLJFF = LJFF();
            if (interfaceC306620BtJLJFF != null) {
                return interfaceC306620BtJLJFF.LLJZIJLIL();
            }
            return null;
        }

        @Override // X.InterfaceC308780Bwn
        public final String LLZLLIL() {
            InterfaceC306620BtJ interfaceC306620BtJLJFF = LJFF();
            if (interfaceC306620BtJLJFF != null) {
                return interfaceC306620BtJLJFF.LLZLLIL();
            }
            return null;
        }

        @Override // X.InterfaceC308780Bwn
        public final boolean M() {
            TeamFightContext.j.getClass();
            return C306630BtK.LIZ();
        }

        @Override // X.InterfaceC308780Bwn
        public final boolean O() {
            TeamFightContext.j.getClass();
            return C306630BtK.LJI();
        }

        @Override // X.InterfaceC308780Bwn
        public final boolean a() {
            InterfaceC306620BtJ interfaceC306620BtJLJFF = LJFF();
            if (interfaceC306620BtJLJFF != null) {
                return interfaceC306620BtJLJFF.a();
            }
            return false;
        }

        @Override // X.InterfaceC306640BtL
        public final C306680BtP h() {
            InterfaceC306620BtJ interfaceC306620BtJLJFF = LJFF();
            if (interfaceC306620BtJLJFF != null) {
                return interfaceC306620BtJLJFF.h();
            }
            return null;
        }

        @Override // X.InterfaceC308780Bwn
        public final boolean isTeamFightShowing() {
            InterfaceC306620BtJ interfaceC306620BtJLJFF = LJFF();
            if (interfaceC306620BtJLJFF != null) {
                return interfaceC306620BtJLJFF.isTeamFightShowing();
            }
            return false;
        }

        @Override // X.InterfaceC308780Bwn
        public final Integer K() {
            InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk1;
            TeamFightContext.j.getClass();
            TeamFightContext teamFightContextLIZJ = C306630BtK.LIZJ();
            if (teamFightContextLIZJ != null && (interfaceC1162204ZtZk1 = teamFightContextLIZJ.Zk1()) != null) {
                return interfaceC1162204ZtZk1.getValue();
            }
            return null;
        }

        @Override // X.InterfaceC308780Bwn
        public final boolean N() {
            if (C308510BwM.LJI(null) && isTeamFightShowing()) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC308780Bwn
        public final boolean P() {
            if (C308510BwM.LJFF(null) && isTeamFightShowing()) {
                return true;
            }
            return false;
        }

        public static InterfaceC306620BtJ LJFF() {
            InterfaceC1702506eq interfaceC1702506eq;
            TeamFightContext.j.getClass();
            TeamFightContext teamFightContextLIZJ = C306630BtK.LIZJ();
            if (teamFightContextLIZJ != null && (interfaceC1702506eq = (InterfaceC1702506eq) teamFightContextLIZJ.c.LIZ(teamFightContextLIZJ, TeamFightContext.k[0])) != null) {
                return (InterfaceC306620BtJ) interfaceC1702506eq.getValue();
            }
            return null;
        }

        @Override // X.InterfaceC308780Bwn
        public final void LLJLLIL(String requestPage) {
            Intrinsics.checkNotNullParameter(requestPage, "requestPage");
            InterfaceC306620BtJ interfaceC306620BtJLJFF = LJFF();
            if (interfaceC306620BtJLJFF != null) {
                interfaceC306620BtJLJFF.LLJLLIL(requestPage);
            }
        }

        @Override // X.InterfaceC308780Bwn
        public final JsonObject LLLLZIL(JsonObject jsonObject) {
            InterfaceC306620BtJ interfaceC306620BtJLJFF = LJFF();
            if (interfaceC306620BtJLJFF != null) {
                return interfaceC306620BtJLJFF.LLLLZIL(jsonObject);
            }
            return null;
        }

        @Override // X.InterfaceC308780Bwn
        public final boolean I(DataCenter dataCenter) {
            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            InterfaceC306620BtJ interfaceC306620BtJLJFF = LJFF();
            if (interfaceC306620BtJLJFF != null) {
                interfaceC306620BtJLJFF.I(dataCenter);
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC308780Bwn
        public final void L(int i2) {
            InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk1;
            TeamFightContext.j.getClass();
            TeamFightContext teamFightContextLIZJ = C306630BtK.LIZJ();
            if (teamFightContextLIZJ != null && (interfaceC1162204ZtZk1 = teamFightContextLIZJ.Zk1()) != null) {
                interfaceC1162204ZtZk1.setValue(Integer.valueOf(i2));
            }
        }

        @Override // X.InterfaceC308780Bwn
        public final void J(String requestPage) {
            boolean zBooleanValue;
            IMiddlewareUserService iMiddlewareUserService;
            boolean z;
            IMiddlewareUserCenter iMiddlewareUserCenterUser;
            IBaseUser currentUser;
            IUserAttr userAttr;
            List<Integer> adminPrivileges;
            InterfaceC306620BtJ interfaceC306620BtJLJFF;
            IMiddlewareUserCenter iMiddlewareUserCenterUser2;
            IBaseUser currentUser2;
            IUserAttr userAttr2;
            List<Integer> adminPrivileges2;
            Intrinsics.checkNotNullParameter(requestPage, "requestPage");
            LinkRoomFightContext.i.getClass();
            boolean z2 = true;
            if (C308710Bwg.LIZLLL()) {
                ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f119fa2, C1621630sBy.LJJIII(R.string.__res_0x7f11b0d2)));
                return;
            }
            Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
            if (boolIsAnchor != null) {
                zBooleanValue = boolIsAnchor.booleanValue();
            } else {
                zBooleanValue = false;
            }
            boolean zIsAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin();
            IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if ((iMiddlewareUserService2 != null && (iMiddlewareUserCenterUser2 = iMiddlewareUserService2.user()) != null && (currentUser2 = iMiddlewareUserCenterUser2.getCurrentUser()) != null && (userAttr2 = currentUser2.getUserAttr()) != null && (adminPrivileges2 = userAttr2.getAdminPrivileges()) != null && adminPrivileges2.contains(Integer.valueOf(LiveRoomPermission.LJIJJ.LIZ))) || ((iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)) != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) != null && (userAttr = currentUser.getUserAttr()) != null && (adminPrivileges = userAttr.getAdminPrivileges()) != null && adminPrivileges.contains(Integer.valueOf(LiveRoomPermission.LJIIZILJ.LIZ)))) {
                z = true;
            } else {
                z = false;
            }
            if (!zIsAdmin || !z) {
                z2 = false;
            }
            if (LJFF() != null) {
                if ((!zBooleanValue && !z2) || (interfaceC306620BtJLJFF = LJFF()) == null) {
                    return;
                }
                interfaceC306620BtJLJFF.LLJLLIL(requestPage);
            }
        }

        @Override // X.InterfaceC297440BeV
        public final void LJLLL(C0CAT action, Object obj) {
            InterfaceC307540Bun store;
            Intrinsics.checkNotNullParameter(action, "action");
            Object objLJFF = LJFF();
            if (objLJFF != null && (store = ((AbstractC307930BvQ) objLJFF).getStore()) != null) {
                store.LJLLL(action, obj);
            }
        }

        @Override // X.InterfaceC308780Bwn
        public final void LLIIIZ(Object layer, SceneType sceneType) {
            Intrinsics.checkNotNullParameter(layer, "layer");
            Intrinsics.checkNotNullParameter(sceneType, "sceneType");
            InterfaceC306620BtJ interfaceC306620BtJLJFF = LJFF();
            if (interfaceC306620BtJLJFF != null) {
                interfaceC306620BtJLJFF.LLIIIZ(layer, sceneType);
            }
        }
    }, AFLambdaS390S0000000_32.get$arr$(328));
    public final C951570alE d = ConstantKt.LIZ(this, new InterfaceC306190Bsc() { // from class: X.0BtC
        @Override // X.InterfaceC306210Bse
        public final boolean LIZIZ() {
            C306580BtF.k.getClass();
            return C306570BtE.LIZLLL();
        }

        @Override // X.InterfaceC306210Bse
        public final boolean k3() {
            C306580BtF.k.getClass();
            return C306570BtE.LJ();
        }

        @Override // X.InterfaceC306210Bse
        public final IGuestBattleInfo LJ() {
            C306580BtF.k.getClass();
            C306580BtF c306580BtFLIZIZ = C306570BtE.LIZIZ();
            if (c306580BtFLIZIZ != null) {
                return c306580BtFLIZIZ.k90();
            }
            return null;
        }

        @Override // X.InterfaceC306210Bse
        public final void LIZLLL(String requestPage) {
            Intrinsics.checkNotNullParameter(requestPage, "requestPage");
            C306580BtF.k.getClass();
            InterfaceC306560BtD interfaceC306560BtDLIZJ = C306570BtE.LIZJ();
            if (interfaceC306560BtDLIZJ != null) {
                interfaceC306560BtDLIZJ.H4(requestPage);
            }
        }

        @Override // X.InterfaceC306210Bse
        public final void LIZJ(String requestPage) {
            boolean zBooleanValue;
            IMiddlewareUserService iMiddlewareUserService;
            boolean z;
            IMiddlewareUserCenter iMiddlewareUserCenterUser;
            IBaseUser currentUser;
            IUserAttr userAttr;
            List<Integer> adminPrivileges;
            boolean z2;
            IMiddlewareUserCenter iMiddlewareUserCenterUser2;
            IBaseUser currentUser2;
            IUserAttr userAttr2;
            List<Integer> adminPrivileges2;
            Intrinsics.checkNotNullParameter(requestPage, "requestPage");
            Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
            if (boolIsAnchor != null) {
                zBooleanValue = boolIsAnchor.booleanValue();
            } else {
                zBooleanValue = false;
            }
            boolean zIsAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin();
            IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if ((iMiddlewareUserService2 != null && (iMiddlewareUserCenterUser2 = iMiddlewareUserService2.user()) != null && (currentUser2 = iMiddlewareUserCenterUser2.getCurrentUser()) != null && (userAttr2 = currentUser2.getUserAttr()) != null && (adminPrivileges2 = userAttr2.getAdminPrivileges()) != null && adminPrivileges2.contains(Integer.valueOf(LiveRoomPermission.LJIJJ.LIZ))) || ((iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)) != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) != null && (userAttr = currentUser.getUserAttr()) != null && (adminPrivileges = userAttr.getAdminPrivileges()) != null && adminPrivileges.contains(Integer.valueOf(LiveRoomPermission.LJIILLIIL.LIZ)))) {
                z = true;
            } else {
                z = false;
            }
            if (zIsAdmin && z) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!zBooleanValue && !z2) {
                ALogger.e("open_play_mode_panel_method", "not anchor or Privileged admin in tryOpenGuestBattlePanel");
                return;
            }
            C306570BtE c306570BtE = C306580BtF.k;
            c306570BtE.getClass();
            C306580BtF c306580BtFLIZIZ = C306570BtE.LIZIZ();
            if (c306580BtFLIZIZ != null && c306580BtFLIZIZ.uL0()) {
                if (C306570BtE.LJ()) {
                    ToastUtil.centerToast(R.string.__res_0x7f119b4e);
                    return;
                }
                TeamFightContext.j.getClass();
                if (C306630BtK.LJIIIIZZ()) {
                    ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11b0e1, C1621630sBy.LJJIII(R.string.__res_0x7f1199ad)));
                    return;
                }
                LinkRoomFightContext.i.getClass();
                if (C308710Bwg.LIZLLL()) {
                    ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f119fa2, C1621630sBy.LJJIII(R.string.__res_0x7f1199ad)));
                    return;
                }
                InterfaceC309410Bxo interfaceC309410BxoLJIIL = C1635900sYz.LJIIL();
                if (interfaceC309410BxoLJIIL != null && interfaceC309410BxoLJIIL.Q31()) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a191);
                    return;
                }
                c306570BtE.getClass();
                InterfaceC306560BtD interfaceC306560BtDLIZJ = C306570BtE.LIZJ();
                if (interfaceC306560BtDLIZJ != null) {
                    interfaceC306560BtDLIZJ.B8(requestPage);
                    return;
                }
                return;
            }
            ALogger.e("open_play_mode_panel_method", "not supported scene in tryOpenGuestBattlePanel");
        }

        @Override // X.InterfaceC297440BeV
        public final void LJLLL(C0CAT action, Object obj) {
            InterfaceC307540Bun store;
            Intrinsics.checkNotNullParameter(action, "action");
            C306580BtF.k.getClass();
            InterfaceC306560BtD interfaceC306560BtDLIZJ = C306570BtE.LIZJ();
            if (interfaceC306560BtDLIZJ != null && (store = interfaceC306560BtDLIZJ.getStore()) != null) {
                store.LJLLL(action, obj);
            }
        }
    }, AFLambdaS390S0000000_32.get$arr$(328));
    public final C951570alE e = ConstantKt.LIZ(this, new InterfaceC303700Bob() { // from class: X.0BoY
        @Override // X.InterfaceC294690Ba4
        public final boolean Cf() {
            InterfaceC294910BaQ interfaceC294910BaQLIZJ = LIZJ();
            if (interfaceC294910BaQLIZJ != null) {
                return interfaceC294910BaQLIZJ.Cf();
            }
            return false;
        }

        @Override // X.InterfaceC294690Ba4
        public final NextLiveData<C294930BaS> Df() {
            InterfaceC294910BaQ interfaceC294910BaQLIZJ = LIZJ();
            if (interfaceC294910BaQLIZJ != null) {
                return interfaceC294910BaQLIZJ.bE0();
            }
            return null;
        }

        @Override // X.InterfaceC294690Ba4
        public final boolean He() {
            InterfaceC294910BaQ interfaceC294910BaQLIZJ = LIZJ();
            if (interfaceC294910BaQLIZJ != null && interfaceC294910BaQLIZJ.He()) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC294690Ba4
        public final C294930BaS L4() {
            InterfaceC294910BaQ interfaceC294910BaQLIZJ = LIZJ();
            if (interfaceC294910BaQLIZJ != null) {
                return interfaceC294910BaQLIZJ.L4();
            }
            return null;
        }

        @Override // X.InterfaceC294690Ba4
        public final boolean f3() {
            InterfaceC294910BaQ interfaceC294910BaQLIZJ = LIZJ();
            if (interfaceC294910BaQLIZJ != null) {
                return interfaceC294910BaQLIZJ.f3();
            }
            return false;
        }

        public static InterfaceC294910BaQ LIZJ() {
            InterfaceC1702406ep<InterfaceC294910BaQ> interfaceC1702406epAl1;
            C297730Bey.h.getClass();
            C297730Bey c297730BeyLIZ = C0BZ6.LIZ();
            if (c297730BeyLIZ != null && (interfaceC1702406epAl1 = c297730BeyLIZ.al1()) != null) {
                return interfaceC1702406epAl1.getValue();
            }
            return null;
        }

        @Override // X.InterfaceC303700Bob
        public final void LIZIZ() {
            C0CAV c0cavLJJIJIIJI;
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ == null || (c0cavLJJIJIIJI = interfaceC309940ByfLIZ.LJJIJIIJI()) == null) {
                InterfaceC309910Byc.n2.getClass();
                InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                if (interfaceC309910BycLIZ != null) {
                    c0cavLJJIJIIJI = interfaceC309910BycLIZ.LJJIJIIJI();
                } else {
                    c0cavLJJIJIIJI = null;
                }
            }
            C297730Bey.h.getClass();
            InterfaceC294910BaQ interfaceC294910BaQLIZIZ = C0BZ6.LIZIZ();
            if (interfaceC294910BaQLIZIZ != null && interfaceC294910BaQLIZIZ.Cf() && c0cavLJJIJIIJI != null) {
                c0cavLJJIJIIJI.f();
            }
        }

        @Override // X.InterfaceC303700Bob
        public final BasePaidLinkMicWidget LIZ(PaidWidgetType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            int i2 = C303690Boa.LIZ[type.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        return new PaidLinkMicAudioWidget();
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return new PaidLinkMicVideoWidget();
            }
            return new BasePaidLinkMicWidget() { // from class: X.0Btx
                @Override // com.bytedance.android.live.liveinteract.revenue.paid.widget.BasePaidLinkMicWidget, X.AbstractC307930BvQ, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                public static C309570By4 Lg() {
                    C309570By4 c309570By4LJJIJIIJI;
                    InterfaceC307050Bu0.T3.getClass();
                    InterfaceC307050Bu0 interfaceC307050Bu0LIZ = C307650Buy.LIZ();
                    if (interfaceC307050Bu0LIZ == null || (c309570By4LJJIJIIJI = interfaceC307050Bu0LIZ.LJJIJIIJI()) == null) {
                        InterfaceC295540BbR.S3.getClass();
                        InterfaceC295540BbR interfaceC295540BbRLIZ = C297010Bdo.LIZ();
                        if (interfaceC295540BbRLIZ != null) {
                            return interfaceC295540BbRLIZ.LJJIJIIJI();
                        }
                        return null;
                    }
                    return c309570By4LJJIJIIJI;
                }

                @Override // com.bytedance.android.live.liveinteract.revenue.paid.widget.BasePaidLinkMicWidget, X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
                public final void onCreate() {
                    C309570By4 c309570By4Lg;
                    super.onCreate();
                    if (C294920BaR.LJ()) {
                        if ((this.d || C0Q6W.LJLIL()) && C294890BaO.LJIIIIZZ() && (c309570By4Lg = Lg()) != null) {
                            c309570By4Lg.h = true;
                            c309570By4Lg.LIZLLL(true);
                        }
                    }
                }

                @Override // com.bytedance.android.live.liveinteract.revenue.paid.widget.BasePaidLinkMicWidget
                public final void Jg(C294930BaS state) {
                    C309570By4 c309570By4Lg;
                    WRDSSettingItem<IRoomLinkMicSyncData> wRDSSettingItemAl1;
                    IRoomLinkMicSyncData iRoomLinkMicSyncDataLIZJ;
                    List<IAnchorLinkUserBridge> mLinkUsers;
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.Jg(state);
                    if (C294920BaR.LJ()) {
                        if (this.d || C0Q6W.LJLIL()) {
                            C0PZH c0pzhLIZIZ = LinkWRDSHelper.LIZIZ();
                            if ((c0pzhLIZIZ == null || (wRDSSettingItemAl1 = c0pzhLIZIZ.al1()) == null || (iRoomLinkMicSyncDataLIZJ = wRDSSettingItemAl1.LIZJ()) == null || (mLinkUsers = iRoomLinkMicSyncDataLIZJ.getMLinkUsers()) == null || mLinkUsers.size() < 2 || !state.LIZ) && (c309570By4Lg = Lg()) != null) {
                                c309570By4Lg.h = state.LIZ;
                                c309570By4Lg.LIZLLL(true);
                            }
                        }
                    }
                }
            };
        }
    }, AFLambdaS390S0000000_32.get$arr$(328));
    public final C951570alE f = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE g = ConstantKt.LIZ(this, new InterfaceC302680Bmx() { // from class: X.0Bt6
        @Override // X.InterfaceC302680Bmx
        public final InteractiveSongWidget LIZ() {
            return new InteractiveSongWidget();
        }

        @Override // X.C0BHE
        public final String Q() {
            InterfaceC1162204Zt<String> interfaceC1162204ZtHl1;
            String value;
            InteractiveSongContext.x.getClass();
            InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ == null || (interfaceC1162204ZtHl1 = interactiveSongContextLIZIZ.hl1()) == null || (value = interfaceC1162204ZtHl1.getValue()) == null) {
                return "";
            }
            return value;
        }

        @Override // X.C0BHE
        public final void P(String str) {
            InterfaceC1702406ep<InterfaceC306530BtA> interfaceC1702406epCl1;
            InterfaceC306530BtA value;
            InteractiveSongContext.x.getClass();
            InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ != null && (interfaceC1702406epCl1 = interactiveSongContextLIZIZ.cl1()) != null && (value = interfaceC1702406epCl1.getValue()) != null) {
                value.P(str);
            }
        }

        @Override // X.C0BHE
        public final void T(long j, String toUserId, Map logMap, boolean z) {
            InterfaceC1702406ep<InterfaceC306530BtA> interfaceC1702406epCl1;
            InterfaceC306530BtA value;
            Intrinsics.checkNotNullParameter(toUserId, "toUserId");
            Intrinsics.checkNotNullParameter(logMap, "logMap");
            InteractiveSongContext.x.getClass();
            InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ != null && (interfaceC1702406epCl1 = interactiveSongContextLIZIZ.cl1()) != null && (value = interfaceC1702406epCl1.getValue()) != null) {
                value.T(j, toUserId, logMap, z);
            }
        }
    }, AFLambdaS390S0000000_32.get$arr$(328));

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C306480Bt5.class, "linkRoomFightService", "getLinkRoomFightService()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C306480Bt5.class, "teamFightService", "getTeamFightService()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C306480Bt5.class, "guestBattleService", "getGuestBattleService()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C306480Bt5.class, "paidLinkMicService", "getPaidLinkMicService()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C306480Bt5.class, "playModeManager", "getPlayModeManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C306480Bt5.class, "interactiveSongService", "getInteractiveSongService()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
        h = new C306470Bt4();
    }
}
