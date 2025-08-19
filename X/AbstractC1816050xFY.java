package X;

import X.InterfaceC969410bE0;
import android.content.Context;
import android.hardware.SensorManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.AvCallViewDelegate;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.mvp.presenter.impl.AbsBaseAVCallPresenter;
import com.bytedance.android.xr.utils.SystemInteractManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xFY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1816050xFY<V extends InterfaceC969410bE0<?>> extends AbsBaseAVCallPresenter<V> implements InterfaceC1818240xJ5 {
    public boolean h;

    @Override // com.bytedance.android.xr.mvp.presenter.impl.AbsBaseAVCallPresenter, X.InterfaceC1818240xJ5
    public void LJ(boolean z) {
    }

    @Override // com.bytedance.android.xr.mvp.presenter.impl.AbsBaseAVCallPresenter, X.AbstractC1816060xFZ, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    static {
        new Object() { // from class: X.0xFc
        };
    }

    public static void LJIILIIL() {
        C1814770xDU.f3758Y.LJJIIJZLJL("200", "click_ternimal", true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1816050xFY(AvCallViewDelegate view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public final void LJIIJJI(final Function0 function0, boolean z, boolean z2) {
        String roomId;
        Boolean boolValueOf;
        XrRoomInfo xrRoomInfo;
        XrEvnModel xrEvnModel;
        XrEvnModel xrEvnModel2;
        ServerRoom serverRoom;
        Object systemService;
        SensorManager sensorManager;
        InterfaceC1814730xDQ interfaceC1814730xDQLJIIIIZZ = LJIIIIZZ();
        if (interfaceC1814730xDQLJIIIIZZ != null) {
            interfaceC1814730xDQLJIIIIZZ.LJIIIZ();
        }
        Lazy<SystemInteractManager> lazy = SystemInteractManager.LJIIIIZZ;
        SystemInteractManager systemInteractManagerLIZ = C1812620xA1.LIZ();
        C1816080xFb l = this.f;
        systemInteractManagerLIZ.getClass();
        Intrinsics.checkNotNullParameter(l, "l");
        ((ArrayList) systemInteractManagerLIZ.LIZJ).remove(l);
        if (((ArrayList) systemInteractManagerLIZ.LIZJ).size() == 0) {
            Context context = XQContext.INSTANCE.getContext();
            if (context != null) {
                systemService = context.getSystemService("sensor");
            } else {
                systemService = null;
            }
            if ((systemService instanceof SensorManager) && (sensorManager = (SensorManager) systemService) != null) {
                sensorManager.unregisterListener(systemInteractManagerLIZ.LJ);
            }
        }
        LJIIJ();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releaseView roomId= ");
        XrRoomInfo xrRoomInfo2 = this.e;
        if (xrRoomInfo2 != null && (serverRoom = xrRoomInfo2.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        sb.append(roomId);
        sb.append("， cancelForEachOtherCall=");
        XrRoomInfo xrRoomInfo3 = this.e;
        if (xrRoomInfo3 != null && (xrEvnModel2 = xrRoomInfo3.LJI) != null) {
            boolValueOf = Boolean.valueOf(xrEvnModel2.getCancelForEachOtherCall());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "FusionAbsAVCallPresenter", StringBuilderCache.release(sb), 1);
        if (z && ((xrRoomInfo = this.e) == null || (xrEvnModel = xrRoomInfo.LJI) == null || !xrEvnModel.getCancelForEachOtherCall())) {
            XQContext xQContext = XQContext.INSTANCE;
            QmiHandler.removeCallbacks2(xQContext.getMainHandler(), (Runnable) this.g.getValue());
            if (z2) {
                xQContext.getMainHandler().postDelayed(new Runnable(this) { // from class: X.0xFW
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ AbstractC1816050xFY<InterfaceC969410bE0<?>> a;

                    {
                        this.a = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((Runnable) this.a.g.getValue()).run();
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                }, 1000L);
            } else {
                xQContext.getMainHandler().post(new Runnable(this) { // from class: X.0xFX
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ AbstractC1816050xFY<InterfaceC969410bE0<?>> a;

                    {
                        this.a = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((Runnable) this.a.g.getValue()).run();
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                    }
                });
            }
        }
        this.e = null;
        C1814770xDU c1814770xDU = C1814770xDU.f3758Y;
        c1814770xDU.getClass();
        c1814770xDU.d.remove(this);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "FusionAbsAVCallPresenter", "releaseView(),release view", 1);
    }
}
