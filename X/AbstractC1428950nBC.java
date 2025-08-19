package X;

import com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider;
import com.google.gson.JsonElement;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nBC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1428950nBC extends BaseDataObsProvider<JsonElement> {
    public C1428980nBF b;

    @Override // X.InterfaceC1428420nAL
    public final void onRelease() {
        C1428980nBF c1428980nBF = this.b;
        if (c1428980nBF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stub");
            c1428980nBF = null;
        }
        c1428980nBF.LIZ.dispose();
    }
}
