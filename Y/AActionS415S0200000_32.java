package Y;

import X.AbstractC1443570nYm;
import X.AbstractC1622330sD6;
import X.AbstractC1642460sjZ;
import X.C1578520r4R;
import X.C1578600r4Z;
import X.C1578640r4d;
import X.C1578980r5B;
import X.C1579790r6U;
import X.C1580390r7S;
import X.C1581660r9V;
import X.C1594600rUN;
import X.C1603680rj1;
import X.C1622410sDE;
import X.C1627200sKx;
import X.C1627380sLF;
import X.InterfaceC1579000r5D;
import X.InterfaceC1594680rUV;
import X.InterfaceC1602710rhS;
import X.InterfaceC1602720rhT;
import X.InterfaceC1608350rqY;
import X.InterfaceC1620250s9k;
import X.InterfaceC1620440sA3;
import X.InterfaceC1622440sDH;
import X.InterfaceC1622660sDd;
import X.InterfaceC1622790sDq;
import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.livesdk.arch.intercept.InterceptType;
import com.bytedance.android.livesdk.arch.task.CheckShowTask;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ChatChannelLinkStateController;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelInviteButtonWidget;
import com.bytedance.android.livesdk.interactivity.like.DiggWidget;
import com.bytedance.android.livesdk.interactivity.like.DiggWidget$prepareViewOnLoad$doubleLikeListener$1;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class AActionS415S0200000_32 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Action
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
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
            case 19:
                run$19(this);
                break;
            case 20:
                run$20(this);
                break;
            case 21:
                run$21(this);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                run$22(this);
                break;
        }
    }

    public static final void run$0(AActionS415S0200000_32 aActionS415S0200000_32) {
        ((InterfaceC1602720rhT) aActionS415S0200000_32.l0).LIZ((InterfaceC1602710rhS) aActionS415S0200000_32.l1);
    }

    public static final void run$1(AActionS415S0200000_32 aActionS415S0200000_32) {
        ((IAssetsManager) aActionS415S0200000_32.l0).jd((C1603680rj1) aActionS415S0200000_32.l1);
    }

    public static final void run$10(AActionS415S0200000_32 aActionS415S0200000_32) {
        ((InterfaceC1579000r5D) aActionS415S0200000_32.l0).Sr0(((ChatChannelLinkStateController) aActionS415S0200000_32.l1).h);
    }

    public static final void run$12(AActionS415S0200000_32 aActionS415S0200000_32) {
        ((DataCenter) aActionS415S0200000_32.l0).removeObserver((Observer) aActionS415S0200000_32.l1);
    }

    public static final void run$14(AActionS415S0200000_32 aActionS415S0200000_32) {
        InterfaceC1579000r5D interfaceC1579000r5D = ((C1578600r4Z) aActionS415S0200000_32.l0).c;
        if (interfaceC1579000r5D != null) {
            interfaceC1579000r5D.Sr0((C1578640r4d) aActionS415S0200000_32.l1);
        }
    }

    public static final void run$16(AActionS415S0200000_32 aActionS415S0200000_32) {
        DataCenter dataCenter = ((ChatChannelInviteButtonWidget) aActionS415S0200000_32.l0).dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver((Observer) aActionS415S0200000_32.l1);
        }
    }

    public static final void run$2(AActionS415S0200000_32 aActionS415S0200000_32) {
        ((ArrayList) ((AbstractC1622330sD6) aActionS415S0200000_32.l0).LIZIZ).remove((InterfaceC1622790sDq) aActionS415S0200000_32.l1);
    }

    public static final void run$20(AActionS415S0200000_32 aActionS415S0200000_32) {
        ((InterfaceC1579000r5D) aActionS415S0200000_32.l0).Sr0((C1580390r7S) aActionS415S0200000_32.l1);
    }

    public static final void run$21(AActionS415S0200000_32 aActionS415S0200000_32) {
        ((InterfaceC1579000r5D) aActionS415S0200000_32.l0).Sr0((C1578980r5B) aActionS415S0200000_32.l1);
    }

    public static final void run$22(AActionS415S0200000_32 aActionS415S0200000_32) {
        ((AbstractC1642460sjZ) aActionS415S0200000_32.l0).LIZ.remove(aActionS415S0200000_32.l1);
    }

    public static final void run$4(AActionS415S0200000_32 aActionS415S0200000_32) {
        ((C1622410sDE) aActionS415S0200000_32.l0).LIZJ((InterfaceC1622440sDH) aActionS415S0200000_32.l1);
    }

    public static final void run$6(AActionS415S0200000_32 aActionS415S0200000_32) {
        ((C1627380sLF) aActionS415S0200000_32.l0).c.remove(aActionS415S0200000_32.l1);
    }

    public static final void run$9(AActionS415S0200000_32 aActionS415S0200000_32) {
        ((InterfaceC1620440sA3) aActionS415S0200000_32.l0).d8((InterfaceC1620250s9k) aActionS415S0200000_32.l1);
    }

    public static final void run$11(AActionS415S0200000_32 aActionS415S0200000_32) {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        Context context = (Context) aActionS415S0200000_32.l0;
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.removeObserver(((ChatChannelLinkStateController) aActionS415S0200000_32.l1).i);
        }
    }

    public static final void run$13(AActionS415S0200000_32 aActionS415S0200000_32) {
        ((Disposable) aActionS415S0200000_32.l0).dispose();
        Disposable disposable = (Disposable) aActionS415S0200000_32.l1;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static final void run$15(AActionS415S0200000_32 aActionS415S0200000_32) {
        InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ((RoomContext) aActionS415S0200000_32.l0);
        if (interfaceC1579000r5DLIZIZ != null) {
            interfaceC1579000r5DLIZIZ.Sr0((C1581660r9V) aActionS415S0200000_32.l1);
        }
    }

    public static final void run$17(AActionS415S0200000_32 aActionS415S0200000_32) {
        InterfaceC1608350rqY interfaceC1608350rqYWh = ((DiggWidget) aActionS415S0200000_32.l0).wh();
        if (interfaceC1608350rqYWh != null) {
            interfaceC1608350rqYWh.Zz0((DiggWidget$prepareViewOnLoad$doubleLikeListener$1) aActionS415S0200000_32.l1);
        }
    }

    public static final void run$18(AActionS415S0200000_32 aActionS415S0200000_32) {
        ((Disposable) aActionS415S0200000_32.l0).dispose();
        SimpleDraweeView simpleDraweeView = ((DiggWidget) aActionS415S0200000_32.l1).e;
        if (simpleDraweeView != null) {
            simpleDraweeView.setController(null);
        }
    }

    public static final void run$19(AActionS415S0200000_32 aActionS415S0200000_32) {
        C1594600rUN c1594600rUN = (C1594600rUN) aActionS415S0200000_32.l0;
        InterfaceC1594680rUV launcher = (InterfaceC1594680rUV) aActionS415S0200000_32.l1;
        c1594600rUN.getClass();
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        if (((ArrayList) c1594600rUN.LIZJ).remove(launcher)) {
            launcher.onUnload();
        }
    }

    public static final void run$3(AActionS415S0200000_32 aActionS415S0200000_32) {
        AbstractC1622330sD6 abstractC1622330sD6 = (AbstractC1622330sD6) aActionS415S0200000_32.l0;
        InterfaceC1622660sDd plugin = (InterfaceC1622660sDd) aActionS415S0200000_32.l1;
        abstractC1622330sD6.getClass();
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        ((ArrayList) abstractC1622330sD6.LIZJ).remove(plugin);
    }

    public static final void run$7(AActionS415S0200000_32 aActionS415S0200000_32) {
        IMessageManager iMessageManager = (IMessageManager) aActionS415S0200000_32.l0;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(new C1627200sKx((Function1) aActionS415S0200000_32.l1));
        }
    }

    public static final void run$8(AActionS415S0200000_32 aActionS415S0200000_32) {
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) aActionS415S0200000_32.l0;
        Intrinsics.checkNotNull(abstractC1443570nYm);
        InterfaceC1579000r5D interfaceC1579000r5D = (InterfaceC1579000r5D) C1579790r6U.LIZIZ(abstractC1443570nYm);
        if (interfaceC1579000r5D != null) {
            interfaceC1579000r5D.Sr0((C1578520r4R) aActionS415S0200000_32.l1);
        }
    }

    public static final void run$5(AActionS415S0200000_32 aActionS415S0200000_32) {
        CheckShowTask checkShowTask = (CheckShowTask) aActionS415S0200000_32.l0;
        InterfaceC1622790sDq interfaceC1622790sDq = (InterfaceC1622790sDq) aActionS415S0200000_32.l1;
        checkShowTask.getClass();
        if (interfaceC1622790sDq.getIdentity() == InterceptType.BizCheck) {
            Disposable disposable = checkShowTask.LJFF;
            if (disposable != null && (!disposable.isDisposed())) {
                disposable.dispose();
            }
            checkShowTask.LJFF = null;
        }
    }

    public AActionS415S0200000_32(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
