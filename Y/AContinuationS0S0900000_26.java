package Y;

import X.C0Z0P;
import X.C0Z16;
import X.C1184690gpE;
import X.C1196770h8i;
import X.C1196910h8w;
import X.C1201130hFk;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.android.chunkstreamprediction.network.Logger;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamNetworkCore;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamNetworkCoreNew;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public class AContinuationS0S0900000_26 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$0(AContinuationS0S0900000_26 aContinuationS0S0900000_26, Task task) {
        C1196910h8w c1196910h8w = (C1196910h8w) ((Ref.ObjectRef) aContinuationS0S0900000_26.l0).element;
        if (c1196910h8w != null) {
            c1196910h8w.LIZ = true;
            Runnable runnable = c1196910h8w.LIZIZ;
            if (runnable != null) {
                ThreadUtils.LIZ(runnable);
                c1196910h8w.LIZIZ = null;
            }
        }
        SearchResultShowEvent searchResultShowEvent = (SearchResultShowEvent) aContinuationS0S0900000_26.l1;
        if (searchResultShowEvent != null) {
            searchResultShowEvent.LIZ("ChunkStreamNetworkCore.doRequest.continueWith");
        }
        CachalotALog.LJ("ChunkStreamNetworkCore", "ChunkStreamNetworkCore.doRequest.continueWith");
        if (task != null) {
            if (task.isFaulted()) {
                ((ChunkStreamNetworkCore) aContinuationS0S0900000_26.l2).LIZJ = null;
                SearchResultShowEvent searchResultShowEvent2 = (SearchResultShowEvent) aContinuationS0S0900000_26.l1;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZ("ChunkStreamNetworkCore.doRequest.continueWith isFaulted");
                }
                CachalotALog.LJ("ChunkStreamNetworkCore", "ChunkStreamNetworkCore.doRequest.continueWith isFaulted");
                C1196770h8i.LJ(((ChunkStreamNetworkCore) aContinuationS0S0900000_26.l2).LIZLLL, new C0Z16((RequestType) aContinuationS0S0900000_26.l3, LoadState.ERROR, ResponseType.CHUNK_STREAM, (Map) aContinuationS0S0900000_26.l4, (C0Z0P) aContinuationS0S0900000_26.l5, ((C1184690gpE) aContinuationS0S0900000_26.l6).LIZJ, null, task.getError(), 64));
            } else if (!task.isCancelled()) {
                ChunkDataStream chunkDataStream = (ChunkDataStream) ((Task) aContinuationS0S0900000_26.l7).getResult();
                if (chunkDataStream != null) {
                    SearchResultShowEvent searchResultShowEvent3 = (SearchResultShowEvent) aContinuationS0S0900000_26.l1;
                    if (searchResultShowEvent3 != null) {
                        searchResultShowEvent3.LIZ("ChunkStreamNetworkCore.doRequest.continueWith stream != null");
                    }
                    CachalotALog.LJ("ChunkStreamNetworkCore", "ChunkStreamNetworkCore.doRequest.continueWith stream != null");
                }
                ((ChunkStreamNetworkCore.ChunkStateMachineImpl) aContinuationS0S0900000_26.l8).LJIIJ = ((ChunkStreamNetworkCore) aContinuationS0S0900000_26.l2).LIZJ;
                if (chunkDataStream != null) {
                    final SearchResultShowEvent searchResultShowEvent4 = (SearchResultShowEvent) aContinuationS0S0900000_26.l1;
                    Logger logger = new Logger() { // from class: X.0h8t
                        @Override // com.bytedance.android.chunkstreamprediction.network.Logger
                        public final void e(String tag, String msg) {
                            Intrinsics.checkNotNullParameter(tag, "tag");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            SearchResultShowEvent searchResultShowEvent5 = searchResultShowEvent4;
                            if (searchResultShowEvent5 != null) {
                                searchResultShowEvent5.LIZ(msg);
                            }
                            CachalotALog.LIZJ(tag, msg, null);
                        }

                        @Override // com.bytedance.android.chunkstreamprediction.network.Logger
                        public final void i(String tag, String msg) {
                            Intrinsics.checkNotNullParameter(tag, "tag");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            SearchResultShowEvent searchResultShowEvent5 = searchResultShowEvent4;
                            if (searchResultShowEvent5 != null) {
                                searchResultShowEvent5.LIZ(msg);
                            }
                            CachalotALog.LJ(tag, msg);
                        }
                    };
                    C1201130hFk c1201130hFk = chunkDataStream.LIZ;
                    c1201130hFk.getClass();
                    c1201130hFk.LIZ = logger;
                    chunkDataStream.subscribe((ChunkStreamNetworkCore.ChunkStateMachineImpl) aContinuationS0S0900000_26.l8);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$1(AContinuationS0S0900000_26 aContinuationS0S0900000_26, Task task) {
        ChunkDataStream chunkDataStream;
        C1196910h8w c1196910h8w = (C1196910h8w) ((Ref.ObjectRef) aContinuationS0S0900000_26.l0).element;
        if (c1196910h8w != null) {
            c1196910h8w.LIZ = true;
            Runnable runnable = c1196910h8w.LIZIZ;
            if (runnable != null) {
                ThreadUtils.LIZ(runnable);
                c1196910h8w.LIZIZ = null;
            }
        }
        SearchResultShowEvent searchResultShowEvent = (SearchResultShowEvent) aContinuationS0S0900000_26.l1;
        if (searchResultShowEvent != null) {
            searchResultShowEvent.LIZ("ChunkStreamNetworkCore.doRequest.continueWith");
        }
        CachalotALog.LJ("ChunkStreamNetworkCoreNew", "ChunkStreamNetworkCore.doRequest.continueWith");
        if (task != null) {
            if (task.isFaulted()) {
                ((ChunkStreamNetworkCoreNew) aContinuationS0S0900000_26.l2).LIZJ = null;
                SearchResultShowEvent searchResultShowEvent2 = (SearchResultShowEvent) aContinuationS0S0900000_26.l1;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZ("ChunkStreamNetworkCore.doRequest.continueWith isFaulted");
                }
                CachalotALog.LIZJ("ChunkStreamNetworkCoreNew", "ChunkStreamNetworkCore.doRequest.continueWith isFaulted", task.getError());
                C1196770h8i.LJ(((ChunkStreamNetworkCoreNew) aContinuationS0S0900000_26.l2).LIZLLL, new C0Z16((RequestType) aContinuationS0S0900000_26.l3, LoadState.ERROR, ResponseType.CHUNK_STREAM, (Map) aContinuationS0S0900000_26.l4, (C0Z0P) aContinuationS0S0900000_26.l5, ((C1184690gpE) aContinuationS0S0900000_26.l6).LIZJ, null, task.getError(), 64));
            } else if (!task.isCancelled() && (chunkDataStream = (ChunkDataStream) ((Task) aContinuationS0S0900000_26.l7).getResult()) != null) {
                SearchResultShowEvent searchResultShowEvent3 = (SearchResultShowEvent) aContinuationS0S0900000_26.l1;
                if (searchResultShowEvent3 != null) {
                    searchResultShowEvent3.LIZ("ChunkStreamNetworkCore.doRequest.continueWith stream != null");
                }
                CachalotALog.LJ("ChunkStreamNetworkCoreNew", "ChunkStreamNetworkCore.doRequest.continueWith stream != null");
                final SearchResultShowEvent searchResultShowEvent4 = (SearchResultShowEvent) aContinuationS0S0900000_26.l1;
                Logger logger = new Logger() { // from class: X.0h8u
                    @Override // com.bytedance.android.chunkstreamprediction.network.Logger
                    public final void e(String tag, String msg) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        SearchResultShowEvent searchResultShowEvent5 = searchResultShowEvent4;
                        if (searchResultShowEvent5 != null) {
                            searchResultShowEvent5.LIZ(msg);
                        }
                        CachalotALog.LIZJ(tag, msg, null);
                    }

                    @Override // com.bytedance.android.chunkstreamprediction.network.Logger
                    public final void i(String tag, String msg) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        SearchResultShowEvent searchResultShowEvent5 = searchResultShowEvent4;
                        if (searchResultShowEvent5 != null) {
                            searchResultShowEvent5.LIZ(msg);
                        }
                        CachalotALog.LJ(tag, msg);
                    }
                };
                C1201130hFk c1201130hFk = chunkDataStream.LIZ;
                c1201130hFk.getClass();
                c1201130hFk.LIZ = logger;
                chunkDataStream.subscribe((ChunkStreamNetworkCoreNew.ChunkStateMachineImplNew) aContinuationS0S0900000_26.l8);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AContinuationS0S0900000_26(Object obj, Ref.ObjectRef<C1196910h8w> objectRef, SearchResultShowEvent searchResultShowEvent, ChunkStreamNetworkCore<T> chunkStreamNetworkCore, RequestType requestType, Map<String, Object> map, C0Z0P c0z0p, C1184690gpE c1184690gpE, Task<?> task, ChunkStreamNetworkCore.ChunkStateMachineImpl<T> chunkStateMachineImpl) {
        this.$t = chunkStateMachineImpl;
        this.l0 = obj;
        this.l1 = objectRef;
        this.l2 = searchResultShowEvent;
        this.l3 = chunkStreamNetworkCore;
        this.l4 = requestType;
        this.l5 = map;
        this.l6 = c0z0p;
        this.l7 = c1184690gpE;
        this.l8 = task;
    }
}
