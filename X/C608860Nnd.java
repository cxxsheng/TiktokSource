package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nnd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608860Nnd implements QModel {
    public static final /* synthetic */ int c = 0;
    public final String a;
    public final long b;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public C608860Nnd(String replaySchema, long j) {
        Intrinsics.checkNotNullParameter(replaySchema, "replaySchema");
        this.a = replaySchema;
        this.b = j;
    }
}
