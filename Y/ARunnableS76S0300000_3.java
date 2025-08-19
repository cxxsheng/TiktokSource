package Y;

import X.AbstractC1602990rhu;
import X.C077E;
import X.C078A;
import X.C078V;
import X.C078W;
import X.C1817206xL;
import X.C1862007Ax;
import X.InterfaceC1673906aE;
import android.content.Context;
import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.bl.PlatformMessageHelper;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveFeaturePanelToolbarBehaviorFactory;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.AudienceMoreShareGuider;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarGroupPurchaseAudienceBehavior;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ARunnableS76S0300000_3 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final void run$1(ARunnableS76S0300000_3 aRunnableS76S0300000_3) {
        ((AbsInteractionFragment) aRunnableS76S0300000_3.l0).lambda$onEnterRoomUpdate$65((IMessageManager) aRunnableS76S0300000_3.l1, (EnterRoomExtra) aRunnableS76S0300000_3.l2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$6(ARunnableS76S0300000_3 aRunnableS76S0300000_3) {
        ((PlatformMessageHelper) aRunnableS76S0300000_3.l0).addFollowGuideMessage((Room) aRunnableS76S0300000_3.l1, (AbstractC1602990rhu) aRunnableS76S0300000_3.l2);
    }

    public static final void run$2(ARunnableS76S0300000_3 aRunnableS76S0300000_3) {
        InterfaceC1673906aE interfaceC1673906aE = (InterfaceC1673906aE) aRunnableS76S0300000_3.l0;
        Context context = (Context) aRunnableS76S0300000_3.l1;
        DataCenter dataCenter = (DataCenter) aRunnableS76S0300000_3.l2;
        interfaceC1673906aE.LIZJ(new C1862007Ax(context, dataCenter), ToolbarButton.MORE);
    }

    public static final void run$3(ARunnableS76S0300000_3 aRunnableS76S0300000_3) {
        C077E c077e = (C077E) aRunnableS76S0300000_3.l0;
        InterfaceC1673906aE interfaceC1673906aE = (InterfaceC1673906aE) aRunnableS76S0300000_3.l1;
        Context context = (Context) aRunnableS76S0300000_3.l2;
        c077e.getClass();
        interfaceC1673906aE.LIZJ(new ToolbarGroupPurchaseAudienceBehavior(context), ToolbarButton.GROUP_PURCHASE_AUDIENCE);
    }

    public static final void run$4(ARunnableS76S0300000_3 aRunnableS76S0300000_3) {
        C078W openPlatformBehavior;
        Context context = (Context) aRunnableS76S0300000_3.l0;
        DataCenter dataCenter = (DataCenter) aRunnableS76S0300000_3.l1;
        InterfaceC1673906aE interfaceC1673906aE = (InterfaceC1673906aE) aRunnableS76S0300000_3.l2;
        if (LiveFlavorUtils.isDouyinOrHuoshan && (openPlatformBehavior = ((IInteractGameService) ServiceManager.getService(IInteractGameService.class)).getOpenPlatformBehavior(context, dataCenter, LiveFeaturePanelToolbarBehaviorFactory.LIZ, new C078A() { // from class: X.0789
        })) != null) {
            interfaceC1673906aE.LIZIZ(ToolbarButton.INTERACT_GAME.extended(), openPlatformBehavior);
        }
    }

    public static final void run$0(ARunnableS76S0300000_3 aRunnableS76S0300000_3) {
        View view = (View) aRunnableS76S0300000_3.l0;
        int[] iArr = (int[]) aRunnableS76S0300000_3.l1;
        View view2 = (View) aRunnableS76S0300000_3.l2;
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
        rect.left -= iArr[0];
        rect.top -= iArr[1];
        rect.right += iArr[2];
        rect.bottom += iArr[3];
        view2.setTouchDelegate(new TouchDelegate(rect, view));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("expendTouchArea, parent:");
        sb.append(view2);
        sb.append(", view:");
        sb.append(view);
        ALogger.d("MultiLinkViewUtil", StringBuilderCache.release(sb));
    }

    public static final void run$5(ARunnableS76S0300000_3 aRunnableS76S0300000_3) {
        C1862007Ax c1862007Ax = (C1862007Ax) aRunnableS76S0300000_3.l0;
        DataCenter dataCenter = (DataCenter) aRunnableS76S0300000_3.l1;
        View view = (View) aRunnableS76S0300000_3.l2;
        c1862007Ax.getClass();
        if (C1817206xL.LIZ(dataCenter)) {
            ALogger.i("AudienceMoreShareGuider", "share disable.");
            return;
        }
        AudienceMoreShareGuider audienceMoreShareGuider = new AudienceMoreShareGuider(c1862007Ax.f1242J, view);
        c1862007Ax.f1244X = audienceMoreShareGuider;
        audienceMoreShareGuider.LJI = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZ = audienceMoreShareGuider.LJII.LIZ();
        Intrinsics.checkNotNullExpressionValue(lLIZ, "getValue(...)");
        if (jCurrentTimeMillis - lLIZ.longValue() < 86400000) {
            ALogger.i(audienceMoreShareGuider.LIZJ, "day limit");
        } else {
            audienceMoreShareGuider.LIZIZ();
        }
    }

    public ARunnableS76S0300000_3(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj3;
        this.l2 = obj2;
    }

    public ARunnableS76S0300000_3(Context context, C078V c078v, DataCenter dataCenter, int i) {
        this.$t = i;
        if (2 - i != 0) {
            this.l0 = context;
            this.l1 = dataCenter;
            this.l2 = c078v;
        } else {
            this.l0 = c078v;
            this.l1 = context;
            this.l2 = dataCenter;
        }
    }
}
