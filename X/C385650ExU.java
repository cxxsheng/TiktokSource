package X;

import com.bytedance.kmp.live.commonui.feed.DuxListFooterStatusEnum;
import com.bytedance.kmp.live.commonui.feed.QueryType;
import com.bytedance.kmp.live.commonui.feed.vm.FlexListViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.util.OperationPageALogger;
import kotlinx.coroutines.flow.MutableStateFlow;

/* renamed from: X.0ExU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C385650ExU<P, R> {
    public FlexListViewModel<P, R> LIZ;

    public final void LIZ() {
        C385640ExT<P, R> value;
        FlexListViewModel<P, R> flexListViewModel = this.LIZ;
        if (flexListViewModel != null) {
            if (flexListViewModel.c.getValue().LIZLLL != QueryType.IDLE) {
                OperationPageALogger.LIZIZ("tryLoadMore calling, so skip");
                return;
            }
            OperationPageALogger.LIZIZ("tryLoadMore called");
            MutableStateFlow<C385640ExT<P, R>> mutableStateFlow = flexListViewModel.c;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, C385640ExT.LIZ(value, null, null, DuxListFooterStatusEnum.LOADING, QueryType.LOAD_MORE, 3)));
        }
    }
}
