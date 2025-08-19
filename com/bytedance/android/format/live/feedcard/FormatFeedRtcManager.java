package com.bytedance.android.format.live.feedcard;

import X.AbstractC2237801CbX;
import X.C0P9E;
import X.C1E0A;
import X.C1E0F;
import X.C1E0L;
import X.C1E0X;
import X.C21287318Ce;
import X.C2237791CbW;
import X.C2271241DoN;
import X.C2278271Dzi;
import X.C2278311Dzm;
import X.C2278361Dzr;
import X.C928610aAC;
import X.InterfaceC1485280oe3;
import X.InterfaceC2278411Dzw;
import Y.AConsumerS136S0100000_49;
import android.content.Context;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.digitalman.api.IDigitalManBaseService;
import com.bytedance.android.format.live.feedcard.FormatFeedRtcManager;
import com.bytedance.android.format.live.message.LiveMsgType;
import com.bytedance.android.format.live.model.FormatLiveMonitorData;
import com.bytedance.android.format.live.room.task.PingFormatLiveTask;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.jsbridge.methods.draft.SerializeUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class FormatFeedRtcManager {
    public InterfaceC2278411Dzw LIZIZ;
    public boolean LIZJ;
    public FrameLayout LIZLLL;
    public FormatLiveRoom.RtcInfo LJ;
    public C2271241DoN LJFF;
    public String LJI;
    public String LJII;
    public Context LJIIIZ;
    public PingFormatLiveTask LJIIL;
    public Disposable LJIILIIL;
    public boolean LJIILJJIL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(19));
    public final ArrayList<C1E0L> LJIIIIZZ = new ArrayList<>();
    public String LJIIJ = "";
    public final C2237791CbW LJIIJJI = new C2237791CbW();
    public Map<String, String> LJIILL = new LinkedHashMap();
    public final C2278311Dzm LJIILLIIL = new C1E0F() { // from class: X.1Dzm
        @Override // X.C1E0F, X.C0P98
        public final void LIZ() {
            ALogger.i("FormatFeedRtcManager", "onFirstRemoteVideoFrameRendered");
            Iterator<C1E0L> it = this.LIZ.LJIIIIZZ.iterator();
            while (it.hasNext()) {
                it.next().LJI();
            }
        }

        @Override // X.C1E0F, X.C0P98
        public final void LJFF() {
            ALogger.i("FormatFeedRtcManager", "onStartSuccess");
            FormatUtil.LJIIZILJ("RTC进房成功");
            Iterator<C1E0L> it = this.LIZ.LJIIIIZZ.iterator();
            while (it.hasNext()) {
                it.next().LJFF();
            }
            FormatFeedRtcManager.LJI(this.LIZ, FormatLiveMonitorData.RTC_START, null, 0L, null, 14);
        }

        @Override // X.C1E0F, X.C0P98
        public final void LIZLLL(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onError ");
            sb.append(j);
            ALogger.i("FormatFeedRtcManager", StringBuilderCache.release(sb));
            FormatFeedRtcManager formatFeedRtcManager = this.LIZ;
            InterfaceC2278411Dzw interfaceC2278411Dzw = formatFeedRtcManager.LIZIZ;
            if (interfaceC2278411Dzw != null) {
                interfaceC2278411Dzw.LJIIJJI(formatFeedRtcManager.LJIIZILJ);
            }
            FormatFeedRtcManager formatFeedRtcManager2 = this.LIZ;
            C2271241DoN c2271241DoN = formatFeedRtcManager2.LJFF;
            if (c2271241DoN != null) {
                Observable observableLJFF = C2277901Dz7.LJFF(c2271241DoN);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                formatFeedRtcManager2.LJIILIIL = observableLJFF.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(formatFeedRtcManager2, 7), 6), new AConsumerS136S0100000_49((Function1) AFLambdaS408S0000000_49.get$arr$(5), 6));
            }
            Iterator<C1E0L> it = this.LIZ.LJIIIIZZ.iterator();
            while (it.hasNext()) {
                it.next().LJII();
            }
            FormatFeedRtcManager.LJI(this.LIZ, FormatLiveMonitorData.RTC_ERROR, null, j, "", 2);
        }

        @Override // X.C1E0F, X.C0P98
        public final void LIZIZ(String str) {
            String videoUid;
            String str2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUserLeaved ");
            sb.append(str);
            sb.append("  reason ");
            sb.append(0L);
            ALogger.i("FormatFeedRtcManager", StringBuilderCache.release(sb));
            FormatLiveRoom.RtcInfo rtcInfo = this.LIZ.LJ;
            String serverUid = null;
            if (rtcInfo != null) {
                videoUid = rtcInfo.getVideoUid();
            } else {
                videoUid = null;
            }
            if (Intrinsics.areEqual(str, videoUid)) {
                FormatUtil.LJIIZILJ("avatar 已离开");
                this.LIZ.LJFF("avatar leaved", false);
                str2 = UGCMonitor.TYPE_VIDEO;
            } else {
                str2 = "";
            }
            FormatLiveRoom.RtcInfo rtcInfo2 = this.LIZ.LJ;
            if (rtcInfo2 != null) {
                serverUid = rtcInfo2.getServerUid();
            }
            if (Intrinsics.areEqual(str, serverUid)) {
                FormatUtil.LJIIZILJ("Room服务已离开");
                FormatFeedRtcManager formatFeedRtcManager = this.LIZ;
                formatFeedRtcManager.getClass();
                ALogger.i("FormatFeedRtcManager", "cancelPingFeedFormat");
                formatFeedRtcManager.LJIIJJI.LIZ(PingFormatLiveTask.class, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cancel_ping", Boolean.TRUE)));
                str2 = "server";
            }
            Iterator<C1E0L> it = this.LIZ.LJIIIIZZ.iterator();
            while (it.hasNext()) {
                it.next().LJIIIIZZ(str, str2);
            }
        }

        @Override // X.C1E0F, X.C0P98
        public final void onUserJoined(String s) {
            String serverUid;
            String str;
            Intrinsics.checkNotNullParameter(s, "s");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUserJoined ");
            sb.append(s);
            ALogger.i("FormatFeedRtcManager", StringBuilderCache.release(sb));
            FormatLiveRoom.RtcInfo rtcInfo = this.LIZ.LJ;
            String videoUid = null;
            if (rtcInfo != null) {
                serverUid = rtcInfo.getServerUid();
            } else {
                serverUid = null;
            }
            if (Intrinsics.areEqual(s, serverUid)) {
                FormatUtil.LJIIZILJ("Room服务已进房");
                FormatFeedRtcManager formatFeedRtcManager = this.LIZ;
                formatFeedRtcManager.getClass();
                ALogger.i("FormatFeedRtcManager", "pingFeedFormat");
                formatFeedRtcManager.LJIIJJI.LIZ(PingFormatLiveTask.class, null);
                str = "server";
            } else {
                str = "";
            }
            FormatLiveRoom.RtcInfo rtcInfo2 = this.LIZ.LJ;
            if (rtcInfo2 != null) {
                videoUid = rtcInfo2.getVideoUid();
            }
            if (Intrinsics.areEqual(s, videoUid)) {
                this.LIZ.LIZJ = true;
                FormatUtil.LJIIZILJ("avatar 已进房");
                FormatFeedRtcManager formatFeedRtcManager2 = this.LIZ;
                formatFeedRtcManager2.LJ(true ^ formatFeedRtcManager2.LJIILJJIL);
                str = UGCMonitor.TYPE_VIDEO;
            }
            Iterator<C1E0L> it = this.LIZ.LJIIIIZZ.iterator();
            while (it.hasNext()) {
                it.next().onUserJoined(s);
            }
            FormatFeedRtcManager formatFeedRtcManager3 = this.LIZ;
            FormatLiveMonitorData formatLiveMonitorData = FormatLiveMonitorData.RTC_REMOTE_JOIN_SUCCESS;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("role", str);
            FormatFeedRtcManager.LJI(formatFeedRtcManager3, formatLiveMonitorData, linkedHashMap, 0L, null, 12);
        }
    };
    public final C2278271Dzi LJIIZILJ = new C0P9E() { // from class: X.1Dzi
        @Override // X.C0P9E
        public final void LIZ() {
        }

        @Override // X.C0P9E
        public final void LIZIZ(String msgContent) {
            Intrinsics.checkNotNullParameter(msgContent, "msgContent");
        }

        @Override // X.C0P9E
        public final void LIZLLL(String msgContent) {
            Intrinsics.checkNotNullParameter(msgContent, "msgContent");
        }

        @Override // X.C0P9E
        public final void LIZJ(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive room message: ");
            sb.append(str);
            ALogger.d("FormatFeedRtcManager", StringBuilderCache.release(sb));
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("messages");
            if (jSONArrayOptJSONArray != null) {
                FormatFeedRtcManager formatFeedRtcManager = this.LIZ;
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "this.getJSONObject(i)");
                    C2278441Dzz c2278441Dzz = (C2278441Dzz) GsonProtectorUtils.fromJson(new Gson(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), C2278441Dzz.class);
                    int iLIZLLL = c2278441Dzz.LIZLLL();
                    if (iLIZLLL == LiveMsgType.LiveMsgType_LiveMsgType_SliceSchedule.getType()) {
                        Intrinsics.checkNotNull(c2278441Dzz);
                        formatFeedRtcManager.getClass();
                        FormatLiveRoom.SliceItemInfo sliceItemInfo = (FormatLiveRoom.SliceItemInfo) GsonProtectorUtils.fromJson(new Gson(), c2278441Dzz.LIZIZ(), FormatLiveRoom.SliceItemInfo.class);
                        Iterator<C1E0L> it = formatFeedRtcManager.LJIIIIZZ.iterator();
                        while (it.hasNext()) {
                            C1E0L next = it.next();
                            Intrinsics.checkNotNull(sliceItemInfo);
                            next.LJIIIZ(sliceItemInfo);
                        }
                    } else if (iLIZLLL == LiveMsgType.LiveMsgType_LiveMsgType_OnlineUserStatus.getType()) {
                        C0LW7 c0lw7 = (C0LW7) GsonProtectorUtils.fromJson(new Gson(), c2278441Dzz.LIZIZ(), C0LW7.class);
                        if (c0lw7.LIZIZ() > 0) {
                            Iterator<C1E0L> it2 = formatFeedRtcManager.LJIIIIZZ.iterator();
                            while (it2.hasNext()) {
                                it2.next().LJIIJ(c0lw7.LIZIZ());
                            }
                        }
                    }
                }
            }
        }
    };

    public final String LIZIZ() {
        String roomId;
        StringBuilder sb = StringBuilderCache.get();
        FormatLiveRoom.RtcInfo rtcInfo = this.LJ;
        if (rtcInfo == null || (roomId = rtcInfo.getRoomId()) == null) {
            roomId = "";
        }
        sb.append(roomId);
        sb.append(System.currentTimeMillis());
        return StringBuilderCache.release(sb);
    }

    public final void LIZ() {
        this.LIZJ = false;
        LJFF("page destroy", false);
        ALogger.i("FormatFeedRtcManager", "cancelPingFeedFormat");
        this.LJIIJJI.LIZ(PingFormatLiveTask.class, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cancel_ping", Boolean.TRUE)));
        this.LJ = null;
        this.LJI = null;
        this.LJIILJJIL = false;
        InterfaceC2278411Dzw interfaceC2278411Dzw = this.LIZIZ;
        if (interfaceC2278411Dzw != null) {
            interfaceC2278411Dzw.LIZJ(this.LJIILLIIL);
        }
        InterfaceC2278411Dzw interfaceC2278411Dzw2 = this.LIZIZ;
        if (interfaceC2278411Dzw2 != null) {
            interfaceC2278411Dzw2.LJIIJJI(this.LJIIZILJ);
        }
        InterfaceC2278411Dzw interfaceC2278411Dzw3 = this.LIZIZ;
        if (interfaceC2278411Dzw3 != null) {
            interfaceC2278411Dzw3.LIZIZ();
        }
        PingFormatLiveTask pingFormatLiveTask = this.LJIIL;
        if (pingFormatLiveTask != null) {
            Disposable disposable = pingFormatLiveTask.LJI;
            if (disposable != null) {
                disposable.dispose();
            }
            ActivityStack.removeAppBackGroundListener(pingFormatLiveTask.LJIIJ);
        }
        Disposable disposable2 = this.LJIILIIL;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(boolean r7) {
        /*
            r6 = this;
            boolean r0 = r6.LIZJ
            if (r0 != 0) goto L5
            return
        L5:
            if (r7 == 0) goto L84
            java.lang.String r2 = "静音"
        L9:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "开始"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = "拉流"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = "FormatFeedRtcManager"
            com.bytedance.android.live.core.log.ALogger.i(r3, r0)
            r5 = 1
            r4 = 0
            if (r7 != 0) goto L82
            java.lang.Class<com.bytedance.android.livehostapi.platform.IHostAction> r0 = com.bytedance.android.livehostapi.platform.IHostAction.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livehostapi.platform.IHostAction r0 = (com.bytedance.android.livehostapi.platform.IHostAction) r0
            if (r0 == 0) goto L80
            boolean r0 = r0.getMuteStatus()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
        L39:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "douyinMuteState: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r3, r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L82
            r0 = 0
        L55:
            java.lang.String r1 = "startPlayLive"
            if (r0 == 0) goto L78
            X.1Dzw r0 = r6.LIZIZ
            if (r0 == 0) goto L60
            r0.LJIILJJIL(r1, r5)
        L60:
            X.1Dzw r0 = r6.LIZIZ
            if (r0 == 0) goto L67
            r0.LJIIIZ(r1, r4)
        L67:
            android.widget.FrameLayout r1 = r6.LIZLLL
            if (r1 == 0) goto L77
            java.lang.String r0 = "startRenderVideo"
            com.bytedance.android.live.core.log.ALogger.i(r3, r0)
            X.1Dzw r0 = r6.LIZIZ
            if (r0 == 0) goto L77
            r0.LIZLLL(r1)
        L77:
            return
        L78:
            X.1Dzw r0 = r6.LIZIZ
            if (r0 == 0) goto L60
            r0.LJIILJJIL(r1, r4)
            goto L60
        L80:
            r2 = 0
            goto L39
        L82:
            r0 = 1
            goto L55
        L84:
            java.lang.String r2 = ""
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.format.live.feedcard.FormatFeedRtcManager.LJ(boolean):void");
    }

    public final void LJFF(String str, boolean z) {
        InterfaceC2278411Dzw interfaceC2278411Dzw;
        if (!this.LIZJ) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopPlayLive, reason: ");
        sb.append(str);
        ALogger.i("FormatFeedRtcManager", StringBuilderCache.release(sb));
        InterfaceC2278411Dzw interfaceC2278411Dzw2 = this.LIZIZ;
        if (interfaceC2278411Dzw2 != null) {
            interfaceC2278411Dzw2.LJIILJJIL("stopPLayLive", true);
        }
        if (!z && (interfaceC2278411Dzw = this.LIZIZ) != null) {
            interfaceC2278411Dzw.LJIIIZ("stopPLayLive", true);
        }
        InterfaceC2278411Dzw interfaceC2278411Dzw3 = this.LIZIZ;
        if (interfaceC2278411Dzw3 != null) {
            interfaceC2278411Dzw3.LJIILIIL();
        }
    }

    public final void LIZJ(FrameLayout frameLayout, C1E0L callback, Map<String, String> commonParams, String roomType) {
        InterfaceC2278411Dzw interfaceC2278411DzwInitDigitalManRtcService;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        IDigitalManBaseService iDigitalManBaseService = (IDigitalManBaseService) this.LIZ.getValue();
        if (iDigitalManBaseService != null) {
            interfaceC2278411DzwInitDigitalManRtcService = iDigitalManBaseService.initDigitalManRtcService();
        } else {
            interfaceC2278411DzwInitDigitalManRtcService = null;
        }
        this.LIZIZ = interfaceC2278411DzwInitDigitalManRtcService;
        if (interfaceC2278411DzwInitDigitalManRtcService != null) {
            interfaceC2278411DzwInitDigitalManRtcService.LJIIL(this.LJIILLIIL);
        }
        this.LIZLLL = frameLayout;
        this.LJIIIIZZ.add(callback);
        this.LJII = roomType;
        this.LJIILL = commonParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(Context context, String str, FormatLiveRoom.RtcInfo rtcInfo, String str2, C2271241DoN c2271241DoN) throws JSONException {
        long jLongValue;
        String currentUserIdStr;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rtcInfo, "rtcInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start rtc engine, ");
        sb.append(this.LIZIZ);
        ALogger.i("FormatFeedRtcManager", StringBuilderCache.release(sb));
        this.LJ = rtcInfo;
        this.LJI = str;
        this.LJFF = c2271241DoN;
        this.LJIIIZ = context;
        this.LJIIJ = str2;
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        if (interfaceC1485280oe3User != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(currentUserIdStr)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("user_id", jLongValue);
        rtcInfo.setExtraInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        InterfaceC2278411Dzw interfaceC2278411Dzw = this.LIZIZ;
        String str3 = "";
        if (interfaceC2278411Dzw != null) {
            String json = SerializeUtilKt.toJson(rtcInfo);
            if (json == null) {
                json = "";
            }
            interfaceC2278411Dzw.LIZ(context, json, rtcInfo.getAppId(), rtcInfo.getClinetUid(), rtcInfo.getVideoUid(), rtcInfo.getServerUid());
        }
        Context context2 = this.LJIIIZ;
        if (context2 != null) {
            FormatLiveRoom.RtcInfo rtcInfo2 = this.LJ;
            String str4 = this.LJII;
            if (str4 != null) {
                str3 = str4;
            }
            PingFormatLiveTask pingFormatLiveTask = new PingFormatLiveTask(context2, rtcInfo2, this.LJI, str3, new C1E0X() { // from class: X.1Dzx
                @Override // X.C1E0X
                public final void LIZ(C1E0E c1e0e) {
                    String jSONString = FormatExtensionKtKt.toJSONString(new C2278621E0r());
                    C2278441Dzz c2278441Dzz = new C2278441Dzz(LiveMsgType.LiveMsgType_PingReq.getType(), jSONString, this.LIZ.LIZIZ(), null, System.currentTimeMillis());
                    InterfaceC2278411Dzw interfaceC2278411Dzw2 = this.LIZ.LIZIZ;
                    if (interfaceC2278411Dzw2 != null) {
                        interfaceC2278411Dzw2.sendMessage(FormatExtensionKtKt.toJSONString(c2278441Dzz), c1e0e);
                    }
                }
            });
            this.LJIIL = pingFormatLiveTask;
            C2237791CbW c2237791CbW = this.LJIIJJI;
            c2237791CbW.getClass();
            AbstractC2237801CbX abstractC2237801CbX = new AbstractC2237801CbX[]{pingFormatLiveTask}[0];
            c2237791CbW.LIZ.put(abstractC2237801CbX.getClass(), abstractC2237801CbX);
            abstractC2237801CbX.LIZ = c2237791CbW;
        }
        InterfaceC2278411Dzw interfaceC2278411Dzw2 = this.LIZIZ;
        if (interfaceC2278411Dzw2 != null) {
            interfaceC2278411Dzw2.LJIIIIZZ(this.LJIIZILJ);
        }
        String str5 = this.LJIIJ;
        InterfaceC2278411Dzw interfaceC2278411Dzw3 = this.LIZIZ;
        if (str5 != null && str5.length() != 0 && interfaceC2278411Dzw3 != null) {
            HashMap<String, C1E0A> map = C2278361Dzr.LIZ;
            C1E0A c1e0a = map.get(str5);
            if (c1e0a == null) {
                c1e0a = new C1E0A();
            }
            c1e0a.LIZIZ = interfaceC2278411Dzw3;
            map.put(str5, c1e0a);
        }
    }

    public static void LJI(FormatFeedRtcManager formatFeedRtcManager, FormatLiveMonitorData formatLiveMonitorData, Map map, long j, String str, int i) {
        String str2 = str;
        if ((i & 2) != 0) {
            map = null;
        }
        if ((i & 4) != 0) {
            j = 0;
        }
        String str3 = "";
        if ((i & 8) != 0) {
            str2 = "";
        }
        formatFeedRtcManager.getClass();
        if (C21287318Ce.LIZ.getValue().booleanValue()) {
            if (map == null) {
                try {
                    map = new HashMap();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.for.l.fee73.FormatFeedRtcManager", "tra1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return;
                }
            }
            map.putAll(formatFeedRtcManager.LJIILL);
            String str4 = formatFeedRtcManager.LJIILL.get("format_owner_id");
            if (str4 == null) {
                str4 = "";
            }
            String str5 = formatFeedRtcManager.LJIILL.get("room_id");
            if (str5 != null) {
                str3 = str5;
            }
            C928610aAC.LIZIZ(formatLiveMonitorData.getEventName(), (int) j, str2, new JSONObject(), new JSONObject(), FormatExtensionKtKt.toJSONObject(map), str3, str4);
            Result.m1866constructorimpl(Unit.INSTANCE);
        }
    }
}
