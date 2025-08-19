package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ZjV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912060ZjV extends AbstractC912070ZjW {
    public final JSONObject LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C912060ZjV(boolean z, int i, JSONObject predictResult) {
        super(z, i);
        Intrinsics.checkNotNullParameter(predictResult, "predictResult");
        this.LIZJ = predictResult;
    }
}
