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

/* renamed from: X.0wuK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1802890wuK extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        C1802920wuN c1802920wuN = new C1802920wuN(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c1802920wuN.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C1802950wuQ c1802950wuQ = (C1802950wuQ) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((CalendarServiceImpl) c1802950wuQ.LIZ.getService(CalendarServiceImpl.class)).checkCalendarEvent(c1802920wuN, new CalendarResultCallback() { // from class: X.0wuJ
            @Override // com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback
            public final void LIZ(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                callbackInternalError(msg);
                CalendarEventHelper.LIZ(c1802950wuQ.LIZ, CalendarEventHelper.OperateType.CHECK, msg);
            }

            @Override // com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback
            public final void LIZJ(CalendarResultCallback.CalendarError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                int i = C1802820wuD.LIZ[error.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                callbackInternalError("default");
                            } else {
                                callbackPrivacyAuthDeny();
                            }
                        } else {
                            callbackPrivacyScopeBeyond();
                        }
                    } else {
                        callbackSystemAuthDeny();
                    }
                } else {
                    callbackAuthDeny();
                }
                CalendarEventHelper.LIZ(c1802950wuQ.LIZ, CalendarEventHelper.OperateType.CHECK, error.value);
            }

            @Override // com.bytedance.bdp.app.miniapp.se.cpapi.handler.calendar.CalendarResultCallback
            public final void LIZIZ(Boolean bool, Boolean bool2) {
                boolean zBooleanValue;
                C1802950wuQ c1802950wuQ2 = c1802950wuQ;
                C1802970wuS c1802970wuS = new C1802970wuS();
                boolean zBooleanValue2 = false;
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                c1802970wuS.LIZ.put("isExist", Boolean.valueOf(zBooleanValue));
                if (bool2 != null) {
                    zBooleanValue2 = bool2.booleanValue();
                }
                c1802970wuS.LIZ.put("hasAlarm", Boolean.valueOf(zBooleanValue2));
                c1802950wuQ2.callbackOk(c1802970wuS.LIZ);
                CalendarEventHelper.LIZIZ(c1802950wuQ.LIZ, CalendarEventHelper.OperateType.CHECK);
            }
        });
    }

    public AbstractC1802890wuK(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
