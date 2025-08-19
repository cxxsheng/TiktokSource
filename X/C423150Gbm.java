package X;

import com.ss.android.ugc.aweme.tools.cutsamemv.model.ErrorType;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.EventType;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.MvDataChangeEvent;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gbm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423150Gbm extends AbstractC423170Gbo {
    public final C423110Gbi LIZLLL;

    @Override // X.AbstractC423170Gbo
    public final void LIZ() {
        this.LIZLLL.loadMoreList(new Object[0]);
    }

    public C423150Gbm(C423110Gbi model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZLLL = model;
    }

    public final void LIZJ(List<NewMvItem> list, boolean z) {
        List<NewMvItem> listEmptyList = list;
        EventType eventType = EventType.LOAD_MORE;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        LIZIZ(new MvDataChangeEvent(eventType, listEmptyList, z, true, ErrorType.NONE));
    }
}
