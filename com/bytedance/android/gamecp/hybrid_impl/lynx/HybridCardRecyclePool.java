package com.bytedance.android.gamecp.hybrid_impl.lynx;

import X.C1893690zGm;
import X.C19598911fM;
import X.C19653211o7;
import X.C1EWE;
import X.C406350Fpm;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostLogService;
import com.bytedance.android.gamecp.hybrid_impl.lynx.HybridCardRecyclePool;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.pool.util.PoolUtilKt;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS262S0300000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class HybridCardRecyclePool {
    public static final /* synthetic */ int LJIIJJI = 0;
    public View LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public Triple<Boolean, String, ? extends Object> LJ;
    public Disposable LJI;
    public Map<String, ? extends Object> LJII;
    public final String LIZ = "HybridCardRecyclePool";
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(67));
    public final List<Function3<View, Boolean, Triple<Boolean, String, ? extends Object>, Unit>> LJIIIIZZ = new ArrayList();
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(15));
    public final C19653211o7 LJIIJ = new ByteXGenericLifecycleObserver() { // from class: X.11o7
        @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
        public final void onActivityCreate() {
        }

        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_DESTROY) {
                onActivityDestroy();
            } else if (event == Lifecycle.Event.ON_CREATE) {
                onActivityCreate();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public final void onActivityDestroy() {
            if (!C19598911fM.LIZ.getValue().LJII()) {
                this.a.LJII();
            }
            HybridCardRecyclePool hybridCardRecyclePool = this.a;
            Disposable disposable = hybridCardRecyclePool.LJI;
            if (disposable != null) {
                disposable.dispose();
            }
            hybridCardRecyclePool.LJI = null;
        }
    };

    public static String LIZJ() {
        String strLIZ = C406350Fpm.LIZ.getValue().LIZ();
        if (strLIZ == null) {
            return "";
        }
        return strLIZ;
    }

    public final boolean LJFF() {
        long jLongValue;
        Long geckoLatestChannelVersion = HostProxy.getHostService().getBrowserService().getGeckoLatestChannelVersion("game_promote_tools_lynx_douyin");
        if (geckoLatestChannelVersion != null) {
            jLongValue = geckoLatestChannelVersion.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue != ((Keva) this.LJFF.getValue()).getLong("gecko_version_key", 0L)) {
            return true;
        }
        return false;
    }

    public final void LJII() {
        HybridCard hybridCard;
        C1EWE.LIZIZ(4, this.LIZ, "recycleHybridCard");
        View view = this.LIZIZ;
        if (view != null) {
            PoolUtilKt.removeParent(view);
        }
        View view2 = this.LIZIZ;
        if (view2 instanceof AnnieXLynxView) {
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.bytedance.android.anniex.ui.AnnieXLynxView");
            ((LynxView) view2).destroy();
        } else if ((view2 instanceof HybridCard) && (hybridCard = (HybridCard) view2) != null) {
            hybridCard.release();
        }
        Disposable disposable = this.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJI = null;
        this.LIZIZ = null;
        this.LIZLLL = false;
        this.LJ = null;
    }

    public final void LJIIIIZZ(Map<String, ? extends Object> data) {
        HybridCard hybridCard;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!this.LIZLLL) {
            this.LJII = data;
            return;
        }
        View view = this.LIZIZ;
        if (view instanceof AnnieXLynxView) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.anniex.ui.AnnieXLynxView");
            ((AnnieXLynxView) view).sendEvent("setCardInitialData", new JSONObject(data), true);
        } else {
            if (!(view instanceof HybridCard) || (hybridCard = (HybridCard) view) == null) {
                return;
            }
            hybridCard.sendJsEvent("setCardInitialData", data);
        }
    }

    public static Map LIZLLL(Map map) {
        Object obj;
        String str;
        Object obj2;
        Map map2;
        Object obj3 = null;
        if (map != null) {
            obj3 = map.get("roomContext");
        }
        if ((obj3 instanceof Map) && (map2 = (Map) obj3) != null) {
            obj = map2.get("roomId");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            obj2 = map2.get("uniqueKey");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj4 = map2.get("isPreStream");
            Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
            if (((Integer) obj4).intValue() == 0) {
                str = "DEFAULT";
            } else {
                str = "PREVIEW";
            }
        } else {
            obj = "";
            str = "";
            obj2 = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("room_id", obj);
        linkedHashMap.put("unique_key", obj2);
        linkedHashMap.put("source", str);
        return linkedHashMap;
    }

    public static void LJIIJ(String str, String str2) {
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("game_id", str), TuplesKt.to("is_reuse", str2));
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJJII("dygame_tech_explain_card_lynx_reuse", mapMutableMapOf);
    }

    public static void LJI(HybridCardRecyclePool hybridCardRecyclePool, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C19598911fM c19598911fM = C19598911fM.LIZ;
        if (c19598911fM.getValue().LIZLLL() && hybridCardRecyclePool.LJFF()) {
            hybridCardRecyclePool.LJII();
        }
        if (hybridCardRecyclePool.LIZIZ == null && c19598911fM.getValue().LIZIZ()) {
            int iLIZ = c19598911fM.getValue().LIZ();
            if (iLIZ > 0) {
                hybridCardRecyclePool.LJI = Observable.timer(iLIZ, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS262S0300000_39(hybridCardRecyclePool, (HybridCardRecyclePool) context, (Context) null, (Map<String, ? extends Object>) 14), 78));
            } else {
                if (hybridCardRecyclePool.LIZIZ != null) {
                    return;
                }
                hybridCardRecyclePool.LIZ(context, null, LIZJ(), null, null);
            }
        }
    }

    public static Triple LJ(View view, String location, Map params) {
        LynxView lynxView;
        LynxContext lynxContext;
        LynxView lynxView2;
        LynxContext lynxContext2;
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(params, "params");
        if (view instanceof HybridCard) {
            View hybridView = ((HybridCard) view).getHybridView();
            if ((hybridView instanceof LynxView) && (lynxView2 = (LynxView) hybridView) != null && (lynxContext2 = lynxView2.getLynxContext()) != null) {
                return C1893690zGm.LIZ(lynxContext2, location, params);
            }
            return new Triple(Boolean.FALSE, null, null);
        }
        if ((view instanceof LynxView) && (lynxView = (LynxView) view) != null && (lynxContext = lynxView.getLynxContext()) != null) {
            return C1893690zGm.LIZ(lynxContext, location, params);
        }
        return new Triple(Boolean.FALSE, null, null);
    }

    public static void LJIIIZ(String str, String str2, String str3, String str4) {
        int iLastIndexOf$default;
        String strSubstring;
        int iLastIndexOf$default2;
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("url");
            if (queryParameter == null) {
                return;
            }
            Uri uri = Uri.parse(queryParameter);
            String path = uri.getPath();
            if (path != null) {
                iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) path, "/", 0, false, 6, (Object) null);
            } else {
                iLastIndexOf$default = 0;
            }
            String path2 = uri.getPath();
            String strSubstring2 = null;
            if (path2 != null) {
                strSubstring = path2.substring(0, iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) strSubstring, "/", 0, false, 6, (Object) null);
            } else {
                strSubstring = null;
                iLastIndexOf$default2 = 0;
            }
            if (strSubstring != null) {
                strSubstring2 = strSubstring.substring(iLastIndexOf$default2 + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            }
            IHostLogService logService = HostProxy.getHostService().getLogService();
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("event_type", str2), TuplesKt.to("card_type", str3), TuplesKt.to("pid", strSubstring2));
            if (str4 != null) {
                mapMutableMapOf.put("errorMsg", str4);
            }
            logService.logV3("dygame_lynx_introduce_card_type_event", mapMutableMapOf);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.ly.hyb15", "rgalycarcuse", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0323 A[PHI: r0
      0x0323: PHI (r0v38 long) = (r0v37 long), (r0v40 long) binds: [B:137:0x03ab, B:131:0x0321] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.content.Context r21, java.util.Map r22, java.lang.String r23, java.lang.String r24, kotlin.jvm.functions.Function3 r25) {
        /*
            Method dump skipped, instructions count: 1207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.hybrid_impl.lynx.HybridCardRecyclePool.LIZ(android.content.Context, java.util.Map, java.lang.String, java.lang.String, kotlin.jvm.functions.Function3):void");
    }
}
