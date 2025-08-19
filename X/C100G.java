package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.100G, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C100G implements C100K {
    public final List<UrlModel> a;

    @Override // X.C100K
    public final String id() {
        return "rec_user_horizontal_find_more";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C100G(List<? extends UrlModel> list) {
        this.a = list;
    }

    @Override // X.C100K
    public final boolean areItemTheSame(C100K c100k) {
        return C100H.LIZ(this, c100k);
    }

    @Override // X.C100K
    public final boolean areContentsTheSame(C100K other) {
        C100G c100g;
        Intrinsics.checkNotNullParameter(other, "other");
        List<UrlModel> list = null;
        if ((other instanceof C100G) && (c100g = (C100G) other) != null) {
            list = c100g.a;
        }
        if (Intrinsics.areEqual("rec_user_horizontal_find_more", other.id()) && Intrinsics.areEqual(this.a, list)) {
            return true;
        }
        return false;
    }
}
