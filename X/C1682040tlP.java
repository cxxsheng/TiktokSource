package X;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.ugc.aweme.LVideoBriefStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tlP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682040tlP implements QModel {
    public final LVideoBriefStruct a;
    public final String b;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public C1682040tlP(LVideoBriefStruct lVideoBriefStruct, String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.a = lVideoBriefStruct;
        this.b = awemeId;
    }
}
