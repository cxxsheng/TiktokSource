package X;

import com.bytedance.ies.android.base.runtime.thread.ThreadUtils;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XDynamic;
import com.bytedance.ies.xbridge.XKeyIterator;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.model.params.XUploadImageMethodParamModel;
import java.io.File;
import java.util.LinkedHashMap;

/* renamed from: X.18Q2, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18Q2 extends AbstractC21323218Pz {
    public static final String c = C18Q2.class.getSimpleName();

    public static void LIZ(XUploadImageMethodParamModel xUploadImageMethodParamModel, InterfaceC21322718Pu interfaceC21322718Pu) {
        File file = new File(xUploadImageMethodParamModel.getFilePath());
        if (!file.exists()) {
            interfaceC21322718Pu.onFailure("file is not exist");
            return;
        }
        if (!file.isFile()) {
            interfaceC21322718Pu.onFailure("file is not file");
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        XReadableMap header = xUploadImageMethodParamModel.getHeader();
        if (header != null) {
            XKeyIterator xKeyIteratorKeyIterator = header.keyIterator();
            while (xKeyIteratorKeyIterator.hasNextKey()) {
                String strNextKey = xKeyIteratorKeyIterator.nextKey();
                String strOptString = XCollectionsKt.optString(header, strNextKey, "");
                if (strOptString.length() > 0) {
                    linkedHashMap.put(strNextKey, strOptString);
                }
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        XReadableMap params = xUploadImageMethodParamModel.getParams();
        if (params != null) {
            XKeyIterator xKeyIteratorKeyIterator2 = params.keyIterator();
            while (xKeyIteratorKeyIterator2.hasNextKey()) {
                String strNextKey2 = xKeyIteratorKeyIterator2.nextKey();
                XDynamic xDynamic = params.get(strNextKey2);
                int i = C0KZR.LIZ[xDynamic.getType().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                linkedHashMap2.put(strNextKey2, xDynamic.asString());
                            }
                        } else {
                            linkedHashMap2.put(strNextKey2, String.valueOf(xDynamic.asDouble()));
                        }
                    } else {
                        linkedHashMap2.put(strNextKey2, String.valueOf(xDynamic.asBoolean()));
                    }
                } else {
                    linkedHashMap2.put(strNextKey2, String.valueOf(xDynamic.asInt()));
                }
            }
        }
        ThreadUtils.LIZIZ().execute(new C18Q3(xUploadImageMethodParamModel, linkedHashMap, file, linkedHashMap2, interfaceC21322718Pu));
    }
}
