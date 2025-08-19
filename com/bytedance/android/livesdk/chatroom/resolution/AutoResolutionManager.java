package com.bytedance.android.livesdk.chatroom.resolution;

import X.C0ZUV;
import X.C2359291HGy;
import X.C274780Aj3;
import Y.AObjectS160S0100000_22;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.AudienceResolutionItemInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AutoResolutionManager implements Observer<KVData> {
    public WeakReference<DataCenter> a;
    public int b = 1;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(443));
    public final LiveCoreSDKData.Quality d;
    public final Map<String, String> e;
    public boolean f;
    public String g;
    public String h;

    public static int LIZJ() {
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null) {
            return currentClient.getAutoResolutionState();
        }
        return 0;
    }

    public static boolean LIZLLL() {
        Map mapLIZIZ;
        LiveData factor$default;
        Integer num;
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if ((iStrategyService == null || (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "resolution_menu_auto_show", 0, false, false, 12, null)) == null || (num = (Integer) factor$default.getValue()) == null || num.intValue() <= 0) && ((mapLIZIZ = LIZIZ()) == null || mapLIZIZ.size() <= 0)) {
            return false;
        }
        return true;
    }

    public static String LJ() {
        String currentResolution;
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null) {
            currentResolution = currentClient.getCurrentResolution();
        } else {
            currentResolution = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CurrAutoResolution is ");
        sb.append(currentResolution);
        ALogger.i("AutoResolutionManager", StringBuilderCache.release(sb));
        return currentResolution;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean LJFF() {
        /*
            r3 = this;
            java.lang.ref.WeakReference<com.bytedance.ies.sdk.widgets.DataCenter> r0 = r3.a
            r2 = 0
            if (r0 == 0) goto L2a
            java.lang.Object r1 = r0.get()
            com.bytedance.ies.sdk.widgets.DataCenter r1 = (com.bytedance.ies.sdk.widgets.DataCenter) r1
            if (r1 == 0) goto L2a
            java.lang.String r0 = "data_room"
            java.lang.Object r1 = r1.get(r0, r2)
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r1
            r2 = 1
            if (r1 == 0) goto L2a
            boolean r0 = r1.isCompoundScene()
            if (r0 != r2) goto L2a
            int r1 = r1.getCompoundSceneType()
            r0 = 2
            if (r1 != r0) goto L2a
        L25:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L2a:
            r2 = 0
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.resolution.AutoResolutionManager.LJFF():java.lang.Boolean");
    }

    public AutoResolutionManager() {
        LiveCoreSDKData.Quality quality = new LiveCoreSDKData.Quality();
        quality.name = "自动";
        quality.sdkKey = "liveAuto";
        quality.disable = 0;
        quality.level = 98;
        this.d = quality;
        this.e = MapsKt__MapsKt.mapOf(TuplesKt.to("ld", "标清"), TuplesKt.to("sd", "高清"), TuplesKt.to("hd", "超清"), TuplesKt.to("uhd", "蓝光"));
        this.g = "";
        this.h = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZIZ() {
        /*
            java.lang.Class<com.bytedance.android.live.strategy.api.IStrategyService> r0 = com.bytedance.android.live.strategy.api.IStrategyService.class
            com.bytedance.android.live.base.IService r6 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.strategy.api.IStrategyService r6 = (com.bytedance.android.live.strategy.api.IStrategyService) r6
            r5 = 0
            if (r6 == 0) goto Lc
            goto Le
        Lc:
            r1 = r5
            goto L25
        Le:
            java.lang.String r7 = "oritation_video_resolution"
            java.util.Map r8 = kotlin.collections.MapsKt.emptyMap()     // Catch: java.lang.Throwable -> L29
            r9 = 0
            r11 = 12
            r12 = 0
            r10 = r9
            androidx.lifecycle.LiveData r0 = com.bytedance.android.live.strategy.api.IStrategyService.DefaultImpls.getFactor$default(r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L29
            if (r0 == 0) goto Lc
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Throwable -> L29
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L29
        L25:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L29
            goto L3c
        L29:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.ch.res11.aut63"
            java.lang.String r2 = "gautcon"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L3c:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L43
            r5 = r1
        L43:
            java.util.Map r5 = (java.util.Map) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.resolution.AutoResolutionManager.LIZIZ():java.util.Map");
    }

    public final void LJI() {
        LifecycleOwner lifecycleOwner;
        DataCenter dataCenter;
        WeakReference<DataCenter> weakReference = this.a;
        IRoomEventHub eventHub = null;
        if (weakReference != null && (dataCenter = weakReference.get()) != null) {
            dataCenter.observe("cmd_screen_orientation_change", this);
        }
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null) {
            eventHub = currentClient.getEventHub();
        }
        ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient2 != null && (lifecycleOwner = currentClient2.getLifecycleOwner()) != null && eventHub != null) {
            MutableLiveData<Integer> smoothSwitchResolutionError = eventHub.getSmoothSwitchResolutionError();
            if (smoothSwitchResolutionError != null) {
                smoothSwitchResolutionError.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 37));
            }
            MutableLiveData<Integer> abrSwitch = eventHub.getAbrSwitch();
            if (abrSwitch != null) {
                abrSwitch.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 38));
            }
        }
    }

    public final void LJIIIIZZ(int i) {
        if (!this.f) {
            return;
        }
        this.f = false;
        HashMap map = new HashMap();
        map.put("errorcode", String.valueOf(i));
        map.put("oritation", "horizontal");
        map.put("is_auto", ProfileManager.VERSION);
        map.put("auto_type", ProfileManager.VERSION);
        map.put("before_resolution", this.g);
        map.put("current_resolution", this.h);
        C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_switch_resolution_cost", map, Room.class, C274780Aj3.class);
    }

    public final void LJIIJ(int i) {
        Map mapLIZIZ;
        if (Intrinsics.areEqual(LJFF(), Boolean.TRUE)) {
            Map mapLIZIZ2 = LIZIZ();
            if (mapLIZIZ2 != null) {
                LIZ(i, LJIIIZ(mapLIZIZ2, "default"), LJIIIZ(mapLIZIZ2, "translate"));
            }
        } else {
            int i2 = this.b;
            if (i2 == 1) {
                Map mapLIZIZ3 = LIZIZ();
                if (mapLIZIZ3 != null) {
                    LIZ(i, LJIIIZ(mapLIZIZ3, "portrait"), LJIIIZ(mapLIZIZ3, "translate"));
                }
            } else if (i2 == 2 && (mapLIZIZ = LIZIZ()) != null) {
                LIZ(i, LJIIIZ(mapLIZIZ, "horizontal"), LJIIIZ(mapLIZIZ, "translate"));
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAutoConfig=");
        sb.append(LIZIZ());
        ALogger.d("AutoResolutionManager", StringBuilderCache.release(sb));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int iIntValue;
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            String key = kVData.getKey();
            if (key.hashCode() == 1815334125 && key.equals("cmd_screen_orientation_change")) {
                Integer num = (Integer) kVData.getData();
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CMD_SCREEN_ORIENTTION_CHANGE_PHONE=");
                sb.append(iIntValue);
                ALogger.d("AutoResolutionManager", StringBuilderCache.release(sb));
                if (iIntValue != 1 && iIntValue != 2) {
                    return;
                }
                this.b = iIntValue;
                LJIIJ(2);
            }
        }
    }

    public static void LJIIJJI(List list) {
        LiveCoreSDKData.Quality next;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AudienceResolutionItemInfo audienceResolutionItemInfo = (AudienceResolutionItemInfo) it.next();
            if (!Intrinsics.areEqual(audienceResolutionItemInfo.LIZ, "自动") && !Intrinsics.areEqual(audienceResolutionItemInfo.LJFF, "auto")) {
                if (Intrinsics.areEqual(audienceResolutionItemInfo.LIZLLL, "selected")) {
                    audienceResolutionItemInfo.LIZLLL = "unselected";
                }
            } else {
                AudienceVideoResolutionManager.LIZ.getClass();
                Iterator<LiveCoreSDKData.Quality> it2 = AudienceVideoResolutionManager.LIZJ.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(next.sdkKey, LJ())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                LiveCoreSDKData.Quality quality = next;
                if (quality != null) {
                    String name = quality.name;
                    Intrinsics.checkNotNullExpressionValue(name, "name");
                    audienceResolutionItemInfo.setBottomDesc(name);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CurrAutoResolution when selectAutoInResolutionList() is ");
                sb.append(LJ());
                ALogger.i("AutoResolutionManager", StringBuilderCache.release(sb));
                audienceResolutionItemInfo.LIZLLL = "selected";
            }
            arrayList.add(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(int r10) {
        /*
            r9 = this;
            boolean r0 = LIZLLL()
            java.lang.String r2 = "AutoResolutionManager"
            if (r0 != 0) goto Le
            java.lang.String r0 = "switchAutoMode,auto not on"
            com.bytedance.android.live.core.log.ALogger.d(r2, r0)
            return
        Le:
            r4 = 0
            r3 = 1
            r8 = 0
            if (r10 == 0) goto Lea
            java.lang.ref.WeakReference<com.bytedance.ies.sdk.widgets.DataCenter> r0 = r9.a
            if (r0 == 0) goto Le7
            java.lang.Object r1 = r0.get()
            com.bytedance.ies.sdk.widgets.DataCenter r1 = (com.bytedance.ies.sdk.widgets.DataCenter) r1
            if (r1 == 0) goto Le7
            java.lang.String r0 = "data_room"
            java.lang.Object r0 = r1.get(r0, r4)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            if (r0 == 0) goto Le7
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r0.getStreamUrl()
            if (r0 == 0) goto Le7
            boolean r0 = r0.getVPassDefault()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L37:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Le2
            r7 = 2
        L40:
            int r6 = LIZJ()
            if (r6 == r7) goto Ldf
            r1 = 1
        L47:
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "switchAutoMode, old auto mode is "
            r5.append(r0)
            r5.append(r6)
            java.lang.String r0 = ", new auto mode is "
            r5.append(r0)
            r5.append(r7)
            java.lang.String r0 = ", so auto mode changed: "
            r5.append(r0)
            r5.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            com.bytedance.android.live.core.log.ALogger.d(r2, r0)
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = com.bytedance.android.live.platformplayer.LivePlatformPlayerManager.getCurrentClient()
            if (r0 == 0) goto L73
            r0.setAutoResolutionState(r7)
        L73:
            if (r10 <= 0) goto Lcb
            java.lang.ref.WeakReference<com.bytedance.ies.sdk.widgets.DataCenter> r0 = r9.a
            if (r0 == 0) goto L8a
            java.lang.Object r6 = r0.get()
            com.bytedance.ies.sdk.widgets.DataCenter r6 = (com.bytedance.ies.sdk.widgets.DataCenter) r6
            if (r6 == 0) goto L8a
            java.lang.String r5 = "cmd_switch_resolution_success"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            r6.lambda$put$1(r5, r0)
        L8a:
            kotlin.Lazy r0 = com.bytedance.android.livesdk.chatroom.resolution.newresolution.processor.InnerResolutionProcessor.LIZ
            java.lang.Object r0 = r0.getValue()
            X.0BHp r0 = (X.C289860BHp) r0
            r0.LIZIZ(r4)
            kotlin.Lazy r0 = com.bytedance.android.livesdk.chatroom.resolution.newresolution.processor.InnerResolutionProcessor.LIZJ
            java.lang.Object r0 = r0.getValue()
            X.0BHp r0 = (X.C289860BHp) r0
            r0.LIZIZ(r4)
            kotlin.Lazy r0 = com.bytedance.android.livesdk.chatroom.resolution.newresolution.processor.InnerResolutionProcessor.LIZLLL
            java.lang.Object r0 = r0.getValue()
            X.0BHp r0 = (X.C289860BHp) r0
            r0.LIZIZ(r4)
            kotlin.Lazy r0 = com.bytedance.android.livesdk.chatroom.resolution.newresolution.processor.InnerResolutionProcessor.LJ
            java.lang.Object r0 = r0.getValue()
            X.0BHp r0 = (X.C289860BHp) r0
            r0.LIZIZ(r4)
            kotlin.Lazy r0 = com.bytedance.android.livesdk.chatroom.resolution.newresolution.processor.InnerResolutionProcessor.LJFF
            java.lang.Object r0 = r0.getValue()
            X.0BHp r0 = (X.C289860BHp) r0
            r0.LIZIZ(r4)
            r9.LJIIJ(r3)
            if (r1 == 0) goto Lcb
            java.lang.String r0 = "成功切换至自动"
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
        Lcb:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "switchAutoMode="
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.d(r2, r0)
            return
        Ldf:
            r1 = 0
            goto L47
        Le2:
            if (r10 != r3) goto Lea
            r7 = 1
            goto L40
        Le7:
            r1 = r4
            goto L37
        Lea:
            r7 = 0
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.resolution.AutoResolutionManager.LJIILIIL(int):void");
    }

    public static String LJIIIZ(Map map, String str) {
        String str2;
        if (map != null && map.containsKey(str)) {
            Object obj = map.get(str);
            if ((obj instanceof String) && (str2 = (String) obj) != null) {
                return str2;
            }
        }
        return "";
    }

    public static void LJII(int i, Long l) {
        if (l != null) {
            l.longValue();
            if (!LIZLLL()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("auto not enable in room=");
                sb.append(l);
                ALogger.d("AutoResolutionManager", StringBuilderCache.release(sb));
                return;
            }
            ILivePlayerClient iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(l.longValue(), false);
            if (iLivePlayerClientCurPlayer == null) {
                iLivePlayerClientCurPlayer = (ILivePlayerClient) CollectionsKt___CollectionsKt.getOrNull(LivePlayer.playerService().getPreviewClientListWithIdentifier(l.toString()), 0);
            }
            if (iLivePlayerClientCurPlayer == null) {
                ALogger.e("AutoResolutionManager", "initSelectAutoResolution, playerClient=null");
            } else {
                iLivePlayerClientCurPlayer.setAutoResolutionState(i);
            }
        }
    }

    public static void LJIIL(Long l, C0ZUV c0zuv) {
        boolean z;
        if (c0zuv != null) {
            if (!Intrinsics.areEqual(c0zuv.LIZIZ, ProfileManager.VERSION) && !Intrinsics.areEqual(c0zuv.LIZIZ, "2") && LIZLLL()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getAutoConfig=");
                sb.append(LIZIZ());
                ALogger.d("AutoResolutionManager", StringBuilderCache.release(sb));
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkInitSelectAuto=");
            sb2.append(z);
            ALogger.d("AutoResolutionManager", StringBuilderCache.release(sb2));
            if (z) {
                LJII(1, l);
                return;
            }
        }
        LJII(0, l);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r16, java.lang.String r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.resolution.AutoResolutionManager.LIZ(int, java.lang.String, java.lang.String):void");
    }
}
