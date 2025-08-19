package com.bytedance.android.dynamic.utils;

import X.C1483850obk;
import X.C1483860obl;
import X.C1873907Fm;
import X.C1EMS;
import X.C1HO4;
import X.C20675715oe;
import X.C274780Aj3;
import X.C940080aSh;
import X.C941030aUE;
import X.C944180aZJ;
import X.C946840adb;
import X.C950400ajL;
import X.InterfaceC1093570eSG;
import X.InterfaceC1407340mcL;
import X.InterfaceC940090aSi;
import X.InterfaceC940100aSj;
import X.InterfaceC944200aZL;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.dynamic.utils.LiveBusinessService;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.jsbridge.base.ShareLiveResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.screenrotation.api.IMiddlewareScreenRotateService;
import com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.room.share.jsbridge.UseReturnDataCallbackHandler;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.LiveAnnouncementShareConfig;
import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareScene;
import com.bytedance.android.livehostapi.business.depend.share.ShareSubScene;
import com.bytedance.android.livesdk.chatroom.model.ShareReportResult;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.bridge.common.Json;
import com.google.gson.JsonParseException;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS33S1400000_49;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class LiveBusinessService implements InterfaceC1407340mcL {
    public static boolean b;
    public static final LiveBusinessService a = new LiveBusinessService();
    public static final LinkedList<Pair<C950400ajL, Context>> c = new LinkedList<>();
    public static final String d = "announcement_id";

    @Override // X.InterfaceC1407340mcL
    public final void LE(Boolean bool) {
        b = false;
        IMiddlewareLiveService iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class);
        if (iMiddlewareLiveService != null) {
            iMiddlewareLiveService.unRegisterUgDialog(this);
        }
        if (c.isEmpty() || bool == null || !bool.booleanValue()) {
            return;
        }
        while (true) {
            LinkedList<Pair<C950400ajL, Context>> linkedList = c;
            if (!linkedList.isEmpty()) {
                final Pair<C950400ajL, Context> pairPop = linkedList.pop();
                ThreadUtils.LIZ().postDelayed(new Runnable() { // from class: X.0aiu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LiveBusinessService.LIZIZ(pairPop.getFirst(), pairPop.getSecond());
                    }
                }, 1000L);
            } else {
                return;
            }
        }
    }

    public static void LIZIZ(C950400ajL c950400ajL, Context context) {
        long jLongValue;
        ILiveService iLiveService;
        Long l = c950400ajL.LIZLLL;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        String str = c950400ajL.LIZ;
        if (str != null && (iLiveService = (ILiveService) ServiceManager.getService(ILiveService.class)) != null) {
            iLiveService.notificationSettingModify(context, str, C944180aZJ.LIZ(jLongValue), "others_homepage", new InterfaceC944200aZL() { // from class: X.0ait
                @Override // X.InterfaceC944200aZL
                public final void onFailure() {
                }

                @Override // X.InterfaceC944200aZL
                public final void onSuccess(String anchorId, long j) {
                    Intrinsics.checkNotNullParameter(anchorId, "anchorId");
                    try {
                        LiveBusinessService.LJFF("H5_setLiveNotificationStatus", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", Long.valueOf(j))));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.dy.ut.LiveBusinessService$handleSubscribeClick$1$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }, !C946840adb.LIZ());
        }
    }

    public static void LJFF(String str, Map map) {
        DefaultXReadableMapImpl defaultXReadableMapImpl;
        if (map != null) {
            defaultXReadableMapImpl = new DefaultXReadableMapImpl(Json.LIZ.LIZ(MapsKt__MapsKt.toMap(map)));
        } else {
            defaultXReadableMapImpl = null;
        }
        Event event = new Event(str, System.currentTimeMillis(), defaultXReadableMapImpl);
        event.setBroadcast(false);
        EventCenter.enqueueEvent(event);
    }

    public static void LJII(String str, boolean z) {
        LJFF("H5_openTimeSchedule", MapsKt__MapsKt.mapOf(TuplesKt.to("timeText", str), TuplesKt.to("masterSwitch", Integer.valueOf(z ? 1 : 0))));
    }

    public final void LIZJ(String str, String str2) {
        MiddlewareLiveLogger.inst().sendLog("live_start_notice", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("event_author_name", str2), TuplesKt.to("event_author_id", str), TuplesKt.to("enter_from_merge", "others_homepage")), new Object[0]);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:9|(1:11)(5:14|(1:16)|19|20|(1:22))|12|29|13|20|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00b3, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00b4, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.a.dy.ut.LiveBusinessService", "ti", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ(java.lang.String r13, java.util.List r14) {
        /*
            r12 = this;
            java.util.Calendar r8 = java.util.Calendar.getInstance()
            java.lang.String r0 = "getInstance(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            java.lang.Object r7 = r8.clone()
            java.lang.String r6 = "null cannot be cast to non-null type java.util.Calendar"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r6)
            java.util.Calendar r7 = (java.util.Calendar) r7
            if (r14 == 0) goto Le3
            java.util.Iterator r11 = r14.iterator()
            r9 = 2147483647(0x7fffffff, float:NaN)
        L1d:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto Le3
            java.lang.Object r0 = r11.next()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 7
            int r0 = r8.get(r0)
            int r1 = r1 - r0
            int r5 = r1 + 1
            if (r5 != 0) goto Lcd
            int r1 = r13.length()
            r0 = 3
            r2 = 4
            if (r1 != r0) goto Lab
            java.lang.String r0 = "0"
            java.lang.String r10 = r0.concat(r13)
        L45:
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat
            java.lang.String r0 = "yyyy-MM-dd"
            r1.<init>(r0)
            java.util.Date r0 = new java.util.Date
            r0.<init>()
            java.lang.String r4 = r1.format(r0)
            r0 = 0
            r1 = 2
            java.lang.String r3 = r10.substring(r0, r1)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.lang.String r2 = r10.substring(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r4)
            r0 = 32
            r1.append(r0)
            r1.append(r3)
            r0 = 58
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ":00"
            r1.append(r0)
            java.lang.String r2 = r1.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "fullTime："
            r1.<init>(r0)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.io.PrintStream r0 = java.lang.System.out
            r0.println(r1)
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat     // Catch: java.lang.Exception -> Lb3
            java.lang.String r0 = "yyyy-MM-dd HH:mm:ss"
            r1.<init>(r0)     // Catch: java.lang.Exception -> Lb3
            java.util.Date r0 = r1.parse(r2)     // Catch: java.lang.Exception -> Lb3
            long r3 = r0.getTime()     // Catch: java.lang.Exception -> Lb3
            goto Lc4
        Lab:
            int r0 = r13.length()
            if (r0 != r2) goto Lc2
            r10 = r13
            goto L45
        Lb3:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.dy.ut.LiveBusinessService"
            java.lang.String r0 = "ti"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        Lc2:
            r3 = 0
        Lc4:
            long r1 = java.lang.System.currentTimeMillis()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto Lcd
            r5 = 7
        Lcd:
            if (r5 >= 0) goto Ld1
            int r5 = r5 + 7
        Ld1:
            if (r5 >= r9) goto L1d
            java.lang.Object r7 = r8.clone()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r6)
            java.util.Calendar r7 = (java.util.Calendar) r7
            r0 = 5
            r7.add(r0, r5)
            r9 = r5
            goto L1d
        Le3:
            java.util.Date r2 = r7.getTime()
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat
            java.lang.String r0 = "yyyyMMdd"
            r1.<init>(r0)
            java.lang.String r1 = r1.format(r2)
            java.lang.String r0 = "format(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.dynamic.utils.LiveBusinessService.LIZ(java.lang.String, java.util.List):java.lang.String");
    }

    public static void LJIIIIZZ(final LiveWebShareParams liveWebShareParams, Context context, Function1 onSuccess) {
        Map<String, String> mapJsonObjectToMap;
        boolean z;
        String string;
        boolean z2;
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String string2;
        String string3;
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (liveWebShareParams == null) {
            return;
        }
        final HashMap<String, String> trackParams = liveWebShareParams.getTrackParams();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(onSuccess, (Function1<? super ShareLiveResultModel, Unit>) 5));
        liveWebShareParams.isPreLive();
        liveWebShareParams.LJJJLL();
        Activity activity = (Activity) context;
        liveWebShareParams.LJJJJJL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), R.id.content);
        C20675715oe c20675715oeBuilder = ShareParams.builder();
        Intrinsics.checkNotNullExpressionValue(c20675715oeBuilder, "builder(...)");
        String strLJJIZ = liveWebShareParams.LJJIZ();
        if (strLJJIZ != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(strLJJIZ)) {
            mapJsonObjectToMap = JsonUtil.jsonObjectToMap(new JSONObject(strLJJIZ));
        } else {
            mapJsonObjectToMap = null;
        }
        boolean z3 = false;
        if (liveWebShareParams.isPreLive()) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z) {
            HashMap<String, Object> shareExtraParams = liveWebShareParams.getShareExtraParams();
            if (shareExtraParams != null && (obj2 = shareExtraParams.get("announcement")) != null) {
                string2 = obj2.toString();
            } else {
                string2 = null;
            }
            HashMap<String, Object> shareExtraParams2 = liveWebShareParams.getShareExtraParams();
            if (shareExtraParams2 == null || (obj = shareExtraParams2.get("im_info")) == null || (string3 = obj.toString()) == null) {
                string3 = "";
            }
            ALogger.d("announce_im_info", string3);
            if (string2 != null && (!StringsKt__StringsKt.isBlank(string2))) {
                try {
                    LiveAnnouncementShareConfig liveAnnouncementShareConfig = (LiveAnnouncementShareConfig) JsonUtil.parseObject(string2, LiveAnnouncementShareConfig.class);
                    if (liveAnnouncementShareConfig != null) {
                        ImageModel imageModel = new ImageModel("", CollectionsKt__CollectionsJVMKt.listOf(liveAnnouncementShareConfig.getAvatarUrl()));
                        User user = new User();
                        user.setIdStr(liveAnnouncementShareConfig.LIZ());
                        user.setIdString(String.valueOf(liveAnnouncementShareConfig.LIZIZ()));
                        user.setAvatarThumb((IImageModel) imageModel);
                        user.setAvatarMedium(imageModel);
                        user.setAvatarLarge(imageModel);
                        c20675715oeBuilder = ShareParams.buildUponUser(user);
                        c20675715oeBuilder.LJJIJLIJ = ShareSubScene.LiveAnnouncement;
                        HashMap<String, String> map = new HashMap<>();
                        map.put("announcement", string2);
                        map.put("bitmap_compress_format", String.valueOf(Bitmap.CompressFormat.PNG.ordinal()));
                        if (!StringsKt__StringsKt.isBlank(string3)) {
                            map.put("im_info", string3);
                        }
                        c20675715oeBuilder.LJJJ = map;
                        c20675715oeBuilder.LJJJI = trackParams;
                        c20675715oeBuilder.LJJIJL = ShareScene.PRE_LIVE;
                        c20675715oeBuilder.LIZIZ = 0L;
                    }
                } catch (JsonParseException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.dy.ut.LiveBusinessService", "gen1pre1livshbui", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                }
            }
        } else if (!liveWebShareParams.LJJJJI()) {
            Uri.Builder builderBuildUpon = Uri.parse(String.valueOf(liveWebShareParams.LJJIL())).buildUpon();
            String strLJJIL = liveWebShareParams.LJJIL();
            if (builderBuildUpon != null) {
                IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                    currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
                } else {
                    currentUserIdStr = null;
                }
                builderBuildUpon.appendQueryParameter("share_ht_uid", currentUserIdStr);
            }
            if (strLJJIL != null && mapJsonObjectToMap != null) {
                for (Map.Entry<String, String> entry : mapJsonObjectToMap.entrySet()) {
                    if (builderBuildUpon != null) {
                        builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
                    }
                }
            }
            c20675715oeBuilder = ShareParams.builder();
            c20675715oeBuilder.LJIILL = String.valueOf(liveWebShareParams.LJJIJIIJIL());
            c20675715oeBuilder.LJIIZILJ = String.valueOf(liveWebShareParams.LJFF());
            c20675715oeBuilder.LJIJ = String.valueOf(liveWebShareParams.LJIILJJIL());
            if (builderBuildUpon != null) {
                string = builderBuildUpon.toString();
            } else {
                string = null;
            }
            c20675715oeBuilder.LJIILJJIL = string;
            if (liveWebShareParams.LJJJJ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            c20675715oeBuilder.LLFZ = z2;
            if (liveWebShareParams.LJIIIZ()) {
                z3 = true;
            }
            c20675715oeBuilder.LJJJJZI = z3;
            str = "URL";
        }
        final UseReturnDataCallbackHandler useReturnDataCallbackHandler = (UseReturnDataCallbackHandler) lazy.getValue();
        if (liveWebShareParams.isPreLive()) {
            boolean zLJIL = liveWebShareParams.LJIL();
            c20675715oeBuilder.LJJIJIL = true;
            c20675715oeBuilder.LJJJJZ = new InterfaceC1093570eSG() { // from class: X.0oc9
                @Override // X.InterfaceC1093570eSG
                public final void f() {
                }

                @Override // X.InterfaceC1093570eSG
                public final void k() {
                    useReturnDataCallbackHandler.LJFF();
                }
            };
            ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class);
            C1873907Fm c1873907Fm = new C1873907Fm(null);
            c1873907Fm.LIZLLL = c20675715oeBuilder.LIZ();
            if (!(context instanceof Activity)) {
                activity = null;
            }
            c1873907Fm.LIZIZ = activity;
            c1873907Fm.LJIIJJI = zLJIL;
            final C20675715oe c20675715oe = c20675715oeBuilder;
            final String str2 = str;
            iLiveShareService.share(c1873907Fm.LIZ(), "ShareLiveMethod", LiveShareType.SHARE_DIALOG, new C1483850obk(liveWebShareParams, c20675715oe, trackParams, str2) { // from class: X.0oc2
                @Override // X.C1483850obk, X.C14NT
                public final void LIZ(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    this.LIZ.LIZ(throwable);
                    ALogger.e("ShareLiveMethod", throwable);
                }

                @Override // X.C1483850obk
                public final void LIZLLL(String channel) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    this.LIZ.LIZLLL(channel);
                }

                @Override // X.C1483850obk, X.C14NT
                public final void onSuccess(String platform, String shareType) {
                    Intrinsics.checkNotNullParameter(platform, "platform");
                    Intrinsics.checkNotNullParameter(shareType, "shareType");
                    LIZIZ(platform, shareType, null);
                }

                @Override // X.C1483850obk, X.InterfaceC1440310nTW
                public final void LIZIZ(String platform, String shareType, Map<String, ? extends List<String>> map2) throws JSONException {
                    Intrinsics.checkNotNullParameter(platform, "platform");
                    Intrinsics.checkNotNullParameter(shareType, "shareType");
                    this.LIZ.LJIIIZ(platform, map2);
                    if (C1HO4.LIZ(platform, map2)) {
                        return;
                    }
                    LiveBusinessService.a.LJI(1, null, platform, "");
                    throw null;
                }
            });
            return;
        }
        if (liveWebShareParams.LJJJJI() || TextUtils.isEmpty(liveWebShareParams.LJJIL())) {
            return;
        }
        IMiddlewareScreenRotateService iMiddlewareScreenRotateService = (IMiddlewareScreenRotateService) ServiceManager.getService(IScreenRotateService.class);
        if (iMiddlewareScreenRotateService != null) {
            if (!(context instanceof Activity)) {
                activity = null;
            }
            if (OrientationUtils.LJI(activity)) {
                iMiddlewareScreenRotateService.rotation().LIZIZ(C1EMS.LIZ, new ALambdaS33S1400000_49(liveWebShareParams, c20675715oeBuilder, context, useReturnDataCallbackHandler, str, 1));
                return;
            }
        }
        LJ(liveWebShareParams, c20675715oeBuilder, context, useReturnDataCallbackHandler, str);
    }

    public final void LIZLLL(Room room, String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("share_platform", str);
        map.put("is_pyramid_sale", "0");
        map.put("share_type", str2);
        map.put("share_content", str3);
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LJI = "click";
        c274780Aj3.LIZIZ = "H5";
        middlewareLiveLoggerInst.sendLog("share", map, c274780Aj3, Room.class);
    }

    public final void LJI(Integer num, Long l, String str, String str2) {
        int iLIZIZ = C1HO4.LIZIZ(str);
        IService service = ServiceManager.getService(IMiddlewareRoomService.class);
        Intrinsics.checkNotNull(service);
        InterfaceC940100aSj interfaceC940100aSjRoomInteractService = ((IMiddlewareRoomService) service).roomInteractService();
        InterfaceC940090aSi<C941030aUE<ShareReportResult>> interfaceC940090aSi = new InterfaceC940090aSi() { // from class: X.05xt
            @Override // X.InterfaceC940090aSi
            public final void invoke(Object obj) {
                ShareReportResult shareReportResult;
                C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
                if (c1430760nE7 != null && c1430760nE7.data != null && (shareReportResult = (ShareReportResult) c1430760nE7.data) != null && shareReportResult.getDeltaIntimacy() > 0) {
                    RxBus.LIZJ().LIZ(new C1533005sb((ShareReportResult) c1430760nE7.data));
                }
            }
        };
        Intrinsics.checkNotNull(l);
        long jLongValue = l.longValue();
        Intrinsics.checkNotNull(num);
        ((C940080aSh) interfaceC940100aSjRoomInteractService).LIZ(interfaceC940090aSi, jLongValue, iLIZIZ, num.intValue(), "");
    }

    public static void LJ(final LiveWebShareParams liveWebShareParams, C20675715oe c20675715oe, Context context, final UseReturnDataCallbackHandler useReturnDataCallbackHandler, final String str) {
        String strLJJIJIIJIL;
        String strLJFF;
        ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class);
        String strLJIILJJIL = null;
        C1873907Fm c1873907Fm = new C1873907Fm(null);
        if (liveWebShareParams != null) {
            strLJJIJIIJIL = liveWebShareParams.LJJIJIIJIL();
        } else {
            strLJJIJIIJIL = null;
        }
        c20675715oe.LJIILL = String.valueOf(strLJJIJIIJIL);
        if (liveWebShareParams != null) {
            strLJFF = liveWebShareParams.LJFF();
        } else {
            strLJFF = null;
        }
        c20675715oe.LJIIZILJ = String.valueOf(strLJFF);
        if (liveWebShareParams != null) {
            strLJIILJJIL = liveWebShareParams.LJIILJJIL();
        }
        c20675715oe.LJIJ = String.valueOf(strLJIILJJIL);
        c20675715oe.LJJIJIL = true;
        c20675715oe.LIZIZ = liveWebShareParams.LJJIII();
        liveWebShareParams.LJJJJZ(String.valueOf(liveWebShareParams.LJJIJIIJIL()));
        liveWebShareParams.LJJJJIZL(String.valueOf(liveWebShareParams.LJFF()));
        liveWebShareParams.LJJJJJL(String.valueOf(liveWebShareParams.LJIILJJIL()));
        c20675715oe.LJJJJLL = liveWebShareParams;
        c1873907Fm.LIZLLL = c20675715oe.LIZ();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        c1873907Fm.LIZIZ = (Activity) context;
        c1873907Fm.LJIIJJI = liveWebShareParams.LJIL();
        iLiveShareService.share(c1873907Fm.LIZ(), "ShareLiveMethod", LiveShareType.SHARE_DIALOG, new C1483860obl() { // from class: X.0oc3
            @Override // X.C1483860obl
            public final void LJII() {
            }

            @Override // X.C1483860obl
            public final void LJFF() {
                useReturnDataCallbackHandler.LJFF();
            }

            @Override // X.C1483860obl
            public final void LJI() {
                useReturnDataCallbackHandler.LJI();
            }

            @Override // X.C1483860obl
            public final void LJ(boolean z) {
                useReturnDataCallbackHandler.LJ(z);
            }

            @Override // X.C1483850obk, X.C14NT
            public final void LIZ(Throwable th) {
                useReturnDataCallbackHandler.LIZ(th);
                ALogger.e("ShareLiveMethod", th);
            }

            @Override // X.C1483860obl, X.C1483850obk
            public final void LIZLLL(String channel) {
                Intrinsics.checkNotNullParameter(channel, "channel");
                useReturnDataCallbackHandler.LIZLLL(channel);
            }

            @Override // X.C1483850obk, X.C14NT
            public final void onSuccess(String platform, String shareType) {
                Long l;
                Intrinsics.checkNotNullParameter(platform, "platform");
                Intrinsics.checkNotNullParameter(shareType, "shareType");
                useReturnDataCallbackHandler.onSuccess(platform, shareType);
                if (!Intrinsics.areEqual(platform, "chat_merge")) {
                    LiveBusinessService liveBusinessService = LiveBusinessService.a;
                    if (liveWebShareParams.LJJJJI()) {
                        l = null;
                    } else {
                        l = 0L;
                    }
                    liveBusinessService.LJI(1, l, platform, "");
                    liveBusinessService.LIZLLL(null, platform, shareType, str);
                }
            }

            @Override // X.C1483850obk, X.InterfaceC1440310nTW
            public final void LIZIZ(String platform, String shareType, Map<String, ? extends List<String>> map) throws JSONException {
                Long l;
                Intrinsics.checkNotNullParameter(platform, "platform");
                Intrinsics.checkNotNullParameter(shareType, "shareType");
                useReturnDataCallbackHandler.LJIIIZ(platform, map);
                if (C1HO4.LIZ(platform, map)) {
                    return;
                }
                LiveBusinessService liveBusinessService = LiveBusinessService.a;
                if (liveWebShareParams.LJJJJI()) {
                    l = null;
                } else {
                    l = 0L;
                }
                liveBusinessService.LJI(1, l, platform, "");
                liveBusinessService.LIZLLL(null, platform, shareType, str);
            }
        });
    }
}
