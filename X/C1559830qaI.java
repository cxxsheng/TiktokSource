package X;

import com.bytedance.iesgurd.core.ReqType;
import com.bytedance.iesgurd.model.RequestBodyUpdate;
import com.bytedance.iesgurd.request.UpdateRequest;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.0qaI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1559830qaI {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public static void LIZ(ReqType reqType, String str) {
        RequestBodyUpdate requestBodyUpdate = new RequestBodyUpdate(reqType);
        if (str != null) {
            requestBodyUpdate.initCustom(CollectionsKt__CollectionsJVMKt.listOf(str));
        } else {
            requestBodyUpdate.initCustom();
        }
        LIZIZ.set(true);
        new UpdateRequest(requestBodyUpdate).LJFF();
    }
}
