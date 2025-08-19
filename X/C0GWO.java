package X;

import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.InspirePanel;
import com.ss.android.ugc.aweme.rv.IFetcherCallback;
import com.ss.android.ugc.aweme.rv.LoadType;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GWO, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GWO {
    public final Map<Integer, IFetcherCallback<InspirePanel>> LIZ = new LinkedHashMap();

    public final void LIZJ(InspireCategory category, InspireRVAdapter delegate) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ.put(Integer.valueOf(category.getId()), delegate);
    }

    public final void LIZIZ(InspireCategory category, LoadType type, InspirePanel data) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        IFetcherCallback iFetcherCallback = (IFetcherCallback) ((LinkedHashMap) this.LIZ).get(Integer.valueOf(category.getId()));
        if (iFetcherCallback != null) {
            iFetcherCallback.onFetchSuccess(type, data);
        }
    }

    public final void LIZ(InspireCategory category, LoadType type, int i, String str) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(type, "type");
        IFetcherCallback iFetcherCallback = (IFetcherCallback) ((LinkedHashMap) this.LIZ).get(Integer.valueOf(category.getId()));
        if (iFetcherCallback != null) {
            iFetcherCallback.onFetchFailed(type, i, str);
        }
    }
}
