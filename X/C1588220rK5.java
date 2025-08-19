package X;

import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IRoomMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$MessageModelType;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.listener.ShowArea;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rK5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588220rK5 extends AbstractC1588240rK7 implements InterfaceC1588520rKZ {
    public static final /* synthetic */ int e = 0;
    public final PluginProperty<String> b = new PluginProperty<>("live_public_screen_config_notify_state", String.class);
    public boolean c;
    public int d;

    @Override // X.InterfaceC1588520rKZ
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1588520rKZ
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1588520rKZ
    public final void LJFF(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.InterfaceC1588520rKZ
    public final void LJIIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
    }

    @Override // X.AbstractC1588240rK7
    public final void LJIILLIIL() {
        Intrinsics.checkNotNullParameter(this, "listener");
        InterfaceC1588250rK8 interfaceC1588250rK8 = this.a;
        if (interfaceC1588250rK8 != null) {
            interfaceC1588250rK8.tb0(this);
        }
    }

    @Override // X.InterfaceC1588520rKZ
    public final void LJIIL(AbstractC1587520rIx<?> message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.InterfaceC1588520rKZ
    public final void LJI(IBaseLiveMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.c && (message instanceof IRoomMessage) && message.isFromFirstRequest()) {
            IRoomMessage iRoomMessage = (IRoomMessage) message;
            if (iRoomMessage.getRoomMessageType() == 0) {
                int iLIZ = C1587660rJB.LIZ(R.color.__res_0x7f061ff4);
                PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType = PublicScreenConfig$MessageModelType.ROOM_MESSAGE;
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ac59);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                C1586700rHd c1586700rHdLIZ = C1578450r4K.LIZ(null, PSMessageAction.SYSTEM, publicScreenConfig$MessageModelType, null, Integer.valueOf(iLIZ), strLJJIII, false, false, false);
                InterfaceC1585630rFu interfaceC1585630rFuLJIILJJIL = LJIILJJIL();
                if (interfaceC1585630rFuLJIILJJIL != null) {
                    interfaceC1585630rFuLJIILJJIL.Y8(c1586700rHdLIZ);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insert message. room message content: ");
                sb.append(iRoomMessage.getContent());
                ALogger.i("PublicScreenConfigNotifyPlugin", StringBuilderCache.release(sb));
                int i = this.d;
                if (i == 0) {
                    PluginProperty<String> pluginProperty = this.b;
                    String str = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, str);
                } else if (i == 1) {
                    PluginProperty<String> pluginProperty2 = this.b;
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, "#");
                }
                this.d++;
                this.c = false;
                InterfaceC1588250rK8 interfaceC1588250rK8 = this.a;
                if (interfaceC1588250rK8 != null) {
                    interfaceC1588250rK8.tb0(this);
                }
            }
        }
    }

    @Override // X.AbstractC1588240rK7
    public final void LJIILL(InterfaceC1585630rFu publicScreenContext) {
        InterfaceC1588250rK8 interfaceC1588250rK8;
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        String strLIZ = this.b.LIZ();
        boolean z = false;
        if (strLIZ != null && strLIZ.length() != 0) {
            if (Intrinsics.areEqual(strLIZ, "#")) {
                this.d = 2;
            } else {
                this.d = 1;
                try {
                    z = !Intrinsics.areEqual(new SimpleDateFormat("yyyy-MM-dd").format(new Date()), strLIZ);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.int.pub.plu.pub47", "olo", "java/lang/Exception", ProfileManager.VERSION);
                    SafetyGuard.ensureNotReachHere("invalid live_public_screen_config_notify_state value " + strLIZ);
                }
            }
        } else {
            this.d = 0;
            z = true;
        }
        this.c = z;
        if (z && (interfaceC1588250rK8 = this.a) != null) {
            interfaceC1588250rK8.zh0(this);
        }
        ALogger.i("PublicScreenConfigNotifyPlugin", "onLoad needNotify=" + this.c + " state=" + strLIZ + " notifyCount=" + this.d);
    }

    @Override // X.InterfaceC1588520rKZ
    public final void LJ(AbstractC1587520rIx<?> message, ShowArea showArea) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(showArea, "showArea");
    }
}
