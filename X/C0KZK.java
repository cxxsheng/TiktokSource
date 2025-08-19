package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KZK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KZK extends XBaseParamModel {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ;
    public final XReadableMap LIZIZ;

    public C0KZK(String eventName, XReadableMap params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = eventName;
        this.LIZIZ = params;
    }
}
