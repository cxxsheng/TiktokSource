package X;

import X.C0Z0P;
import X.C1183890gnw;
import X.C896690Yzo;
import X.C896730Yzs;
import X.InterfaceC899940ZCb;
import Y.AObjectS159S0100000_21;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.search.ai.commonbiz.sse.SseChunkStreamNetworkCore;
import com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommandData;
import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools;
import com.ss.android.ugc.aweme.search.op.standard.SearchToken;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yzo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896690Yzo<MODEL> implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int g = 0;
    public final LifecycleOwner a;
    public final C896650Yzk b;
    public final SseChunkStreamNetworkCore<AiStreamCommandData> c;
    public InterfaceC896680Yzn<MODEL> d;
    public final NetworkStateManager e;
    public final C896700Yzp f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.d = null;
        this.c.LIZLLL();
        this.e.unRegisterChangeListener(this.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0Yzp, com.ss.android.ugc.aweme.base.utils.NetworkStateManager$NetworkStateChangeListener] */
    public C896690Yzo(FragmentActivity lifecycleOwner, C896650Yzk config) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = lifecycleOwner;
        this.b = config;
        SseChunkStreamNetworkCore<AiStreamCommandData> sseChunkStreamNetworkCore = new SseChunkStreamNetworkCore<>(new InterfaceC896750Yzu(this) { // from class: com.ss.android.ugc.aweme.search.ai.commonbiz.sse.common.SearchSseNetworkManager$chunkStreamNetworkCore$1
            public final /* synthetic */ C896690Yzo<Object> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC896750Yzu
            public final Pair<Task<Object>, C1183890gnw> LIZ(RequestType requestType, Map<String, Object> params, C0Z0P c0z0p) {
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(params, "params");
                C896690Yzo<Object> c896690Yzo = this.LIZ;
                c896690Yzo.getClass();
                final C896730Yzs c896730Yzs = new C896730Yzs();
                String str = c896690Yzo.b.LIZ;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c896730Yzs.LIZLLL = str;
                this.LIZ.getClass();
                Map<String, String> map = c896730Yzs.LJ;
                for (Map.Entry<String, Object> entry : params.entrySet()) {
                    map.put(entry.getKey(), entry.getValue().toString());
                }
                C1183890gnw c1183890gnw = new C1183890gnw();
                c1183890gnw.LIZ = System.currentTimeMillis();
                Task taskLJ = SearchNiceRequestTools.LJ(SearchToken.LIZJ, c896730Yzs, new InterfaceC899940ZCb() { // from class: X.0Yzt
                    @Override // X.InterfaceC899940ZCb
                    public final Map<String, String> LIZ(AbstractSearchRequest<?> request) {
                        Intrinsics.checkNotNullParameter(request, "request");
                        if (request instanceof C896730Yzs) {
                            C896730Yzs c896730Yzs2 = (C896730Yzs) request;
                            if (!c896730Yzs2.LJ.isEmpty()) {
                                return c896730Yzs2.LJ;
                            }
                            return null;
                        }
                        return null;
                    }

                    @Override // X.InterfaceC899940ZCb
                    public final Task<?> LIZIZ(Map<String, String> requestParamMap) {
                        Intrinsics.checkNotNullParameter(requestParamMap, "requestParamMap");
                        AbstractSearchRequest<Object> abstractSearchRequest = c896730Yzs;
                        if (abstractSearchRequest instanceof C896730Yzs) {
                            Lazy lazy = SearchAiApi.LIZ;
                            String path = ((C896730Yzs) abstractSearchRequest).LIZLLL;
                            Intrinsics.checkNotNullParameter(path, "path");
                            try {
                                return SearchAiApi.LIZ().searchSseDataTask(path, requestParamMap);
                            } catch (ExecutionException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.api.SearchAiApi", "searchSseTask", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                                throw ModelChecker.getCompatibleException(e);
                            }
                        }
                        return null;
                    }
                }, new ALambdaS494S0200000_21(c1183890gnw, c0z0p, 43));
                Intrinsics.checkNotNull(taskLJ, "null cannot be cast to non-null type bolts.Task<kotlin.Any>");
                return new Pair<>(taskLJ, c1183890gnw);
            }
        }, true);
        this.c = sseChunkStreamNetworkCore;
        NetworkStateManager networkStateManager = NetworkStateManager.getInstance();
        this.e = networkStateManager;
        AObjectS159S0100000_21 aObjectS159S0100000_21 = new AObjectS159S0100000_21(this, 321);
        AObjectS159S0100000_21 aObjectS159S0100000_212 = new AObjectS159S0100000_21(this, 322);
        ?? r1 = new NetworkStateManager.NetworkStateChangeListener(this) { // from class: X.0Yzp
            public final /* synthetic */ C896690Yzo<Object> a;

            {
                this.a = this;
            }

            @Override // com.ss.android.ugc.aweme.base.utils.NetworkStateManager.NetworkStateChangeListener
            public final void onChange(NetworkUtils.NetworkType networkType) {
                this.a.c.LJII(networkType);
            }
        };
        this.f = r1;
        sseChunkStreamNetworkCore.LIZJ(lifecycleOwner, aObjectS159S0100000_21);
        sseChunkStreamNetworkCore.LJII.LIZ(lifecycleOwner, aObjectS159S0100000_212);
        lifecycleOwner.getLifecycle().addObserver(this);
        networkStateManager.registerChangeListener(r1);
    }
}
