package X;

import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14XN, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14XN extends C14XJ {
    public static String d = "";
    public static int e = -1;
    public static List<Triple<String, String, String>> f = new ArrayList();

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        C14XL params = (C14XL) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!Intrinsics.areEqual(params.getCreationID(), d)) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "wrong creation id", null, 4, null);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = f.iterator();
        while (it.hasNext()) {
            Triple triple = (Triple) it.next();
            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) C14XO.class);
            C14XO c14xo = (C14XO) xBaseModelCreateXModel;
            c14xo.setImagePath((String) triple.getFirst());
            c14xo.setLongitude((String) triple.getSecond());
            c14xo.setLatitude((String) triple.getThird());
            arrayList.add(xBaseModelCreateXModel);
        }
        XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((Class<XBaseModel>) C14XK.class);
        C14XK c14xk = (C14XK) xBaseModelCreateXModel2;
        c14xk.setType(Integer.valueOf(e));
        c14xk.setImageList(arrayList);
        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
        d = "";
        e = -1;
        f.clear();
    }
}
