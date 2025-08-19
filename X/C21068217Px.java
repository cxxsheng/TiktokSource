package X;

import android.content.Context;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.livesdk.gift.model.DSAlertInfo;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21068217Px extends AbstractC21067417Pp {
    @Override // X.AbstractC21067417Pp
    public final void LJIILL(String path, C21067617Pr request, C12M6 response) throws ApiServerException {
        ISendGiftResult iSendGiftResult;
        DSAlertInfo dsAlertInfo;
        String schemaUrl;
        DSAlertInfo dsAlertInfo2;
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        DATA data = response.LIZJ;
        if ((data instanceof ISendGiftResult) && (dsAlertInfo = (iSendGiftResult = (ISendGiftResult) data).getDsAlertInfo()) != null && (schemaUrl = dsAlertInfo.getSchemaUrl()) != null && schemaUrl.length() != 0 && (dsAlertInfo2 = iSendGiftResult.getDsAlertInfo()) != null && dsAlertInfo2.getSchemaUrl() != null) {
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("icon", dsAlertInfo2.getIcon()), TuplesKt.to("slogan", dsAlertInfo2.getSlogan()), TuplesKt.to("background", dsAlertInfo2.getBackground()), TuplesKt.to(MiPushMessage.KEY_TITLE, dsAlertInfo2.getTitle()), TuplesKt.to("left_button_text", dsAlertInfo2.getLeftButtonText()), TuplesKt.to("right_button_text", dsAlertInfo2.getRightButtonText()), TuplesKt.to("limit_scene", dsAlertInfo2.getLimitScene()), TuplesKt.to("text", dsAlertInfo2.getText()));
            Context contextLJI = C1621630sBy.LJI();
            Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
            C1486690ogK.LIZIZ(contextLJI, C1636420sZp.LIZ(dsAlertInfo2.getSchemaUrl(), mapMapOf));
            ApiServerException apiServerException = new ApiServerException(dsAlertInfo2.getErrorCode());
            apiServerException.setBlockNotice(true);
            throw apiServerException;
        }
    }
}
