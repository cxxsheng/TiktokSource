package com.bytedance.android.livesdk.chatroom.viewmodule.welfare;

import X.AbstractC1128204Mr;
import X.C04YG;
import X.C06TQ;
import X.C078W;
import X.C0XNL;
import X.C1460160nzX;
import X.C1460190nza;
import X.C1673506aA;
import X.C1817306xM;
import X.C1888507Lc;
import X.InterfaceC1460300nzl;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.broadcast.api.model.WelfarePermissionInfo;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBroadcastFunction;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.BottomToolbarViewModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.welfare.ToolbarAnchorWelfareBehavior;
import com.bytedance.android.livesdk.chatroom.viewmodule.welfare.utils.WelfareAppLogger;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ToolbarAnchorWelfareBehavior implements C078W, Observer<KVData> {
    public final boolean a;
    public WelfarePermissionInfo b;
    public Context c;
    public RoomContext d;
    public DataCenter e;

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    @Override // X.C078W
    public final void Fq(C1888507Lc c1888507Lc) {
        WelfareAppLogger.LJIIIIZZ();
    }

    public ToolbarAnchorWelfareBehavior(boolean z) {
        this.a = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarAnchorWelfareBehavior.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZIZ(C1460190nza c1460190nza) {
        if (NewCommonSlotOpt.LIZIZ()) {
            return;
        }
        if (c1460190nza.LJIIIIZZ() == 1) {
            C1673506aA.LIZJ().LIZ(ToolbarButton.WELFARE_FOLD.extended());
            WelfareAppLogger.LJIIIIZZ();
        } else {
            C1673506aA.LIZJ().LJ(ToolbarButton.WELFARE_FOLD.extended());
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C1460190nza c1460190nza;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == 919040494 && key.equals("data_live_mini_app_commerce_status") && (c1460190nza = (C1460190nza) kVData.getData()) != null) {
                LIZIZ(c1460190nza);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.android.live.broadcast.api.model.WelfarePermissionInfo r8) {
        /*
            r7 = this;
            if (r8 == 0) goto Ldb
            boolean r0 = r8.available
            r5 = 1
            if (r0 != r5) goto Ldb
            java.lang.Boolean r0 = X.C06TQ.LIZ()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Ldb
            java.lang.String r0 = r8.settingPageUrl
            if (r0 == 0) goto Ldb
            int r0 = r0.length()
            if (r0 == 0) goto Ldb
            java.lang.String r1 = r8.settingPageUrl
            java.lang.String r0 = "settingPageUrl"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = com.bytedance.android.livesdk.chatroom.viewmodule.welfare.utils.WelfareAppLogger.LIZIZ(r1)
            android.net.Uri r3 = android.net.Uri.parse(r0)
            java.lang.String r4 = "url"
            java.lang.String r1 = r3.getQueryParameter(r4)
            if (r1 == 0) goto Lcc
            int r0 = r1.length()
            if (r0 == 0) goto Lcc
            android.net.Uri r0 = android.net.Uri.parse(r1)
            android.net.Uri$Builder r2 = r0.buildUpon()
            java.lang.String r1 = "is_living"
            java.lang.String r0 = "1"
            android.net.Uri$Builder r2 = r2.appendQueryParameter(r1, r0)
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r7.d
            if (r0 == 0) goto Lbd
            X.06eo r0 = r0.Yl1()
            if (r0 == 0) goto Lbd
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = (com.bytedance.android.livesdkapi.depend.model.live.LiveMode) r0
            if (r0 == 0) goto Lbd
            int[] r1 = X.C04QV.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            if (r1 == r5) goto Lba
            r0 = 2
            if (r1 == r0) goto Lb7
            r0 = 3
            if (r1 == r0) goto Lb4
            r0 = 4
            if (r1 != r0) goto Lbd
            java.lang.String r1 = "game"
        L6f:
            java.lang.String r0 = "live_type"
            android.net.Uri$Builder r0 = r2.appendQueryParameter(r0, r1)
            android.net.Uri r0 = r0.build()
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            android.net.Uri$Builder r0 = r3.buildUpon()
            android.net.Uri$Builder r5 = r0.clearQuery()
            java.util.Set r1 = r3.getQueryParameterNames()
            java.lang.String r0 = "getQueryParameterNames(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Iterator r2 = r1.iterator()
        L9a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lc0
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r0 != 0) goto L9a
            java.lang.String r0 = r3.getQueryParameter(r1)
            r5.appendQueryParameter(r1, r0)
            goto L9a
        Lb4:
            java.lang.String r1 = "voice_live"
            goto L6f
        Lb7:
            java.lang.String r1 = "media"
            goto L6f
        Lba:
            java.lang.String r1 = "video_live"
            goto L6f
        Lbd:
            java.lang.String r1 = ""
            goto L6f
        Lc0:
            r5.appendQueryParameter(r4, r6)
            android.net.Uri r3 = r5.build()
            java.lang.String r0 = "build(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
        Lcc:
            java.lang.Class<com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler> r0 = com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler r1 = (com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler) r1
            if (r1 == 0) goto Ldb
            android.content.Context r0 = r7.c
            r1.handle(r0, r3)
        Ldb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.welfare.ToolbarAnchorWelfareBehavior.LIZJ(com.bytedance.android.live.broadcast.api.model.WelfarePermissionInfo):void");
    }

    public final void LIZLLL(View view) {
        RoomContext roomContext;
        ToolbarBroadcastFunction toolbarBroadcastFunction;
        Context context = this.c;
        if (context == null || (roomContext = this.d) == null) {
            return;
        }
        long roomId = roomContext.getRoom().getValue().getRoomId();
        ToolbarBroadcastFunction toolbarBroadcastFunction2 = ToolbarBroadcastFunction.WELFARE;
        if (NewCommonSlotOpt.LIZIZ()) {
            BottomToolbarViewModel bottomToolbarViewModelLIZ = C1817306xM.LIZ(this.e);
            if (bottomToolbarViewModelLIZ != null) {
                bottomToolbarViewModelLIZ.Zk1(context, roomId, toolbarBroadcastFunction2, new InterfaceC1460300nzl() { // from class: X.0nzR
                    @Override // X.InterfaceC1460300nzl
                    public final /* synthetic */ void LIZ() {
                    }

                    @Override // X.InterfaceC1460300nzl
                    public final /* synthetic */ void onCancelClick() {
                    }

                    @Override // X.InterfaceC1460300nzl
                    public final void onConfirmClick() {
                    }

                    @Override // X.InterfaceC1460300nzl
                    public final void LIZIZ(C1888507Lc from, C1888507Lc to, boolean z) {
                        Intrinsics.checkNotNullParameter(from, "from");
                        Intrinsics.checkNotNullParameter(to, "to");
                        if (z) {
                            ToolbarAnchorWelfareBehavior toolbarAnchorWelfareBehavior = this.LIZ;
                            toolbarAnchorWelfareBehavior.LIZJ(toolbarAnchorWelfareBehavior.b);
                        }
                    }
                });
                return;
            }
            return;
        }
        C1460190nza c1460190nzaLIZ = C1460160nzX.LIZ(this.e);
        if (c1460190nzaLIZ.LJII() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.TRANSFORM_WIDGET;
        } else if (c1460190nzaLIZ.LJFF() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.MINI_APP;
        } else if (c1460190nzaLIZ.LIZIZ() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.COMMERCE;
        } else if (c1460190nzaLIZ.LIZJ() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.GAME_PROMOTE;
        } else if (c1460190nzaLIZ.LJIIIZ() == 1) {
            toolbarBroadcastFunction = toolbarBroadcastFunction2;
        } else if (c1460190nzaLIZ.LIZLLL() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.GROUP_PURCHASE;
        } else if (c1460190nzaLIZ.LJ() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.MIX_MINI_APP;
        } else if (c1460190nzaLIZ.LJI() == 1) {
            toolbarBroadcastFunction = ToolbarBroadcastFunction.MINI_GAME;
        } else {
            boolean z = LiveFlavorUtils.isDouyin;
            toolbarBroadcastFunction = ToolbarBroadcastFunction.TRANSFORM_WIDGET;
        }
        C1460160nzX.LIZLLL(context, c1460190nzaLIZ, roomId, toolbarBroadcastFunction, toolbarBroadcastFunction2, new ALambdaS861S0100000_30(this, 679), new ALambdaS503S0200000_30(this, toolbarBroadcastFunction2, 137), AFLambdaS328S0000000_30.get$arr$(385));
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        this.c = null;
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.e = dataCenter;
        this.d = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
        this.c = view.getContext();
        this.b = (WelfarePermissionInfo) dataCenter.get("data_welfare_permission_info");
        if (this.a) {
            dataCenter.observe("data_live_mini_app_commerce_status", this);
            LIZIZ(C1460160nzX.LIZ(dataCenter));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToolbarAnchorWelfareBehavior onLoad, fold: ");
        sb.append(this.a);
        C06TQ.LIZIZ(StringBuilderCache.release(sb));
    }

    public static void LIZ(ToolbarAnchorWelfareBehavior toolbarAnchorWelfareBehavior, View view) {
        String simpleName;
        toolbarAnchorWelfareBehavior.getClass();
        if (view != null) {
            WelfareAppLogger.LJII();
            WelfarePermissionInfo welfarePermissionInfo = toolbarAnchorWelfareBehavior.b;
            if (welfarePermissionInfo != null && welfarePermissionInfo.available) {
                if (toolbarAnchorWelfareBehavior.a) {
                    if (NewCommonSlotOpt.LIZIZ() || C1460160nzX.LIZ(toolbarAnchorWelfareBehavior.e).LJIIIIZZ() == 1) {
                        toolbarAnchorWelfareBehavior.LIZLLL(view);
                    }
                } else {
                    toolbarAnchorWelfareBehavior.LIZJ(welfarePermissionInfo);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarAnchorWelfareBehavior.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.wel.ToolbarAnchorWelfareBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_welfare_ToolbarAnchorWelfareBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
