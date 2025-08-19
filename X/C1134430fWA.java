package X;

import Y.AConsumerS112S0100000_25;
import android.content.ComponentCallbacks2;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradePageWhitelistServiceImpl;
import com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.pendant_base.playlet_incentive.IPlayletIncentiveNetApi;
import com.ss.android.ugc.pendant_base.playlet_incentive.RequestStatus;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* renamed from: X.0fWA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134430fWA {
    public static final C1134430fWA LIZ = new C1134430fWA();
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static volatile C1132990fTq LIZLLL;
    public static volatile C1132990fTq LJ;
    public static volatile C1132990fTq LJFF;
    public static volatile boolean LJI;
    public static volatile String LJII;
    public static volatile String LJIIIIZZ;
    public static volatile boolean LJIIIZ;
    public static final MutableLiveData<RequestStatus> LJIIJ;
    public static final AtomicBoolean LJIIJJI;
    public static final AtomicBoolean LJIIL;
    public static final AtomicBoolean LJIILIIL;
    public static final AtomicBoolean LJIILJJIL;
    public static final AtomicBoolean LJIILL;
    public static final AtomicBoolean LJIILLIIL;
    public static long LJIIZILJ;
    public static final MutableLiveData<Boolean> LJIJ;
    public static final AtomicBoolean LJIJI;
    public static final AtomicBoolean LJIJJ;
    public static final String LJIJJLI;
    public static final IPlayletIncentiveNetApi LJIL;
    public static final ConcurrentHashMap<String, InterfaceC1134890fWu> LJJ;
    public static ArrayBlockingQueue<String> LJJI;
    public static final MutableLiveData<Boolean> LJJIFFI;

    public static String LIZ() {
        InterfaceC1134890fWu interfaceC1134890fWu = LJJ.get("playlet");
        if (interfaceC1134890fWu != null) {
            return interfaceC1134890fWu.LJJIIJ();
        }
        return null;
    }

    public static Map LIZIZ() {
        InterfaceC1134890fWu interfaceC1134890fWu = LJJ.get("playlet");
        if (interfaceC1134890fWu != null) {
            return interfaceC1134890fWu.LJJJJJ();
        }
        return null;
    }

    public static String LIZLLL() {
        JSONObject awemeInfo;
        InterfaceC1134890fWu interfaceC1134890fWu = LJJ.get("playlet");
        if (interfaceC1134890fWu != null && (awemeInfo = interfaceC1134890fWu.getAwemeInfo()) != null) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(awemeInfo);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.length() > 0) {
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
            return null;
        }
        C779860Ubl.LIZIZ("PlayletIncentiveNetHelper", "getJumpSchema getAwemeInfo is null");
        return null;
    }

    public static boolean LJ() {
        InterfaceC1135470fXq interfaceC1135470fXq;
        ComponentCallbacks2 currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        if ((currentActivity instanceof InterfaceC1135470fXq) && (interfaceC1135470fXq = (InterfaceC1135470fXq) currentActivity) != null) {
            String previousPage = interfaceC1135470fXq.getPreviousPage();
            String enterMethod = interfaceC1135470fXq.getEnterMethod();
            if (Intrinsics.areEqual(previousPage, "incentive_task_page")) {
                if (Intrinsics.areEqual(enterMethod, "playlet_task") || Intrinsics.areEqual(enterMethod, "playlet_task_hide_pendant")) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LJFF() {
        Intrinsics.checkNotNullExpressionValue(DowngradePageWhitelistServiceImpl.LIZ(), "getService(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isNeedShowBottomText, pendantUniqueKey = ");
        sb.append(LJII);
        C779860Ubl.LIZ("PlayletIncentiveNetHelper", StringBuilderCache.release(sb));
        if (LJIIIZ || LJ()) {
            return true;
        }
        return false;
    }

    public static boolean LJI() {
        PlayletVideoParam playletVideoParamM;
        if (!LJIJJ.get()) {
            return false;
        }
        ComponentCallbacks2 currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            currentActivity = ActivityStack.getTopActivity();
        }
        if (currentActivity instanceof InterfaceC1129310fNu) {
            String previousPage = null;
            InterfaceC1129310fNu interfaceC1129310fNu = (InterfaceC1129310fNu) currentActivity;
            if (interfaceC1129310fNu != null && (playletVideoParamM = interfaceC1129310fNu.M()) != null) {
                previousPage = playletVideoParamM.getPreviousPage();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isTaskToCenterToPlaylet, prePage = ");
            sb.append(previousPage);
            C779860Ubl.LIZJ("PlayletIncentiveNetHelper", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(previousPage, "playlet_center_page_stream")) {
                return true;
            }
        }
        return false;
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        String strRelease = StringBuilderCache.release(sb);
        LJIIJ = new MutableLiveData<>();
        LJIIJJI = new AtomicBoolean(true);
        LJIIL = new AtomicBoolean(false);
        LJIILIIL = new AtomicBoolean(false);
        LJIILJJIL = new AtomicBoolean(false);
        LJIILL = new AtomicBoolean(false);
        LJIILLIIL = new AtomicBoolean(false);
        LJIJ = new MutableLiveData<>();
        LJIJI = new AtomicBoolean(false);
        LJIJJ = new AtomicBoolean(false);
        LJIJJLI = "/aweme/ug/lite/mini_series/widget/process_bar";
        LJIL = (IPlayletIncentiveNetApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(strRelease).build().create(IPlayletIncentiveNetApi.class);
        LJJ = new ConcurrentHashMap<>();
        LJJI = new ArrayBlockingQueue<>(5);
        LJJIFFI = new MutableLiveData<>();
    }

    public static void LIZJ(JsonObject bodyJson, Function1 onSuccess, Function1 onFailed) {
        Intrinsics.checkNotNullParameter(bodyJson, "bodyJson");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        IPlayletIncentiveNetApi iPlayletIncentiveNetApi = LJIL;
        String str = LJIJJLI;
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("Content-Type, application/json"), bodyJson.toString());
        Intrinsics.checkNotNullExpressionValue(requestBodyCreate, "create(...)");
        iPlayletIncentiveNetApi.getPlayletIncentivePendantInfo(str, requestBodyCreate).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS496S0200000_23(onSuccess, (Function1<? super C963490b4S, Unit>) onFailed, (Function1<? super String, Unit>) 66), 164), new AConsumerS112S0100000_25((Function1) new ALambdaS888S0100000_4(onFailed, 801), 164));
    }
}
