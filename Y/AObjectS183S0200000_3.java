package Y;

import X.C1485210odw;
import X.C1486070ofK;
import X.C1548105v2;
import X.C1686506cG;
import X.C1687606cR;
import X.C1689906co;
import X.C1780006rL;
import X.C1862007Ax;
import X.C1867007Cv;
import X.C1GQ6;
import X.InterfaceC1473450oKy;
import X.InterfaceC1528805rv;
import X.InterfaceC1811306wO;
import X.InterfaceC1865507Cg;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.broadcast.interact.AnchorPortraitInteractionFragment;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubble;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubbleManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.BubbleController;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.UnFollowParams;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public class AObjectS183S0200000_3 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object invoke$2(AObjectS183S0200000_3 aObjectS183S0200000_3, Object obj) {
        return ((AnchorPortraitInteractionFragment) aObjectS183S0200000_3.l0).lambda$holdCommonWidgetStyle$21((IMicRoomService) aObjectS183S0200000_3.l1, (CallScope) obj);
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
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS183S0200000_3 aObjectS183S0200000_3, Object obj) {
        final C1780006rL c1780006rL = (C1780006rL) aObjectS183S0200000_3.l0;
        C1GQ6 c1gq6 = (C1GQ6) aObjectS183S0200000_3.l1;
        c1780006rL.getClass();
        ((DelegateWidgetLoadTaskScheduler) obj).scheduleP1WidgetLoadTask(c1gq6, new IWidgetVisibilityControl() { // from class: X.06rM
            @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
            public final void setWidgetInVisible() {
                UIUtils.setViewVisibility(c1780006rL.contentView, 4);
            }

            @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
            public final void setWidgetVisible() {
                UIUtils.setViewVisibility(c1780006rL.contentView, 0);
            }
        });
        return null;
    }

    public static final Object invoke$1(AObjectS183S0200000_3 aObjectS183S0200000_3, Object obj) {
        C1867007Cv c1867007Cv = (C1867007Cv) aObjectS183S0200000_3.l0;
        View view = (View) aObjectS183S0200000_3.l1;
        c1867007Cv.getClass();
        c1867007Cv.LIZLLL(view.getContext(), (String) obj, false);
        return null;
    }

    public static final Object invoke$3(AObjectS183S0200000_3 aObjectS183S0200000_3, Object obj) {
        C1548105v2 c1548105v2 = (C1548105v2) aObjectS183S0200000_3.l0;
        InterfaceC1528805rv interfaceC1528805rv = (InterfaceC1528805rv) aObjectS183S0200000_3.l1;
        IMessageManager iMessageManager = (IMessageManager) obj;
        c1548105v2.c = iMessageManager;
        c1548105v2.LIZ(interfaceC1528805rv, iMessageManager);
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS183S0200000_3 aObjectS183S0200000_3, Object obj) {
        BubbleController bubbleController;
        C1862007Ax c1862007Ax = (C1862007Ax) aObjectS183S0200000_3.l0;
        InterfaceC1865507Cg interfaceC1865507Cg = (InterfaceC1865507Cg) aObjectS183S0200000_3.l1;
        c1862007Ax.getClass();
        InterfaceC1811306wO interfaceC1811306wOCf0 = ((InterfaceC1473450oKy) obj).cf0(interfaceC1865507Cg.getView(), interfaceC1865507Cg.getView().LJIIIZ, new ToolbarBubble(c1862007Ax.k, c1862007Ax.I), new AObjectS324S0200000_3(c1862007Ax, interfaceC1865507Cg, 2));
        if ((interfaceC1811306wOCf0 instanceof ToolbarBubbleManager.BubbleInfo) && (bubbleController = c1862007Ax.Z) != null) {
            bubbleController.LIZ((ToolbarBubbleManager.BubbleInfo) interfaceC1811306wOCf0, interfaceC1865507Cg);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS183S0200000_3 aObjectS183S0200000_3, Object obj) {
        C1485210odw c1485210odw = (C1485210odw) aObjectS183S0200000_3.l0;
        Context context = (Context) aObjectS183S0200000_3.l1;
        UnFollowParams.Builder builderUnFollowParams = IMiddlewareUserCenter.CC.unFollowParams();
        builderUnFollowParams.setUserId(c1485210odw.getUserIdString());
        builderUnFollowParams.setSecUserId(c1485210odw.LJ);
        UnFollowParams.Builder builder = builderUnFollowParams;
        builder.setRoomId(c1485210odw.LIZJ);
        builder.setFromLabel(c1485210odw.LIZLLL);
        builder.setFollowStatus(c1485210odw.LJFF);
        builder.setExtraParams(c1485210odw.LJII);
        builder.setActivity((Activity) context);
        builder.LJI = ((Boolean) obj).booleanValue();
        return builder.build();
    }

    public static final Object invoke$6(AObjectS183S0200000_3 aObjectS183S0200000_3, Object obj) {
        OfficialChannelInfo officialChannelInfo;
        C1686506cG c1686506cG = (C1686506cG) aObjectS183S0200000_3.l0;
        User user = (User) aObjectS183S0200000_3.l1;
        Boolean bool = (Boolean) obj;
        c1686506cG.getClass();
        if (C1689906co.LIZ().booleanValue()) {
            C1687606cR.LIZ(c1686506cG.dataCenter).Yk1(bool.booleanValue());
        }
        if (bool.booleanValue()) {
            c1686506cG.i.setVisibility(8);
            Room room = c1686506cG.c;
            if (room != null && (officialChannelInfo = room.officialChannelInfo) != null && officialChannelInfo.backupRoomId != room.getId()) {
                c1686506cG.k.setVisibility(0);
            }
            c1686506cG.Ig((int) UIUtils.dip2Px(c1686506cG.getContext(), 12.0f));
        }
        if (UserIdCompat.CC.compareEqual(((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).getCurrentUserIdStr(), user.getIdStr())) {
            c1686506cG.i.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public AObjectS183S0200000_3(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
