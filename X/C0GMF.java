package X;

import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GMF, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GMF extends C0GL4<Unit> {
    public final C0GMG LIZIZ;
    public final AICreationModel LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GMF(C0GL0 commonData, C0GMG bizData) {
        super(commonData);
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        this.LIZIZ = bizData;
        this.LIZJ = commonData.LIZJ;
    }
}
