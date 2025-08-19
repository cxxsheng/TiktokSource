package Y;

import O.O;
import X.C1600870reU;
import X.C637200OsF;
import X.InterfaceC1628180sMX;
import X.InterfaceC1638720sdX;
import com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.PortraitSimpleZDanmakuWidget;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class AObjectS43S0110000_32 implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public AObjectS43S0110000_32(PortraitSimpleZDanmakuWidget portraitSimpleZDanmakuWidget, int i) {
        this.$t = i;
        this.l0 = portraitSimpleZDanmakuWidget;
    }

    public static final Object invoke$0(AObjectS43S0110000_32 aObjectS43S0110000_32, Object obj) {
        InterfaceC1638720sdX interfaceC1638720sdX = (InterfaceC1638720sdX) aObjectS43S0110000_32.l0;
        boolean z = aObjectS43S0110000_32.z1;
        InterfaceC1628180sMX it = (InterfaceC1628180sMX) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNull(interfaceC1638720sdX, "null cannot be cast to non-null type com.ss.ugc.live.sdk.message.data.IMessage");
        it.insertMessage((IMessage) interfaceC1638720sdX, z);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS43S0110000_32 aObjectS43S0110000_32, Object p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        if (!aObjectS43S0110000_32.z1) {
            try {
                C1600870reU c1600870reU = ((PortraitSimpleZDanmakuWidget) aObjectS43S0110000_32.l0).d;
                if (c1600870reU != null) {
                    c1600870reU.LIZ();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.int.zd.simplewidget.PortraitSimpleZDanmakuWidget$setDanmakuConfig$action$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C637200OsF.LIZIZ(O.C("resetLines error: ", th.getMessage()));
            }
            aObjectS43S0110000_32.z1 = true;
        }
        return Boolean.TRUE;
    }

    public AObjectS43S0110000_32(InterfaceC1638720sdX interfaceC1638720sdX, boolean z, int i) {
        this.$t = i;
        this.l0 = interfaceC1638720sdX;
        this.z1 = z;
    }
}
