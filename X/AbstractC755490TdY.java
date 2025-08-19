package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TdY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC755490TdY {
    public final AwemeDraft LIZ;

    public abstract long LIZ();

    public abstract long LIZIZ();

    public AbstractC755490TdY(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        this.LIZ = draft;
    }

    public static long LIZJ(String str) {
        if (str != null) {
            return FileAdapterUtils.LJFF(str);
        }
        return 0L;
    }
}
