package X;

import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06jF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1729806jF {
    public final DataCenter LIZ;
    public final View LIZIZ;
    public long LIZJ;
    public float LIZLLL;
    public final Lazy LJ;

    public final IPlayerProgressService LIZ() {
        return (IPlayerProgressService) this.LJ.getValue();
    }

    public final long LIZJ() {
        Long totalTimeInContext;
        IPlayerProgressService iPlayerProgressServiceLIZ = LIZ();
        if (iPlayerProgressServiceLIZ != null && (totalTimeInContext = iPlayerProgressServiceLIZ.getTotalTimeInContext()) != null) {
            return totalTimeInContext.longValue();
        }
        return 0L;
    }

    public final long LIZIZ() {
        C1718006hL c1718006hLProvideContext;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtDl1;
        IPlayerProgressService iPlayerProgressServiceLIZ = LIZ();
        if (iPlayerProgressServiceLIZ != null && (c1718006hLProvideContext = iPlayerProgressServiceLIZ.provideContext(this.LIZ)) != null && (interfaceC1162204ZtDl1 = c1718006hLProvideContext.dl1()) != null) {
            return interfaceC1162204ZtDl1.getValue().longValue();
        }
        return 0L;
    }

    public C1729806jF(Context context, View contentView, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.LIZ = dataCenter;
        this.LIZIZ = contentView;
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "MatchRoomGestureHelper_<init>_mainHandler");
        this.LJ = C18444074d.LIZ(new ALambdaS834S0100000_3(this, 310));
    }
}
