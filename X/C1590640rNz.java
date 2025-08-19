package X;

import android.view.View;
import com.bytedance.android.live.base.model.message.IRoomNoticeMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.pin.PublicScreenPinType;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rNz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590640rNz implements InterfaceC1589470rM6 {
    public final /* synthetic */ TextMessageWidget LIZ;

    public C1590640rNz(TextMessageWidget textMessageWidget) {
        this.LIZ = textMessageWidget;
    }

    public final void LIZ(C1587740rJJ message) {
        C1590920rOR c1590920rOR;
        C1588900rLB c1588900rLB;
        TextMessageWidget textMessageWidget = this.LIZ;
        if (textMessageWidget.l != null && textMessageWidget.o.getChildAt(0) != null) {
            C1590660rO1 c1590660rO1 = textMessageWidget.l;
            PublicScreenPinType type = PublicScreenPinType.ROOM_NOTICE;
            c1590660rO1.getClass();
            Intrinsics.checkNotNullParameter(type, "type");
            InterfaceC1590650rO0 interfaceC1590650rO0 = c1590660rO1.f;
            if (interfaceC1590650rO0 != null && interfaceC1590650rO0.getType() == type) {
                C1590660rO1 c1590660rO12 = textMessageWidget.l;
                c1590660rO12.getClass();
                Intrinsics.checkNotNullParameter(message, "message");
                InterfaceC1590650rO0 interfaceC1590650rO02 = c1590660rO12.f;
                if (interfaceC1590650rO02 != null && interfaceC1590650rO02.getType() == type) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("update current. type=");
                    sb.append(type);
                    C1589570rMG.LIZ(StringBuilderCache.release(sb));
                    View childAt = c1590660rO12.b.getChildAt(0);
                    if (childAt == null) {
                        ALogger.i("PublicScreenPinContainer", "no view available");
                        return;
                    }
                    interfaceC1590650rO02.LJI(message);
                    long jLJII = interfaceC1590650rO02.LJII(new C1588970rLI(message, childAt, c1590660rO12.a, c1590660rO12.d.e.LJIIL));
                    if (jLJII <= 0) {
                        return;
                    }
                    QmiHandler.removeMessages2(c1590660rO12.LIZIZ(), 1);
                    c1590660rO12.LIZIZ().sendEmptyMessageDelayed(1, jLJII);
                    return;
                }
                return;
            }
            QmiHandler.removeMessages2(textMessageWidget.f, 5);
            textMessageWidget.f.sendEmptyMessageDelayed(5, ((IRoomNoticeMessage) message.LIZIZ).getMillsDuration());
            int iLIZLLL = textMessageWidget.r.LIZLLL();
            if (iLIZLLL < 0 || (c1590920rOR = textMessageWidget.f6663Y) == null || (c1588900rLB = textMessageWidget.p) == null) {
                return;
            }
            c1590920rOR.LIZIZ(new RunnableC1590690rO4(c1588900rLB, iLIZLLL), "NotifyItemChanged");
        }
    }
}
