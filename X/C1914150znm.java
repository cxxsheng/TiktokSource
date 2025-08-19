package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.dito.common.DefaultDitoFragment;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.poi.fragment.PoiDetailBizContainerFragment;
import com.bytedance.locallife.poi.newdetail.chunk.ChunkUIDispatcher;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0znm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914150znm implements InterfaceC1914180znp {
    public final DefaultDitoFragment a;
    public final C1909660zgX b;
    public final Function1<C1909660zgX, Unit> c;
    public boolean d;
    public final String e;

    @Override // X.InterfaceC1914180znp
    public final void LIZ(ChunkUIDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
    }

    @Override // X.InterfaceC1914180znp
    public final boolean isReady() {
        return false;
    }

    @Override // X.InterfaceC1914180znp
    public final String name() {
        return this.e;
    }

    @Override // X.InterfaceC1914180znp
    public final void timeout() {
        update();
    }

    @Override // X.InterfaceC1914180znp
    public final void update() {
        if (this.d) {
            return;
        }
        this.d = true;
        final RecyclerView recyclerView = this.a.l;
        if (recyclerView == null) {
            return;
        }
        if (!recyclerView.isComputingLayout()) {
            this.c.invoke(this.b);
        } else {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0znn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (recyclerView.isComputingLayout()) {
                        TimonTransmit.android_view_View_postDelayed(recyclerView, this, 100L);
                    } else {
                        C1914150znm c1914150znm = this;
                        c1914150znm.c.invoke(c1914150znm.b);
                    }
                }
            });
        }
    }

    public C1914150znm(PoiDetailBizContainerFragment context, C1909660zgX requestBean, HashSet subscribeLynxViewSet, Function1 chunkUpdateCallback) {
        Object obj;
        Map<String, Object> data;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        Intrinsics.checkNotNullParameter(subscribeLynxViewSet, "subscribeLynxViewSet");
        Intrinsics.checkNotNullParameter(chunkUpdateCallback, "chunkUpdateCallback");
        this.a = context;
        this.b = requestBean;
        this.c = chunkUpdateCallback;
        DitoPageInfo ditoPageInfo = requestBean.LIZIZ;
        if (ditoPageInfo != null && (data = ditoPageInfo.getData()) != null) {
            obj = data.get("chunk_name");
        } else {
            obj = null;
        }
        this.e = obj instanceof String ? (String) obj : null;
    }
}
