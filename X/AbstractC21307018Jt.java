package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Jt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21307018Jt extends XCoreBridgeMethod {
    public final String a = "x.setCalendarEvent";
    public final XBridgeMethod.Access b = XBridgeMethod.Access.PRIVATE;

    public abstract void LIZ(C21307118Ju c21307118Ju, C18K1 c18k1, XBridgePlatformType xBridgePlatformType);

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final XBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final Class<C21307118Ju> provideParamModel() {
        return C21307118Ju.class;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final Class<C18K3> provideResultModel() {
        return C18K3.class;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap params, XBridgeMethod.Callback callback, XBridgePlatformType type) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        XBaseParamModel.Companion companion = XBaseParamModel.Companion;
        Long longValue = companion.getLongValue(params, "startDate", 0L);
        Long longValue2 = companion.getLongValue(params, "endDate", 0L);
        if (longValue != null && longValue2 != null) {
            String strOptString = XCollectionsKt.optString(params, "location", "");
            String strOptString2 = XCollectionsKt.optString(params, "url", "");
            String strOptString3 = XCollectionsKt.optString(params, MiPushMessage.KEY_TITLE, "");
            String strOptString4 = XCollectionsKt.optString(params, "notes", "");
            boolean zOptBoolean = XCollectionsKt.optBoolean(params, "allDay", false);
            long intValue = companion.getIntValue(params, "alarmOffset", 0);
            C21307118Ju c21307118Ju = new C21307118Ju();
            c21307118Ju.LIZIZ = longValue.longValue();
            c21307118Ju.LIZ = longValue2.longValue();
            c21307118Ju.LIZLLL = strOptString3;
            c21307118Ju.LJ = strOptString4;
            c21307118Ju.LJFF = Long.valueOf(intValue);
            c21307118Ju.LJII = strOptString;
            c21307118Ju.LJIIIIZZ = strOptString2;
            c21307118Ju.LJI = Boolean.valueOf(zOptBoolean);
            long j = c21307118Ju.LIZ;
            long j2 = c21307118Ju.LIZIZ;
            if (j >= j2 && j > 0 && j2 > 0) {
                LIZ(c21307118Ju, new C18K1(this, callback), type);
                return;
            }
        }
        XCoreBridgeMethod.onFailure$default(this, callback, -3, "paramModel convert to null!", null, 8, null);
    }
}
