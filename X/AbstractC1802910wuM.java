package X;

import com.bytedance.bdp.app.miniapp.se.business.calendar.CalendarEventHelper;
import com.bytedance.bdp.app.miniapp.se.business.calendar.CalendarServiceImpl;
import com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wuM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1802910wuM extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1802930wuO c1802930wuO = new C1802930wuO(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1802930wuO.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C1802960wuR c1802960wuR = (C1802960wuR) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((CalendarServiceImpl) c1802960wuR.LIZ.getService(CalendarServiceImpl.class)).deleteCalendarEvent(c1802930wuO, new CalendarResultCallback() { // from class: X.0wuI
            @Override // com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback
            public final void LIZ(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                callbackInternalError(msg);
                CalendarEventHelper.LIZ(c1802960wuR.LIZ, CalendarEventHelper.OperateType.DELETE, msg);
            }

            @Override // com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback
            public final void LIZJ(CalendarResultCallback.CalendarError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                switch (C1802840wuF.LIZ[error.ordinal()]) {
                    case 1:
                        callbackAuthDeny();
                        break;
                    case 2:
                        callbackSystemAuthDeny();
                        break;
                    case 3:
                        C1802960wuR c1802960wuR2 = c1802960wuR;
                        c1802960wuR2.callbackData(ApiCallbackData.Builder.createFail(c1802960wuR2.getApiName(), "have no target event", 21101, 1, "D").build());
                        break;
                    case 4:
                        C1802960wuR c1802960wuR3 = c1802960wuR;
                        c1802960wuR3.callbackData(ApiCallbackData.Builder.createFail(c1802960wuR3.getApiName(), "second pop-up window authorization failed", 21102, 2, "U").build());
                        break;
                    case 5:
                        C1802960wuR c1802960wuR4 = c1802960wuR;
                        c1802960wuR4.callbackData(ApiCallbackData.Builder.createFail(c1802960wuR4.getApiName(), "delete event fail", 21103, 3, "F").build());
                        break;
                    case 6:
                        callbackInvokeTooFrequently();
                        break;
                    case 7:
                        callbackPrivacyScopeBeyond();
                        break;
                    case 8:
                        callbackPrivacyAuthDeny();
                        break;
                    default:
                        callbackInternalError("default");
                        break;
                }
                CalendarEventHelper.LIZ(c1802960wuR.LIZ, CalendarEventHelper.OperateType.DELETE, error.value);
            }

            @Override // com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback
            public final void LIZIZ(Boolean bool, Boolean bool2) {
                callbackOk();
                CalendarEventHelper.LIZIZ(c1802960wuR.LIZ, CalendarEventHelper.OperateType.DELETE);
            }
        });
    }

    public AbstractC1802910wuM(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
