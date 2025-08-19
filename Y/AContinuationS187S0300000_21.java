package Y;

import X.C0Z4G;
import X.C0ZHL;
import X.C0ZJ2;
import X.C1183850gns;
import X.C1894850zIe;
import X.C898510Z6o;
import X.C901420ZHt;
import X.InterfaceC894620YwT;
import android.os.Handler;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.discuss.module.DiscussFeedViewModule;
import com.ss.android.ugc.aweme.discover.discuss.module.DiscussFilterModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.NiceNetworkModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class AContinuationS187S0300000_21 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final Object then$0(AContinuationS187S0300000_21 aContinuationS187S0300000_21, Task task) {
        C898510Z6o c898510Z6o;
        DiscussFeedViewModule discussFeedViewModule;
        InterfaceC894620YwT interfaceC894620YwT = (InterfaceC894620YwT) ((DiscussFilterModule) aContinuationS187S0300000_21.l0).e.getValue();
        if (interfaceC894620YwT != null) {
            interfaceC894620YwT.reset();
        }
        ((C1894850zIe) aContinuationS187S0300000_21.l1).close();
        if (!task.isFaulted() && !task.isCancelled()) {
            if (!task.isCancelled() && ((C0Z4G) aContinuationS187S0300000_21.l2) == ((DiscussFilterModule) aContinuationS187S0300000_21.l0).g.getValue() && (c898510Z6o = (C898510Z6o) task.getResult()) != null && (discussFeedViewModule = (DiscussFeedViewModule) ((DiscussFilterModule) aContinuationS187S0300000_21.l0).f.getValue()) != null) {
                discussFeedViewModule.c1(c898510Z6o);
            }
        } else {
            C0ZHL c0zhlB0 = ((DiscussFilterModule) aContinuationS187S0300000_21.l0).B0();
            if (c0zhlB0 != null) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, c0zhlB0.LIZ, "加载失败，请稍后重试", null, null, 0, false, null, false, 252, null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS187S0300000_21 aContinuationS187S0300000_21, final Task task) {
        NiceNetworkModule niceNetworkModule = (NiceNetworkModule) aContinuationS187S0300000_21.l0;
        niceNetworkModule.h = false;
        niceNetworkModule.i = false;
        if (task != null) {
            niceNetworkModule.LJIILLIIL().LJIIL = task.getResult();
            ((NiceNetworkModule) aContinuationS187S0300000_21.l0).e.LJIIIIZZ(new C0ZJ2((C901420ZHt) aContinuationS187S0300000_21.l1, INetworkModule.LoadState.NETWORK_THEN));
            Handler handler = (Handler) ((NiceNetworkModule) aContinuationS187S0300000_21.l0).f.getValue();
            final NiceNetworkModule niceNetworkModule2 = (NiceNetworkModule) aContinuationS187S0300000_21.l0;
            final C901420ZHt c901420ZHt = (C901420ZHt) aContinuationS187S0300000_21.l1;
            final C1183850gns c1183850gns = (C1183850gns) aContinuationS187S0300000_21.l2;
            handler.post(new Runnable() { // from class: X.0ZIz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!task.isCancelled()) {
                        if (!task.isFaulted()) {
                            Object result = task.getResult();
                            niceNetworkModule2.getClass();
                            FeedModel data = (FeedModel) result;
                            Intrinsics.checkNotNullParameter(data, "data");
                            CopyOnWriteArrayList<BusinessDataItem> businessData = data.getBusinessData();
                            if (businessData != null && businessData.isEmpty()) {
                                C901420ZHt c901420ZHt2 = c901420ZHt;
                                niceNetworkModule2.getClass();
                                C0ZJ6<Object> c0zj6 = new C0ZJ6<>(c901420ZHt2, result, new C776510URi(data.hasMore(), C898070Z4w.LIZLLL(data)));
                                niceNetworkModule2.LJIJI(c0zj6);
                                niceNetworkModule2.d.LJIIIIZZ(c0zj6);
                                niceNetworkModule2.e.LJIIIIZZ(new C0ZJ2(c901420ZHt, INetworkModule.LoadState.EMPTY));
                            } else {
                                niceNetworkModule2.getClass();
                                C901420ZHt c901420ZHt3 = c901420ZHt;
                                niceNetworkModule2.getClass();
                                C0ZJ6<Object> c0zj62 = new C0ZJ6<>(c901420ZHt3, result, new C776510URi(data.hasMore(), C898070Z4w.LIZLLL(data)));
                                niceNetworkModule2.LJIJI(c0zj62);
                                niceNetworkModule2.d.LJIIIIZZ(c0zj62);
                                niceNetworkModule2.e.LJIIIIZZ(new C0ZJ2(c901420ZHt, INetworkModule.LoadState.SUCCESS));
                            }
                        } else {
                            niceNetworkModule2.e.LJIIIIZZ(new C0ZJ2(c901420ZHt, INetworkModule.LoadState.ERROR));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("request failed: ");
                            sb.append(c1183850gns);
                            C1181120gjT.LIZJ("NiceNetworkModule", StringBuilderCache.release(sb), task.getError());
                        }
                        niceNetworkModule2.e.LJIIIIZZ(new C0ZJ2(c901420ZHt, INetworkModule.LoadState.FINISH));
                        C901420ZHt c901420ZHt4 = c901420ZHt;
                        INetworkModule.RequestType requestType = c901420ZHt4.LIZ;
                        if (requestType == INetworkModule.RequestType.REFRESH) {
                            niceNetworkModule2.e.LJIIIIZZ(new C0ZJ2(c901420ZHt4, INetworkModule.LoadState.REFRESH_FINISH));
                        } else {
                            if (requestType != INetworkModule.RequestType.LOAD_MORE) {
                                return;
                            }
                            niceNetworkModule2.e.LJIIIIZZ(new C0ZJ2(c901420ZHt4, INetworkModule.LoadState.LOADMORE_FINISH));
                        }
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public AContinuationS187S0300000_21(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
