package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchApiResult;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kAg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1313310kAg<T, R extends TeenSearchApiResult> extends AbstractC1023460cdB<T, R> {
    public Disposable a;
    public boolean c;
    public final List<T> b = new ArrayList();
    public String d = "";

    @Override // X.AbstractC1023460cdB
    public final List<T> getItems() {
        return this.b;
    }

    public final void LJIIJJI() {
        ((ArrayList) this.b).clear();
    }

    public final void LJIILL(List<? extends T> list) {
        ((ArrayList) this.b).clear();
        if (!list.isEmpty()) {
            ((ArrayList) this.b).addAll(list);
        }
    }

    public final void LJIILIIL(R r) {
        String imprId;
        if (this.mListQueryType == 1 && r != null) {
            LogPbBean logPb = r.getLogPb();
            if (logPb == null || (imprId = logPb.getImprId()) == null) {
                imprId = "";
            }
            this.d = imprId;
            C1972707hK.LIZ.LJII(r.getLogPb(), imprId);
        }
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        TeenSearchRequestParam teenSearchRequestParam;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length >= 2) {
            Object obj = params[1];
            if ((obj instanceof TeenSearchRequestParam) && (teenSearchRequestParam = (TeenSearchRequestParam) obj) != null && !TextUtils.isEmpty(teenSearchRequestParam.getKeyword())) {
                return true;
            }
            return false;
        }
        return false;
    }
}
