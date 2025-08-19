package Y;

import X.AbstractC1587520rIx;
import X.AbstractC1616860s4H;
import X.C1578200r3v;
import X.C1594590rUM;
import X.C1636530sa0;
import X.C1636540sa1;
import X.ViewOnClickListenerC1575330qzI;
import com.bytedance.android.live.revenue.platform.network.dynamic.DynamicHostNetworkServiceImpl;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.ObservableSource;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class AObjectS511S0100000_32 implements Function0 {
    public final int $t;
    public Object l0;

    public static final Object invoke$1(AObjectS511S0100000_32 aObjectS511S0100000_32) {
        return ((LiveToolbarWidget) aObjectS511S0100000_32.l0).provide();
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
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            default:
                return null;
        }
    }

    public static final Object invoke$2(AObjectS511S0100000_32 aObjectS511S0100000_32) {
        return ((ViewOnClickListenerC1575330qzI) aObjectS511S0100000_32.l0).f3443O;
    }

    public static final Object invoke$3(AObjectS511S0100000_32 aObjectS511S0100000_32) {
        ((C1636540sa1) aObjectS511S0100000_32.l0).Kg(null, "isInteractConfigExist lazy");
        return null;
    }

    public static final Object invoke$6(AObjectS511S0100000_32 aObjectS511S0100000_32) {
        ((C1636530sa0) aObjectS511S0100000_32.l0).Kg(null, "isInteractConfigExist lazy");
        return null;
    }

    public static final Object invoke$8(AObjectS511S0100000_32 aObjectS511S0100000_32) {
        return ((DynamicHostNetworkServiceImpl) aObjectS511S0100000_32.l0).a.getService(DynamicHostNetworkServiceImpl.NetworkApi.class);
    }

    public static final Object invoke$0(AObjectS511S0100000_32 aObjectS511S0100000_32) {
        AbstractC1616860s4H abstractC1616860s4H = (AbstractC1616860s4H) aObjectS511S0100000_32.l0;
        ObservableSource observableSourceStartWith = abstractC1616860s4H.startWith((AbstractC1616860s4H) abstractC1616860s4H.getValue());
        Intrinsics.checkNotNullExpressionValue(observableSourceStartWith, "startWith(...)");
        return observableSourceStartWith;
    }

    public static final Object invoke$10(AObjectS511S0100000_32 aObjectS511S0100000_32) {
        AbstractC1587520rIx abstractC1587520rIx = (AbstractC1587520rIx) aObjectS511S0100000_32.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on show message ");
        sb.append(abstractC1587520rIx.toString());
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$11(AObjectS511S0100000_32 aObjectS511S0100000_32) {
        AbstractC1587520rIx abstractC1587520rIx = (AbstractC1587520rIx) aObjectS511S0100000_32.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("drop fold msg ");
        sb.append(abstractC1587520rIx.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$4(AObjectS511S0100000_32 aObjectS511S0100000_32) {
        C1636540sa1 c1636540sa1 = (C1636540sa1) aObjectS511S0100000_32.l0;
        if (c1636540sa1.b == null) {
            c1636540sa1.contentView.setVisibility(8);
            return null;
        }
        return null;
    }

    public static final Object invoke$5(AObjectS511S0100000_32 aObjectS511S0100000_32) {
        C1636530sa0 c1636530sa0 = (C1636530sa0) aObjectS511S0100000_32.l0;
        if (c1636530sa0.b == null) {
            c1636530sa0.contentView.setVisibility(8);
            return null;
        }
        return null;
    }

    public static final Object invoke$7(AObjectS511S0100000_32 aObjectS511S0100000_32) {
        TextMessageWidget textMessageWidget = (TextMessageWidget) aObjectS511S0100000_32.l0;
        textMessageWidget.getClass();
        return new C1594590rUM(textMessageWidget.getContext(), textMessageWidget.getMiddlewareRoomContext(), textMessageWidget.dataCenter);
    }

    public static final Object invoke$9(AObjectS511S0100000_32 aObjectS511S0100000_32) {
        AbstractC1587520rIx abstractC1587520rIx = (AbstractC1587520rIx) aObjectS511S0100000_32.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on asyncdecode: ");
        sb.append(abstractC1587520rIx.LIZIZ.toString());
        sb.append("id: ");
        sb.append(abstractC1587520rIx.LIZIZ.getMessageId());
        return StringBuilderCache.release(sb);
    }

    public static final Object invoke$12(AObjectS511S0100000_32 aObjectS511S0100000_32) {
        AbstractC1587520rIx abstractC1587520rIx = (AbstractC1587520rIx) aObjectS511S0100000_32.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("折叠区展示一条");
        sb.append(abstractC1587520rIx.LIZIZ.getMessageMethod());
        sb.append(",msgId:");
        sb.append(abstractC1587520rIx.LIZIZ.getMessageId());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(abstractC1587520rIx.LIZ);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(C1578200r3v.LIZ(abstractC1587520rIx));
        sb.append(",时间戳：");
        sb.append(abstractC1587520rIx.LIZIZ.getReceiveTime());
        return StringBuilderCache.release(sb);
    }

    public AObjectS511S0100000_32(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
