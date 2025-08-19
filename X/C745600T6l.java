package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T6l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745600T6l {
    public final String LIZ;
    public final String LIZIZ;
    public final HashMap<String, Object> LIZJ;

    public /* synthetic */ C745600T6l() {
        this("", "", new HashMap());
    }

    public C745600T6l(String ecgTag, String ecgTraceId, HashMap<String, Object> params) {
        Intrinsics.checkNotNullParameter(ecgTag, "ecgTag");
        Intrinsics.checkNotNullParameter(ecgTraceId, "ecgTraceId");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = ecgTag;
        this.LIZIZ = ecgTraceId;
        this.LIZJ = params;
    }
}
