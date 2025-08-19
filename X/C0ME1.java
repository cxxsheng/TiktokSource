package X;

import com.ss.android.ugc.aweme.c2page.common.flow.RequestType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ME1, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class C0ME1 {
    public C0ME3 LIZ;

    public abstract C09I5<C569200MDz> LIZIZ(RequestType requestType, Map<String, ? extends Object> map);

    public void LIZJ(List<Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    public final C0ME3 LIZ() {
        C0ME3 c0me3 = this.LIZ;
        if (c0me3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_archContext");
            return null;
        }
        return c0me3;
    }
}
