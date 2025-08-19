package com.bytedance.android.live.broadcast.viewmodel;

import X.C1606420rnR;
import X.C1637570sbg;
import X.C775880UOx;
import X.C941030aUE;
import X.C945080aal;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import Y.AConsumerS117S0100000_30;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.AnchorGamePromoteStatusApi;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livehostapi.business.depend.gamecp.IGameCPTrackService;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdkapi.livetrace.ILiveGameTraceMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.huawei.searchabilitymanager.client.model.AttributeSet;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class PreviewGamePromoteViewModel extends PreviewDataContext {
    public static final /* synthetic */ KProperty<Object>[] l;
    public String f;
    public boolean h;
    public String i;
    public String j;
    public C775880UOx k;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(15));
    public final C951570alE g = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));

    public final InterfaceC1162204Zt<Boolean> bl1() {
        return (InterfaceC1162204Zt) this.g.LIZ(this, l[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewGamePromoteViewModel.class, "hasPromotingGames", "getHasPromotingGames()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        l = new KProperty[]{propertyReference1Impl};
    }

    public final void gl1() {
        Observable<C941030aUE<Object>> gamePromoteStatus = ((AnchorGamePromoteStatusApi) LiveClient.get().getService(AnchorGamePromoteStatusApi.class)).setGamePromoteStatus(ProfileManager.VERSION);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = gamePromoteStatus.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(79), 169), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(80), 169));
        if (disposableSubscribe != null) {
            Zk1(disposableSubscribe);
        }
    }

    public static String dl1(Map map) {
        Object objCreateFailure;
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.vie1.pre32", "map1jsonobstr", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALogger.e("PreviewGamePromoteViewModel", thM1869exceptionOrNullimpl);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void al1(long j) {
        IGameCPTrackService iGameCPTrackServiceLLLILZ;
        Integer numValueOf;
        String str;
        Disposable disposableSubscribe = ((AnchorGamePromoteStatusApi) LiveClient.get().getService(AnchorGamePromoteStatusApi.class)).ackBubbleMessage(Long.valueOf(j), 0L).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(77), 169), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(78), 169));
        if (disposableSubscribe != null) {
            Zk1(disposableSubscribe);
        }
        IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
        if (iHostGameCP != null && (iGameCPTrackServiceLLLILZ = iHostGameCP.LLLILZ()) != null) {
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("location", dl1(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("current_page", "live_start"))));
            pairArr[1] = TuplesKt.to("product_type", "share_change_pop");
            Pair[] pairArr2 = new Pair[2];
            C775880UOx c775880UOx = this.k;
            if (c775880UOx != null) {
                numValueOf = Integer.valueOf(c775880UOx.LIZJ);
            } else {
                numValueOf = null;
            }
            pairArr2[0] = TuplesKt.to("msg_type", numValueOf);
            C775880UOx c775880UOx2 = this.k;
            if (c775880UOx2 != null) {
                str = c775880UOx2.LIZIZ;
            } else {
                str = null;
            }
            pairArr2[1] = TuplesKt.to("remind_content", str);
            pairArr[2] = TuplesKt.to("attr", dl1(MapsKt__MapsKt.mapOf(pairArr2)));
            pairArr[3] = TuplesKt.to("user_type", AttributeSet.CREATOR);
            pairArr[4] = TuplesKt.to("promote_scene", "live");
            iGameCPTrackServiceLLLILZ.sendLog("dygame_result_show", MapsKt__MapsKt.mapOf(pairArr));
        }
        this.k = null;
    }

    public final void fl1(String str, Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, Scene.SCENE_SERVICE, "live");
        BaseMonitor.LJIILJJIL(jSONObject, "enter_from", "live_start");
        BaseMonitor.LJIILJJIL(jSONObject, "status", "fail");
        BaseMonitor.LJIILJJIL(jSONObject, MiPushCommandMessage.KEY_REASON, str);
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                BaseMonitor.LJIILJJIL(jSONObject2, entry.getKey(), entry.getValue());
            }
        }
        String str2 = (String) this.e.getValue();
        if ((!StringsKt__StringsKt.isBlank(str2)) && str2 != null) {
            BaseMonitor.LJIILJJIL(jSONObject2, "anchor_id", str2);
            BaseMonitor.LJIILJJIL(jSONObject2, "user_id", str2);
        }
        LiveTracingMonitor.LIZLLL("ttlive_gmcp_mount_track", LiveTracingMonitor.EventModule.GAME_PROMOTE, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, jSONObject, new JSONObject(), jSONObject2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0046, code lost:
    
        if (r11 != null) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String cl1(com.bytedance.android.live.broadcast.preview.StartLiveViewModel r15, com.bytedance.android.livesdkapi.depend.model.live.LiveMode r16) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.viewmodel.PreviewGamePromoteViewModel.cl1(com.bytedance.android.live.broadcast.preview.StartLiveViewModel, com.bytedance.android.livesdkapi.depend.model.live.LiveMode):java.lang.String");
    }

    public static void el1(String step, Map map, Map map2) {
        Unit unit;
        Intrinsics.checkNotNullParameter(step, "step");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (map2 != null) {
            try {
                for (Map.Entry entry : map2.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro.vie1.pre32", "mogatra1e", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (map != null) {
            for (Map.Entry entry2 : map.entrySet()) {
                jSONObject2.put((String) entry2.getKey(), entry2.getValue());
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        Result.m1866constructorimpl(unit);
        ILiveGameTraceMonitor gameTraceMonitor = TTLiveSDKContext.getLiveService().getGameTraceMonitor();
        if (gameTraceMonitor != null) {
            gameTraceMonitor.reportTraceEvent("live_promote", "promote_before_live", step, null, null, null, jSONObject, null, jSONObject2);
        }
    }
}
