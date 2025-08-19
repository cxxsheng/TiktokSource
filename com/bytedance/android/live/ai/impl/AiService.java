package com.bytedance.android.live.ai.impl;

import X.AbstractC911030Zhq;
import X.C1606010rmm;
import X.C19947512uU;
import X.C2359291HGy;
import X.C785630Ul4;
import X.C908210ZdI;
import X.C908460Zdh;
import X.C910110ZgM;
import X.C910280Zgd;
import X.C910380Zgn;
import X.C910420Zgr;
import X.C910540Zh3;
import X.C910620ZhB;
import X.C910640ZhD;
import X.C910680ZhH;
import X.C910770ZhQ;
import X.C910810ZhU;
import X.C910830ZhW;
import X.C910900Zhd;
import X.C911280ZiF;
import X.C911310ZiI;
import X.C911340ZiL;
import X.C911390ZiQ;
import X.C911510Zic;
import X.C911540Zif;
import X.C911560Zih;
import X.C911580Zij;
import X.C911630Zio;
import X.C911660Zir;
import X.C911790Zj4;
import X.C911830Zj8;
import X.C911880ZjD;
import X.C911930ZjI;
import X.C911940ZjJ;
import X.C912280Zjr;
import X.C912290Zjs;
import X.C912500ZkD;
import X.C913480Zln;
import X.C913490Zlo;
import X.C913500Zlp;
import X.C917970Zt2;
import X.C918510Ztu;
import X.C936560aN1;
import X.InterfaceC212557180a;
import X.InterfaceC595702Dw;
import X.InterfaceC630880Oi3;
import X.InterfaceC910580Zh7;
import X.InterfaceC910760ZhP;
import X.InterfaceC910970Zhk;
import X.InterfaceC911620Zin;
import X.InterfaceC912220Zjl;
import X.InterfaceC912270Zjq;
import X.InterfaceC912590ZkM;
import X.RunnableC910440Zgt;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter;
import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.api.anchor.IAudioCallback;
import com.bytedance.android.live.ai.api.anchor.IBroadcastLifecycleListener;
import com.bytedance.android.live.ai.api.anchor.IBroadcastPreviewLifecycleListener;
import com.bytedance.android.live.ai.api.anchor.IVideoCallback;
import com.bytedance.android.live.ai.api.har.LiveHarService;
import com.bytedance.android.live.ai.config.LiveDetectionConfig;
import com.bytedance.android.live.ai.config.LiveEnterPlusPurposeConfig;
import com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy;
import com.bytedance.android.live.ai.impl.devtools.DebugDialog;
import com.bytedance.android.live.ai.impl.services.AlgorithmServiceRegistry;
import com.bytedance.android.live.ai.impl.services.dynamicsr.DsrHelper;
import com.bytedance.android.live.ai.impl.services.dynamicsr.DsrStrategyManager;
import com.bytedance.android.live.ai.impl.services.enterPlusPurposePredict.EnterPlusPurposePredictManager;
import com.bytedance.android.live.ai.impl.services.giftAsyncSort.GiftClientAIManager;
import com.bytedance.android.live.ai.impl.services.hybrid.AiServiceActionHandler;
import com.bytedance.android.live.ai.impl.services.liveAnomalyDetection.LiveAnomalyDetectManager;
import com.bytedance.android.live.ai.impl.services.liveHeadPreload.LiveHeadPreloadPredictManager;
import com.bytedance.android.live.ai.impl.services.liveProfileCardPreload.ProfileCardPreloadPredictManager;
import com.bytedance.android.live.ai.impl.services.previewAutoEnter.PreviewAutoEnterPredictManager;
import com.bytedance.android.live.ai.impl.services.previewShowScorePredict.PreviewShowScorePredictManager;
import com.bytedance.android.live.ai.impl.services.revlink.RevLinkClientAIManager;
import com.bytedance.android.live.ai.impl.services.scheduling.AnchorAiService;
import com.bytedance.android.live.ai.impl.utils.FeatureUtils;
import com.bytedance.android.live.base.model.live.RoomStats;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.commonui.LIVE_AI_PREVIEW_PREDICT_CONFIG;
import com.bytedance.android.live.commonui.LIVE_FEATURE_HANDLE_ROOM_REPORT_OPT_ENABLE;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.feature.api.IFeedFeatureManager;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.ai.LiveAIConfig;
import com.bytedance.android.livesdk.config.ai.LiveAiAsrConfig;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.disposables.Disposable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class AiService implements IAiService, InterfaceC912270Zjq {
    public List<IRoomLifecycleObserverAdapter> observerAdapterList = new ArrayList();
    public final LiveAIConfig liveAiConfig = C911510Zic.LIZ.getValue();
    public final long startTime = System.currentTimeMillis();

    @Override // com.bytedance.android.live.ai.api.IAiService
    public InterfaceC630880Oi3 anchorAiService() {
        return AnchorAiService.a;
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public IAudioCallback audioCallback() {
        return AnchorAiService.a;
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public IBroadcastLifecycleListener broadcastLifecycleListener() {
        return AnchorAiService.a;
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public IBroadcastPreviewLifecycleListener broadcastPreviewLifecycleListener() {
        return AnchorAiService.a;
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public LiveHarService getHarService() {
        return C911660Zir.LIZ;
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public InterfaceC212557180a getOhrService() {
        return C911310ZiI.LIZ;
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public IRoomLifecycleObserverAdapter roomLifecycleObserver() {
        return new IRoomLifecycleObserverAdapter() { // from class: X.0Ze4
            public static final C908680Ze3 b = new C908680Ze3();

            @Override // com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter
            public final void onRoomBackground() {
            }

            @Override // com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter
            public final void LJL(IRoom room) {
                Intrinsics.checkNotNullParameter(room, "room");
                if (LiveFlavorUtils.isDouyin && C273750AhO.LIZ.getValue().LIZLLL()) {
                    C908680Ze3 c908680Ze3 = b;
                    String strValueOf = String.valueOf(room.getRoomId());
                    c908680Ze3.getClass();
                    boolean z = C911390ZiQ.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("enter room= ");
                    sb.append(strValueOf);
                    C911390ZiQ.LIZ("LAI-RoomQuitPredictManager", StringBuilderCache.release(sb));
                    c908680Ze3.f = strValueOf;
                    TransmitHandler transmitHandler = c908680Ze3.b;
                    if (transmitHandler != null) {
                        QmiHandler.removeCallbacks2(transmitHandler, c908680Ze3.d);
                    }
                    synchronized (c908680Ze3.a) {
                        c908680Ze3.e.clear();
                        c908680Ze3.e.addAll(C273750AhO.LIZ.getValue().LIZIZ());
                    }
                    c908680Ze3.LIZJ();
                }
            }

            @Override // com.bytedance.android.live.ai.api.IRoomLifecycleObserverAdapter
            public final void onRoomExit(long j, String userId) {
                Intrinsics.checkNotNullParameter(userId, "userId");
                if (LiveFlavorUtils.isDouyin && C273750AhO.LIZ.getValue().LIZLLL()) {
                    C908680Ze3 c908680Ze3 = b;
                    if (!TextUtils.isEmpty(c908680Ze3.f)) {
                        TransmitHandler transmitHandler = c908680Ze3.b;
                        if (transmitHandler != null) {
                            QmiHandler.removeCallbacks2(transmitHandler, c908680Ze3.d);
                        }
                        boolean z = C911390ZiQ.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("exit room= ");
                        sb.append(c908680Ze3.f);
                        C911390ZiQ.LIZ("LAI-RoomQuitPredictManager", StringBuilderCache.release(sb));
                        c908680Ze3.f = "";
                    }
                }
            }
        };
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public IVideoCallback videoCallback() {
        return AnchorAiService.a;
    }

    private final void performPerformanceReport() {
        FeatureUtils.LIZJ("0");
    }

    private final void registerPerformanceFeatureFilter() {
        C911340ZiL.LIZ(new InterfaceC595702Dw() { // from class: X.02Du
            @Override // X.InterfaceC595702Dw
            public void onEvent(String eventName, Map<String, String> params) {
                Map<String, Boolean> mapLIZ;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                if (Intrinsics.areEqual(eventName, "livesdk_performance_monitor_base_new")) {
                    DsrHelper.LIZ(params);
                    return;
                }
                if (!Intrinsics.areEqual(eventName, "livesdk_restart_live_alert_show") || (mapLIZ = C595602Dv.LIZ.getValue().LIZ()) == null || !(!mapLIZ.isEmpty())) {
                    return;
                }
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(mapLIZ.entrySet(), new Comparator() { // from class: X.02CO
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt__ComparisonsKt.compareValues((String) ((Map.Entry) t2).getKey(), (String) ((Map.Entry) t3).getKey());
                    }
                });
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10)), 16));
                for (Object obj : listSortedWith) {
                    linkedHashMap.put(((Map.Entry) obj).getKey(), obj);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (((Boolean) ((Map.Entry) entry.getValue()).getValue()).booleanValue()) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                params.put("ab_vid_params", CollectionsKt___CollectionsKt.joinToString$default(linkedHashMap2.keySet(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            }
        });
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public LinkedList<Long> getRoomListNotToPredictResolution() {
        C908460Zdh c908460Zdh = C908460Zdh.a;
        return C908460Zdh.j;
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public String predictResolution() {
        C908460Zdh c908460Zdh = C908460Zdh.a;
        return C908460Zdh.f2680m;
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void triggerSRPredict() {
        DsrStrategyManager.a.LIZJ();
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public boolean isAiEngineReady() {
        return C912500ZkD.LIZ().isReady();
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public boolean isAnchorAsrEnable() {
        AnchorAiService anchorAiService = AnchorAiService.a;
        return AnchorAiService.LJIIIZ(C918510Ztu.class);
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public boolean isAnchorOcrEnable() {
        AnchorAiService anchorAiService = AnchorAiService.a;
        return AnchorAiService.LJIIIZ(C913500Zlp.class);
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public boolean isAnchorPornDetectEnable() {
        AnchorAiService anchorAiService = AnchorAiService.a;
        return AnchorAiService.LJIIIZ(C913490Zlo.class);
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public boolean isAnchorQrCodeDetectEnable() {
        AnchorAiService anchorAiService = AnchorAiService.a;
        return AnchorAiService.LJIIIZ(C913480Zln.class);
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public boolean isDynamicSREnable() {
        C910540Zh3 c910540Zh3 = DsrStrategyManager.f;
        if (c910540Zh3 != null) {
            return c910540Zh3.LIZIZ;
        }
        return false;
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void removeGiftAssetDownloadCallback() {
        C912500ZkD.LIZ().removeMessageHandler("live_gift_resource_preload");
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void removeGiftAsyncSortCallback() {
        C912500ZkD.LIZ().removeMessageHandler("live_gift_panel_rerank");
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void removeGiftListPreloadCallback() {
        C912500ZkD.LIZ().removeMessageHandler("live_gift_list_preload");
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void removeLinkPanelPreloadCallback() {
        C912500ZkD.LIZ().removeMessageHandler("live_galileo_pk_reload");
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void triggerResolutionPredict() {
        C908460Zdh c908460Zdh = C908460Zdh.a;
        TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0Zdj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject = C908460Zdh.b;
                List<? extends LiveCoreSDKData.Quality> list = C908460Zdh.c;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("qualityList");
                    list = null;
                }
                jSONObject.put("qualityResolutionList", list);
                jSONObject.put("default_quality", C908460Zdh.e);
                jSONObject.put("pos", C908460Zdh.f);
                jSONObject.put("room_id", C908460Zdh.g);
                jSONObject.put("room_tag", C908460Zdh.h);
                jSONObject.put("anchor_id", C908460Zdh.i);
                Map<Class<? extends AbstractC911030Zhq>, CoreStrategy<? extends AbstractC911030Zhq, ? extends InferResponse>> map = AlgorithmServiceRegistry.LIZ;
                AlgorithmServiceRegistry.LIZ(new AbstractC911030Zhq(String.valueOf(System.currentTimeMillis()), jSONObject) { // from class: X.0Zdk
                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        C908460Zdh callback = C908460Zdh.a;
                        Intrinsics.checkNotNullParameter(token, "token");
                        Intrinsics.checkNotNullParameter(jSONObject, "params");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        super(token, callback, "client_predict_resolution", jSONObject);
                    }
                });
            }
        });
    }

    private final void initLiveSecurityFeatureFilter() {
        if (C911580Zij.LIZ.getValue().LIZJ()) {
            C911340ZiL.LIZ(new InterfaceC595702Dw() { // from class: X.0Zip
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                @Override // X.InterfaceC595702Dw
                public void onEvent(String eventName, Map<String, String> params) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(params, "params");
                    switch (eventName.hashCode()) {
                        case -1115849514:
                            if (eventName.equals("livesdk_live_duration")) {
                                boolean z = C911390ZiQ.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onEvent: ");
                                sb.append(eventName);
                                C911390ZiQ.LIZ("LiveSecurityFeatureFilter", StringBuilderCache.release(sb));
                                C911880ZjD c911880ZjD = C911880ZjD.a;
                                C911880ZjD.f = "else";
                                C911880ZjD.g = eventName;
                                break;
                            }
                            break;
                        case -901624339:
                            if (eventName.equals("livesdk_anchor_close_live_confirm")) {
                                boolean z2 = C911390ZiQ.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("onEvent: ");
                                sb2.append(eventName);
                                C911390ZiQ.LIZ("LiveSecurityFeatureFilter", StringBuilderCache.release(sb2));
                                C911880ZjD c911880ZjD2 = C911880ZjD.a;
                                C911880ZjD.f = "else";
                                C911880ZjD.g = eventName;
                                break;
                            }
                            break;
                        case -281468441:
                            if (eventName.equals("livesdk_live_room_countdown_loading_duration")) {
                                boolean z3 = C911390ZiQ.LIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onEvent: ");
                                sb3.append(eventName);
                                C911390ZiQ.LIZ("LiveSecurityFeatureFilter", StringBuilderCache.release(sb3));
                                C911880ZjD c911880ZjD3 = C911880ZjD.a;
                                C911880ZjD.f = "anchor";
                                C911880ZjD.g = eventName;
                                break;
                            }
                            break;
                        case 477407537:
                            if (eventName.equals("livesdk_all_components_loading_duration")) {
                                boolean z4 = C911390ZiQ.LIZ;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("onEvent: ");
                                sb4.append(eventName);
                                C911390ZiQ.LIZ("LiveSecurityFeatureFilter", StringBuilderCache.release(sb4));
                                if (Intrinsics.areEqual(params.get("user_type"), "audience")) {
                                    C911880ZjD c911880ZjD4 = C911880ZjD.a;
                                    C911880ZjD.f = "audience";
                                    C911880ZjD.g = eventName;
                                    break;
                                }
                            }
                            break;
                    }
                }
            });
        }
    }

    private final void initPreviewShowScorePredictManager() {
        if (LIVE_AI_PREVIEW_PREDICT_CONFIG.INSTANCE.getValue().getEnable()) {
            PreviewShowScorePredictManager.a.getClass();
            TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0Ay7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<String> listSplit$default;
                    InterfaceC912590ZkM featureManager;
                    Long longOrNull;
                    Float floatOrNull;
                    InterfaceC912590ZkM featureManager2;
                    PreviewShowScorePredictManager.a.getClass();
                    String string = PreviewShowScorePredictManager.c.getString("preview_show_score_predict_cached_results", "");
                    IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                    if (iFeatureService != null && (featureManager2 = iFeatureService.getFeatureManager()) != null) {
                        featureManager2.LJIILL("preview_show_score_predict_cached_results", string, FeatureType.DYNAMIC);
                    }
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                    if (string != null) {
                        listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                    } else {
                        listSplit$default = null;
                    }
                    if (listSplit$default != null) {
                        for (String str : listSplit$default) {
                            if (str != null) {
                                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null);
                                String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default2, 0);
                                if (str2 != null) {
                                    longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2);
                                } else {
                                    longOrNull = null;
                                }
                                String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default2, 1);
                                if (str3 != null) {
                                    floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str3);
                                } else {
                                    floatOrNull = null;
                                }
                                if (longOrNull != null && floatOrNull != null) {
                                    long days = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - longOrNull.longValue());
                                    if (days <= 7) {
                                        linkedHashSet.add(str);
                                    }
                                    if (days <= 1) {
                                        linkedHashSet2.add(str);
                                    }
                                }
                            }
                        }
                    }
                    Pair pair = new Pair(linkedHashSet, linkedHashSet2);
                    Set set = (Set) pair.getFirst();
                    Set set2 = (Set) pair.getSecond();
                    PreviewShowScorePredictManager.a.getClass();
                    PreviewShowScorePredictManager.LIZLLL(CollectionsKt__CollectionsJVMKt.listOf("last_7days"), set);
                    IFeatureService iFeatureService2 = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                    if (iFeatureService2 != null && (featureManager = iFeatureService2.getFeatureManager()) != null) {
                        featureManager.LJIILL("preview_show_score_predict_counts_this_session", 0, FeatureType.DYNAMIC);
                        featureManager.LJIILL("preview_show_score_predict_avg_score_this_session", Float.valueOf(0.0f), FeatureType.DYNAMIC);
                        List<Integer> list = PreviewShowScorePredictManager.d;
                        if (list != null) {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                int iIntValue = ((Number) it.next()).intValue();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("preview_show_score_predict_larger_than_");
                                sb.append(iIntValue);
                                sb.append("_percent_this_session");
                                featureManager.LJIILL(StringBuilderCache.release(sb), Float.valueOf(0.0f), FeatureType.DYNAMIC);
                            }
                        }
                    }
                    PreviewShowScorePredictManager.LIZLLL(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"without_this_session_today", "with_this_session_today"}), set2);
                }
            });
        }
    }

    private final void registerGamePredictManager() {
        if (C910810ZhU.LIZ.getValue().LIZIZ()) {
            C911340ZiL.LIZ(new InterfaceC595702Dw() { // from class: X.0Zgv
                @Override // X.InterfaceC595702Dw
                public void onEvent(String eventName, Map<String, String> params) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(params, "params");
                }
            });
        }
    }

    private final void registerLiveAnomalyDetectManager() {
        if (C911560Zih.LIZ.getValue().isAnchorDetectEnable()) {
            C911340ZiL.LIZ(new InterfaceC595702Dw() { // from class: X.0ZiS
                @Override // X.InterfaceC595702Dw
                public void onEvent(String eventName, Map<String, String> params) {
                    Disposable disposable;
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(params, "params");
                    if (Intrinsics.areEqual(eventName, "livesdk_live_take_room_start")) {
                        LiveAnomalyDetectManager liveAnomalyDetectManager = LiveAnomalyDetectManager.a;
                        long detectInterval = ((LiveDetectionConfig) LiveAnomalyDetectManager.b.getValue()).getDetectInterval();
                        C912500ZkD.LIZ().LIZIZ("live_anomaly_detection", liveAnomalyDetectManager);
                        LiveAnomalyDetectManager.c = TTExecutors.getScheduledThreadPool().scheduleWithFixedDelay(LiveAnomalyDetectManager.j, 0L, 1000 * detectInterval, TimeUnit.MILLISECONDS);
                        return;
                    }
                    if (!Intrinsics.areEqual(eventName, "livesdk_anchor_close_live_confirm")) {
                        return;
                    }
                    LiveAnomalyDetectManager liveAnomalyDetectManager2 = LiveAnomalyDetectManager.a;
                    C912500ZkD.LIZ().removeMessageHandler("live_anomaly_detection");
                    ScheduledFuture<?> scheduledFuture = LiveAnomalyDetectManager.c;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(true);
                        LiveAnomalyDetectManager.c = null;
                    }
                    LiveAnomalyDetectManager.f = 0L;
                    Disposable disposable2 = LiveAnomalyDetectManager.h;
                    if (disposable2 == null || disposable2.isDisposed() || (disposable = LiveAnomalyDetectManager.h) == null) {
                        return;
                    }
                    disposable.dispose();
                }
            });
        }
    }

    private final void registerLiveFeaturePredictManager() {
        if (C911580Zij.LIZ.getValue().LIZIZ()) {
            C912500ZkD.LIZ().LIZIZ("aweme_live_feature_manager", C911880ZjD.a);
        }
    }

    private final void registerLiveHeadPredictManager() {
        if (C910380Zgn.LIZ.getValue().LIZ()) {
            C911340ZiL.LIZ(LiveHeadPreloadPredictManager.a);
        }
    }

    private final void registerMLCommonEventListener() {
        C19947512uU value = new SSettingKey<C19947512uU>() { // from class: X.0Zil
            {
                new C19947512uU();
                new C19947512uU();
            }
        }.getValue();
        if (value.LIZ()) {
            C1606010rmm.LIZIZ.action().addCommonEventListener(value.LIZIZ());
        }
    }

    private final void showTestDebugView() {
        if (C911510Zic.LIZ.getValue().getShowTestDebugViewEnable()) {
            UtilityKotlinExtentionsKt.LJIIZILJ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, false, false, new ALambdaS853S0100000_22(this, 268));
        }
    }

    public final void initService() throws NumberFormatException {
        if (this.liveAiConfig.getLogFilterEnable()) {
            C2359291HGy.LIZLLL().addSendLogFilter("AiService", C911340ZiL.a);
        }
        realInit();
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void stopGameDetailPreloadPredict() {
        C910830ZhW.a.getClass();
        if (C910830ZhW.d != null) {
            boolean z = C911390ZiQ.LIZ;
            C911390ZiQ.LIZ("LAI-GameDetailPreloadPredictManager", "end predict in this live room");
        }
        C910830ZhW.b = true;
        C910830ZhW.d = null;
        C910830ZhW.c = false;
    }

    public AiService() {
        ServiceManager.registerService(InterfaceC912270Zjq.class, this);
        ServiceManager.registerService(IAiService.class, this);
    }

    private final void registerDrawerPredictManager() {
        C912290Zjs value = C912280Zjr.LIZ.getValue();
        if (value.LJ()) {
            ArrayList<String> arrayList = value.LJIILJJIL;
            if (arrayList != null && !arrayList.isEmpty()) {
                C911340ZiL.LIZ(new InterfaceC595702Dw() { // from class: X.0ZiG
                    public static final C912290Zjs b = C912280Zjr.LIZ.getValue();
                    public static final Integer c = C911500Zib.LIZ.getValue();

                    @Override // X.InterfaceC595702Dw
                    public void onEvent(String eventName, Map<String, String> params) {
                        ArrayList<String> arrayList2;
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        Intrinsics.checkNotNullParameter(params, "params");
                        Integer num = c;
                        if (num != null && num.intValue() == 2 && (arrayList2 = b.LJIILJJIL) != null && arrayList2.contains(eventName)) {
                            TTExecutors.getNormalExecutor().submit(new RunnableC910440Zgt(new JSONObject()));
                        }
                    }
                });
            }
            if (value.LJIIIZ()) {
                C910420Zgr c910420Zgr = C910420Zgr.a;
                if (!C910420Zgr.b) {
                    C912500ZkD.LIZ().LIZIZ("aweme_live_drawer_predict_6", c910420Zgr);
                    C910420Zgr.b = true;
                }
            }
        }
    }

    private final void registerHarService() {
        if (getHarService().isLiveHarEnable()) {
            getHarService().init();
            if (getHarService().eventTriggerEnable()) {
                C911630Zio trigger = C911630Zio.a;
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                CopyOnWriteArraySet<InterfaceC911620Zin> copyOnWriteArraySet = C911340ZiL.c;
                if (!copyOnWriteArraySet.contains(trigger)) {
                    copyOnWriteArraySet.add(trigger);
                }
            }
            if (getHarService().timerTriggerEnable()) {
                C911340ZiL.LIZ(C911630Zio.a);
            }
        }
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void stopGamePredict() {
        C910770ZhQ.a.getClass();
        if (C910770ZhQ.e != null) {
            boolean z = C911390ZiQ.LIZ;
            C911390ZiQ.LIZ("LAI-GamePredictManager", "end predict in this live room");
        }
        C910770ZhQ.b = true;
        C910770ZhQ.e = null;
        C910770ZhQ.c = false;
        C910770ZhQ.f = null;
        C910770ZhQ.g = null;
        C910770ZhQ.h = null;
    }

    private final void initAsrPlugin() {
        boolean z;
        int iIntValue;
        InterfaceC912590ZkM featureManager;
        LiveAiAsrConfig value = C917970Zt2.LJIIIZ.getValue();
        if (value.isAsrServiceEnabled()) {
            boolean z2 = true;
            if (!((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).isDeepCleanDowngrade() && !C936560aN1.LIZJ()) {
                z = true;
            } else {
                z = false;
            }
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                iIntValue = ((Number) featureManager.getFeature("recent_start_live_count", 0)).intValue();
            } else {
                iIntValue = 0;
            }
            if (iIntValue <= value.getStartLiveCountThreshold() || !value.isPluginInitByRecentAnchorBehavior()) {
                z2 = false;
            }
            if ((value.isPluginInitAfterSdkInit() || z2) && z) {
                C936560aN1.LIZIZ();
                if (value.LIZ() && C936560aN1.LIZJ()) {
                    C936560aN1.LIZ();
                }
            }
        }
    }

    private final void realInit() throws NumberFormatException {
        LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
        liveInitAssistant.markTimeStart("ai_service_init_duration");
        registerPerformanceFeatureFilter();
        registerOhrService();
        registerHarService();
        registerGamePredictManager();
        registerInnerPredictManager();
        registerLiveHeadPredictManager();
        C912500ZkD.LIZ().init();
        if (C908210ZdI.LIZ.getValue().LIZJ()) {
            LivePlayer.playerService().registerPlayerEventObserver(DsrStrategyManager.i);
        }
        registerAppLogRunEventCallback();
        registerDrawerPredictManager();
        registerMLCommonEventListener();
        performPerformanceReport();
        initAsrPlugin();
        registerLiveFeaturePredictManager();
        initPreviewShowScorePredictManager();
        initLiveSecurityFeatureFilter();
        registerLiveAnomalyDetectManager();
        showTestDebugView();
        boolean z = C911390ZiQ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Ai service real init duration in ");
        sb.append(System.currentTimeMillis() - this.startTime);
        sb.append(" ms");
        C911390ZiQ.LIZLLL("AiService", StringBuilderCache.release(sb));
        liveInitAssistant.markTimeEnd("ai_service_init_duration");
    }

    private final void registerAppLogRunEventCallback() {
        if (this.liveAiConfig.getAppLogRunEventEnable()) {
            for (CoreStrategy coreStrategy : ((LinkedHashMap) AlgorithmServiceRegistry.LIZ).values()) {
                if (((LiveAIConfig) AlgorithmServiceRegistry.LIZIZ.getValue()).getEnable() && coreStrategy.isEnable()) {
                    C912500ZkD.LIZ().LJ(coreStrategy.name(), coreStrategy.LIZJ);
                }
            }
        }
    }

    private final void registerInnerPredictManager() {
        InterfaceC912590ZkM featureManager;
        if (C911830Zj8.LIZ.getValue().LIZJ()) {
            if (!LIVE_FEATURE_HANDLE_ROOM_REPORT_OPT_ENABLE.INSTANCE.getValue().booleanValue()) {
                C911340ZiL.LIZ(new C911280ZiF());
                return;
            }
            C911280ZiF c911280ZiF = new C911280ZiF();
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService == null || (featureManager = iFeatureService.getFeatureManager()) == null) {
                return;
            }
            featureManager.LJIILLIIL(c911280ZiF, CollectionsKt__CollectionsJVMKt.listOf("handle_room_params"));
        }
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public List<IRoomLifecycleObserverAdapter> getRoomLifecycleObserverList() {
        if (this.observerAdapterList.isEmpty()) {
            this.observerAdapterList.add(roomLifecycleObserver());
            this.observerAdapterList.add(C910110ZgM.a);
            if (C910680ZhH.LIZ.getValue().LJIILLIIL()) {
                this.observerAdapterList.add(C910620ZhB.a);
            }
            if (C911830Zj8.LIZ.getValue().LIZJ()) {
                this.observerAdapterList.add(C911790Zj4.a);
            }
            if (C910380Zgn.LIZ.getValue().LIZ()) {
                this.observerAdapterList.add(LiveHeadPreloadPredictManager.a);
            }
        }
        return this.observerAdapterList;
    }

    private final void registerOhrService() throws NumberFormatException {
        String string;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorClear;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorClear2;
        if (C911310ZiI.LIZ.isEnable()) {
            SharedPreferences sharedPreferences = C911310ZiI.LJFF;
            if (sharedPreferences != null) {
                string = sharedPreferences.getString("TIMELIST", "");
            } else {
                string = null;
            }
            if (string != null && !StringsKt__StringsKt.isBlank(string) && 0 == 0) {
                int length = string.length();
                int i = 0;
                while (true) {
                    if (i < length) {
                        if (string.charAt(i) == '$') {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                String strSubstring = string.substring(0, i);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                long j = Long.parseLong(strSubstring);
                if (j != 0) {
                    if (C911540Zif.LIZ.getValue().LIZJ() * 86400000 < System.currentTimeMillis() - j) {
                        SharedPreferences sharedPreferences2 = C911310ZiI.LJ;
                        if (sharedPreferences2 != null && (editorEdit2 = sharedPreferences2.edit()) != null && (editorClear2 = editorEdit2.clear()) != null) {
                            editorClear2.apply();
                        }
                        SharedPreferences sharedPreferences3 = C911310ZiI.LJFF;
                        if (sharedPreferences3 != null && (editorEdit = sharedPreferences3.edit()) != null && (editorClear = editorEdit.clear()) != null) {
                            editorClear.apply();
                        }
                    }
                }
            }
            C1606010rmm.LIZIZ.action().checkAndInitSmartOHRServiceHolder();
            C911310ZiI.LIZLLL = C1606010rmm.LIZIZ.action().registerOHRServiceObserver(C911310ZiI.LJI);
            for (int i2 = 0; !C911310ZiI.LIZLLL && i2 <= 5; i2++) {
                GlobalHandler.LIZIZ().postDelayed(new Runnable() { // from class: X.0ZiK
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!C911310ZiI.LIZLLL) {
                            C911310ZiI c911310ZiI = C911310ZiI.LIZ;
                            C1606010rmm.LIZIZ.action().checkAndInitSmartOHRServiceHolder();
                            C911310ZiI.LIZLLL = C1606010rmm.LIZIZ.action().registerOHRServiceObserver(C911310ZiI.LJI);
                            boolean z = C911390ZiQ.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("retryRegisterOHRServiceObserver: ohrServiceRegisterSuc:");
                            sb.append(C911310ZiI.LIZLLL);
                            C911390ZiQ.LIZ("LiveOhrService", StringBuilderCache.release(sb));
                        }
                    }
                }, i2 * 2000);
            }
            boolean z = C911390ZiQ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("retryRegisterOHRServiceObserver: ohrServiceRegisterSuc:");
            sb.append(C911310ZiI.LIZLLL);
            C911390ZiQ.LIZ("LiveOhrService", StringBuilderCache.release(sb));
            C911340ZiL.LIZ(new InterfaceC595702Dw() { // from class: X.0ZiH
                @Override // X.InterfaceC595702Dw
                public void onEvent(String eventName, Map<String, String> params) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(params, "params");
                    if (Intrinsics.areEqual(eventName, "livesdk_live_leave")) {
                        if (C911540Zif.LIZ.getValue().LIZ()) {
                            C911310ZiI c911310ZiI = C911310ZiI.LIZ;
                            C911310ZiI.LIZJ = C911310ZiI.LIZ();
                        }
                        C911310ZiI c911310ZiI2 = C911310ZiI.LIZ;
                        params.put("liveai_ohr_result", String.valueOf(C911310ZiI.LIZJ));
                        boolean z2 = C911390ZiQ.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ohrResultCache when livesdk_live_leave is ");
                        sb2.append(C911310ZiI.LIZJ);
                        C911390ZiQ.LIZ("LiveOhrService", StringBuilderCache.release(sb2));
                        C911310ZiI.LIZIZ = false;
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void preInit() throws NumberFormatException {
        LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
        if (liveInitAssistant.optimizeConfig().getAiInitOpt()) {
            initService();
        } else {
            int initType = this.liveAiConfig.getInitType();
            if (initType != 0) {
                if (initType != 1) {
                    if (initType != 2) {
                        if (initType == 3) {
                            TTExecutors.getSerialThreadPool().submit(new Runnable() { // from class: X.0Zik
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() throws NumberFormatException {
                                    this.a.initService();
                                }
                            });
                        }
                    } else {
                        initService();
                    }
                } else {
                    if (this.liveAiConfig.getLogFilterEnable()) {
                        UtilityKotlinExtentionsKt.LJIIZILJ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, false, false, AFLambdaS320S0000000_22.get$arr$(133));
                    }
                    realInit();
                }
            } else {
                if (this.liveAiConfig.getLogFilterEnable()) {
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, AFLambdaS320S0000000_22.get$arr$(132));
                }
                realInit();
            }
        }
        boolean z = C911390ZiQ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Ai service init,  initLiveConfig.aiInitOpt: ");
        sb.append(liveInitAssistant.optimizeConfig().getAiInitOpt());
        sb.append(", liveAiConfig.initType: ");
        sb.append(this.liveAiConfig.getInitType());
        sb.append(", duration in ");
        sb.append(System.currentTimeMillis() - this.startTime);
        sb.append(" ms");
        C911390ZiQ.LIZLLL("AiService", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public boolean predict(AbstractC911030Zhq abstractC911030Zhq) {
        return ((Boolean) AlgorithmServiceRegistry.LIZ(abstractC911030Zhq).getFirst()).booleanValue();
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void registerGiftAssetDownloadCallback(InterfaceC912220Zjl callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C912500ZkD.LIZ().LIZIZ("live_gift_resource_preload", callback);
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void registerGiftAsyncSortCallback(InterfaceC912220Zjl callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C912500ZkD.LIZ().LIZIZ("live_gift_panel_rerank", callback);
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void registerGiftListPreloadCallback(InterfaceC912220Zjl callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C912500ZkD.LIZ().LIZIZ("live_gift_list_preload", callback);
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void registerLinkPanelPreloadCallback(InterfaceC912220Zjl callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C912500ZkD.LIZ().LIZIZ("live_galileo_pk_reload", callback);
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void triggerGiftAsyncSort(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        GiftClientAIManager.a.LIZIZ(params);
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void triggerLinkPanelPredict(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        RevLinkClientAIManager.a.LIZIZ(params);
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void setRoomListNotToPredictResolution(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        C908460Zdh c908460Zdh = C908460Zdh.a;
        C908460Zdh.j.add(Long.valueOf(room.getId()));
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void showDebugDialog(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        new DebugDialog().show(supportFragmentManager, "ai_debug_fragment");
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void triggerDrawerPredict(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        TTExecutors.getNormalExecutor().submit(new RunnableC910440Zgt(params));
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void triggerPreviewWormholePreloadPredict(final JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C910280Zgd c910280Zgd = C910280Zgd.a;
        if (C910280Zgd.c.LJIIIZ()) {
            GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0Zgf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C910280Zgd.a.LJFF(params);
                }
            });
        } else {
            TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0Zgg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C910280Zgd.a.LJFF(params);
                }
            });
        }
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public boolean enableAnchorContentDetect(LiveMode liveMode) {
        List<String> listLJIIJ;
        List<String> listLJIJ;
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        String strConvertLiveModeToString = LiveMode.convertLiveModeToString(liveMode);
        List<String> listLJIILIIL = C785630Ul4.LIZ.getValue().LJIILIIL();
        if ((listLJIILIIL != null && listLJIILIIL.contains(strConvertLiveModeToString)) || (((listLJIIJ = C911930ZjI.LIZ.getValue().LJIIJ()) != null && listLJIIJ.contains(strConvertLiveModeToString)) || ((listLJIJ = C911940ZjJ.LIZ.getValue().LJIJ()) != null && listLJIJ.contains(strConvertLiveModeToString)))) {
            AnchorAiService anchorAiService = AnchorAiService.a;
            if (AnchorAiService.LJIIIZ(C913500Zlp.class) || AnchorAiService.LJIIIZ(C913490Zlo.class) || AnchorAiService.LJIIIZ(C913480Zln.class)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public Map<String, String> findDynamicSRRecord(ILivePlayerClient playerClient) {
        Intrinsics.checkNotNullParameter(playerClient, "playerClient");
        C910540Zh3 c910540Zh3 = DsrStrategyManager.f;
        if (c910540Zh3 != null && c910540Zh3.LIZIZ(playerClient)) {
            C910540Zh3 c910540Zh32 = DsrStrategyManager.f;
            if (c910540Zh32 != null) {
                return c910540Zh32.LIZ();
            }
            return null;
        }
        Iterator<WeakReference<InterfaceC910580Zh7>> it = DsrStrategyManager.e.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            WeakReference<InterfaceC910580Zh7> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            WeakReference<InterfaceC910580Zh7> weakReference = next;
            InterfaceC910580Zh7 interfaceC910580Zh7 = weakReference.get();
            if (interfaceC910580Zh7 != null && interfaceC910580Zh7.LIZIZ(playerClient)) {
                InterfaceC910580Zh7 interfaceC910580Zh72 = weakReference.get();
                if (interfaceC910580Zh72 != null) {
                    return interfaceC910580Zh72.LIZ();
                }
                return null;
            }
        }
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void handleMessage(JSONObject msgInfo) {
        Intrinsics.checkNotNullParameter(msgInfo, "msgInfo");
        LiveAnomalyDetectManager liveAnomalyDetectManager = LiveAnomalyDetectManager.a;
        boolean z = C911390ZiQ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleMessage: ");
        sb.append(msgInfo);
        C911390ZiQ.LIZJ("LiveAnomalyDetect", StringBuilderCache.release(sb));
        String strOptString = msgInfo.optString(PushMessageHelper.MESSAGE_TYPE);
        if (Intrinsics.areEqual(strOptString, "ChatMessage")) {
            String strOptString2 = msgInfo.optString("message_content");
            Intrinsics.checkNotNull(strOptString2);
            LiveDetectionConfig liveDetectionConfig = (LiveDetectionConfig) LiveAnomalyDetectManager.b.getValue();
            String str = LiveAnomalyDetectManager.e;
            if (!liveDetectionConfig.ignoreCustomEvent(str)) {
                C912500ZkD.LIZ().onAppLogEvent(str, new JSONObject().putOpt(MiPushMessage.KEY_CONTENT, strOptString2));
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(strOptString, "RoomStatsMessage")) {
            return;
        }
        LiveAnomalyDetectManager.f = msgInfo.optLong("user_count", 0L);
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public boolean triggerInnerPredict(JSONObject params, InterfaceC910970Zhk interfaceC910970Zhk) {
        Intrinsics.checkNotNullParameter(params, "params");
        return C911790Zj4.a.LIZ(params, interfaceC910970Zhk);
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void triggerGameDetailPreloadPredict(JSONObject params, InterfaceC910760ZhP callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C910830ZhW.a.getClass();
        C910830ZhW.LIZIZ(params, callback);
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void triggerGamePredict(JSONObject params, InterfaceC910760ZhP callback) {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        String string;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONArray jSONArrayOptJSONArray = params.optJSONArray("games");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0);
            String lowerCase = null;
            if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("game_info")) != null && (strOptString = jSONObjectOptJSONObject.optString("type")) != null && (string = StringsKt__StringsKt.trim((CharSequence) strOptString).toString()) != null) {
                lowerCase = string.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            if (Intrinsics.areEqual("push", lowerCase)) {
                C910900Zhd.a.LIZIZ(params, callback);
                return;
            }
        }
        C910770ZhQ.a.getClass();
        C910770ZhQ.LIZIZ(params, callback);
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void triggerSkylightPreloadPredict(final JSONObject params, InterfaceC910970Zhk interfaceC910970Zhk) {
        Intrinsics.checkNotNullParameter(params, "params");
        C910620ZhB c910620ZhB = C910620ZhB.a;
        c910620ZhB.getClass();
        boolean z = C911390ZiQ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start predict, params is ");
        sb.append(params);
        C911390ZiQ.LIZ("LAI-SkylightPreloadPredictManager", StringBuilderCache.release(sb));
        C910640ZhD c910640ZhD = C910620ZhB.b;
        if (c910640ZhD.LJIILLIIL()) {
            boolean zOptBoolean = params.optBoolean("show_skylight");
            if (!zOptBoolean) {
                C910620ZhB.r = 2;
            }
            c910620ZhB.LJI(false);
            C910620ZhB.r = null;
            if (zOptBoolean) {
                if (c910640ZhD.LJIILL()) {
                    if (!c910620ZhB.LIZLLL()) {
                        C910620ZhB.LIZIZ(params);
                        C910620ZhB.LJFF();
                        return;
                    }
                    return;
                }
                if (!c910640ZhD.LJIIZILJ()) {
                    return;
                }
                TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0ZhL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C910620ZhB c910620ZhB2 = C910620ZhB.a;
                        JSONObject jSONObject = params;
                        c910620ZhB2.getClass();
                        C910620ZhB.LIZIZ(jSONObject);
                        Map<Class<? extends AbstractC911030Zhq>, CoreStrategy<? extends AbstractC911030Zhq, ? extends InferResponse>> map = AlgorithmServiceRegistry.LIZ;
                        AlgorithmServiceRegistry.LIZ(new AbstractC911030Zhq(String.valueOf(System.currentTimeMillis()), params, c910620ZhB2) { // from class: X.0ZhM
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(token, c910620ZhB2, "aweme_live_skylight_preload", params);
                                Intrinsics.checkNotNullParameter(token, "token");
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(c910620ZhB2, "callback");
                            }
                        });
                    }
                });
                GlobalHandler.LIZIZ().postDelayed(C910620ZhB.w, c910640ZhD.LJIIJ());
            }
        }
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void setResolutionStrategyInput(IRoom room, int i) {
        String defaultQuality;
        String str;
        Intrinsics.checkNotNullParameter(room, "room");
        Room room2 = (Room) ModelXCastToKt.toModel(room);
        if (room2 != null) {
            C908460Zdh c908460Zdh = C908460Zdh.a;
            String str2 = "";
            C908460Zdh.f2680m = "";
            C908460Zdh.g = String.valueOf(room2.getId());
            String ownerUserIdString = room2.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            C908460Zdh.i = ownerUserIdString;
            C908460Zdh.f = String.valueOf(C908460Zdh.l.get(Integer.valueOf(i)));
            HashMap<String, String> map = C908460Zdh.k;
            StreamUrl streamUrl = room2.getStreamUrl();
            List<? extends LiveCoreSDKData.Quality> list = null;
            if (streamUrl != null) {
                defaultQuality = streamUrl.getDefaultQuality();
            } else {
                defaultQuality = null;
            }
            String str3 = map.get(defaultQuality);
            if (str3 != null) {
                str2 = str3;
            }
            C908460Zdh.e = str2;
            List<LiveCoreSDKData.Quality> pullQualityList = room2.getPullQualityList();
            Intrinsics.checkNotNullExpressionValue(pullQualityList, "getPullQualityList(...)");
            C908460Zdh.c = pullQualityList;
            C908460Zdh.d.clear();
            List<? extends LiveCoreSDKData.Quality> list2 = C908460Zdh.c;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("qualityList");
            } else {
                list = list2;
            }
            for (LiveCoreSDKData.Quality quality : list) {
                if (quality != null && (str = C908460Zdh.k.get(quality.sdkKey)) != null) {
                    C908460Zdh.d.add(str);
                }
            }
        }
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public void handleAction(int i, JSONObject jSONObject, InterfaceC910970Zhk interfaceC910970Zhk) {
        AiServiceActionHandler.LIZ(i, jSONObject, interfaceC910970Zhk);
    }

    @Override // com.bytedance.android.live.ai.api.IAiService
    public boolean runPredict(String businessName, JSONObject params, InterfaceC910970Zhk interfaceC910970Zhk) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(params, "params");
        return predict(businessName, params, interfaceC910970Zhk);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // X.InterfaceC912270Zjq
    public boolean predict(String businessName, final JSONObject params, final InterfaceC910970Zhk interfaceC910970Zhk) throws JSONException {
        InterfaceC912590ZkM featureManager;
        Reference reference;
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(params, "params");
        boolean z = C911390ZiQ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("predict businessName: ");
        sb.append(businessName);
        sb.append(", params: ");
        sb.append(params);
        C911390ZiQ.LIZ("AiService", StringBuilderCache.release(sb));
        Room room = null;
        switch (businessName.hashCode()) {
            case -1945474086:
                if (businessName.equals("aweme_live_preview_auto_enter")) {
                    PreviewAutoEnterPredictManager previewAutoEnterPredictManager = PreviewAutoEnterPredictManager.a;
                    TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0Zsm
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            JSONObject feature;
                            IFeedFeatureManager feedFeatureManager;
                            WeakReference weakReference;
                            Integer numValueOf;
                            Long lValueOf;
                            Long lValueOf2;
                            Long lValueOf3;
                            Integer numValueOf2;
                            Integer numValueOf3;
                            Long lValueOf4;
                            String city;
                            String locationCity;
                            Long lValueOf5;
                            Long lValueOf6;
                            Long lValueOf7;
                            Long lValueOf8;
                            Long lValueOf9;
                            Long lValueOf10;
                            C266590AQc authorInfo;
                            C266590AQc authorInfo2;
                            C266590AQc authorInfo3;
                            C266590AQc authorInfo4;
                            C266590AQc authorInfo5;
                            C266590AQc authorInfo6;
                            FollowInfo followInfo;
                            FollowInfo followInfo2;
                            FollowInfo followInfo3;
                            InterfaceC1485280oe3 interfaceC1485280oe3User;
                            IUser currentUser;
                            Long lValueOf11;
                            Long lValueOf12;
                            Long lValueOf13;
                            Long lValueOf14;
                            InterfaceC910970Zhk interfaceC910970Zhk2 = interfaceC910970Zhk;
                            JSONObject jSONObject = null;
                            if (interfaceC910970Zhk2 != null) {
                                JSONObject jSONObject2 = new JSONObject();
                                JSONObject jSONObject3 = params;
                                if (jSONObject3 != null) {
                                    lValueOf13 = Long.valueOf(jSONObject3.optLong("anchor_id"));
                                } else {
                                    lValueOf13 = null;
                                }
                                JSONObject jSONObjectPutOpt = jSONObject2.putOpt("predict_auto_enter_anchor_id", lValueOf13);
                                JSONObject jSONObject4 = params;
                                if (jSONObject4 != null) {
                                    lValueOf14 = Long.valueOf(jSONObject4.optLong("room_id"));
                                } else {
                                    lValueOf14 = null;
                                }
                                JSONObject jSONObjectPutOpt2 = jSONObjectPutOpt.putOpt("predict_auto_enter_room_id", lValueOf14);
                                PreviewAutoEnterPredictManager previewAutoEnterPredictManager2 = PreviewAutoEnterPredictManager.a;
                                Lazy lazy = PreviewAutoEnterPredictManager.e;
                                interfaceC910970Zhk2.LIZ(jSONObjectPutOpt2.putOpt("predict_auto_enter_enable", Boolean.valueOf(((JSONObject) lazy.getValue()).optBoolean("predict_auto_enter_enable"))).putOpt("predict_auto_enter_stay_duration", Long.valueOf(((JSONObject) lazy.getValue()).optLong("predict_auto_enter_stay_duration"))));
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            PreviewAutoEnterPredictManager previewAutoEnterPredictManager3 = PreviewAutoEnterPredictManager.a;
                            JSONObject jSONObject5 = params;
                            try {
                                jSONObject5.putOpt("cached_predict_result", (JSONObject) PreviewAutoEnterPredictManager.e.getValue());
                                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                                if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null) {
                                    JSONObject jSONObjectPutOpt3 = new JSONObject().putOpt("user_gender", Integer.valueOf(currentUser.getGender())).putOpt("user_city", currentUser.getCity()).putOpt("user_location_city", currentUser.getLocationCity());
                                    FollowInfo followInfo4 = currentUser.getFollowInfo();
                                    if (followInfo4 != null) {
                                        lValueOf11 = Long.valueOf(followInfo4.getFollowerCount());
                                    } else {
                                        lValueOf11 = null;
                                    }
                                    JSONObject jSONObjectPutOpt4 = jSONObjectPutOpt3.putOpt("user_fans_count", lValueOf11);
                                    FollowInfo followInfo5 = currentUser.getFollowInfo();
                                    if (followInfo5 != null) {
                                        lValueOf12 = Long.valueOf(followInfo5.getFollowingCount());
                                    } else {
                                        lValueOf12 = null;
                                    }
                                    jSONObject5.putOpt("user_params", jSONObjectPutOpt4.putOpt("user_follow_count", lValueOf12).putOpt("user_age_range", Integer.valueOf(currentUser.getAgeRange())).putOpt("user_level", Integer.valueOf(currentUser.getLevel())).putOpt("user_privilege_level", Integer.valueOf(currentUser.getPrivilegeLevel())).putOpt("user_create_time", Long.valueOf(currentUser.getCreateTime())).putOpt("user_pay_scores", Long.valueOf(currentUser.getPayScores())).putOpt("user_secret", Integer.valueOf(currentUser.getSecret())).putOpt("user_income_share_percent", Integer.valueOf(currentUser.getIncomeSharePercent())).putOpt("user_watch_duration_month", Integer.valueOf(currentUser.getUserWatchMonth())).putOpt("user_watch_duration_month_valid", Boolean.valueOf(currentUser.getUserWatchMonthValid())));
                                }
                                Object objOpt = jSONObject5.opt("room_params");
                                if ((objOpt instanceof WeakReference) && (weakReference = (WeakReference) objOpt) != null) {
                                    Object obj = weakReference.get();
                                    JSONObject jSONObject6 = new JSONObject();
                                    if (obj instanceof Room) {
                                        JSONObject jSONObjectPutOpt5 = jSONObject6.putOpt("room_user_count", Integer.valueOf(((Room) obj).getUserCount()));
                                        RoomStats stats = ((Room) obj).getStats();
                                        if (stats != null) {
                                            numValueOf = Integer.valueOf(stats.getTotalUser());
                                        } else {
                                            numValueOf = null;
                                        }
                                        JSONObject jSONObjectPutOpt6 = jSONObjectPutOpt5.putOpt("room_total_user_count", numValueOf);
                                        User owner = ((Room) obj).getOwner();
                                        if (owner != null && (followInfo3 = owner.getFollowInfo()) != null) {
                                            lValueOf = Long.valueOf(followInfo3.getFollowerCount());
                                        } else {
                                            lValueOf = null;
                                        }
                                        JSONObject jSONObjectPutOpt7 = jSONObjectPutOpt6.putOpt("anchor_fans_count", lValueOf);
                                        User owner2 = ((Room) obj).getOwner();
                                        if (owner2 != null && (followInfo2 = owner2.getFollowInfo()) != null) {
                                            lValueOf2 = Long.valueOf(followInfo2.getFollowingCount());
                                        } else {
                                            lValueOf2 = null;
                                        }
                                        JSONObject jSONObjectPutOpt8 = jSONObjectPutOpt7.putOpt("anchor_follow_count", lValueOf2);
                                        User owner3 = ((Room) obj).getOwner();
                                        if (owner3 != null && (followInfo = owner3.getFollowInfo()) != null) {
                                            lValueOf3 = Long.valueOf(followInfo.followStatus);
                                        } else {
                                            lValueOf3 = null;
                                        }
                                        JSONObject jSONObjectPutOpt9 = jSONObjectPutOpt8.putOpt("follow_status", lValueOf3);
                                        User owner4 = ((Room) obj).getOwner();
                                        if (owner4 != null) {
                                            numValueOf2 = Integer.valueOf(owner4.getGender());
                                        } else {
                                            numValueOf2 = null;
                                        }
                                        JSONObject jSONObjectPutOpt10 = jSONObjectPutOpt9.putOpt("anchor_gender", numValueOf2);
                                        User owner5 = ((Room) obj).getOwner();
                                        if (owner5 != null) {
                                            numValueOf3 = Integer.valueOf(owner5.ageRange);
                                        } else {
                                            numValueOf3 = null;
                                        }
                                        JSONObject jSONObjectPutOpt11 = jSONObjectPutOpt10.putOpt("anchor_age_range", numValueOf3);
                                        User owner6 = ((Room) obj).getOwner();
                                        if (owner6 != null) {
                                            lValueOf4 = Long.valueOf(owner6.getCreateTime());
                                        } else {
                                            lValueOf4 = null;
                                        }
                                        JSONObject jSONObjectPutOpt12 = jSONObjectPutOpt11.putOpt("anchor_create_time", lValueOf4);
                                        User owner7 = ((Room) obj).getOwner();
                                        if (owner7 != null) {
                                            city = owner7.getCity();
                                        } else {
                                            city = null;
                                        }
                                        JSONObject jSONObjectPutOpt13 = jSONObjectPutOpt12.putOpt("anchor_city", city);
                                        User owner8 = ((Room) obj).getOwner();
                                        if (owner8 != null) {
                                            locationCity = owner8.getLocationCity();
                                        } else {
                                            locationCity = null;
                                        }
                                        JSONObject jSONObjectPutOpt14 = jSONObjectPutOpt13.putOpt("anchor_location_city", locationCity);
                                        User owner9 = ((Room) obj).getOwner();
                                        if (owner9 != null && (authorInfo6 = owner9.getAuthorInfo()) != null) {
                                            lValueOf5 = Long.valueOf(authorInfo6.LIZJ);
                                        } else {
                                            lValueOf5 = null;
                                        }
                                        JSONObject jSONObjectPutOpt15 = jSONObjectPutOpt14.putOpt("anchor_video_share_count", lValueOf5);
                                        User owner10 = ((Room) obj).getOwner();
                                        if (owner10 != null && (authorInfo5 = owner10.getAuthorInfo()) != null) {
                                            lValueOf6 = Long.valueOf(authorInfo5.LIZ);
                                        } else {
                                            lValueOf6 = null;
                                        }
                                        JSONObject jSONObjectPutOpt16 = jSONObjectPutOpt15.putOpt("anchor_video_total_count", lValueOf6);
                                        User owner11 = ((Room) obj).getOwner();
                                        if (owner11 != null && (authorInfo4 = owner11.getAuthorInfo()) != null) {
                                            lValueOf7 = Long.valueOf(authorInfo4.LIZIZ);
                                        } else {
                                            lValueOf7 = null;
                                        }
                                        JSONObject jSONObjectPutOpt17 = jSONObjectPutOpt16.putOpt("anchor_video_total_play_count", lValueOf7);
                                        User owner12 = ((Room) obj).getOwner();
                                        if (owner12 != null && (authorInfo3 = owner12.getAuthorInfo()) != null) {
                                            lValueOf8 = Long.valueOf(authorInfo3.LIZLLL);
                                        } else {
                                            lValueOf8 = null;
                                        }
                                        JSONObject jSONObjectPutOpt18 = jSONObjectPutOpt17.putOpt("anchor_video_total_series_count", lValueOf8);
                                        User owner13 = ((Room) obj).getOwner();
                                        if (owner13 != null && (authorInfo2 = owner13.getAuthorInfo()) != null) {
                                            lValueOf9 = Long.valueOf(authorInfo2.LJ);
                                        } else {
                                            lValueOf9 = null;
                                        }
                                        JSONObject jSONObjectPutOpt19 = jSONObjectPutOpt18.putOpt("anchor_variety_show_play_count", lValueOf9);
                                        User owner14 = ((Room) obj).getOwner();
                                        if (owner14 != null && (authorInfo = owner14.getAuthorInfo()) != null) {
                                            lValueOf10 = Long.valueOf(authorInfo.LJFF);
                                        } else {
                                            lValueOf10 = null;
                                        }
                                        jSONObjectPutOpt19.putOpt("anchor_video_total_favorite_count", lValueOf10).putOpt("room_item_explicit_info", ((Room) obj).itemExplicitInfo);
                                    }
                                    jSONObject5.putOpt("room_params", jSONObject6);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.pre46.pre156", "gpre7p", "java/lang/Exception", ProfileManager.VERSION);
                                boolean z2 = C911390ZiQ.LIZ;
                                C911390ZiQ.LIZIZ("LAI-PreviewAutoEnterPredictManager", "get predict params falied");
                            }
                            JSONObject jSONObjectPutOpt20 = params.putOpt("start_predict_timestamp", Long.valueOf(jCurrentTimeMillis));
                            PreviewAutoEnterPredictManager previewAutoEnterPredictManager4 = PreviewAutoEnterPredictManager.a;
                            JSONObject jSONObjectPutOpt21 = jSONObjectPutOpt20.putOpt("ab_params", C599802Fl.LIZIZ(PreviewAutoEnterPredictManager.LIZIZ().LIZ()));
                            ArrayList<String> arrayListLIZLLL = PreviewAutoEnterPredictManager.LIZIZ().LIZLLL();
                            if (arrayListLIZLLL != null && !arrayListLIZLLL.isEmpty()) {
                                JSONObject jSONObject7 = new JSONObject();
                                for (int i = 0; i < arrayListLIZLLL.size(); i++) {
                                    String str = arrayListLIZLLL.get(i);
                                    Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                                    String str2 = str;
                                    IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                                    if (iFeatureService != null && (feedFeatureManager = iFeatureService.getFeedFeatureManager()) != null) {
                                        feature = feedFeatureManager.getFeature(str2);
                                    } else {
                                        feature = null;
                                    }
                                    jSONObject7.putOpt(str2, feature);
                                }
                                jSONObject = jSONObject7;
                            }
                            jSONObjectPutOpt21.putOpt("aweme_feed_feature", jSONObject);
                            PreviewAutoEnterPredictManager.b.put(Long.valueOf(jCurrentTimeMillis), new WeakReference<>(interfaceC910970Zhk));
                            Map<Class<? extends AbstractC911030Zhq>, CoreStrategy<? extends AbstractC911030Zhq, ? extends InferResponse>> map = AlgorithmServiceRegistry.LIZ;
                            AlgorithmServiceRegistry.LIZ(new AbstractC911030Zhq(String.valueOf(jCurrentTimeMillis), params) { // from class: X.0ZiU
                                /* JADX WARN: Illegal instructions before constructor call */
                                {
                                    PreviewAutoEnterPredictManager callback = PreviewAutoEnterPredictManager.a;
                                    Intrinsics.checkNotNullParameter(token, "token");
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    Intrinsics.checkNotNullParameter(callback, "callback");
                                    super(token, callback, "aweme_live_preview_auto_enter", params);
                                }
                            });
                        }
                    });
                    return true;
                }
                return false;
            case -1126495835:
                if (businessName.equals("aweme_live_head_preload")) {
                    LiveHeadPreloadPredictManager liveHeadPreloadPredictManager = LiveHeadPreloadPredictManager.a;
                    liveHeadPreloadPredictManager.getClass();
                    if (LiveHeadPreloadPredictManager.LJFF().LIZ()) {
                        liveHeadPreloadPredictManager.LJIIJ("start predict");
                        if (liveHeadPreloadPredictManager.LJII()) {
                            liveHeadPreloadPredictManager.LJIIIIZZ("limit when predict");
                            liveHeadPreloadPredictManager.LJIIJ("limit when predict");
                        } else {
                            Object objOpt = params.opt("weak_room");
                            if ((objOpt instanceof WeakReference) && (reference = (Reference) objOpt) != null) {
                                room = (Room) reference.get();
                            }
                            LiveHeadPreloadPredictManager.g = room;
                            if (LiveHeadPreloadPredictManager.g == null) {
                                liveHeadPreloadPredictManager.LJIIIIZZ("room is null when predict");
                                liveHeadPreloadPredictManager.LJIIJ("room is null when predict");
                                return true;
                            }
                            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                            if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null && ((Boolean) featureManager.getFeature("ai_engine_ready", Boolean.FALSE)).booleanValue()) {
                                LiveHeadPreloadPredictManager.h = true;
                                TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0Zgh
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() throws JSONException {
                                        Long lValueOf;
                                        int i;
                                        Bundle bundle;
                                        JSONObject jSONObject;
                                        JSONObject jSONObject2;
                                        IFeedFeatureManager feedFeatureManager;
                                        JSONObject feature;
                                        IFeedFeatureManager feedFeatureManager2;
                                        Reference reference2;
                                        Room room2;
                                        boolean z2;
                                        Boolean bool;
                                        LiveHeadPreloadPredictManager liveHeadPreloadPredictManager2 = LiveHeadPreloadPredictManager.a;
                                        Room room3 = LiveHeadPreloadPredictManager.g;
                                        JSONObject jSONObjectLIZ = null;
                                        if (room3 != null) {
                                            lValueOf = Long.valueOf(room3.getRoomId());
                                        } else {
                                            lValueOf = null;
                                        }
                                        LiveHeadPreloadPredictManager.f = lValueOf;
                                        LiveHeadPreloadPredictManager.a.getClass();
                                        Lazy lazy = LiveHeadPreloadPredictManager.c;
                                        ((CopyOnWriteArraySet) lazy.getValue()).add(LiveHeadPreloadPredictManager.f);
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        params.putOpt("start_predict_timestamp", Long.valueOf(jCurrentTimeMillis));
                                        JSONObject jSONObject3 = params;
                                        CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) lazy.getValue();
                                        if ((copyOnWriteArraySet instanceof Collection) && copyOnWriteArraySet.isEmpty()) {
                                            i = 0;
                                        } else {
                                            Iterator it = copyOnWriteArraySet.iterator();
                                            i = 0;
                                            while (it.hasNext()) {
                                                Object next = it.next();
                                                if (next != null && Intrinsics.areEqual(next, LiveHeadPreloadPredictManager.f) && (i = i + 1) < 0) {
                                                    CollectionsKt__CollectionsKt.throwCountOverflow();
                                                }
                                            }
                                        }
                                        jSONObject3.putOpt("predict_count", Integer.valueOf(i));
                                        LiveHeadPreloadPredictManager liveHeadPreloadPredictManager3 = LiveHeadPreloadPredictManager.a;
                                        JSONObject jSONObject4 = params;
                                        liveHeadPreloadPredictManager3.getClass();
                                        Object objOpt2 = jSONObject4.opt("weak_room");
                                        if ((objOpt2 instanceof WeakReference) && (reference2 = (Reference) objOpt2) != null && (room2 = (Room) reference2.get()) != null) {
                                            bundle = new Bundle();
                                            bundle.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", System.currentTimeMillis());
                                            ILiveService liveService = TTLiveService.getLiveService();
                                            if (liveService != null && (bool = (Boolean) liveService.getLiveSettingValue("enable_multi_player", Boolean.FALSE)) != null && bool.booleanValue()) {
                                                bundle.putSparseParcelableArray("live.intent.extra.MORE_BUNDLE", new SparseArray<>());
                                            }
                                            if (room2.isOfficialChannelRoom) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            bundle.putBoolean("live.intent.extra.IS_PSEUDO_LIVING", z2);
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putString("enter_from_merge", LiveHeadPreloadPredictManager.LIZLLL(jSONObject4));
                                            bundle2.putString("enter_method", "video_head");
                                            bundle2.putString("log_pb", room2.getLog_pb());
                                            bundle2.putString("request_id", room2.getRequestId());
                                            bundle.putString("enter_from_merge", LiveHeadPreloadPredictManager.LIZLLL(jSONObject4));
                                            bundle.putString("enter_method", "video_head");
                                            bundle.putString("live.intent.extra.ENTER_TYPE", "click");
                                            bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle2);
                                            bundle.putString("log_pb", room2.getLog_pb());
                                            bundle.putString("request_id", room2.getRequestId());
                                            bundle.putString("live.intent.extra.PULL_STREAM_URL", room2.buildPullUrl());
                                            StreamUrl streamUrl = room2.getStreamUrl();
                                            if (streamUrl != null) {
                                                LiveBundleOptUtils.putSerializableBinderData(bundle, "live.intent.extra.PULL_ORIGIN_STREAM_URL", streamUrl);
                                            }
                                            bundle.putString("live.intent.extra.PULL_SDK_PARAMS", room2.getSdkParams());
                                            if (room2.getMultiStreamData() != null) {
                                                String multiStreamData = room2.getMultiStreamData();
                                                Intrinsics.checkNotNullExpressionValue(multiStreamData, "getMultiStreamData(...)");
                                                LiveBundleOptUtils.putStringBinderData(bundle, "live.intent.extra.PULL_STREAM_DATA", multiStreamData);
                                            }
                                            bundle.putString("live.intent.extra.PULL_DEFAULT_RESOLUTION", room2.getMultiStreamDefaultQualitySdkKey());
                                            bundle.putInt("live.intent.extra.VR_ROOM_TYPE", room2.getVRType());
                                            bundle.putBoolean("key_extra_pull_stream_mute", true);
                                            bundle.putInt("livesdk_live_ai_pre_play", 4);
                                            bundle.putString("live.intent.extra.ENTER_LIVE_SOURCE", "");
                                            bundle.putString("anchor_id", room2.getOwnerUserIdString());
                                            bundle.putString("live.intent.extra.REQUEST_ID", room2.getRequestId());
                                            bundle.putString("live.intent.extra.LOG_PB", room2.getLog_pb());
                                            bundle.putString("video_id", LiveHeadPreloadPredictManager.LJI(jSONObject4));
                                            bundle.putString("action_type", "click");
                                        } else {
                                            bundle = null;
                                        }
                                        LiveHeadPreloadPredictManager.e = bundle;
                                        JSONObject jSONObject5 = params;
                                        jSONObject5.putOpt("room_params", FeatureUtils.LIZLLL(LiveHeadPreloadPredictManager.g));
                                        jSONObject5.putOpt("user_params", FeatureUtils.LJ());
                                        Map<String, Object> mapLIZJ = LiveHeadPreloadPredictManager.LJFF().LIZJ();
                                        if (mapLIZJ != null && !mapLIZJ.isEmpty()) {
                                            jSONObject = new JSONObject();
                                            Map<String, Object> mapLIZJ2 = LiveHeadPreloadPredictManager.LJFF().LIZJ();
                                            Intrinsics.checkNotNull(mapLIZJ2);
                                            for (Map.Entry<String, Object> entry : mapLIZJ2.entrySet()) {
                                                jSONObject.putOpt(entry.getKey(), entry.getValue());
                                            }
                                        } else {
                                            jSONObject = null;
                                        }
                                        jSONObject5.putOpt("aweme_feature_center", jSONObject);
                                        List<String> listLIZLLL = LiveHeadPreloadPredictManager.LJFF().LIZLLL();
                                        if (listLIZLLL != null && !listLIZLLL.isEmpty()) {
                                            jSONObject2 = new JSONObject();
                                            for (int i2 = 0; i2 < listLIZLLL.size(); i2++) {
                                                String str = listLIZLLL.get(i2);
                                                IFeatureService iFeatureService2 = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                                                if (iFeatureService2 != null && (feedFeatureManager2 = iFeatureService2.getFeedFeatureManager()) != null) {
                                                    feature = feedFeatureManager2.getFeature(str);
                                                } else {
                                                    feature = null;
                                                }
                                                jSONObject2.putOpt(str, feature);
                                            }
                                        } else {
                                            jSONObject2 = null;
                                        }
                                        jSONObject5.putOpt("aweme_group_feature_center", jSONObject2);
                                        JSONObject jSONObject6 = new JSONObject();
                                        jSONObject6.putOpt("awemeId", LiveHeadPreloadPredictManager.LJI(jSONObject5)).putOpt("type", "cloud");
                                        IFeatureService iFeatureService3 = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                                        if (iFeatureService3 != null && (feedFeatureManager = iFeatureService3.getFeedFeatureManager()) != null) {
                                            jSONObjectLIZ = feedFeatureManager.LIZ("feed_aweme", "aweme_features", jSONObject6);
                                        }
                                        jSONObject5.putOpt("aweme_cloud_score", jSONObjectLIZ);
                                        jSONObject5.putOpt("live_skylight_preload_ab_params", GsonProtectorUtils.toJson(GsonHelper.get(), LiveHeadPreloadPredictManager.LJFF().LIZIZ()));
                                        LiveHeadPreloadPredictManager.d = jSONObject5;
                                        Map<Class<? extends AbstractC911030Zhq>, CoreStrategy<? extends AbstractC911030Zhq, ? extends InferResponse>> map = AlgorithmServiceRegistry.LIZ;
                                        AlgorithmServiceRegistry.LIZ(new AbstractC911030Zhq(String.valueOf(jCurrentTimeMillis), params, LiveHeadPreloadPredictManager.a) { // from class: X.0Zgj
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(token, callback, "aweme_live_head_preload", params);
                                                Intrinsics.checkNotNullParameter(token, "token");
                                                Intrinsics.checkNotNullParameter(params, "params");
                                                Intrinsics.checkNotNullParameter(callback, "callback");
                                            }
                                        });
                                    }
                                });
                                return true;
                            }
                            liveHeadPreloadPredictManager.LJIIIIZZ("ai not ready when predict");
                            liveHeadPreloadPredictManager.LJIIJ("ai not ready when predict");
                            return true;
                        }
                    }
                    return true;
                }
                return false;
            case 121358332:
                if (businessName.equals("aweme_live_preview_show_score_predict")) {
                    return PreviewShowScorePredictManager.a.LJFF(params, interfaceC910970Zhk);
                }
                return false;
            case 170806959:
                if (businessName.equals("aweme_live_inner_first_room_exit")) {
                    return C911790Zj4.a.LIZ(params, interfaceC910970Zhk);
                }
                return false;
            case 240403930:
                if (businessName.equals("aweme_live_skylight_preload")) {
                    triggerSkylightPreloadPredict(params, interfaceC910970Zhk);
                    return true;
                }
                return false;
            case 1535440555:
                if (businessName.equals("aweme_live_profile_card_preload")) {
                    ProfileCardPreloadPredictManager.a.LIZJ(params);
                    return true;
                }
                return false;
            case 1851779280:
                if (businessName.equals("awe_enter_plus_purpose")) {
                    EnterPlusPurposePredictManager enterPlusPurposePredictManager = EnterPlusPurposePredictManager.a;
                    if (System.currentTimeMillis() - EnterPlusPurposePredictManager.d < ((LiveEnterPlusPurposeConfig) EnterPlusPurposePredictManager.b.getValue()).getPredictInterval()) {
                        JSONObject jSONObjectPutOpt = new JSONObject().putOpt("result_message", "time_too_short");
                        if (interfaceC910970Zhk != null) {
                            interfaceC910970Zhk.LIZ(jSONObjectPutOpt);
                        }
                        Intrinsics.checkNotNull(jSONObjectPutOpt);
                        EnterPlusPurposePredictManager.LIZLLL(jSONObjectPutOpt);
                        EnterPlusPurposePredictManager.c = null;
                        return true;
                    }
                    EnterPlusPurposePredictManager.c = new WeakReference<>(interfaceC910970Zhk);
                    EnterPlusPurposePredictManager.d = System.currentTimeMillis();
                    TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.0ZiR
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Map<Class<? extends AbstractC911030Zhq>, CoreStrategy<? extends AbstractC911030Zhq, ? extends InferResponse>> map = AlgorithmServiceRegistry.LIZ;
                            String strValueOf = String.valueOf(System.currentTimeMillis());
                            JSONObject jSONObject = params;
                            EnterPlusPurposePredictManager enterPlusPurposePredictManager2 = EnterPlusPurposePredictManager.a;
                            AlgorithmServiceRegistry.LIZ(new AbstractC911030Zhq(strValueOf, jSONObject) { // from class: X.0ZiT
                                /* JADX WARN: Illegal instructions before constructor call */
                                {
                                    EnterPlusPurposePredictManager callback = EnterPlusPurposePredictManager.a;
                                    Intrinsics.checkNotNullParameter(strValueOf, "token");
                                    Intrinsics.checkNotNullParameter(jSONObject, "params");
                                    Intrinsics.checkNotNullParameter(callback, "callback");
                                    super(strValueOf, callback, "awe_enter_plus_purpose", jSONObject);
                                }
                            });
                        }
                    });
                    return true;
                }
                return false;
            default:
                return false;
        }
    }
}
