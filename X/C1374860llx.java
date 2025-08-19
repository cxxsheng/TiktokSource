package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0llx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374860llx {
    public final Function1<Integer, Aweme> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1374860llx(Function1<? super Integer, ? extends Aweme> getAwemeByPosition) {
        Intrinsics.checkNotNullParameter(getAwemeByPosition, "getAwemeByPosition");
        this.LIZ = getAwemeByPosition;
    }
}
