package X;

import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GRV, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GRV {
    public boolean LIZ;
    public final String LIZIZ;
    public final AiPortraitModelStruct LIZJ;
    public long LIZLLL;

    public /* synthetic */ C0GRV(boolean z, String str, AiPortraitModelStruct aiPortraitModelStruct) {
        this(z, str, aiPortraitModelStruct, 0L);
    }

    public C0GRV(boolean z, String displayName, AiPortraitModelStruct model, long j) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = z;
        this.LIZIZ = displayName;
        this.LIZJ = model;
        this.LIZLLL = j;
    }
}
