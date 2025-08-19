package com.bytedance.android.live.broadcast.widget;

import X.C06RT;
import X.C078W;
import X.C1673506aA;
import X.C1795106tm;
import X.InterfaceC1485280oe3;
import Y.AObjectS143S0100000_3;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.viewmodel.StarGraphViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class StarGraphTaskWidget extends LiveRecyclableWidget {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(9));

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    public final String Ig() {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return currentUserIdStr;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        C06RT c06rtLIZJ = C1673506aA.LIZJ();
        ExtendedToolbarButton extendedToolbarButtonExtended = ToolbarButton.STAR_GRAPH.extended();
        Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
        final ALambdaS834S0100000_3 aLambdaS834S0100000_3 = new ALambdaS834S0100000_3(this, 14);
        final ALambdaS834S0100000_3 aLambdaS834S0100000_32 = new ALambdaS834S0100000_3(this, 15);
        c06rtLIZJ.LIZIZ(extendedToolbarButtonExtended, new C078W(aLambdaS834S0100000_3, aLambdaS834S0100000_32) { // from class: X.06Pe
            public final Function0<Unit> a;
            public final Function0<Boolean> b;

            @Override // X.C078W
            public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
            }

            @Override // X.C078W
            public final /* synthetic */ void LLLLLLIL(View view, DataCenter dataCenter) {
                IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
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
            public final boolean showRedDot() {
                return this.b.invoke().booleanValue();
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C1644306Pe.class.getName());
                    LIZ(this, view);
                }
            }

            {
                Intrinsics.checkNotNullParameter(aLambdaS834S0100000_3, "delegate");
                Intrinsics.checkNotNullParameter(aLambdaS834S0100000_32, "getRedDot");
                this.a = aLambdaS834S0100000_3;
                this.b = aLambdaS834S0100000_32;
            }

            public static void LIZ(C1644306Pe c1644306Pe, View view) {
                String simpleName;
                c1644306Pe.a.invoke();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c1644306Pe.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.StarGraphTaskWidget$ToolbarStarGraphBehavior", "com_bytedance_android_live_broadcast_widget_StarGraphTaskWidget$ToolbarStarGraphBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ((StarGraphViewModel) this.b.getValue()).g.observe(this, new AObjectS143S0100000_3(this, 3));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Long lValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("room mode: ");
        LiveMode streamType = null;
        Room room = (Room) this.dataCenter.get("data_room", (String) null);
        if (room != null) {
            lValueOf = Long.valueOf(room.getLiveRoomMode());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", setting: ");
        C1795106tm c1795106tm = new SSettingKey<Boolean>() { // from class: X.06tm
            {
                Boolean bool = Boolean.TRUE;
            }
        };
        sb.append(c1795106tm.getValue());
        ALogger.i("StarGraphTaskWidget", StringBuilderCache.release(sb));
        Room room2 = (Room) this.dataCenter.get("data_room", (String) null);
        if (room2 != null) {
            streamType = room2.getStreamType();
        }
        if (streamType == LiveMode.SCREEN_RECORD && c1795106tm.getValue().booleanValue()) {
            ((StarGraphViewModel) this.b.getValue()).Zk1(Ig());
        }
    }
}
