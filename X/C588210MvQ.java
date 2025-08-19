package X;

import Y.AConsumerS101S0100000_14;
import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.ec.hybrid.card.api.ECLynxUpdateParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCard;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.mall.homepage.card.common.ToolsKt;
import com.bytedance.android.shopping.mall.homepage.pagecard.PageCard;
import com.bytedance.android.shopping.mall.homepage.pagecard.dynamicparams.DynamicParamsController;
import com.bytedance.android.shopping.mall.homepage.pagecard.dynamicparams.WhiteBoardDynamicParamsController;
import com.bytedance.android.shopping.verse.api.IVerseService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0MvQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588210MvQ implements InterfaceC588170MvM {
    public final String LIZ;
    public final PageCard LIZIZ;
    public boolean LIZJ;

    @Override // X.InterfaceC588020Mv7
    public final void onRefresh() {
        this.LIZIZ.LIZLLL("ec.mallActionRefresh", null, false);
    }

    @Override // X.InterfaceC588020Mv7
    public final void onAppBackground() {
        this.LIZIZ.LIZLLL("ec.mallActionAppBackgroundForeground", MapsKt__MapsJVMKt.mapOf(new Pair("isForeground", Boolean.FALSE)), false);
    }

    @Override // X.InterfaceC588020Mv7
    public final void onAppForeground() {
        this.LIZIZ.LIZLLL("ec.mallActionAppBackgroundForeground", MapsKt__MapsJVMKt.mapOf(new Pair("isForeground", Boolean.TRUE)), false);
    }

    @Override // X.InterfaceC588020Mv7
    public final void onDestroy() {
        IVerseService iVerseService;
        PageCard pageCard = this.LIZIZ;
        pageCard.getClass();
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C589360MxH.LIZIZ, "pageCard destroy");
        pageCard.LJII = null;
        pageCard.LJI = new ConcurrentHashMap<>();
        pageCard.LJIIIIZZ.clear();
        pageCard.LJIIIZ.clear();
        WhiteBoardDynamicParamsController whiteBoardDynamicParamsController = (WhiteBoardDynamicParamsController) pageCard.LJFF.getValue();
        whiteBoardDynamicParamsController.getClass();
        try {
            String str = whiteBoardDynamicParamsController.LJFF;
            if (str != null) {
                for (Map.Entry entry : ((LinkedHashMap) whiteBoardDynamicParamsController.LJ).entrySet()) {
                    InterfaceC588280MvX interfaceC588280MvXLIZIZ = C592080N3z.LIZIZ(str);
                    if (interfaceC588280MvXLIZIZ != null) {
                        interfaceC588280MvXLIZIZ.LIZ(((Number) entry.getValue()).doubleValue(), (String) entry.getKey());
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.pag1.dyn7.whi1", "rel", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (pageCard.LIZ != null && (iVerseService = ECLynxCard.j) != null) {
            iVerseService.getMallDebugService();
        }
    }

    public C588210MvQ(String cardSchema) {
        Intrinsics.checkNotNullParameter(cardSchema, "cardSchema");
        this.LIZ = cardSchema;
        this.LIZIZ = new PageCard();
    }

    public final void LJ(String str) {
        PageCard pageCard = this.LIZIZ;
        if (str == null) {
            pageCard.getClass();
            return;
        }
        ECLynxCard eCLynxCard = pageCard.LIZ;
        if (eCLynxCard == null) {
            return;
        }
        IECLynxCard.DefaultImpls.updateData$default(eCLynxCard, ECLynxUpdateParam.Companion.fromString(str), false, 2, null);
    }

    @Override // X.InterfaceC588020Mv7
    public final void LLJJJ(String sceneId) {
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        PageCard pageCard = this.LIZIZ;
        pageCard.getClass();
        if (!pageCard.LJIILJJIL) {
            pageCard.LIZ = new ECLynxCard();
            pageCard.LIZIZ = sceneId;
            Lazy lazy = ECMallLogUtil.LIZ;
            ECMallLogUtil.LIZLLL(C589360MxH.LIZIZ, "pageCard init");
            if (((Number) pageCard.LJ.getValue()).intValue() == 1) {
                ((WhiteBoardDynamicParamsController) pageCard.LJFF.getValue()).LJ(sceneId);
            }
            pageCard.LJIILJJIL = true;
        }
    }

    public final void LIZLLL(String apiKey, String dynamicParamsJson) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(dynamicParamsJson, "dynamicParamsJson");
        this.LIZIZ.LIZLLL("ec.mallDataApiRequestSuccess", MapsKt__MapsKt.mapOf(new Pair("apiKey", apiKey), new Pair("dynamicString", dynamicParamsJson)), true);
    }

    @Override // X.InterfaceC588020Mv7
    public final void LIZ(boolean z, boolean z2) {
        PageCard pageCard = this.LIZIZ;
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsKt.mapOf(new Pair("visible", Boolean.valueOf(z)), new Pair("source", "page"), new Pair("isFirstShow", Boolean.valueOf(z2)));
        pageCard.getClass();
        Lazy lazy = ECMallLogUtil.LIZ;
        C589360MxH c589360MxH = C589360MxH.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendPrivateEvent, eventName = ");
        sb.append("pageVisibilityChange");
        sb.append(" , params =");
        sb.append(ToolsKt.LJJIIZ(mapMapOf));
        ECMallLogUtil.LIZLLL(c589360MxH, StringBuilderCache.release(sb));
        if (!pageCard.LJIILIIL) {
            pageCard.LJIIIZ.add(new Pair<>("pageVisibilityChange", mapMapOf));
            return;
        }
        ECLynxCard eCLynxCard = pageCard.LIZ;
        if (eCLynxCard == null) {
            return;
        }
        eCLynxCard.sendEventByMap("pageVisibilityChange", mapMapOf);
    }

    public final Map<String, Object> LIZJ(String apiKey, Map<String, ? extends Object> paramContext) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(paramContext, "paramContext");
        PageCard pageCard = this.LIZIZ;
        pageCard.getClass();
        if (pageCard.LIZ()) {
            Object obj = paramContext.get("tab_id");
            if (!(obj instanceof String) || (str = (String) obj) == null) {
                str = "0";
            }
            pageCard.LJIIL.LIZIZ.setTPullDynamicParamsStart(Long.valueOf(System.currentTimeMillis()));
            Map<String, Object> mapLIZ = ((DynamicParamsController) pageCard.LJFF.getValue()).LIZ(str, apiKey, paramContext);
            pageCard.LJIIL.LIZ(true, true);
            return mapLIZ;
        }
        return pageCard.LJI.get(apiKey);
    }

    public final void LJFF(List<String> apiKeys, Map<String, ? extends Object> paramContext, long j, Function0<Unit> onFinishCallBack) {
        Intrinsics.checkNotNullParameter(apiKeys, "apiKeys");
        Intrinsics.checkNotNullParameter(paramContext, "paramContext");
        Intrinsics.checkNotNullParameter(onFinishCallBack, "onFinishCallBack");
        PageCard pageCard = this.LIZIZ;
        pageCard.getClass();
        Lazy lazy = ECMallLogUtil.LIZ;
        C589360MxH c589360MxH = C589360MxH.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pagecard asyncGetDynamicParams  : ");
        sb.append(apiKeys);
        ECMallLogUtil.LIZLLL(c589360MxH, StringBuilderCache.release(sb));
        pageCard.LJIIL.LIZIZ.setTPullDynamicParamsStart(Long.valueOf(System.currentTimeMillis()));
        Function0<Unit> function0 = pageCard.LJII;
        if (function0 != null) {
            function0.invoke();
            pageCard.LJIIL.LIZ(false, false);
            ECMallLogUtil.LIZLLL(c589360MxH, "pagecard asyncGetDynamicParams 被重复触发,执行兜底保障");
        }
        pageCard.LJII = onFinishCallBack;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = pageCard.LIZIZ;
        if (str == null) {
            str = "";
        }
        ECEventCenter.enqueueEvent(new ECEvent(jCurrentTimeMillis, "ec.mallDataGetApiParams", str, MapsKt__MapsKt.mapOf(new Pair("apiKeys", apiKeys), new Pair("paramContext", ToolsKt.LJJIIZ(paramContext))), false, false));
        pageCard.LJIIJ = Observable.timer(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS487S0200000_14(pageCard, (PageCard) apiKeys, (List<String>) 58), 39));
    }

    @Override // X.InterfaceC588020Mv7
    public final void LIZIZ(Context context, Lifecycle lifecycle, ViewGroup container, Map<String, ? extends Object> globalProps, String bid, Map<String, String> consumerMonitor, Map<String, ? extends Object> map, String initData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(consumerMonitor, "consumerMonitor");
        Intrinsics.checkNotNullParameter(initData, "initData");
        if (!this.LIZJ) {
            this.LIZIZ.LIZIZ(context, container, lifecycle, this.LIZ, false, globalProps, bid, consumerMonitor, map, initData);
            this.LIZJ = true;
        }
    }
}
