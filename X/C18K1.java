package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18K1, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18K1 implements C18K5 {
    public final /* synthetic */ AbstractC21307018Jt LIZ;
    public final /* synthetic */ XBridgeMethod.Callback LIZIZ;

    public C18K1(AbstractC21307018Jt abstractC21307018Jt, XBridgeMethod.Callback callback) {
        this.LIZ = abstractC21307018Jt;
        this.LIZIZ = callback;
    }

    @Override // X.C18K5
    public final void LIZ(C18K3 resultSet, String msg) {
        Intrinsics.checkNotNullParameter(resultSet, "resultSet");
        Intrinsics.checkNotNullParameter(msg, "msg");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = resultSet.LIZ;
        if (str != null) {
            linkedHashMap.put("eventID", str);
        }
        this.LIZ.onSuccess(this.LIZIZ, linkedHashMap, msg);
    }

    @Override // X.C18K5
    public final void onFailure(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        XCoreBridgeMethod.onFailure$default(this.LIZ, this.LIZIZ, i, msg, null, 8, null);
    }
}
