package com.bytedance.android.live.broadcastgame.openplatform.miniapp;

import X.AbstractC1462130o2i;
import X.C04YG;
import X.C1461930o2O;
import X.C1462070o2c;
import X.C1462110o2g;
import X.C1462120o2h;
import X.C1462200o2p;
import X.C1463530o4y;
import X.C1464280o6B;
import X.C1465310o7q;
import X.C1469600oEl;
import X.C1621630sBy;
import X.C297850BfA;
import X.InterfaceC1162704Zy;
import X.InterfaceC1462190o2o;
import Y.ACListenerS554S0100000_30;
import android.content.Context;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.openplatform.miniapp.OpenOPAppHelper;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.constant.LaunchParamConstant$Scene;
import com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS206S1100000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenOPAppHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static final class CheckMiniGameToolbarConflictNode extends AbstractC1462130o2i {
        public final InterfaceC1462190o2o LIZ;

        public CheckMiniGameToolbarConflictNode(InterfaceC1462190o2o miniAppHelper) {
            Intrinsics.checkNotNullParameter(miniAppHelper, "miniAppHelper");
            this.LIZ = miniAppHelper;
        }

        @Override // X.AbstractC1462130o2i
        public final void LIZ(C1462120o2h chains) {
            Intrinsics.checkNotNullParameter(chains, "chains");
            this.LIZ.LIZ(new ALambdaS555S0200000_30(this, chains, 54), AFLambdaS328S0000000_30.get$arr$(245));
        }
    }

    public static final class CheckToolbarConflictNode extends AbstractC1462130o2i {
        public final C1463530o4y LIZ;
        public final InterfaceC1462190o2o LIZIZ;

        @Override // X.AbstractC1462130o2i
        public final void LIZ(C1462120o2h chains) {
            Intrinsics.checkNotNullParameter(chains, "chains");
            this.LIZIZ.LIZ(new ALambdaS555S0200000_30(this, chains, 56), new ALambdaS861S0100000_30(this, 433));
        }

        public CheckToolbarConflictNode(C1463530o4y item, InterfaceC1462190o2o miniAppHelper) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(miniAppHelper, "miniAppHelper");
            this.LIZ = item;
            this.LIZIZ = miniAppHelper;
        }
    }

    public static final class CheckGameConflictNode extends AbstractC1462130o2i {
        public final C1463530o4y LIZ;
        public final DataCenter LIZIZ;
        public final Context LIZJ;

        @Override // X.AbstractC1462130o2i
        public final void LIZ(C1462120o2h chains) {
            String strLIZIZ;
            Intrinsics.checkNotNullParameter(chains, "chains");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("启动小程序, 命中effect等游戏互斥逻辑");
            C1464280o6B c1464280o6BLIZ = this.LIZ.LIZ();
            if (c1464280o6BLIZ != null) {
                strLIZIZ = c1464280o6BLIZ.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            sb.append(strLIZIZ);
            C1465310o7q.LJI(StringBuilderCache.release(sb), "OpenOPAppHelper");
            ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).tryGetSwitchGameConfirmDialog(this.LIZ, this.LIZJ, this.LIZIZ, new ALambdaS861S0100000_30(chains, 430), new ALambdaS861S0100000_30(this, 431));
        }

        public CheckGameConflictNode(Context context, DataCenter dataCenter, C1463530o4y item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            Intrinsics.checkNotNullParameter(context, "context");
            this.LIZ = item;
            this.LIZIZ = dataCenter;
            this.LIZJ = context;
        }
    }

    public static final class CheckMiniAppRunningNode extends AbstractC1462130o2i {
        public final C1463530o4y LIZ;
        public final DataCenter LIZIZ;
        public final Context LIZJ;

        @Override // X.AbstractC1462130o2i
        public final void LIZ(C1462120o2h chains) {
            String strLIZIZ;
            InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
            InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk12;
            ShelfInfo value;
            ShelfMicroAppInfo shelfMicroAppInfo;
            Intrinsics.checkNotNullParameter(chains, "chains");
            C1463530o4y c1463530o4y = this.LIZ;
            String strLJIIJJI = C1462070o2c.LJIIJJI(c1463530o4y.e, c1463530o4y.j, false);
            C1464280o6B c1464280o6BLIZ = this.LIZ.LIZ();
            String str = null;
            if (c1464280o6BLIZ != null) {
                strLIZIZ = c1464280o6BLIZ.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            C1462200o2p.o.getClass();
            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
            if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk12 = c1462200o2pLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk12.getValue()) != null && (shelfMicroAppInfo = value.a) != null) {
                str = shelfMicroAppInfo.a;
            }
            if (Intrinsics.areEqual(strLIZIZ, str)) {
                this.LIZIZ.lambda$put$1("cmd_live_toolbarmore_dialog_dismiss", 0);
                OpenOPAppHelper.LIZJ(this.LIZ, strLJIIJJI);
                return;
            }
            C1462200o2p c1462200o2pLIZ2 = C1461930o2O.LIZ();
            if (c1462200o2pLIZ2 != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ2.Zk1()) != null && interfaceC1162704ZyZk1.getValue() != null) {
                Context context = this.LIZJ;
                ALambdaS206S1100000_30 aLambdaS206S1100000_30 = new ALambdaS206S1100000_30(this, strLJIIJJI, 41);
                AFLambdaS328S0000000_30 aFLambdaS328S0000000_30 = AFLambdaS328S0000000_30.get$arr$(244);
                LiveDialog.Builder builder = new LiveDialog.Builder(context, 7);
                C297850BfA c297850BfA = builder.LIZ;
                c297850BfA.LJIIJ = false;
                c297850BfA.LJIIJJI = false;
                builder.LIZ.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11b079);
                builder.LIZ.LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f11b077);
                builder.LIZJ(0, "确认", new ACListenerS554S0100000_30(aLambdaS206S1100000_30, 34));
                builder.LIZJ(1, "取消", new ACListenerS554S0100000_30(aFLambdaS328S0000000_30, 35));
                builder.LJII();
                return;
            }
            chains.LIZ();
        }

        public CheckMiniAppRunningNode(Context context, DataCenter dataCenter, C1463530o4y item) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            Intrinsics.checkNotNullParameter(context, "context");
            this.LIZ = item;
            this.LIZIZ = dataCenter;
            this.LIZJ = context;
        }
    }

    public static final class CheckOpenPlatformPluginRunningNode extends AbstractC1462130o2i {
        public final C1463530o4y LIZ;
        public final DataCenter LIZIZ;
        public final Context LIZJ;
        public final boolean LIZLLL;

        /* JADX WARN: Removed duplicated region for block: B:26:0x008e  */
        @Override // X.AbstractC1462130o2i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(X.C1462120o2h r11) {
            /*
                r10 = this;
                java.lang.String r0 = "chains"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                java.lang.Class<com.bytedance.android.livesdk.chatroom.RoomContext> r0 = com.bytedance.android.livesdk.chatroom.RoomContext.class
                X.0sLS r1 = X.C183P.LJFF(r0)
                boolean r0 = r1 instanceof com.bytedance.android.livesdk.chatroom.RoomContext
                r8 = 0
                if (r0 != 0) goto L11
                r1 = r8
            L11:
                com.bytedance.android.livesdkapi.arch.CommonRoomContext r1 = (com.bytedance.android.livesdkapi.arch.CommonRoomContext) r1
                if (r1 == 0) goto L90
                X.04Zt r0 = r1.getRoom()
                if (r0 == 0) goto L90
                java.lang.Object r1 = r0.getValue()
                com.bytedance.android.livesdkapi.depend.model.live.Room r1 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r1
            L21:
                X.0o4y r0 = r10.LIZ
                X.0o6B r0 = r0.LIZ()
                r9 = 1
                r6 = 0
                if (r0 == 0) goto L8e
                java.lang.String r2 = r0.LIZIZ()
                if (r2 == 0) goto L8e
                com.bytedance.android.live.broadcastgame.api.InteractGameContext$Companion r0 = com.bytedance.android.live.broadcastgame.api.InteractGameContext.o
                r0.getClass()
                boolean r0 = com.bytedance.android.live.broadcastgame.api.InteractGameContext.Companion.LJIIIZ(r2)
                if (r0 != r9) goto L8e
                r0 = 1
            L3d:
                r5 = 12
                java.lang.String r4 = "anchor"
                java.lang.String r7 = "OpenOPAppHelper"
                if (r0 == 0) goto L92
                boolean r0 = r10.LIZLLL
                if (r0 != 0) goto L92
                java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "复访小程序, 直接展示面板, "
                r2.append(r0)
                X.0o4y r0 = r10.LIZ
                X.0o6B r0 = r0.LIZ()
                if (r0 == 0) goto L5e
                java.lang.String r8 = r0.LIZIZ()
            L5e:
                r2.append(r8)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                X.C1465310o7q.LJI(r0, r7)
                com.bytedance.ies.sdk.widgets.DataCenter r3 = r10.LIZIZ
                java.lang.String r2 = "cmd_live_toolbarmore_dialog_dismiss"
                java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
                r3.lambda$put$1(r2, r0)
                com.bytedance.android.livesdk.rxbus.RxBus r3 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
                X.07Ac r2 = new X.07Ac
                java.lang.String r0 = "from_panel"
                r2.<init>(r0)
                r3.LIZ(r2)
                com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils r3 = com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils.LIZ
                X.0o4y r2 = r10.LIZ
                X.0o8M r0 = new X.0o8M
                r0.<init>(r1, r4, r5)
                r3.LJIIJJI(r2, r0, r6)
                return
            L8e:
                r0 = 0
                goto L3d
            L90:
                r1 = r8
                goto L21
            L92:
                com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils r3 = com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils.LIZ
                X.0o4y r2 = r10.LIZ
                X.0o8M r0 = new X.0o8M
                r0.<init>(r1, r4, r5)
                r3.LJIIJJI(r2, r0, r9)
                java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "切换当前挂载的小程序, "
                r2.append(r0)
                X.0o4y r0 = r10.LIZ
                X.0o6B r0 = r0.LIZ()
                if (r0 == 0) goto Lb3
                java.lang.String r8 = r0.LIZIZ()
            Lb3:
                r2.append(r8)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                X.C1465310o7q.LJI(r0, r7)
                java.lang.Class<com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService> r0 = com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService.class
                com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
                com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService r2 = (com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService) r2
                X.0o4y r3 = r10.LIZ
                android.content.Context r4 = r10.LIZJ
                com.bytedance.ies.sdk.widgets.DataCenter r5 = r10.LIZIZ
                kotlin.jvm.internal.ALambdaS861S0100000_30 r6 = new kotlin.jvm.internal.ALambdaS861S0100000_30
                r0 = 432(0x1b0, float:6.05E-43)
                r6.<init>(r11, r0)
                kotlin.jvm.internal.ALambdaS555S0200000_30 r7 = new kotlin.jvm.internal.ALambdaS555S0200000_30
                r0 = 55
                r7.<init>(r10, r1, r0)
                r2.tryGetSwitchGameConfirmDialog(r3, r4, r5, r6, r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.openplatform.miniapp.OpenOPAppHelper.CheckOpenPlatformPluginRunningNode.LIZ(X.0o2h):void");
        }

        public CheckOpenPlatformPluginRunningNode(C1463530o4y item, DataCenter dataCenter, Context context, boolean z) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            Intrinsics.checkNotNullParameter(context, "context");
            this.LIZ = item;
            this.LIZIZ = dataCenter;
            this.LIZJ = context;
            this.LIZLLL = z;
        }
    }

    public static void LIZJ(C1463530o4y c1463530o4y, String str) {
        String strLJJI;
        IOpenPlatformAnchorService iOpenPlatformAnchorService = (IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class);
        C1464280o6B c1464280o6BLIZ = c1463530o4y.LIZ();
        if (c1464280o6BLIZ == null || (strLJJI = c1464280o6BLIZ.LJJI()) == null) {
            strLJJI = "";
        }
        String str2 = LaunchParamConstant$Scene.LIZ;
        List arrayList = c1463530o4y.q;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        iOpenPlatformAnchorService.openMiniApp(strLJJI, new C1469600oEl(str2, "live", "preview", "solid_entrance", "live_take_page", str, null, null, null, false, false, arrayList, 8128));
    }

    public static void LIZ(final Context context, final C1463530o4y item, InterfaceC1462190o2o miniAppHelper) {
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl1;
        final DataCenter value;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(miniAppHelper, "miniAppHelper");
        C1462110o2g c1462110o2g = new C1462110o2g();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyYl1 = roomContextLIZLLL.yl1()) != null && (value = interfaceC1162704ZyYl1.getValue()) != null) {
            c1462110o2g.LIZ(new AbstractC1462130o2i(context, value, item) { // from class: X.0o2j
                public final C1463530o4y LIZ;
                public final DataCenter LIZIZ;
                public final Context LIZJ;

                @Override // X.AbstractC1462130o2i
                public final void LIZ(C1462120o2h chains) {
                    String str;
                    String str2;
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl12;
                    InterfaceC1162704Zy<C1467750oBm> interfaceC1162704ZyAl1;
                    String str3;
                    InterfaceC1162704Zy<C1467750oBm> interfaceC1162704ZyAl12;
                    C1467750oBm value2;
                    InterfaceC1162304Zu interfaceC1162304Zu;
                    C1467750oBm c1467750oBmLJIJJLI;
                    Intrinsics.checkNotNullParameter(chains, "chains");
                    C1464280o6B c1464280o6BLIZ = this.LIZ.LIZ();
                    C1467750oBm value3 = null;
                    if (c1464280o6BLIZ != null && (c1467750oBmLJIJJLI = c1464280o6BLIZ.LJIJJLI()) != null) {
                        str = c1467750oBmLJIJJLI.LIZ;
                    } else {
                        str = null;
                    }
                    C1461850o2G.o.getClass();
                    C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                    if (c1461850o2GLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1461850o2GLIZ.h.LIZ(c1461850o2GLIZ, C1461850o2G.p[5])) != null) {
                        str2 = (String) interfaceC1162304Zu.getValue();
                    } else {
                        str2 = null;
                    }
                    if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
                        C1461850o2G c1461850o2GLIZ2 = C1461910o2M.LIZ();
                        if (c1461850o2GLIZ2 != null && (interfaceC1162704ZyAl12 = c1461850o2GLIZ2.al1()) != null && (value2 = interfaceC1162704ZyAl12.getValue()) != null) {
                            str3 = value2.LIZ;
                        } else {
                            str3 = null;
                        }
                        if (Intrinsics.areEqual(str, str3)) {
                            this.LIZIZ.lambda$put$1("cmd_live_toolbarmore_dialog_dismiss", 0);
                            ((IOpenPlatformMgAnchorService) ServiceManager.LJIIJ(IOpenPlatformMgAnchorService.class)).mount(this.LIZJ, this.LIZ);
                            return;
                        }
                    }
                    C1461850o2G c1461850o2GLIZ3 = C1461910o2M.LIZ();
                    if (c1461850o2GLIZ3 != null && (interfaceC1162704ZyAl1 = c1461850o2GLIZ3.al1()) != null) {
                        value3 = interfaceC1162704ZyAl1.getValue();
                    }
                    if (value3 != null) {
                        C1461850o2G c1461850o2GLIZ4 = C1461910o2M.LIZ();
                        if (c1461850o2GLIZ4 != null && (interfaceC1162204ZtFl12 = c1461850o2GLIZ4.fl1()) != null && !interfaceC1162204ZtFl12.getValue().booleanValue()) {
                            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11b07a));
                            return;
                        } else {
                            chains.LIZ();
                            return;
                        }
                    }
                    if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str) && IsNotNullOrEmptyKt.isNotNullOrEmpty(str2) && !Intrinsics.areEqual(str, str2)) {
                        C1461850o2G c1461850o2GLIZ5 = C1461910o2M.LIZ();
                        if (c1461850o2GLIZ5 != null && (interfaceC1162204ZtFl1 = c1461850o2GLIZ5.fl1()) != null && !interfaceC1162204ZtFl1.getValue().booleanValue()) {
                            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11b07a));
                            return;
                        } else {
                            chains.LIZ();
                            return;
                        }
                    }
                    chains.LIZ();
                }

                {
                    Intrinsics.checkNotNullParameter(item, "item");
                    Intrinsics.checkNotNullParameter(value, "dataCenter");
                    Intrinsics.checkNotNullParameter(context, "context");
                    this.LIZ = item;
                    this.LIZIZ = value;
                    this.LIZJ = context;
                }
            });
            c1462110o2g.LIZ(new CheckGameConflictNode(context, value, item));
            c1462110o2g.LIZ(new CheckMiniGameToolbarConflictNode(miniAppHelper));
            c1462110o2g.LIZ(new AbstractC1462130o2i(context, value, item) { // from class: X.0o2l
                public final Context LIZ;
                public final C1463530o4y LIZIZ;

                @Override // X.AbstractC1462130o2i
                public final void LIZ(C1462120o2h chains) {
                    Intrinsics.checkNotNullParameter(chains, "chains");
                    C1463530o4y c1463530o4y = this.LIZIZ;
                    ((IOpenPlatformMgAnchorService) ServiceManager.LJIIJ(IOpenPlatformMgAnchorService.class)).mount(this.LIZ, c1463530o4y);
                    chains.LIZ();
                }

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(item, "item");
                    Intrinsics.checkNotNullParameter(value, "dataCenter");
                    this.LIZ = context;
                    this.LIZIZ = item;
                }
            });
            C1462120o2h c1462120o2hLIZIZ = c1462110o2g.LIZIZ();
            c1462120o2hLIZIZ.LIZIZ = 0;
            c1462120o2hLIZIZ.LIZ();
        }
    }

    public static void LIZIZ(Context context, final C1463530o4y item, InterfaceC1462190o2o miniAppHelper) {
        InterfaceC1162704Zy<DataCenter> interfaceC1162704ZyYl1;
        final DataCenter value;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(miniAppHelper, "miniAppHelper");
        C1462110o2g c1462110o2g = new C1462110o2g();
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyYl1 = roomContextLIZLLL.yl1()) != null && (value = interfaceC1162704ZyYl1.getValue()) != null) {
            c1462110o2g.LIZ(new CheckMiniAppRunningNode(context, value, item));
            c1462110o2g.LIZ(new CheckToolbarConflictNode(item, miniAppHelper));
            c1462110o2g.LIZ(new AbstractC1462130o2i(item, value) { // from class: X.0o2k
                public final C1463530o4y LIZ;
                public final DataCenter LIZIZ;

                @Override // X.AbstractC1462130o2i
                public final void LIZ(C1462120o2h chains) {
                    Intrinsics.checkNotNullParameter(chains, "chains");
                    this.LIZIZ.lambda$put$1("cmd_live_toolbarmore_dialog_dismiss", 0);
                    C1463530o4y c1463530o4y = this.LIZ;
                    OpenOPAppHelper.LIZJ(this.LIZ, C1462070o2c.LJIIJJI(c1463530o4y.e, c1463530o4y.j, false));
                }

                {
                    Intrinsics.checkNotNullParameter(item, "item");
                    Intrinsics.checkNotNullParameter(value, "dataCenter");
                    this.LIZ = item;
                    this.LIZIZ = value;
                }
            });
            C1462120o2h c1462120o2hLIZIZ = c1462110o2g.LIZIZ();
            c1462120o2hLIZIZ.LIZIZ = 0;
            c1462120o2hLIZIZ.LIZ();
        }
    }
}
