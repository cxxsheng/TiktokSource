package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.cube.api.model.DelegateStatus;
import com.bytedance.locallife.dito.common.DefaultDitoFragment;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.poi.fragment.PoiDetailBizContainerFragment;
import com.bytedance.locallife.poi.newdetail.chunk.ChunkUIDispatcher;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0znl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914140znl implements InterfaceC1914180znp, Observer<JSONObject> {
    public final DefaultDitoFragment a;
    public final C1909660zgX b;
    public final HashSet<String> c;
    public final Function1<C1909660zgX, Unit> d;
    public boolean e;
    public boolean f;
    public final String g;
    public InterfaceC1914250znw h;

    @Override // X.InterfaceC1914180znp
    public final boolean isReady() {
        return this.e;
    }

    @Override // X.InterfaceC1914180znp
    public final String name() {
        return this.g;
    }

    @Override // X.InterfaceC1914180znp
    public final void timeout() {
        this.a.eW().g.LJJJJZI(1, "lynx_fmp_live_data").removeObserver(this);
        update();
    }

    @Override // X.InterfaceC1914180znp
    public final void update() {
        if (this.f) {
            return;
        }
        this.f = true;
        final RecyclerView recyclerView = this.a.l;
        if (recyclerView == null) {
            return;
        }
        if (!recyclerView.isComputingLayout()) {
            this.d.invoke(this.b);
        } else {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0zno
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (recyclerView.isComputingLayout()) {
                        TimonTransmit.android_view_View_postDelayed(recyclerView, this, 100L);
                    } else {
                        C1914140znl c1914140znl = this;
                        c1914140znl.d.invoke(c1914140znl.b);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC1914180znp
    public final void LIZ(ChunkUIDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.h = dispatcher;
        if (this.c.isEmpty()) {
            this.e = true;
            InterfaceC1914250znw interfaceC1914250znw = this.h;
            if (interfaceC1914250znw != null) {
                interfaceC1914250znw.LIZ(this);
                return;
            }
            return;
        }
        this.a.eW().g.LJJJJZI(1, "lynx_fmp_live_data").observe(this.a, this);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("viewTag");
            if (this.c.contains(strOptString)) {
                jSONObject.optInt("height");
                Object objOpt = jSONObject.opt("lynxLoadState");
                if (!(objOpt instanceof DelegateStatus)) {
                    objOpt = null;
                }
                boolean zOptBoolean = jSONObject.optBoolean("lynxVisible");
                boolean zOptBoolean2 = jSONObject.optBoolean("lynxPreload");
                if (objOpt != null && objOpt != DelegateStatus.LOADING && objOpt != DelegateStatus.INIT) {
                    if (!zOptBoolean && zOptBoolean2 && objOpt == DelegateStatus.SUCCESS) {
                        return;
                    }
                    this.c.remove(strOptString);
                    if (!this.c.isEmpty()) {
                        return;
                    }
                    this.e = true;
                    InterfaceC1914250znw interfaceC1914250znw = this.h;
                    if (interfaceC1914250znw != null) {
                        interfaceC1914250znw.LIZ(this);
                    }
                    this.a.eW().g.LJJJJZI(1, "lynx_fmp_live_data").removeObserver(this);
                }
            }
        }
    }

    public C1914140znl(PoiDetailBizContainerFragment context, C1909660zgX requestBean, HashSet subscribeLynxViewSet, Function1 chunkUpdateCallback) {
        Object obj;
        Map<String, Object> data;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestBean, "requestBean");
        Intrinsics.checkNotNullParameter(subscribeLynxViewSet, "subscribeLynxViewSet");
        Intrinsics.checkNotNullParameter(chunkUpdateCallback, "chunkUpdateCallback");
        this.a = context;
        this.b = requestBean;
        this.c = subscribeLynxViewSet;
        this.d = chunkUpdateCallback;
        DitoPageInfo ditoPageInfo = requestBean.LIZIZ;
        if (ditoPageInfo != null && (data = ditoPageInfo.getData()) != null) {
            obj = data.get("chunk_name");
        } else {
            obj = null;
        }
        this.g = obj instanceof String ? (String) obj : null;
    }
}
