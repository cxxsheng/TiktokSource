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

/* renamed from: X.0wuL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1802900wuL extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1803000wuV c1803000wuV = new C1803000wuV(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1803000wuV.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C1802940wuP c1802940wuP = (C1802940wuP) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((CalendarServiceImpl) c1802940wuP.LIZ.getService(CalendarServiceImpl.class)).addCalendarEvent(c1803000wuV, new CalendarResultCallback() { // from class: X.0wuH
            @Override // com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback
            public final void LIZ(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                callbackInternalError(msg);
                CalendarEventHelper.LIZ(c1802940wuP.LIZ, CalendarEventHelper.OperateType.ADD, msg);
            }

            @Override // com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback
            public final void LIZJ(CalendarResultCallback.CalendarError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                switch (C1802850wuG.LIZ[error.ordinal()]) {
                    case 1:
                        callbackAuthDeny();
                        break;
                    case 2:
                        callbackSystemAuthDeny();
                        break;
                    case 3:
                        C1802940wuP c1802940wuP2 = c1802940wuP;
                        c1802940wuP2.callbackData(ApiCallbackData.Builder.createFail(c1802940wuP2.getApiName(), "create calendar account fail", 21101, 1, "F").build());
                        break;
                    case 4:
                        String str = CalendarResultCallback.CalendarError.GET_APPLICATION_FAIL.value;
                        Intrinsics.checkNotNullExpressionValue(str, "GET_APPLICATION_FAIL.value");
                        LIZ(str);
                        break;
                    case 5:
                        C1802940wuP c1802940wuP3 = c1802940wuP;
                        c1802940wuP3.callbackData(ApiCallbackData.Builder.createFail(c1802940wuP3.getApiName(), "second pop-up window authorization failed", 21102, 2, "U").build());
                        break;
                    case 6:
                        C1802940wuP c1802940wuP4 = c1802940wuP;
                        c1802940wuP4.callbackData(ApiCallbackData.Builder.createFail(c1802940wuP4.getApiName(), "remove repeated event fail", 21103, 3, "F").build());
                        break;
                    case 7:
                        C1802940wuP c1802940wuP5 = c1802940wuP;
                        c1802940wuP5.callbackData(ApiCallbackData.Builder.createFail(c1802940wuP5.getApiName(), "add event fail", 21104, 4, "F").build());
                        break;
                    case 8:
                        C1802940wuP c1802940wuP6 = c1802940wuP;
                        c1802940wuP6.callbackData(ApiCallbackData.Builder.createFail(c1802940wuP6.getApiName(), "add reminder fail", 21301, 5, "F").build());
                        break;
                    case 9:
                        callbackInvokeTooFrequently();
                        break;
                    case 10:
                        callbackPrivacyScopeBeyond();
                        break;
                    case 11:
                        callbackPrivacyAuthDeny();
                        break;
                    default:
                        callbackInternalError("default");
                        break;
                }
                CalendarEventHelper.LIZ(c1802940wuP.LIZ, CalendarEventHelper.OperateType.ADD, error.value);
            }

            @Override // com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback
            public final void LIZIZ(Boolean bool, Boolean bool2) {
                callbackOk();
                CalendarEventHelper.LIZIZ(c1802940wuP.LIZ, CalendarEventHelper.OperateType.ADD);
            }
        });
    }

    public AbstractC1802900wuL(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
