package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import X.AbstractC1128204Mr;
import X.C078W;
import X.C0XNL;
import X.C1722006hz;
import X.C1888507Lc;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C289910BHu;
import X.InterfaceC1584170rDY;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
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
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ToolbarBlockBehavior implements C078W {
    public boolean a;
    public Disposable b;
    public Room c;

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

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarBlockBehavior.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
    }

    public final void onEvent(C1722006hz event, View v) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(v, "v");
        Boolean boolLIZ = InterfaceC1584170rDY.LJI.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        boolean zBooleanValue = boolLIZ.booleanValue();
        this.a = zBooleanValue;
        v.setSelected(zBooleanValue);
    }

    public static void LIZ(ToolbarBlockBehavior toolbarBlockBehavior, View view) {
        String str;
        String simpleName;
        boolean z = !toolbarBlockBehavior.a;
        toolbarBlockBehavior.a = z;
        if (view != null) {
            view.setSelected(z);
        }
        Room room = toolbarBlockBehavior.c;
        if (room == null || !room.isMediaRoom()) {
            if (toolbarBlockBehavior.a) {
                ToastUtil.centerToast(R.string.__res_0x7f11916c);
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f11916b);
            }
        }
        PluginProperty<Boolean> pluginProperty = InterfaceC1584170rDY.LJI;
        Boolean boolValueOf = Boolean.valueOf(toolbarBlockBehavior.a);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        RxBus.LIZJ().LIZ(new C1722006hz(toolbarBlockBehavior.a, "toolbar", 2));
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("room_orientation", ProfileManager.VERSION);
        if (toolbarBlockBehavior.a) {
            str = "close";
        } else {
            str = "open";
        }
        pairArr[1] = TuplesKt.to("mute_barrage_type", str);
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "click";
        c274780Aj3.LIZIZ = "live_detail";
        iLiveLoggerLIZLLL.sendLog("livesdk_landscape_mute_gift_barrage_click", mapMapOf, Room.class, c274780Aj3);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarBlockBehavior.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarBlockBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarBlockBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        Room room = (Room) dataCenter.get("data_room", (String) null);
        this.c = room;
        Boolean boolLIZ = InterfaceC1584170rDY.LJI.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        boolean zBooleanValue = boolLIZ.booleanValue();
        this.a = zBooleanValue;
        view.setSelected(zBooleanValue);
        RxBus.LIZJ().LIZ(new C1722006hz(this.a, "toolbar", 2));
        this.b = RxBus.LIZJ().LIZIZ(C1722006hz.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, view, 85), 401));
        if (LandscapePublicScreenUtils.isSpiltMode(DataCenterExtensionsKt.isAnchor(dataCenter, false), room)) {
            MiddlewareLiveLogger.inst().sendLog("livesdk_landscape_mute_gift_barrage_show", new HashMap(), new C274780Aj3(), IRoom.class);
        }
    }
}
