package Y;

import X.AbstractC909630Zfa;
import X.C04YG;
import X.C070S;
import X.C076D;
import X.C076E;
import X.C079L;
import X.C079M;
import X.C07A5;
import X.C07UR;
import X.C07VM;
import X.C07W4;
import X.C1485210odw;
import X.C1540905ts;
import X.C1686506cG;
import X.C1686906cK;
import X.C1922307Yc;
import X.C909610ZfY;
import X.InterfaceC1950507dk;
import X.ViewOnClickListenerC1960807fP;
import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.broadcast.interact.AnchorPortraitInteractionFragment;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import com.bytedance.android.livesdk.chatroom.ui.RoomTimer;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarMoreDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.landscape.LiveLandscapeSlideConfig;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.android.livesdk.widget.schedule.LiveWidgetLoadTaskScheduler;
import com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class AObjectS296S0100000_3 implements Function1 {
    public final int $t;
    public Object l0;

    public static final Object invoke$1(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        return ((AnchorPortraitInteractionFragment) aObjectS296S0100000_3.l0).lambda$onEvent$24((InterfaceC1950507dk) obj);
    }

    public static final Object invoke$4(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        return ((AbsInteractionFragment) aObjectS296S0100000_3.l0).lambda$liveComponentLoad$13((C07A5) obj);
    }

    public static final Object invoke$7(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        return Boolean.valueOf(((LiveToolbarMoreDialog) aObjectS296S0100000_3.l0).dynamicIntercept((ToolbarButton) obj));
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            default:
                return null;
        }
    }

    public AObjectS296S0100000_3(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        ((DelegateWidgetLoadTaskScheduler) obj).setActualScheduler((LiveWidgetLoadTaskScheduler) aObjectS296S0100000_3.l0);
        return null;
    }

    public static final Object invoke$11(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        ((RoomTimer) obj).addListener(((C1686906cK) aObjectS296S0100000_3.l0).u);
        return Unit.INSTANCE;
    }

    public static final Object invoke$13(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        ((C1686506cG) aObjectS296S0100000_3.l0).Kg();
        return Unit.INSTANCE;
    }

    public static final Object invoke$16(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        ((RoomTimer) obj).addListener(((C1686506cG) aObjectS296S0100000_3.l0).v);
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        ((DelegateWidgetLoadTaskScheduler) obj).setActualScheduler(((AbsInteractionFragment) aObjectS296S0100000_3.l0).liveWidgetLoadTaskScheduler);
        return null;
    }

    public static final Object invoke$20(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        ((C1686906cK) aObjectS296S0100000_3.l0).Jg();
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        ((C1922307Yc) aObjectS296S0100000_3.l0).g = (IRoomEventHub) obj;
        return null;
    }

    public AObjectS296S0100000_3(AbsInteractionFragment absInteractionFragment, int i) {
        this.$t = i;
        if (2 - i != 0) {
            this.l0 = absInteractionFragment;
        } else {
            this.l0 = absInteractionFragment;
        }
    }

    public static final Object invoke$12(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        final C1686506cG c1686506cG = (C1686506cG) aObjectS296S0100000_3.l0;
        ((DelegateWidgetLoadTaskScheduler) obj).scheduleP1WidgetLoadTask(c1686506cG.f1208t, new IWidgetVisibilityControl() { // from class: X.06cI
            @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
            public final void setWidgetInVisible() {
                UIUtils.setViewVisibility(c1686506cG.contentView, 4);
            }

            @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
            public final void setWidgetVisible() {
                UIUtils.setViewVisibility(c1686506cG.contentView, 0);
            }
        });
        return null;
    }

    public static final Object invoke$14(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        RoomContext roomContext = (RoomContext) aObjectS296S0100000_3.l0;
        if (((Boolean) obj).booleanValue() && roomContext != null) {
            roomContext.Ln1().setValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$15(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        RoomContext roomContext = (RoomContext) aObjectS296S0100000_3.l0;
        if (((Boolean) obj).booleanValue() && roomContext != null) {
            roomContext.Ln1().setValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$17(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        RoomContext roomContext = (RoomContext) aObjectS296S0100000_3.l0;
        if (((Boolean) obj).booleanValue() && roomContext != null) {
            roomContext.un1().setValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$18(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        RoomContext roomContext = (RoomContext) aObjectS296S0100000_3.l0;
        if (((Boolean) obj).booleanValue() && roomContext != null) {
            roomContext.un1().setValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$19(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        C1686906cK c1686906cK = (C1686906cK) aObjectS296S0100000_3.l0;
        c1686906cK.getClass();
        c1686906cK.Ig(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        AbsInteractionFragment absInteractionFragment = ((C1540905ts) aObjectS296S0100000_3.l0).LIZ;
        absInteractionFragment.mGestureTouchListener.onTouch(absInteractionFragment.rootView, (MotionEvent) obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$10(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        C1485210odw c1485210odw = (C1485210odw) aObjectS296S0100000_3.l0;
        FollowParams.Builder builderFollowParams = IMiddlewareUserCenter.CC.followParams();
        builderFollowParams.setUserId(c1485210odw.getUserIdString());
        builderFollowParams.setSecUserId(c1485210odw.LJ);
        FollowParams.Builder builder = builderFollowParams;
        builder.setRoomId(c1485210odw.LIZJ);
        builder.LJI = ((Boolean) obj).booleanValue();
        builder.setExtraParams(c1485210odw.LJII);
        builder.setFromLabel(c1485210odw.LIZLLL);
        return builder.build();
    }

    public static final Object invoke$21(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        C070S c070s = (C070S) aObjectS296S0100000_3.l0;
        IFollowPair iFollowPair = (IFollowPair) obj;
        c070s.getClass();
        if (iFollowPair != null && !TextUtils.equals(iFollowPair.getUserIdString(), String.valueOf(c070s.K))) {
            c070s.zV(iFollowPair);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        ViewOnClickListenerC1960807fP viewOnClickListenerC1960807fP = (ViewOnClickListenerC1960807fP) aObjectS296S0100000_3.l0;
        Boolean bool = (Boolean) obj;
        if (viewOnClickListenerC1960807fP.f1277m && !bool.booleanValue()) {
            boolean z = true;
            if (viewOnClickListenerC1960807fP.f1276O && !viewOnClickListenerC1960807fP.e) {
                if (viewOnClickListenerC1960807fP.h < viewOnClickListenerC1960807fP.i) {
                    z = false;
                }
                viewOnClickListenerC1960807fP.xh(z);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$22(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        C909610ZfY c909610ZfY;
        C07UR c07ur = (C07UR) aObjectS296S0100000_3.l0;
        AbstractC909630Zfa it = (AbstractC909630Zfa) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        c07ur.getClass();
        String str = null;
        if ((it instanceof C909610ZfY) && (c909610ZfY = (C909610ZfY) it) != null) {
            String str2 = c07ur.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("state machine transition: current state is ");
            sb.append(((PaidSceneState) c909610ZfY.LIZ).getName());
            sb.append(", to state is ");
            sb.append(((PaidSceneState) c909610ZfY.LIZJ).getName());
            sb.append(", event is ");
            sb.append(((C07VM) c909610ZfY.LIZIZ).LIZ);
            sb.append(", effect is ");
            C07W4 c07w4 = (C07W4) c909610ZfY.LIZLLL;
            if (c07w4 != null) {
                str = c07w4.LIZ;
            }
            sb.append(str);
            ALogger.i(str2, StringBuilderCache.release(sb));
        }
        Iterator it2 = ((ArrayList) c07ur.LIZJ).iterator();
        while (it2.hasNext()) {
            ((Function1) it2.next()).invoke(it);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        C079M c079m = (C079M) aObjectS296S0100000_3.l0;
        C076E c076e = (C076E) obj;
        c079m.getClass();
        c076e.LIZ("live", "show_page");
        c076e.LIZJ.putAll(C076D.LIZJ());
        if (LiveLandscapeSlideConfig.isSettingExtEnable()) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = c079m.dataCenter;
            long j = c079m.a;
            c04yg.getClass();
            RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
            String str = "0";
            if (roomContextLIZ != null) {
                String value = roomContextLIZ.Gn1().getValue();
                roomContextLIZ.Gn1().setValue("0");
                str = value;
            }
            c076e.LIZ(str, "is_landscape_return");
            c076e.LIZ("live", "event_type");
            return null;
        }
        return null;
    }

    public static final Object invoke$8(AObjectS296S0100000_3 aObjectS296S0100000_3, Object obj) {
        C079L c079l = (C079L) aObjectS296S0100000_3.l0;
        C076E c076e = (C076E) obj;
        c079l.getClass();
        c076e.LIZ("live", "show_page");
        c076e.LIZJ.putAll(C076D.LIZJ());
        if (LiveLandscapeSlideConfig.isSettingExtEnable()) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = c079l.dataCenter;
            long j = c079l.a;
            c04yg.getClass();
            RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
            String str = "0";
            if (roomContextLIZ != null) {
                String value = roomContextLIZ.Gn1().getValue();
                roomContextLIZ.Gn1().setValue("0");
                str = value;
            }
            c076e.LIZ(str, "is_landscape_return");
            c076e.LIZ("live", "event_type");
            return null;
        }
        return null;
    }
}
