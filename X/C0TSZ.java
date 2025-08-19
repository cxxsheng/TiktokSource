package X;

import com.ss.android.ugc.aweme.tools.draft.database.core.DraftDBService;
import com.ss.android.ugc.aweme.tools.draft.database.tables.base.BaseTableEntity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TSZ, reason: invalid class name */
/* loaded from: classes11.dex */
public abstract class C0TSZ<T extends BaseTableEntity> extends DraftDBService {
    public final Class<T> LJ;

    public final T LJ() {
        return (T) C0TSY.LIZ(this.LJ);
    }

    public C0TSZ(Class<T> mTableEntityClazz) {
        Intrinsics.checkNotNullParameter(mTableEntityClazz, "mTableEntityClazz");
        this.LJ = mTableEntityClazz;
    }
}
