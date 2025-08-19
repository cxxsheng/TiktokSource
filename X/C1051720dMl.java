package X;

import com.bytedance.android.ec.model.response.PromotionProductCommentDTO;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dMl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051720dMl {
    public PromotionProductCommentDTO LIZ;
    public final List<AbstractC1051800dMt> LIZIZ = new ArrayList();
    public C1051680dMh LIZJ;

    public final int hashCode() {
        return super.hashCode();
    }

    public final boolean equals(Object obj) {
        PromotionProductCommentDTO promotionProductCommentDTO;
        if ((obj instanceof C1051720dMl) && (promotionProductCommentDTO = this.LIZ) != null) {
            return Intrinsics.areEqual(promotionProductCommentDTO, ((C1051720dMl) obj).LIZ);
        }
        return super.equals(obj);
    }
}
