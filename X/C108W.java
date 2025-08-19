package X;

import Y.ACallableS2S1101000_38;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import com.ss.android.ugc.aweme.anchor.api.resp.AnchorSearchResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.108W, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C108W extends AbstractC1023460cdB<AnchorCell, AnchorSearchResponse> {
    public final int a;
    public final List<AnchorCell> b = new ArrayList();
    public int c;
    public boolean d;

    @Override // X.AbstractC1023460cdB
    public final List<AnchorCell> getItems() {
        return this.b;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.d;
    }

    public C108W(int i) {
        this.a = i;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 2) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS2S1101000_38(this, (String) obj, 0, 0), 0);
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        int i = this.c;
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS2S1101000_38(this, (String) obj, i, 0), 0);
    }

    @Override // X.C0G80
    public final void handleData(Object obj) {
        AnchorSearchResponse anchorSearchResponse = (AnchorSearchResponse) obj;
        if (anchorSearchResponse != null) {
            if (this.mListQueryType == 1) {
                ((ArrayList) this.b).clear();
            }
            List<AnchorCell> cells = anchorSearchResponse.getCells();
            if (cells != null && !cells.isEmpty()) {
                this.d = anchorSearchResponse.isHasMore();
                List<AnchorCell> list = this.b;
                List<AnchorCell> data = anchorSearchResponse.getData();
                Intrinsics.checkNotNull(data);
                ((ArrayList) list).addAll(data);
                this.c++;
                return;
            }
            this.d = false;
            ((ArrayList) this.b).clear();
        }
    }
}
