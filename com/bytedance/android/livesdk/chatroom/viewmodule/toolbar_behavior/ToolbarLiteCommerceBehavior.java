package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import X.AbstractC1128204Mr;
import X.C078V;
import X.C078W;
import X.C0HJN;
import X.C0XNL;
import X.C1486070ofK;
import X.C1673506aA;
import X.C1888507Lc;
import X.C2359291HGy;
import X.C289910BHu;
import X.C922900a0z;
import Y.ACListenerS239S0200000_3;
import Y.ACListenerS532S0100000_3;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.commerce.ECLiteLivePromotionManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.utils.DoubleClickUtil;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ToolbarLiteCommerceBehavior implements C078W, OnMessageListener, Observer<KVData> {
    public View a;
    public Room b;
    public IMessageManager c;
    public DataCenter d;
    public View e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 292));

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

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

    public static void LIZJ(boolean z) {
        C078V c078vLJFF = C1673506aA.LJFF();
        Intrinsics.checkNotNullExpressionValue(c078vLJFF, "unfolded(...)");
        ExtendedToolbarButton extendedToolbarButtonExtended = ToolbarButton.COMMERCE.extended();
        Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
        if (z) {
            c078vLJFF.LIZ(extendedToolbarButtonExtended);
        } else {
            c078vLJFF.LJ(extendedToolbarButtonExtended);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarLiteCommerceBehavior.class.getName());
            LIZ(this, view);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Integer numLIZ;
        if (iMessage != null) {
            boolean z = false;
            boolean z2 = true;
            if (iMessage.getIntType() == 1002 && (numLIZ = C922900a0z.LIZ(iMessage)) != null) {
                if (numLIZ.intValue() == 13) {
                    ECLiteLivePromotionManager.LJIIIZ = true;
                    return;
                }
                if (numLIZ.intValue() == 14) {
                    ECLiteLivePromotionManager.LJIIIZ = false;
                    return;
                }
                if (numLIZ == null) {
                    return;
                }
                if (numLIZ.intValue() != 0 && numLIZ.intValue() != 10) {
                    if (numLIZ == null) {
                        return;
                    }
                    if (numLIZ.intValue() != 1 && numLIZ.intValue() != 11) {
                        return;
                    }
                    if (numLIZ.intValue() == 11) {
                        z2 = false;
                    }
                    ECLiteLivePromotionManager.LIZ(false, z2);
                    return;
                }
                if (numLIZ.intValue() != 10) {
                    z = true;
                }
                if (!ECLiteLivePromotionManager.LJIIIZ) {
                    return;
                }
                ECLiteLivePromotionManager.LIZ(true, z);
            }
        }
    }

    public final void LIZIZ(Context context) {
        Long lValueOf;
        HashMap map = new HashMap();
        map.put("user_id", ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).getCurrentUserIdStr());
        map.put("device_id", AppLog.getServerDeviceId());
        Room room = this.b;
        String ownerUserIdString = null;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        map.put("room_id", String.valueOf(lValueOf));
        Room room2 = this.b;
        if (room2 != null) {
            ownerUserIdString = room2.getOwnerUserIdString();
        }
        map.put("author_id", String.valueOf(ownerUserIdString));
        map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        ((C1486070ofK) TTLiveSDKContext.getHostService()).LJI().logV3("ecom_lite_transfer", map);
        Room room3 = this.b;
        if (room3 != null) {
            C2359291HGy.LIZLLL().sendLog("livesdk_product_entrance_click", (Map) this.f.getValue(), new Object[0]);
            IHostAction iHostActionLIZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ();
            Bundle bundle = new Bundle();
            bundle.putLong("com.ss.android.ugc.live.intent.extra.ROOM_ID", room3.getId());
            bundle.putLong("com.ss.android.ugc.live.intent.extra.USER_ID", UserIdCompat.Companion.toAwemeUserId(room3.getOwnerUserIdString()));
            bundle.putBoolean("com.ss.android.ugc.live.intent.extra.OPEN_DOUYIN", true);
            bundle.putString("live.intent.extra.ENTER_FROM_MERGE", "dy_lite_app");
            bundle.putString("live.intent.extra.ENTER_ENTER_METHOD", "live_tag_cart");
            iHostActionLIZ.handleSchema(context, "//live/detail", bundle);
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LITE_USER_CHOICE_CONFIRMED;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0105 A[PHI: r7
      0x0105: PHI (r7v2 android.view.ViewGroup) = 
      (r7v1 android.view.ViewGroup)
      (r7v1 android.view.ViewGroup)
      (r7v1 android.view.ViewGroup)
      (r7v1 android.view.ViewGroup)
      (r7v3 android.view.ViewGroup)
     binds: [B:53:0x00cc, B:55:0x00d2, B:57:0x00d8, B:59:0x00dd, B:74:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarLiteCommerceBehavior.onChanged(java.lang.Object):void");
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.a = view;
        LIZJ(false);
        this.b = (Room) dataCenter.get("data_room", (String) null);
        this.d = dataCenter;
        dataCenter.observeForever("CMD_DOUYIN_LITE_COMMERCE_READY", this);
        ECLiteLivePromotionManager.LIZIZ(this.d);
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IMessageManager iMessageManager = this.c;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        dataCenter.removeObserver(this);
        Disposable disposable = ECLiteLivePromotionManager.LJIIIIZZ;
        if (disposable != null) {
            disposable.dispose();
        }
        ECLiteLivePromotionManager.LJIIIIZZ = null;
        this.b = null;
    }

    public static void LIZ(ToolbarLiteCommerceBehavior toolbarLiteCommerceBehavior, View view) {
        toolbarLiteCommerceBehavior.getClass();
        String simpleName = null;
        if (view != null) {
            Integer numValueOf = Integer.valueOf(view.getId());
            numValueOf.intValue();
            if (Intrinsics.areEqual(toolbarLiteCommerceBehavior.e, view) && !DoubleClickUtil.isDoubleClick(numValueOf.intValue())) {
                Context context = view.getContext();
                if (C0HJN.LIZIZ(context, "com.ss.android.ugc.aweme")) {
                    if (LivePluginProperties.LITE_USER_CHOICE_CONFIRMED.LIZ().booleanValue()) {
                        toolbarLiteCommerceBehavior.LIZIZ(context);
                    } else {
                        LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
                        builder.LJFF(R.string.__res_0x7f1193db);
                        builder.LIZIZ(0, R.string.__res_0x7f119415, new ACListenerS239S0200000_3(toolbarLiteCommerceBehavior, context, 6));
                        builder.LIZIZ(1, R.string.__res_0x7f11921e, new DialogInterface.OnClickListener() { // from class: X.06lw
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                dialogInterface.cancel();
                            }
                        });
                        builder.LJII();
                    }
                } else {
                    LiveDialog.Builder builder2 = new LiveDialog.Builder(context, 4);
                    builder2.LJFF(R.string.__res_0x7f1193da);
                    builder2.LIZIZ(0, R.string.__res_0x7f11ad23, new ACListenerS532S0100000_3(context, 10));
                    builder2.LIZIZ(1, R.string.__res_0x7f11921e, new DialogInterface.OnClickListener() { // from class: X.06lx
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            dialogInterface.cancel();
                        }
                    });
                    builder2.LJII();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarLiteCommerceBehavior.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarLiteCommerceBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarLiteCommerceBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
