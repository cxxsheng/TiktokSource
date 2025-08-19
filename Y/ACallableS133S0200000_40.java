package Y;

import X.C0KUW;
import X.C0LTI;
import X.C1020950cZ8;
import X.C135E;
import X.C13S7;
import X.C19944512u0;
import X.C19948512ue;
import X.C19967512xi;
import X.C199948135b;
import X.C199950135d;
import X.C20030713Iw;
import X.C20033813Kb;
import X.C20049013Px;
import X.C20231413zB;
import X.C439140H3t;
import X.C851880XNf;
import X.InterfaceC1024010ce4;
import X.InterfaceC20031013Iz;
import X.InterfaceC851870XNe;
import android.content.Intent;
import android.os.RemoteException;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.pitaya.similar.SimilarAdFeedComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.components.video.playbox.VideoEventReporter;
import com.ss.android.ugc.aweme.feed.data.FeedDataHandleOptExp;
import com.ss.android.ugc.aweme.feed.data.FeedDataUploadPositiveByReplay;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.SimilarAdModel;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.miniapp_api.api.MicroAppApi;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppRecordUpdateResponse;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.activity.MiniAppMorePageActivity;
import com.ss.android.ugc.aweme.ml.impl.MLCommonServiceImpl;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.xiaoyi.CardLifecycleReceiver;
import com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl;
import com.ss.android.ugc.aweme.xiaoyi.FeatureType;
import com.ss.android.ugc.aweme.xiaoyi.report.DonationReportHelper;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.PreloaderURLItem;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ACallableS133S0200000_40 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            default:
                return null;
        }
    }

    public static final Object call$8(ACallableS133S0200000_40 aCallableS133S0200000_40) {
        ((C19967512xi) aCallableS133S0200000_40.l1).LJIIIIZZ((SmartOutputData) aCallableS133S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS133S0200000_40 aCallableS133S0200000_40) {
        ((C199950135d) aCallableS133S0200000_40.l1).LJIIIIZZ((SmartOutputData) aCallableS133S0200000_40.l0);
        ((C199950135d) aCallableS133S0200000_40.l1).LJIILJJIL();
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS133S0200000_40 aCallableS133S0200000_40) {
        ((C199948135b) aCallableS133S0200000_40.l1).LJIIIIZZ((SmartOutputData) aCallableS133S0200000_40.l0);
        ((C199948135b) aCallableS133S0200000_40.l1).LJIILJJIL();
        return Unit.INSTANCE;
    }

    public static final Object call$12(ACallableS133S0200000_40 aCallableS133S0200000_40) {
        SmartService.Callback callback = (SmartService.Callback) aCallableS133S0200000_40.l0;
        if (callback != null) {
            callback.onSmartResult((SmartOutputData) aCallableS133S0200000_40.l1);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$3(ACallableS133S0200000_40 aCallableS133S0200000_40) {
        ((MLCommonServiceImpl) aCallableS133S0200000_40.l0).LJIIIIZZ = false;
        C19944512u0.LIZ(2);
        ((MLCommonServiceImpl) aCallableS133S0200000_40.l0).onNotifyCommonEvent("play_prepare", (C19948512ue) aCallableS133S0200000_40.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS133S0200000_40 aCallableS133S0200000_40) {
        SmartService.Callback callback = (SmartService.Callback) aCallableS133S0200000_40.l0;
        if (callback != null) {
            callback.onSmartResult((SmartOutputData) aCallableS133S0200000_40.l1);
            return Unit.INSTANCE;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$0(ACallableS133S0200000_40 aCallableS133S0200000_40) {
        List<Pair<String, String>> preloadInfo = ((SimilarAdModel) aCallableS133S0200000_40.l0).getPreloadInfo(((Number) ((SimilarAdFeedComponent) aCallableS133S0200000_40.l1).E.getValue()).intValue());
        if (preloadInfo != null) {
            SimilarAdFeedComponent similarAdFeedComponent = (SimilarAdFeedComponent) aCallableS133S0200000_40.l1;
            Iterator<T> it = preloadInfo.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                PreloaderURLItem preloaderURLItem = new PreloaderURLItem((String) pair.getFirst(), (String) null, ((Number) similarAdFeedComponent.F.getValue()).longValue(), new String[]{pair.getSecond()});
                preloaderURLItem.setPriorityLevel(0);
                similarAdFeedComponent.L.add(pair.getFirst());
                preloaderURLItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: X.13Hi
                    @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
                    public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                    }
                });
                TTVideoEngine.addTask(preloaderURLItem);
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$5(ACallableS133S0200000_40 aCallableS133S0200000_40) throws ExecutionException {
        MiniAppRecordUpdateResponse miniAppRecordUpdateResponseUpdateMiniAppCollectRecord = MicroAppApi.updateMiniAppCollectRecord(((LandingPageMiniAppInfo) aCallableS133S0200000_40.l0).getAppId(), 1);
        if (miniAppRecordUpdateResponseUpdateMiniAppCollectRecord != null) {
            LandingPageMiniAppInfo landingPageMiniAppInfo = (LandingPageMiniAppInfo) aCallableS133S0200000_40.l0;
            if (miniAppRecordUpdateResponseUpdateMiniAppCollectRecord.status_code == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add to collect success, appId = ");
                sb.append(landingPageMiniAppInfo.getAppId());
                BdpLogger.i("MiniAppMorePageActivity", StringBuilderCache.release(sb));
            }
        }
        C20231413zB.LJIL(((MiniAppMorePageActivity) aCallableS133S0200000_40.l1).H, (LandingPageMiniAppInfo) aCallableS133S0200000_40.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS133S0200000_40 aCallableS133S0200000_40) throws ExecutionException {
        MiniAppRecordUpdateResponse miniAppRecordUpdateResponseUpdateMiniAppCollectRecord = MicroAppApi.updateMiniAppCollectRecord(((LandingPageMiniAppInfo) aCallableS133S0200000_40.l0).getAppId(), 2);
        if (miniAppRecordUpdateResponseUpdateMiniAppCollectRecord != null) {
            LandingPageMiniAppInfo landingPageMiniAppInfo = (LandingPageMiniAppInfo) aCallableS133S0200000_40.l0;
            if (miniAppRecordUpdateResponseUpdateMiniAppCollectRecord.status_code == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove from collect success, appId = ");
                sb.append(landingPageMiniAppInfo.getAppId());
                BdpLogger.i("MiniAppMorePageActivity", StringBuilderCache.release(sb));
            }
        }
        MiniAppMorePageActivity miniAppMorePageActivity = (MiniAppMorePageActivity) aCallableS133S0200000_40.l1;
        C20231413zB.LJIJJLI(miniAppMorePageActivity.H, (LandingPageMiniAppInfo) aCallableS133S0200000_40.l0, miniAppMorePageActivity.G);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS133S0200000_40 r5) {
        /*
            com.ss.android.ugc.aweme.commercialize.service.CommerceFeedRankDelegateWrapper r0 = com.ss.android.ugc.aweme.commercialize.service.CommerceFeedRankDelegateWrapper.LIZ
            java.lang.Object r4 = r5.l0
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r2 = r5.l1
            java.lang.Integer r2 = (java.lang.Integer) r2
            r0.getClass()
            java.util.List r0 = com.ss.android.ugc.aweme.commercialize.service.CommerceFeedRankDelegateWrapper.LIZIZ()
            java.util.Iterator r1 = r0.iterator()
        L15:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L25
            java.lang.Object r0 = r1.next()
            X.0i4J r0 = (X.InterfaceC1232480i4J) r0
            r0.LIZ(r2, r4)
            goto L15
        L25:
            com.ss.android.ugc.aweme.commercialize.pitaya.candidate.CandidateAwemeManagerV2 r1 = com.ss.android.ugc.aweme.commercialize.pitaya.candidate.CandidateAwemeManagerV2.LIZ
            boolean r0 = com.ss.android.ugc.aweme.commercialize.pitaya.candidate.CandidateAwemeManagerV2.LIZJ()
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.commercialize.pitaya.candidate.CandidateResourceFrom r0 = com.ss.android.ugc.aweme.commercialize.pitaya.candidate.CandidateResourceFrom.NORMAL_REQUEST
            java.lang.String r3 = r0.getSRC()
            java.lang.String r0 = "candidateSrc"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = r1.LIZLLL()
            if (r0 == 0) goto Lc3
            if (r4 == 0) goto Lc3
            java.util.Iterator r2 = r4.iterator()
        L44:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lc3
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            com.ss.android.ugc.aweme.commercialize.pitaya.candidate.CandidateAwemeManagerV2 r1 = com.ss.android.ugc.aweme.commercialize.pitaya.candidate.CandidateAwemeManagerV2.LIZ
            java.util.List r0 = r0.getAdCandidatesList()
            r1.LJI(r3, r0)
            goto L44
        L5a:
            com.ss.android.ugc.aweme.commercialize.pitaya.service.CandidateAwemeManager r0 = com.ss.android.ugc.aweme.commercialize.pitaya.service.CandidateAwemeManager.LIZ
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto Lc3
            if (r4 == 0) goto Lc3
            java.util.Iterator r5 = r4.iterator()
        L68:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lc3
            java.lang.Object r4 = r5.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = (com.ss.android.ugc.aweme.feed.model.Aweme) r4
            java.lang.String r3 = r4.getAid()
            if (r3 != 0) goto L7c
            java.lang.String r3 = ""
        L7c:
            int r0 = r3.length()
            if (r0 != 0) goto L87
            java.lang.String r0 = "slotId is empty"
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
        L87:
            r4.setSlotId(r3)
            java.util.List r0 = r4.getAdCandidatesList()
            if (r0 == 0) goto Lb3
            java.util.List r2 = kotlin.collections.CollectionsKt.filterNotNull(r0)
            if (r2 == 0) goto Lb3
            java.util.Iterator r1 = r2.iterator()
        L9a:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Laa
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            r0.setSlotId(r3)
            goto L9a
        Laa:
            java.util.List r2 = (java.util.List) r2
            java.util.List r2 = kotlin.collections.CollectionsKt.toMutableList(r2)
            if (r2 == 0) goto Lb3
            goto Lb8
        Lb3:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        Lb8:
            com.ss.android.ugc.aweme.commercialize.pitaya.service.CandidateAwemeManager$candidateInfoMap$1 r1 = com.ss.android.ugc.aweme.commercialize.pitaya.service.CandidateAwemeManager.LIZJ
            X.13Fb r0 = new X.13Fb
            r0.<init>(r4, r4, r2)
            r1.put(r3, r0)
            goto L68
        Lc3:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS133S0200000_40.call$1(Y.ACallableS133S0200000_40):java.lang.Object");
    }

    public static final Object call$7(ACallableS133S0200000_40 aCallableS133S0200000_40) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it = ((ArrayList) aCallableS133S0200000_40.l0).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            String aid = aweme.getAid();
            String str = "";
            if (aid == null) {
                aid = "";
            }
            if (!linkedHashSet.add(aid)) {
                String aid2 = aweme.getAid();
                if (aid2 == null) {
                    aid2 = "";
                }
                linkedHashSet2.add(aid2);
            }
            String aid3 = aweme.getAid();
            if (aid3 != null) {
                str = aid3;
            }
            linkedHashSet.add(str);
        }
        if (!linkedHashSet2.isEmpty()) {
            C20033813Kb c20033813Kb = (C20033813Kb) aCallableS133S0200000_40.l1;
            c20033813Kb.LJIIIZ(c20033813Kb.LIZIZ, "dup", CollectionsKt___CollectionsKt.joinToString$default(linkedHashSet2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            Map<String, InterfaceC1024010ce4> map = C1020950cZ8.LIZ;
            if (FeedDataHandleOptExp.LIZ() && ((Boolean) FeedDataUploadPositiveByReplay.LIZ.getValue()).booleanValue()) {
                C851880XNf.LIZJ.LIZIZ(new C0KUW() { // from class: X.13Kd
                    @Override // X.C0KUW
                    public final String getTypeName() {
                        return "feed_data_upload_type";
                    }
                }, new InterfaceC851870XNe() { // from class: X.13Kc
                    @Override // X.InterfaceC851870XNe
                    public final int LIZ() {
                        return 1;
                    }

                    @Override // X.InterfaceC851870XNe
                    public final int LIZIZ() {
                        return 1;
                    }

                    @Override // X.InterfaceC851870XNe
                    public final int getPriority() {
                        return 1;
                    }

                    @Override // X.InterfaceC851870XNe
                    public final String getTag() {
                        return "feed_data_upload_trigger";
                    }
                }, SetsKt__SetsKt.mutableSetOf("feed_data_stream"), GeckoXAdapter.INVALID_BUCKET_ID);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS133S0200000_40 aCallableS133S0200000_40) {
        Integer numValueOf;
        Integer numValueOf2;
        Object obj;
        String aid;
        String videoId;
        String strValueOf;
        VideoUrlModel playAddr;
        VideoUrlModel playAddr2;
        VideoUrlModel playAddr3;
        PlayerConfig.Type playerType;
        Video video;
        Video video2;
        Video video3;
        Video video4;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MediaError mediaError = (MediaError) aCallableS133S0200000_40.l0;
        VideoEventReporter videoEventReporter = (VideoEventReporter) aCallableS133S0200000_40.l1;
        String str = null;
        if (mediaError != null) {
            numValueOf = Integer.valueOf(mediaError.errorCode);
        } else {
            numValueOf = null;
        }
        linkedHashMap.put("error_code", String.valueOf(numValueOf));
        if (mediaError != null) {
            numValueOf2 = Integer.valueOf(mediaError.errorExtra);
        } else {
            numValueOf2 = null;
        }
        linkedHashMap.put("error_internal_code", String.valueOf(numValueOf2));
        if (mediaError != null) {
            obj = mediaError.extraInfo;
        } else {
            obj = null;
        }
        linkedHashMap.put("error_info", String.valueOf(obj));
        Aweme aweme = videoEventReporter.b;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        linkedHashMap.put("group_id", String.valueOf(aid));
        Aweme aweme2 = videoEventReporter.b;
        if (aweme2 != null && (video4 = aweme2.getVideo()) != null) {
            videoId = video4.getVideoId();
        } else {
            videoId = null;
        }
        linkedHashMap.put("video_id", String.valueOf(videoId));
        String str2 = "0";
        if (mediaError == null) {
            strValueOf = "0";
        } else {
            strValueOf = String.valueOf(mediaError.codecType);
        }
        linkedHashMap.put("is_h265", strValueOf);
        if (mediaError != null && mediaError.isDash) {
            str2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_dash", str2);
        linkedHashMap.put("internet_speed", String.valueOf(C20049013Px.LIZLLL()));
        Aweme aweme3 = videoEventReporter.b;
        if (aweme3 != null && (video3 = aweme3.getVideo()) != null) {
            playAddr = video3.getPlayAddr();
        } else {
            playAddr = null;
        }
        linkedHashMap.put("cache_size", String.valueOf(C13S7.LIZLLL(playAddr)));
        Aweme aweme4 = videoEventReporter.b;
        if (aweme4 != null && (video2 = aweme4.getVideo()) != null) {
            playAddr2 = video2.getPlayAddr();
        } else {
            playAddr2 = null;
        }
        linkedHashMap.put("video_size", String.valueOf(C13S7.LJII(playAddr2)));
        Aweme aweme5 = videoEventReporter.b;
        if (aweme5 != null && (video = aweme5.getVideo()) != null) {
            playAddr3 = video.getPlayAddr();
        } else {
            playAddr3 = null;
        }
        linkedHashMap.put("play_url", String.valueOf(playAddr3));
        IPlayerManager iPlayerManager = videoEventReporter.d;
        if (iPlayerManager != null) {
            playerType = iPlayerManager.getPlayerType();
        } else {
            playerType = null;
        }
        linkedHashMap.put("player_type", String.valueOf(playerType));
        linkedHashMap.put("play_sess", String.valueOf(videoEventReporter.LJ()));
        Aweme aweme6 = videoEventReporter.b;
        if (aweme6 != null) {
            str = aweme6.respFrom;
        }
        linkedHashMap.put("resp_from", String.valueOf(str));
        ConcurrentHashMap<String, Object> concurrentHashMap = videoEventReporter.e;
        Intrinsics.checkNotNull(concurrentHashMap);
        linkedHashMap.putAll(concurrentHashMap);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_play_failed", new JSONObject(MapsKt__MapsKt.toMap(linkedHashMap)), "com.ss.android.ugc.aweme.components.video.playbox.VideoEventReporter", "com.ss.android.ugc.aweme.components.video.playbox.VideoEventReporter$onPlayFailed$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS133S0200000_40 aCallableS133S0200000_40) throws JSONException {
        String stringExtra;
        JSONArray jSONArrayLIZJ;
        String string;
        C0LTI next;
        JSONArray jSONArrayLIZ;
        String string2;
        String stringExtra2 = ((Intent) aCallableS133S0200000_40.l0).getStringExtra("action");
        if (stringExtra2 != null && (stringExtra = ((Intent) aCallableS133S0200000_40.l0).getStringExtra("featureType")) != null) {
            FeatureType.Companion.getClass();
            FeatureType[] featureTypeArrValues = FeatureType.values();
            int length = featureTypeArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                FeatureType featureType = featureTypeArrValues[i];
                if (Intrinsics.areEqual(featureType.getTypeKey(), stringExtra)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CardLifecycleReceiver receive action:");
                    sb.append(stringExtra2);
                    DonationReportHelper.LJFF(StringBuilderCache.release(sb));
                    try {
                        int iHashCode = stringExtra2.hashCode();
                        if (iHashCode != -1533489387) {
                            if (iHashCode != -1533287124) {
                                if (iHashCode == -250842312 && stringExtra2.equals("onCardUpdate")) {
                                    ((CardLifecycleReceiver) aCallableS133S0200000_40.l1).getClass();
                                    if (!CardLifecycleReceiver.LIZIZ(stringExtra2)) {
                                        ((CardLifecycleReceiver) aCallableS133S0200000_40.l1).LIZ.getClass();
                                        Iterator<C0LTI> it = DonationCenterImpl.e.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                next = it.next();
                                                if (next.LIZLLL() == featureType) {
                                                    break;
                                                }
                                            } else {
                                                next = null;
                                                break;
                                            }
                                        }
                                        C0LTI c0lti = next;
                                        if (c0lti != null && (jSONArrayLIZ = c0lti.LIZ()) != null && (string2 = jSONArrayLIZ.toString()) != null && string2.length() > 0) {
                                            InterfaceC20031013Iz interfaceC20031013Iz = CardLifecycleReceiver.LIZIZ;
                                            if (interfaceC20031013Iz != null) {
                                                interfaceC20031013Iz.LLIIJI(string2);
                                            }
                                            if (C135E.LIZ()) {
                                                CardLifecycleReceiver cardLifecycleReceiver = (CardLifecycleReceiver) aCallableS133S0200000_40.l1;
                                                String strValueOf = String.valueOf(featureType.getOrder());
                                                cardLifecycleReceiver.getClass();
                                                CardLifecycleReceiver.LIZJ(strValueOf, string2);
                                            }
                                        }
                                    }
                                }
                            } else if (stringExtra2.equals("onCardShow")) {
                                ((CardLifecycleReceiver) aCallableS133S0200000_40.l1).getClass();
                                if (!CardLifecycleReceiver.LIZIZ(stringExtra2)) {
                                    String stringExtra3 = ((Intent) aCallableS133S0200000_40.l0).getStringExtra("contributionId");
                                    String str = GeckoXAdapter.INVALID_BUCKET_ID;
                                    if (stringExtra3 == null) {
                                        stringExtra3 = GeckoXAdapter.INVALID_BUCKET_ID;
                                    }
                                    String stringExtra4 = ((Intent) aCallableS133S0200000_40.l0).getStringExtra("videoId");
                                    if (stringExtra4 == null) {
                                        stringExtra4 = GeckoXAdapter.INVALID_BUCKET_ID;
                                    }
                                    String stringExtra5 = ((Intent) aCallableS133S0200000_40.l0).getStringExtra("authorId");
                                    if (stringExtra5 != null) {
                                        str = stringExtra5;
                                    }
                                    String stringExtra6 = ((Intent) aCallableS133S0200000_40.l0).getStringExtra("donation_timing");
                                    if (stringExtra6 == null) {
                                        stringExtra6 = "";
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("CardLifecycleReceiver sendNewData, donationID:");
                                    sb2.append(stringExtra3);
                                    sb2.append("  videoId:");
                                    sb2.append(stringExtra4);
                                    sb2.append("   authorId:");
                                    sb2.append(str);
                                    sb2.append("   donationTiming:");
                                    sb2.append(stringExtra6);
                                    DonationReportHelper.LJFF(StringBuilderCache.release(sb2));
                                    ((CardLifecycleReceiver) aCallableS133S0200000_40.l1).LIZ.LIZLLL(new C20030713Iw(featureType, stringExtra3, stringExtra4, str, stringExtra6));
                                }
                            }
                        } else if (stringExtra2.equals("onCardLoad")) {
                            ((CardLifecycleReceiver) aCallableS133S0200000_40.l1).getClass();
                            if (!CardLifecycleReceiver.LIZIZ(stringExtra2) && (jSONArrayLIZJ = ((CardLifecycleReceiver) aCallableS133S0200000_40.l1).LIZ.LIZJ(featureType)) != null && (string = jSONArrayLIZJ.toString()) != null && string.length() > 0) {
                                InterfaceC20031013Iz interfaceC20031013Iz2 = CardLifecycleReceiver.LIZIZ;
                                if (interfaceC20031013Iz2 != null) {
                                    interfaceC20031013Iz2.LLIIIJ(string);
                                }
                                if (C135E.LIZ()) {
                                    CardLifecycleReceiver cardLifecycleReceiver2 = (CardLifecycleReceiver) aCallableS133S0200000_40.l1;
                                    String strValueOf2 = String.valueOf(featureType.getOrder());
                                    cardLifecycleReceiver2.getClass();
                                    CardLifecycleReceiver.LIZJ(strValueOf2, string);
                                }
                            }
                        }
                    } catch (RemoteException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xia.CardLifecycleReceiver$sendNewData$1", "cal", "android/os/RemoteException", ProfileManager.VERSION);
                        C439140H3t.LIZ(new ALambdaS841S0100000_10(e, 131));
                    }
                } else {
                    i++;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS133S0200000_40(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
