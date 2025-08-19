package X;

import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051770dMq extends AbstractC1051800dMt {
    public final PromotionProductCommentDTO LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    @Override // X.AbstractC1051800dMt
    public final int LIZJ() {
        return 0;
    }

    @Override // X.AbstractC1051800dMt
    public final String LIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1051800dMt
    public final String LIZIZ() {
        return this.LIZJ;
    }

    public C1051770dMq(PromotionProductCommentDTO data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        String strValueOf = String.valueOf(data.getId());
        this.LIZIZ = strValueOf;
        this.LIZJ = strValueOf;
    }
}
