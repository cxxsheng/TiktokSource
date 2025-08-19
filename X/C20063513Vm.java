package X;

import O.O;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.CookiesManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.TTDispatchResult;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.constants.CommonConstants;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.INetClient;
import com.ss.android.ugc.aweme.video.simplayer.TTNetClientApi;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* renamed from: X.13Vm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20063513Vm implements INetClient {
    public static IRetrofit LIZLLL;
    public static TTNetClientApi LJ;
    public final IRetrofit LIZ;
    public final TTNetClientApi LIZIZ;
    public final CompositeDisposable LIZJ;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.INetClient
    public final /* synthetic */ void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.INetClient
    public final void cancel() {
        this.LIZJ.clear();
    }

    public static C20063513Vm LJII() {
        if (PlayerSettingCenter.isEnableSimNetClientOpt().booleanValue()) {
            return new C20063513Vm();
        }
        return new C20063513Vm(LJ());
    }

    public C20063513Vm() {
        if (LIZLLL == null) {
            IRetrofit iRetrofitLJ = LJ();
            LIZLLL = iRetrofitLJ;
            LJ = (TTNetClientApi) iRetrofitLJ.create(TTNetClientApi.class);
        }
        this.LIZ = LIZLLL;
        this.LIZIZ = LJ;
        this.LIZJ = new CompositeDisposable();
    }

    public static IRetrofit LJ() {
        return RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(String.format("https://%s/", C20059413Tx.LIZIZ().defaultHost())).needCommonParams(!PlayerSettingCenter.isDisableNetClientCommonParams()).build();
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.INetClient
    public final Map<String, String> getRequestHeader(String str) {
        return LJI(str);
    }

    public C20063513Vm(IRetrofit iRetrofit) {
        this.LIZ = iRetrofit;
        this.LIZIZ = (TTNetClientApi) iRetrofit.create(TTNetClientApi.class);
        this.LIZJ = new CompositeDisposable();
    }

    public static Map<String, String> LJI(String str) {
        try {
            Map<String, String> mapAddRequestHeader = TTTokenManager.addRequestHeader(str);
            if (mapAddRequestHeader != null && !mapAddRequestHeader.isEmpty()) {
                mapAddRequestHeader.put("cookie", CookiesManagerEntry.getCookie(CookieManager.getInstance(), CommonConstants.LIZ, TokenCert.with("bpea-player_request_header_cookie")));
            }
            if (mapAddRequestHeader == null) {
                return new HashMap();
            }
            return mapAddRequestHeader;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.sim1.sim30", "greheasta3", "java/lang/Throwable", ProfileManager.VERSION);
            return new HashMap();
        }
    }

    public static List LJIIIIZZ(Map map) {
        if (map != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(new Header((String) entry.getKey(), (String) entry.getValue()));
            }
            return arrayList;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.INetClient
    public final String getBackupDomain(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            TTDispatchResult tTDispatchResultTtUrlDispatch = TTNetInit.ttUrlDispatch(str);
            if (tTDispatchResultTtUrlDispatch != null && !TextUtils.isEmpty(tTDispatchResultTtUrlDispatch.getFinalUrl())) {
                PlayerLog.LIZ(O.C("final url: ", tTDispatchResultTtUrlDispatch.getFinalUrl()));
                return tTDispatchResultTtUrlDispatch.getFinalUrl();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.sim30", "gbac1dom", "java/lang/Exception", ProfileManager.VERSION);
            PlayerLog.LJ("PlayerLog", "ttnet ttUrlDispatch Error", e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.INetClient
    public final void LIZIZ(String str, C13US c13us) {
        LJFF(str, null, null, 0, c13us, false);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.INetClient
    public final void LIZ(String str, Map<String, String> map, C13US c13us) {
        LJFF(str, map, null, 0, c13us, false);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.INetClient
    public final void LIZLLL(String str, Map<String, String> map, JSONObject jSONObject, int i, C13US c13us) {
        LJFF(str, map, jSONObject, i, c13us, false);
    }

    public final void LJFF(final String str, final Map<String, String> map, final JSONObject jSONObject, final int i, final C13US c13us, final boolean z) {
        CompositeDisposable compositeDisposable = this.LIZJ;
        Observable observableSubscribeOn = Observable.fromCallable(new Callable<C20063313Vk>() { // from class: X.13Vl
            @Override // java.util.concurrent.Callable
            public final C20063313Vk call() {
                Call<String> callPost;
                C20063313Vk c20063313Vk = new C20063313Vk();
                try {
                    if (i != 1) {
                        callPost = this.f.LIZIZ.get(str, C20063513Vm.LJIIIIZZ(map));
                    } else {
                        callPost = this.f.LIZIZ.post(str, C20063513Vm.LJIIIIZZ(map), jSONObject);
                    }
                    SsResponse<String> ssResponseExecute = callPost.execute();
                    try {
                        if (z && !C13QW.LIZ(ssResponseExecute.headers())) {
                            for (Header header : ssResponseExecute.headers()) {
                                if (header != null) {
                                    ((HashMap) c20063313Vk.LIZIZ).put(header.getName(), header.getValue());
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(ssResponseExecute.body())) {
                            c20063313Vk.LIZ = new JSONObject(ssResponseExecute.body());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.SimNetClient$2", "cal", "java/lang/Exception", ProfileManager.VERSION);
                        c20063313Vk.LIZJ = e;
                        c20063313Vk.LIZLLL = -2;
                    }
                    if (c20063313Vk.LIZJ == null && !ssResponseExecute.isSuccessful()) {
                        c20063313Vk.LIZJ = new Exception("http fail");
                        c20063313Vk.LIZLLL = ssResponseExecute.code();
                        return c20063313Vk;
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vi.sim1.SimNetClient$2", "cal", "java/lang/Exception", ProfileManager.VERSION);
                    PlayerLog.LIZ(O.C("ttnet doTask startTask e:", Log.getStackTraceString(e2)));
                    c20063313Vk.LIZJ = e2;
                }
                return c20063313Vk;
            }
        }).subscribeOn(Schedulers.io());
        AbstractC1630430sQA<C20063313Vk> abstractC1630430sQA = new AbstractC1630430sQA<C20063313Vk>() { // from class: X.13Vj
            @Override // io.reactivex.Observer
            public final void onComplete() {
                PlayerLog.LIZ("ttnet doTask startTask onComplete");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
                PlayerLog.LJ("PlayerLog", "ttnet doTask startTask onError", th);
                c13us.LIZ(null, null, new INetClient.NetError(-1, "error", th));
            }

            @Override // io.reactivex.Observer
            public final void onNext(Object obj) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                C20063313Vk c20063313Vk = (C20063313Vk) obj;
                if (PlayerLog.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ttnet doTask startTask onNext:");
                    JSONObject jSONObject2 = c20063313Vk.LIZ;
                    if (jSONObject2 != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    } else {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "json null.";
                    }
                    sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    PlayerLog.LIZ(StringBuilderCache.release(sb));
                }
                if (c20063313Vk.LIZJ == null) {
                    c13us.LIZ(c20063313Vk.LIZ, c20063313Vk.LIZIZ, null);
                } else {
                    c13us.LIZ(c20063313Vk.LIZ, c20063313Vk.LIZIZ, new INetClient.NetError(c20063313Vk.LIZLLL, "net error", c20063313Vk.LIZJ));
                }
            }
        };
        observableSubscribeOn.subscribeWith(abstractC1630430sQA);
        compositeDisposable.add(abstractC1630430sQA);
    }
}
