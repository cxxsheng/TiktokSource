package Y;

import X.AbstractC18572079b;
import X.C07CP;
import X.C1806106vY;
import X.C1862007Ax;
import X.C2238731Cd2;
import X.InterfaceC1865507Cg;
import android.view.View;
import android.widget.TextView;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarMoreDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.BubbleController;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.utils.MorePanelBubbleAlog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class AObjectS324S0200000_3 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object invoke$0(AObjectS324S0200000_3 aObjectS324S0200000_3) {
        return LiveToolbarMoreDialog.lambda$loadToolbarButton$6((View) aObjectS324S0200000_3.l0, (TextView) aObjectS324S0200000_3.l1);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS324S0200000_3 aObjectS324S0200000_3) {
        AbstractC18572079b abstractC18572079b = (AbstractC18572079b) aObjectS324S0200000_3.l0;
        ToolbarButton toolbarButton = (ToolbarButton) aObjectS324S0200000_3.l1;
        abstractC18572079b.getClass();
        return Boolean.valueOf(C1806106vY.LIZ.LIZLLL(toolbarButton.extended(), abstractC18572079b.LJII()));
    }

    public static final Object invoke$3(AObjectS324S0200000_3 aObjectS324S0200000_3) {
        AbstractC18572079b abstractC18572079b = (AbstractC18572079b) aObjectS324S0200000_3.l0;
        ToolbarButton toolbarButton = (ToolbarButton) aObjectS324S0200000_3.l1;
        abstractC18572079b.getClass();
        return Boolean.valueOf(C1806106vY.LIZ.LIZLLL(toolbarButton.extended(), abstractC18572079b.LJII()));
    }

    public static final Object invoke$4(AObjectS324S0200000_3 aObjectS324S0200000_3) {
        AbstractC18572079b abstractC18572079b = (AbstractC18572079b) aObjectS324S0200000_3.l0;
        DataCenter dataCenter = (DataCenter) aObjectS324S0200000_3.l1;
        abstractC18572079b.getClass();
        C2238731Cd2.LIZ(abstractC18572079b.f1240m, new AObjectS486S0100000_3(dataCenter, 27));
        return null;
    }

    public static final Object invoke$2(AObjectS324S0200000_3 aObjectS324S0200000_3) {
        C1862007Ax c1862007Ax = (C1862007Ax) aObjectS324S0200000_3.l0;
        InterfaceC1865507Cg bubble = (InterfaceC1865507Cg) aObjectS324S0200000_3.l1;
        BubbleController bubbleController = c1862007Ax.Z;
        if (bubbleController != null) {
            Intrinsics.checkNotNullParameter(bubble, "bubble");
            MorePanelBubbleAlog.SimpleAlogArgsBuilder simpleAlogArgsBuilder = new MorePanelBubbleAlog.SimpleAlogArgsBuilder();
            simpleAlogArgsBuilder.LIZLLL(bubbleController.LIZIZ);
            simpleAlogArgsBuilder.LIZJ("回调气泡点击");
            MorePanelBubbleAlog.LIZ(simpleAlogArgsBuilder.LIZIZ());
            C07CP callback = bubble.getCallback();
            if (callback != null) {
                callback.LIZIZ(bubble);
            }
        }
        return Unit.INSTANCE;
    }

    public AObjectS324S0200000_3(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
