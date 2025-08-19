package X;

import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15RE, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15RE implements C0DU7 {
    public final PromotionProductCommentSurveyDTO a;

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentNpsVO:%s", this.a);
    }

    public C15RE(PromotionProductCommentSurveyDTO data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15RE)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C15RE) obj).a}, new Object[]{this.a});
    }
}
