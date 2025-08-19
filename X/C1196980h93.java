package X;

import android.content.Context;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamSignal;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.search.ai.commonbiz.sse.SseChunkStreamNetworkCore;
import com.ss.android.ugc.aweme.search.ai.commonbiz.sse.common.SearchStreamCore;
import com.ss.android.ugc.aweme.search.ai.specificbiz.abtest.SearchAiSseRequestConfigExperiment;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommandData;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h93, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1196980h93 implements InterfaceC1197350h9e {
    public final SseChunkStreamNetworkCore<?> LIZ;
    public final RequestType LIZIZ;
    public final ResponseType LIZJ;
    public final Map<String, Object> LIZLLL;
    public final Map<Executor, Set<InterfaceC1184650gpA>> LJ;
    public final int LJFF;
    public String LJI;
    public final boolean LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public C1184690gpE LJIIJ;
    public C1894850zIe LJIIJJI;
    public Task<?> LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public final Context LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public RunnableC1197100h9F LJIJJLI;

    public final C1184690gpE LIZIZ() {
        C1184690gpE c1184690gpE = this.LJIIJ;
        if (c1184690gpE != null) {
            return c1184690gpE;
        }
        Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_EXTRA);
        return null;
    }

    @Override // X.InterfaceC1197350h9e
    public final void LIZ() {
        if (!LIZJ() && LIZLLL()) {
            LJII(false);
        }
    }

    public final boolean LIZJ() {
        C1894850zIe c1894850zIe;
        Task<?> task = this.LJIIL;
        if ((task != null && task.isCancelled()) || (((c1894850zIe = this.LJIIJJI) != null && c1894850zIe.LIZIZ()) || this.LJIIJJI == null)) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        String str;
        if (LIZJ() || Intrinsics.areEqual(this.LJIILL, "done") || (str = this.LJIIIIZZ) == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    public final void LJ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onComplete: isCancelled=");
        sb.append(LIZJ());
        CachalotALog.LJ("SseDataCallback", StringBuilderCache.release(sb));
        if (LIZJ()) {
            return;
        }
        if (z) {
            C1894850zIe c1894850zIe = this.LJIIJJI;
            if (c1894850zIe != null) {
                c1894850zIe.cancel();
            }
            this.LJIIJJI = null;
            SseChunkStreamNetworkCore<?> sseChunkStreamNetworkCore = this.LIZ;
            C1894850zIe c1894850zIe2 = sseChunkStreamNetworkCore.LIZJ;
            if (c1894850zIe2 != null) {
                c1894850zIe2.cancel();
            }
            sseChunkStreamNetworkCore.LIZJ = null;
        }
        C0Z16 c0z16 = new C0Z16(this.LIZIZ, LoadState.FINISH, ResponseType.CHUNK_STREAM, LIZIZ().LIZ, LIZIZ().LIZIZ, LIZIZ().LIZJ, null, null, 192);
        SseChunkStreamNetworkCore<?> sseChunkStreamNetworkCore2 = this.LIZ;
        sseChunkStreamNetworkCore2.getClass();
        C1196770h8i.LJ(sseChunkStreamNetworkCore2.LIZLLL, c0z16);
    }

    public final void LJFF(Throwable th) {
        String message;
        if (LIZJ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFailed: ");
        String message2 = null;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        CachalotALog.LIZJ("SseDataCallback", StringBuilderCache.release(sb), th);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SseDataCallback - onFailed error = ");
        if (th != null) {
            message2 = th.getMessage();
        }
        sb2.append(message2);
        StringBuilderCache.release(sb2);
        if (LIZLLL()) {
            LJII(false);
        } else {
            LJI(th);
        }
    }

    public final void LJI(Throwable th) {
        C1894850zIe c1894850zIe = this.LJIIJJI;
        if (c1894850zIe != null) {
            c1894850zIe.cancel();
        }
        this.LJIIJJI = null;
        SseChunkStreamNetworkCore<?> sseChunkStreamNetworkCore = this.LIZ;
        C1894850zIe c1894850zIe2 = sseChunkStreamNetworkCore.LIZJ;
        if (c1894850zIe2 != null) {
            c1894850zIe2.cancel();
        }
        sseChunkStreamNetworkCore.LIZJ = null;
        try {
            C0Z16 c0z16 = new C0Z16(this.LIZIZ, LoadState.ERROR, ResponseType.CHUNK_STREAM, LIZIZ().LIZ, LIZIZ().LIZIZ, LIZIZ().LIZJ, null, th, 64);
            SseChunkStreamNetworkCore<?> sseChunkStreamNetworkCore2 = this.LIZ;
            sseChunkStreamNetworkCore2.getClass();
            C1196770h8i.LJ(sseChunkStreamNetworkCore2.LIZLLL, c0z16);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.sse.sse2", "poer", "java/lang/Exception", ProfileManager.VERSION);
            SearchTool.LIZLLL(e);
            SearchTool.LJIIL("SearchCommonCustomCrash", e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("postError: ");
            sb.append(e.getMessage());
            C1200500hEj.LJFF(StringBuilderCache.release(sb), e);
        }
    }

    public final void LJII(boolean z) {
        int iIntValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("retryRequest fromNetChange = ");
        sb.append(z);
        sb.append(", isCancelled=");
        sb.append(LIZJ());
        CachalotALog.LIZJ("SseDataCallback", StringBuilderCache.release(sb), null);
        if (LIZJ()) {
            return;
        }
        this.LJIJJ = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("retryRequest lastKey = ");
        sb2.append(this.LJIILLIIL);
        sb2.append(", lastNextKey=");
        sb2.append(this.LJIIIIZZ);
        sb2.append(", retryRequestCount=");
        sb2.append(this.LJFF);
        CachalotALog.LIZJ("SseDataCallback", StringBuilderCache.release(sb2), null);
        Runnable runnable = new Runnable() { // from class: X.0h94
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iLIZ;
                AbstractC1197040h99 abstractC1197040h99;
                int iIntValue2;
                boolean z2;
                InterfaceC1197080h9D<?> interfaceC1197080h9D;
                if (NetworkUtils.isNetworkAvailable(this.a.LJIIZILJ)) {
                    C1196980h93 c1196980h93 = this.a;
                    if (c1196980h93.LJII) {
                        iLIZ = C1189270gwc.LIZ.getAndIncrement();
                    } else {
                        iLIZ = C0Z0R.LIZ(c1196980h93.LIZLLL);
                    }
                    C1196980h93 c1196980h932 = this.a;
                    Set<? extends InterfaceC1183870gnu> set = null;
                    if (c1196980h932.LJIIIZ && ((interfaceC1197080h9D = c1196980h932.LIZ.LJIILLIIL) == null || (interfaceC1197080h9D instanceof SearchStreamCore))) {
                        Intrinsics.checkNotNull(interfaceC1197080h9D, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.ai.commonbiz.sse.common.SearchStreamCore<*>");
                        abstractC1197040h99 = ((SearchStreamCore) interfaceC1197080h9D).LIZIZ;
                    } else {
                        abstractC1197040h99 = null;
                    }
                    C1196980h93 c1196980h933 = this.a;
                    SseChunkStreamNetworkCore<?> sseChunkStreamNetworkCore = c1196980h933.LIZ;
                    String firstRequestSearchId = c1196980h933.LJI;
                    String str = c1196980h933.LJIILLIIL;
                    String str2 = c1196980h933.LJIIIIZZ;
                    int i = c1196980h933.LJFF + 1;
                    sseChunkStreamNetworkCore.getClass();
                    Intrinsics.checkNotNullParameter(firstRequestSearchId, "firstRequestSearchId");
                    Integer retryRequestMaxCount = SearchAiSseRequestConfigExperiment.LIZ.getRetryRequestMaxCount();
                    if (retryRequestMaxCount != null) {
                        iIntValue2 = retryRequestMaxCount.intValue();
                    } else {
                        iIntValue2 = 8;
                    }
                    if (i > iIntValue2) {
                        c1196980h933.LJI(new Exception("retryRequestCount > SearchAiSseRequestConfigExperiment.getRetryRequestMaxCount()"));
                        return;
                    }
                    if (!sseChunkStreamNetworkCore.LJFF && iLIZ != sseChunkStreamNetworkCore.LJIJI) {
                        return;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (str2 != null && str2.length() != 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        str2 = "";
                    }
                    linkedHashMap.put("next_key", str2);
                    if (str == null || str.length() == 0) {
                        str = "";
                    }
                    linkedHashMap.put("key", str);
                    if (StringExtKt.isNotNullOrEmpty(firstRequestSearchId)) {
                        linkedHashMap.put("search_id", firstRequestSearchId);
                    } else {
                        c1196980h933.LJI(new Exception("searchId.isNotNullOrEmpty()"));
                    }
                    RequestType requestType = sseChunkStreamNetworkCore.LJIIJ;
                    if (requestType == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lastRequestType");
                        requestType = null;
                    }
                    Map<String, Object> map = sseChunkStreamNetworkCore.LJIIJJI;
                    if (map == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lastParams");
                        map = null;
                    }
                    C0Z0P c0z0p = sseChunkStreamNetworkCore.LJIIL;
                    Set<? extends C0Z4L> set2 = sseChunkStreamNetworkCore.LJIILIIL;
                    if (set2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lastParamInterceptors");
                        set2 = null;
                    }
                    Map<Executor, ? extends Set<InterfaceC1184650gpA>> map2 = sseChunkStreamNetworkCore.LJIILJJIL;
                    if (map2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lastResponseHandlers");
                        map2 = null;
                    }
                    Set<? extends InterfaceC1183870gnu> set3 = sseChunkStreamNetworkCore.LJIILL;
                    if (set3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lastRequestTaskPrefetchers");
                    } else {
                        set = set3;
                    }
                    SseChunkStreamNetworkCore.LJFF(sseChunkStreamNetworkCore, requestType, map, c0z0p, set2, map2, set, true, i, firstRequestSearchId, linkedHashMap, false, abstractC1197040h99, 1024);
                    return;
                }
                this.a.LJIJI = true;
            }
        };
        if (NetworkUtils.isNetworkAvailable(this.LJIIZILJ)) {
            this.LJIJI = false;
            if (this.LJFF != 0 && !z) {
                Integer intervalTimePerRequest = SearchAiSseRequestConfigExperiment.LIZ.getIntervalTimePerRequest();
                if (intervalTimePerRequest != null) {
                    iIntValue = intervalTimePerRequest.intValue();
                } else {
                    iIntValue = 2;
                }
                ThreadUtils.LIZJ(iIntValue * 1000, runnable);
                return;
            }
            ThreadUtils.runOnUiThread(runnable);
            return;
        }
        this.LJIJI = true;
    }

    public final void onEvent(String str, String str2, final AiStreamCommandData model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.LJFF == 0 && this.LJI.length() == 0 && C1027510cji.LIZ(model.getSearchId())) {
            String searchId = model.getSearchId();
            Intrinsics.checkNotNull(searchId);
            this.LJI = searchId;
        }
        model.setRetryRequestCount(Integer.valueOf(this.LJFF));
        this.LJIILLIIL = model.getKey();
        this.LJIIIIZZ = model.getNextKey();
        C0Z16 c0z16 = new C0Z16(this.LIZIZ, LoadState.SUCCESS, ResponseType.CHUNK_STREAM, LIZIZ().LIZ, LIZIZ().LIZIZ, LIZIZ().LIZJ, new C1184710gpG(this.LIZIZ, ChunkStreamSignal.RAW, model, LIZIZ()), null, 128);
        Set<InterfaceC1184650gpA> set = this.LJ.get(Task.BACKGROUND_EXECUTOR);
        if (set != null) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                ((InterfaceC1184650gpA) it.next()).LIZIZ(this.LIZIZ, this.LIZJ, model, LIZIZ().LIZ);
            }
        }
        final Set<InterfaceC1184650gpA> set2 = this.LJ.get(Task.UI_THREAD_EXECUTOR);
        final int i = this.LJIILIIL;
        if (set2 != null) {
            CachalotALog.LJ("SseDataCallback", "onEvent  handlerInUIThread.forEach");
            SearchTool.LJIILJJIL(new Runnable() { // from class: X.0h9E
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Set<InterfaceC1184650gpA> set3 = set2;
                    int i2 = i;
                    C1196980h93 c1196980h93 = this;
                    AiStreamCommandData aiStreamCommandData = model;
                    for (InterfaceC1184650gpA interfaceC1184650gpA : set3) {
                        if (!(interfaceC1184650gpA instanceof InterfaceC1197200h9P) || i2 == 0) {
                            interfaceC1184650gpA.LIZIZ(c1196980h93.LIZIZ, c1196980h93.LIZJ, aiStreamCommandData, c1196980h93.LIZIZ().LIZ);
                        }
                    }
                }
            });
        }
        if (this.LJIILIIL == 0 && this.LJFF == 0) {
            SseChunkStreamNetworkCore<?> sseChunkStreamNetworkCore = this.LIZ;
            sseChunkStreamNetworkCore.getClass();
            C1196770h8i.LJ(sseChunkStreamNetworkCore.LJIIIIZZ, c0z16);
        }
        SseChunkStreamNetworkCore<?> sseChunkStreamNetworkCore2 = this.LIZ;
        sseChunkStreamNetworkCore2.getClass();
        C1196770h8i.LJ(sseChunkStreamNetworkCore2.LJII, c0z16);
        this.LJIILIIL++;
    }

    @Override // X.InterfaceC1197350h9e
    public void onEvent(String str, String str2, String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent: id=");
        sb.append(str);
        sb.append(", type=");
        sb.append(str2);
        sb.append(", isCancelled=");
        sb.append(LIZJ());
        sb.append(", data=");
        sb.append(data);
        CachalotALog.LJ("SseDataCallback", StringBuilderCache.release(sb));
        int iIntValue = 1;
        this.LJIILJJIL++;
        if (LIZJ()) {
            return;
        }
        this.LJIILL = str2;
        if (Intrinsics.areEqual(str2, "done")) {
            LJ(true);
            return;
        }
        if (Intrinsics.areEqual(str2, "keepalive")) {
            return;
        }
        try {
            AiStreamCommandData aiStreamCommandData = (AiStreamCommandData) SseChunkStreamNetworkCore.LJIJJLI.fromJson(data, AiStreamCommandData.class);
            if (aiStreamCommandData != null) {
                if (aiStreamCommandData.isError()) {
                    Integer statusCode = aiStreamCommandData.getStatusCode();
                    if (statusCode != null) {
                        iIntValue = statusCode.intValue();
                    }
                    ApiServerException apiServerException = new ApiServerException(iIntValue);
                    String statusMessage = aiStreamCommandData.getStatusMessage();
                    if (statusMessage == null) {
                        statusMessage = "unknown";
                    }
                    apiServerException.setErrorMsg(statusMessage);
                    LJI(apiServerException);
                    return;
                }
                String str3 = this.LJIIIIZZ;
                if (str3 == null || Intrinsics.areEqual(str3, aiStreamCommandData.getKey())) {
                    onEvent(str, str2, aiStreamCommandData);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.sse.sse2", "oe", "java/lang/Exception", ProfileManager.VERSION);
            LJFF(e);
            SearchTool.LJIIL("SearchCommonCustomCrash", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1196980h93(SseChunkStreamNetworkCore<?> core, RequestType requestType, ResponseType responseType, Map<String, Object> params, Map<Executor, ? extends Set<InterfaceC1184650gpA>> responseHandlers, int i, String firstRequestSearchId, boolean z, String str) {
        Intrinsics.checkNotNullParameter(core, "core");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(responseHandlers, "responseHandlers");
        Intrinsics.checkNotNullParameter(firstRequestSearchId, "firstRequestSearchId");
        this.LIZ = core;
        this.LIZIZ = requestType;
        this.LIZJ = responseType;
        this.LIZLLL = params;
        this.LJ = responseHandlers;
        this.LJFF = i;
        this.LJI = firstRequestSearchId;
        this.LJII = z;
        this.LJIIIIZZ = str;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        this.LJIIZILJ = applicationContext;
        this.LJIJ = NetworkUtils.isNetworkAvailable(applicationContext);
    }
}
