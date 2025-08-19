package com.bytedance.android.live.broadcast.anchorshow;

import X.AbstractC1128204Mr;
import X.C078W;
import X.C0XNL;
import X.C1888507Lc;
import X.C2359291HGy;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ToolbarAnchorShowBehavior implements C078W {
    public final Context a;
    public DataCenter b;
    public final Lazy c;
    public final Lazy d;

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
            OperateMonitor.onClick(view, ToolbarAnchorShowBehavior.class.getName());
            LIZ(this, view);
        }
    }

    public ToolbarAnchorShowBehavior(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(2));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 6));
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        String idString;
        User owner;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[3];
        Room room = (Room) this.d.getValue();
        String idStr = null;
        if (room != null && (owner = room.getOwner()) != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        pairArr[0] = TuplesKt.to("anchor_id", String.valueOf(idString));
        pairArr[1] = TuplesKt.to("enter_from", "live_morepanel");
        Room room2 = (Room) this.d.getValue();
        if (room2 != null) {
            idStr = room2.getIdStr();
        }
        pairArr[2] = TuplesKt.to("room_id", String.valueOf(idStr));
        iLiveLoggerLIZLLL.sendLog("livesdk_anchor_programlist_show", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
    }

    public static void LIZ(ToolbarAnchorShowBehavior toolbarAnchorShowBehavior, View v) {
        String idString;
        User owner;
        toolbarAnchorShowBehavior.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        Object value = toolbarAnchorShowBehavior.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Uri uri = Uri.parse(new UrlBuilder((String) value).build());
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(toolbarAnchorShowBehavior.a, uri);
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[3];
        Room room = (Room) toolbarAnchorShowBehavior.d.getValue();
        String idStr = null;
        if (room != null && (owner = room.getOwner()) != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        pairArr[0] = TuplesKt.to("anchor_id", String.valueOf(idString));
        pairArr[1] = TuplesKt.to("enter_from", "live_morepanel");
        Room room2 = (Room) toolbarAnchorShowBehavior.d.getValue();
        if (room2 != null) {
            idStr = room2.getIdStr();
        }
        pairArr[2] = TuplesKt.to("room_id", String.valueOf(idStr));
        iLiveLoggerLIZLLL.sendLog("livesdk_anchor_programlist_click", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + toolbarAnchorShowBehavior.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.anc98.ToolbarAnchorShowBehavior", "com_bytedance_android_live_broadcast_anchorshow_ToolbarAnchorShowBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
