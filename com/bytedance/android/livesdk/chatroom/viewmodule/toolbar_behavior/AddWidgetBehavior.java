package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import X.AbstractC1128204Mr;
import X.C04WM;
import X.C04WQ;
import X.C078W;
import X.C07AY;
import X.C0XNL;
import X.C1770006pj;
import X.C1888507Lc;
import X.C282040Aul;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AddWidgetBehavior implements C078W {
    public DataCenter a;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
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
    public final boolean showRedDot() {
        return true;
    }

    @Override // X.C078W
    public final RedDot q() {
        return C1770006pj.LJJIII;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, AddWidgetBehavior.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.a = dataCenter;
        C04WQ.LIZJ("livesdk_desktop_app_guide_show", "more");
    }

    public static void LIZ(AddWidgetBehavior addWidgetBehavior, View view) {
        Room room;
        Context context;
        DataCenter dataCenter;
        String ownerUserIdString;
        Room room2;
        Room room3;
        addWidgetBehavior.getClass();
        C04WM c04wm = C04WM.LIZ;
        String simpleName = null;
        if (!c04wm.getValue().LIZIZ()) {
            DataCenter dataCenter2 = addWidgetBehavior.a;
            if (dataCenter2 != null) {
                room3 = DataCenterExtensionsKt.room(dataCenter2);
            } else {
                room3 = null;
            }
            C282040Aul.LIZ("livesdk_live_widget_click", room3, AFLambdaS358S0000000_6.get$arr$(199));
        }
        DataCenter dataCenter3 = addWidgetBehavior.a;
        if (dataCenter3 != null && (room = DataCenterExtensionsKt.room(dataCenter3)) != null) {
            room.getRoomId();
            if (view != null && (context = view.getContext()) != null) {
                if (!NetworkUtils.LJ(context)) {
                    ToastUtil.centerToast(R.string.__res_0x7f1192da);
                } else {
                    boolean z = true;
                    if (c04wm.getValue().LIZIZ() && (dataCenter = addWidgetBehavior.a) != null && DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
                        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class);
                        DataCenter dataCenter4 = addWidgetBehavior.a;
                        if (dataCenter4 == null || (room2 = DataCenterExtensionsKt.room(dataCenter4)) == null || (ownerUserIdString = room2.getOwnerUserIdString()) == null) {
                            ownerUserIdString = "";
                        }
                        iHostBusiness.addPanelThreeDesktop("live_desktop_business", "panel_desktop_item", "passAll", ProfileManager.VERSION, ownerUserIdString);
                        C04WQ.LIZJ("livesdk_desktop_app_guide_click", "more");
                    } else {
                        boolean zHasLiveAppWidgetAdded = ((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).hasLiveAppWidgetAdded(context);
                        ActivityUtil.LIZ.getClass();
                        Activity activityLIZLLL = ActivityUtil.LIZLLL();
                        if (activityLIZLLL != null) {
                            if (!zHasLiveAppWidgetAdded) {
                                if (C07AY.LIZ.getValue().booleanValue()) {
                                    IHostBusiness iHostBusiness2 = (IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class);
                                    DataCenter dataCenter5 = addWidgetBehavior.a;
                                    if (dataCenter5 == null || DataCenterExtensionsKt.isPortrait(dataCenter5, true)) {
                                        z = false;
                                    }
                                    iHostBusiness2.tryAddLiveAppWidget(activityLIZLLL, z, "more");
                                } else {
                                    IHostBusiness iHostBusiness3 = (IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class);
                                    DataCenter dataCenter6 = addWidgetBehavior.a;
                                    if (dataCenter6 == null || DataCenterExtensionsKt.isPortrait(dataCenter6, true)) {
                                        z = false;
                                    }
                                    iHostBusiness3.tryAddLiveAppWidget(activityLIZLLL, z);
                                }
                            } else {
                                ToastUtil.centerToast(R.string.__res_0x7f118e6c);
                            }
                        }
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(addWidgetBehavior.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.AddWidgetBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_AddWidgetBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
