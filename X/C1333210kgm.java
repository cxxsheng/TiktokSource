package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kgm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333210kgm extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final HashMap<String, Integer> a = new HashMap<>();

    public final void Yk1(String path, BaseResponse resp) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(resp, "resp");
        Map<String, Object> localExtra = resp.getLocalExtra();
        if (localExtra == null) {
            return;
        }
        this.a.put(path, Integer.valueOf(Intrinsics.areEqual(localExtra.get("is_from_cache"), Boolean.TRUE) ? 1 : 0));
    }
}
