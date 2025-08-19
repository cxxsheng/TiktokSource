package Y;

import X.C0OBI;
import X.C0OBM;
import X.C613950Nvq;
import X.C614440Nwd;
import X.C614550Nwo;
import X.C614600Nwt;
import X.C614630Nww;
import android.net.Uri;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.browser.IExternalHybridServiceAdapter;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchUtil;
import com.bytedance.android.ec.hybrid.data.gecko.HybridForestLoader;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.window.base.repository.searchhistorydb.WindowSearchHistoryDatabase;
import com.bytedance.android.shopping.store.repository.searchhistorydb.StoreSearchHistoryDatabase;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.common.db.ECSearchHistoryDatabase;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.nio.charset.Charset;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class AOSubscribeS195S0300000_14 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Long> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
            case 5:
                subscribe$5(this, observableEmitter);
                break;
            case 6:
                subscribe$6(this, observableEmitter);
                break;
            case 7:
                subscribe$7(this, observableEmitter);
                break;
            case 8:
                subscribe$8(this, observableEmitter);
                break;
            case 9:
                subscribe$9(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS195S0300000_14 aOSubscribeS195S0300000_14, ObservableEmitter it) {
        long jLIZLLL;
        Intrinsics.checkNotNullParameter(it, "it");
        C614550Nwo c614550Nwo = (C614550Nwo) aOSubscribeS195S0300000_14.l0;
        StoreSearchHistoryDatabase storeSearchHistoryDatabase = (StoreSearchHistoryDatabase) aOSubscribeS195S0300000_14.l1;
        C614440Nwd c614440Nwd = (C614440Nwd) aOSubscribeS195S0300000_14.l2;
        synchronized (c614550Nwo) {
            jLIZLLL = storeSearchHistoryDatabase.LIZJ().LIZLLL(c614440Nwd);
        }
        it.onNext(Long.valueOf(jLIZLLL));
    }

    public static final void subscribe$1(AOSubscribeS195S0300000_14 aOSubscribeS195S0300000_14, ObservableEmitter it) {
        int iLIZJ;
        Intrinsics.checkNotNullParameter(it, "it");
        C614550Nwo c614550Nwo = (C614550Nwo) aOSubscribeS195S0300000_14.l0;
        StoreSearchHistoryDatabase storeSearchHistoryDatabase = (StoreSearchHistoryDatabase) aOSubscribeS195S0300000_14.l1;
        C614440Nwd c614440Nwd = (C614440Nwd) aOSubscribeS195S0300000_14.l2;
        synchronized (c614550Nwo) {
            iLIZJ = storeSearchHistoryDatabase.LIZJ().LIZJ(c614440Nwd);
        }
        it.onNext(Integer.valueOf(iLIZJ));
    }

    public static final void subscribe$2(AOSubscribeS195S0300000_14 aOSubscribeS195S0300000_14, ObservableEmitter it) {
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(it, "it");
        C614550Nwo c614550Nwo = (C614550Nwo) aOSubscribeS195S0300000_14.l0;
        StoreSearchHistoryDatabase storeSearchHistoryDatabase = (StoreSearchHistoryDatabase) aOSubscribeS195S0300000_14.l1;
        C614440Nwd c614440Nwd = (C614440Nwd) aOSubscribeS195S0300000_14.l2;
        synchronized (c614550Nwo) {
            iLIZIZ = storeSearchHistoryDatabase.LIZJ().LIZIZ(c614440Nwd);
        }
        it.onNext(Integer.valueOf(iLIZIZ));
    }

    public static final void subscribe$4(AOSubscribeS195S0300000_14 aOSubscribeS195S0300000_14, ObservableEmitter it) {
        int iLJ;
        Intrinsics.checkNotNullParameter(it, "it");
        C0OBM c0obm = (C0OBM) aOSubscribeS195S0300000_14.l0;
        ECSearchHistoryDatabase eCSearchHistoryDatabase = (ECSearchHistoryDatabase) aOSubscribeS195S0300000_14.l1;
        C0OBI c0obi = (C0OBI) aOSubscribeS195S0300000_14.l2;
        synchronized (c0obm) {
            iLJ = eCSearchHistoryDatabase.LIZJ().LJ(c0obi);
        }
        it.onNext(Integer.valueOf(iLJ));
    }

    public static final void subscribe$5(AOSubscribeS195S0300000_14 aOSubscribeS195S0300000_14, ObservableEmitter it) {
        long jLIZJ;
        Intrinsics.checkNotNullParameter(it, "it");
        C0OBM c0obm = (C0OBM) aOSubscribeS195S0300000_14.l0;
        ECSearchHistoryDatabase eCSearchHistoryDatabase = (ECSearchHistoryDatabase) aOSubscribeS195S0300000_14.l1;
        C0OBI c0obi = (C0OBI) aOSubscribeS195S0300000_14.l2;
        synchronized (c0obm) {
            jLIZJ = eCSearchHistoryDatabase.LIZJ().LIZJ(c0obi);
        }
        it.onNext(Long.valueOf(jLIZJ));
    }

    public static final void subscribe$6(AOSubscribeS195S0300000_14 aOSubscribeS195S0300000_14, ObservableEmitter it) {
        int iLIZLLL;
        Intrinsics.checkNotNullParameter(it, "it");
        C0OBM c0obm = (C0OBM) aOSubscribeS195S0300000_14.l0;
        ECSearchHistoryDatabase eCSearchHistoryDatabase = (ECSearchHistoryDatabase) aOSubscribeS195S0300000_14.l1;
        C0OBI c0obi = (C0OBI) aOSubscribeS195S0300000_14.l2;
        synchronized (c0obm) {
            iLIZLLL = eCSearchHistoryDatabase.LIZJ().LIZLLL(c0obi);
        }
        it.onNext(Integer.valueOf(iLIZLLL));
    }

    public static final void subscribe$7(AOSubscribeS195S0300000_14 aOSubscribeS195S0300000_14, ObservableEmitter it) {
        long jLIZJ;
        Intrinsics.checkNotNullParameter(it, "it");
        C614600Nwt c614600Nwt = (C614600Nwt) aOSubscribeS195S0300000_14.l0;
        WindowSearchHistoryDatabase windowSearchHistoryDatabase = (WindowSearchHistoryDatabase) aOSubscribeS195S0300000_14.l1;
        C614630Nww c614630Nww = (C614630Nww) aOSubscribeS195S0300000_14.l2;
        synchronized (c614600Nwt) {
            jLIZJ = windowSearchHistoryDatabase.LIZJ().LIZJ(c614630Nww);
        }
        it.onNext(Long.valueOf(jLIZJ));
    }

    public static final void subscribe$8(AOSubscribeS195S0300000_14 aOSubscribeS195S0300000_14, ObservableEmitter it) {
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(it, "it");
        C614600Nwt c614600Nwt = (C614600Nwt) aOSubscribeS195S0300000_14.l0;
        WindowSearchHistoryDatabase windowSearchHistoryDatabase = (WindowSearchHistoryDatabase) aOSubscribeS195S0300000_14.l1;
        C614630Nww c614630Nww = (C614630Nww) aOSubscribeS195S0300000_14.l2;
        synchronized (c614600Nwt) {
            iLIZIZ = windowSearchHistoryDatabase.LIZJ().LIZIZ(c614630Nww);
        }
        it.onNext(Integer.valueOf(iLIZIZ));
    }

    public static final void subscribe$9(AOSubscribeS195S0300000_14 aOSubscribeS195S0300000_14, ObservableEmitter it) {
        int iLIZLLL;
        Intrinsics.checkNotNullParameter(it, "it");
        C614600Nwt c614600Nwt = (C614600Nwt) aOSubscribeS195S0300000_14.l0;
        WindowSearchHistoryDatabase windowSearchHistoryDatabase = (WindowSearchHistoryDatabase) aOSubscribeS195S0300000_14.l1;
        C614630Nww c614630Nww = (C614630Nww) aOSubscribeS195S0300000_14.l2;
        synchronized (c614600Nwt) {
            iLIZLLL = windowSearchHistoryDatabase.LIZJ().LIZLLL(c614630Nww);
        }
        it.onNext(Integer.valueOf(iLIZLLL));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void subscribe$3(AOSubscribeS195S0300000_14 aOSubscribeS195S0300000_14, final ObservableEmitter emitter) {
        boolean zBooleanValue;
        String queryParameter;
        String str;
        C613950Nvq c613950Nvq;
        IAdapterService iAdapterService;
        IExternalHybridServiceAdapter iExternaHybridService;
        JSONObject geckoFromChannel;
        String queryParameter2;
        String str2;
        String str3;
        Forest liveForest;
        Boolean bool;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        String str4 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        JSONObject jSONObjectLJIIZILJ = ((NativePrefetch) aOSubscribeS195S0300000_14.l0).LJIIZILJ(null);
        if (jSONObjectLJIIZILJ != null) {
            ((Ref.IntRef) aOSubscribeS195S0300000_14.l1).element = 2;
            emitter.onNext(jSONObjectLJIIZILJ);
            return;
        }
        int i = 1;
        ((Ref.IntRef) aOSubscribeS195S0300000_14.l1).element = 1;
        NativePrefetch nativePrefetch = (NativePrefetch) aOSubscribeS195S0300000_14.l0;
        C613950Nvq c613950Nvq2 = nativePrefetch.LJ().get(nativePrefetch.LJFF);
        if (c613950Nvq2 != null && (bool = c613950Nvq2.LJII) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            NativePrefetchUtil.INSTANCE.getClass();
            NativePrefetchUtil.LJIIJ("NativePrefetch", "use forest get config");
            NativePrefetch nativePrefetch2 = (NativePrefetch) aOSubscribeS195S0300000_14.l0;
            Uri uri = (Uri) aOSubscribeS195S0300000_14.l2;
            nativePrefetch2.getClass();
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (StringsKt__StringsJVMKt.startsWith$default(string, "http", false, 2, null)) {
                queryParameter2 = uri.toString();
            } else {
                queryParameter2 = uri.getQueryParameter("url");
                if (queryParameter2 == null) {
                    queryParameter2 = "";
                }
            }
            Intrinsics.checkNotNull(queryParameter2);
            C613950Nvq c613950Nvq3 = nativePrefetch2.LJ().get(nativePrefetch2.LJFF);
            if (c613950Nvq3 != null) {
                str2 = c613950Nvq3.LIZIZ;
            } else {
                str2 = null;
            }
            C613950Nvq c613950Nvq4 = nativePrefetch2.LJ().get(nativePrefetch2.LJFF);
            if (c613950Nvq4 != null) {
                str3 = c613950Nvq4.LIZJ;
            } else {
                str3 = null;
            }
            String strLJI = NativePrefetch.LJI(queryParameter2, str2, str3);
            if (strLJI != null && (liveForest = HybridForestLoader.INSTANCE.getLiveForest()) != null) {
                liveForest.fetchResourceAsync(strLJI, new RequestParams(objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0), new Function1<Response, Unit>() { // from class: com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch$readConfigByForest$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Response response) {
                        Response response2 = response;
                        Intrinsics.checkNotNullParameter(response2, "response");
                        byte[] bArrProvideBytes = response2.provideBytes();
                        if (bArrProvideBytes != null) {
                            Charset charsetForName = Charset.forName("utf-8");
                            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
                            try {
                                emitter.onNext(new JSONObject(new String(bArrProvideBytes, charsetForName)));
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.pre3.NativePrefetch$readConfigByForest$1$1", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                                emitter.onError(new Throwable("str is not json"));
                            }
                        } else {
                            emitter.onError(new Throwable("not find config"));
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            return;
        }
        NativePrefetchUtil.INSTANCE.getClass();
        NativePrefetchUtil.LJIIJ("NativePrefetch", "not use forest get config");
        NativePrefetch nativePrefetch3 = (NativePrefetch) aOSubscribeS195S0300000_14.l0;
        Uri uri2 = (Uri) aOSubscribeS195S0300000_14.l2;
        nativePrefetch3.getClass();
        String string2 = uri2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        if (StringsKt__StringsJVMKt.startsWith$default(string2, "http", false, 2, null)) {
            queryParameter = uri2.toString();
        } else {
            queryParameter = uri2.getQueryParameter("url");
        }
        C613950Nvq c613950Nvq5 = nativePrefetch3.LJ().get(nativePrefetch3.LJFF);
        if (c613950Nvq5 != null) {
            str = c613950Nvq5.LIZIZ;
        } else {
            str = null;
        }
        C613950Nvq c613950Nvq6 = nativePrefetch3.LJ().get(nativePrefetch3.LJFF);
        if (c613950Nvq6 != null) {
            str4 = c613950Nvq6.LIZJ;
        }
        String str5 = nativePrefetch3.LJFF;
        if (str5 == null || (c613950Nvq = nativePrefetch3.LJ().get(str5)) == null || c613950Nvq.LIZIZ == null || c613950Nvq.LIZJ == null || str == null || str4 == null || queryParameter == null || (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) == null || (iExternaHybridService = iAdapterService.getIExternaHybridService()) == null || (geckoFromChannel = iExternaHybridService.readGeckoFromChannel(queryParameter, str, str4)) == null) {
            return;
        }
        emitter.onNext(geckoFromChannel);
    }

    public AOSubscribeS195S0300000_14(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
