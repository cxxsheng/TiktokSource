package X;

import com.ss.android.ugc.aweme.commerce.sdk.orderlogistics.model.OrderLogisticsData;
import com.ss.android.ugc.aweme.commerce.sdk.profile.OrderMessageType;
import com.ss.android.ugc.aweme.commerce.sdk.profile.OrderStatusCode;
import com.ss.android.ugc.aweme.commercialize.model.OrderMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Axy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2200751Axy {
    public static final OrderMessage LIZ(OrderLogisticsData orderLogisticsData) {
        OrderStatusCode orderStatusCode;
        Intrinsics.checkNotNullParameter(orderLogisticsData, "<this>");
        OrderMessage orderMessage = new OrderMessage();
        String strLIZIZ = orderLogisticsData.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        orderMessage.setToastContent(strLIZIZ);
        String toastContent = orderMessage.getToastContent();
        if (toastContent != null && toastContent.length() != 0) {
            orderStatusCode = OrderStatusCode.SHOW;
        } else {
            orderStatusCode = OrderStatusCode.HIDE;
        }
        orderMessage.setStatusCode(Integer.valueOf(orderStatusCode.ordinal()));
        orderMessage.setMsgType(Integer.valueOf(OrderMessageType.ORDER.getValue()));
        orderMessage.setUpdateime(System.currentTimeMillis());
        return orderMessage;
    }

    public static final void LIZIZ(OrderMessage orderMessage, OrderMessage msg) {
        Intrinsics.checkNotNullParameter(orderMessage, "<this>");
        Intrinsics.checkNotNullParameter(msg, "msg");
        orderMessage.setStatusCode(msg.getStatusCode());
        orderMessage.setToastContent(msg.getToastContent());
        orderMessage.setUpdateime(msg.getUpdateime());
    }
}
