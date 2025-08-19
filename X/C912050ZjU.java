package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ZjU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912050ZjU extends AbstractC912070ZjW {
    public final JSONObject LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C912050ZjU(boolean z, int i, JSONObject predictResult) {
        super(z, i);
        Intrinsics.checkNotNullParameter(predictResult, "predictResult");
        this.LIZJ = predictResult;
    }
}
