package X;

import com.ss.android.ugc.aweme.im.selectpanel.FollowLoader;
import com.ss.android.ugc.aweme.im.selectpanel.Loader;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y0S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845130y0S extends AbstractC1845120y0R<FollowLoader, IMUser, IMContact> {
    public final FollowLoader LIZ;

    @Override // X.AbstractC1845120y0R
    public final Loader LIZJ() {
        return this.LIZ;
    }

    public C1845130y0S(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = new FollowLoader(source);
    }

    public final void LJI(List condition) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        this.LIZ.LJIIJJI = condition;
    }

    @Deprecated(message = "禁止新增调用，请使用queryFollowCondition替代")
    public final void LJII(String sql) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        this.LIZ.LJIIJ = sql;
    }
}
