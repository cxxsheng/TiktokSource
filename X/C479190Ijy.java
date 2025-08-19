package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ijy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C479190Ijy {
    public static final /* synthetic */ int LIZLLL = 0;
    public final long LIZ;
    public final C479180Ijx LIZIZ;
    public final JSONObject LIZJ;

    public C479190Ijy(long j, String errtips, C479180Ijx data, JSONObject _rawJson_) {
        Intrinsics.checkNotNullParameter(errtips, "errtips");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(_rawJson_, "_rawJson_");
        this.LIZ = j;
        this.LIZIZ = data;
        this.LIZJ = _rawJson_;
    }
}
