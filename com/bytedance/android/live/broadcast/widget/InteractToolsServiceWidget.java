package com.bytedance.android.live.broadcast.widget;

import X.C068J;
import X.C1424580n49;
import X.C1425080n4x;
import X.C1425120n51;
import X.C1431860nFt;
import X.C1435400nLb;
import X.C1447710nfS;
import X.C1566205xx;
import X.C916080Zpz;
import X.InterfaceC1424590n4A;
import X.InterfaceC1425160n55;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS439S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.InteractToolsRetrofitApi;
import com.bytedance.android.live.broadcast.business.InteractionPluginType;
import com.bytedance.android.live.broadcast.business.PluginState;
import com.bytedance.android.live.broadcast.model.RunPlugin;
import com.bytedance.android.live.broadcast.service.IInteractPluginService;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.broadcast.widget.InteractToolsServiceWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS32S0100100_3;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class InteractToolsServiceWidget extends RoomRecyclableWidget implements Observer<KVData> {
    public long b;
    public CompositeDisposable c;
    public final HashMap<String, Long> a = new HashMap<>();
    public final C1425080n4x d = new InterfaceC1425160n55() { // from class: X.0n4x
        @Override // X.InterfaceC1425160n55
        public final void LIZJ(String str, Sticker sticker, HashMap<String, String> map) {
        }

        @Override // X.InterfaceC1435890nMO
        public final void beforeAdd(String str, Sticker sticker) {
        }

        @Override // X.InterfaceC1425150n54
        public final void LIZ(List<C1435700nM5> sortList, Map<String, ? extends List<Sticker>> allStickerList) {
            Intrinsics.checkNotNullParameter(sortList, "sortList");
            Intrinsics.checkNotNullParameter(allStickerList, "allStickerList");
        }

        @Override // X.InterfaceC1435890nMO
        public final void onChange(boolean z, String str, Sticker sticker) {
            LIZIZ(sticker, str, null, z);
        }

        @Override // X.InterfaceC1425160n55
        public final void LIZIZ(Sticker sticker, String str, HashMap map, boolean z) {
            String effectId;
            if (!Intrinsics.areEqual(str, C1431860nFt.LIZJ) && !Intrinsics.areEqual(str, "zongyiyouxi")) {
                if (Intrinsics.areEqual(str, C1431860nFt.LIZLLL)) {
                    if (sticker != null && (effectId = sticker.getEffectId()) != null) {
                        InteractToolsServiceWidget interactToolsServiceWidget = this.a;
                        if (!z) {
                            C1424190n3W.LIZIZ(effectId);
                        }
                        interactToolsServiceWidget.Ig(effectId, z);
                    }
                    this.a.Jg();
                    return;
                }
                return;
            }
            this.a.Jg();
        }
    };
    public final C1424580n49 e = new InterfaceC1424590n4A() { // from class: X.0n49
        @Override // X.InterfaceC1424590n4A
        public final void LIZ(PluginState newState) {
            Intrinsics.checkNotNullParameter(newState, "newState");
            int i = C1424570n48.LIZ[newState.ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3) {
                    return;
                }
                this.LIZ.Jg();
                return;
            }
            this.LIZ.Jg();
        }
    };

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        if (iBroadcastService != null) {
            iBroadcastService.closeAllInteractPlugin(true);
        }
        Iterator<Map.Entry<String, Long>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            Ig(it.next().getKey(), false);
        }
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().LLLLZLL(this.d);
        IInteractPluginService iInteractPluginService = (IInteractPluginService) ServiceManager.getService(IInteractPluginService.class);
        if (iInteractPluginService != null) {
            iInteractPluginService.removePluginStateListener(this.e);
        }
        this.a.clear();
        CompositeDisposable compositeDisposable = this.c;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    public final void Jg() {
        Set<String> runningInteractPlugins;
        List<String> runningInteractPluginIds;
        if (!C068J.LIZ.getValue().LIZ) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            List<String> list = LiveEffectContext.LJII;
            LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
            arrayList2.addAll(C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().getCurrentSticker(C1431860nFt.LIZLLL));
            arrayList2.addAll(C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().getCurrentSticker(C1431860nFt.LIZJ));
            arrayList2.addAll(C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().getCurrentSticker("zongyiyouxi"));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                Sticker sticker = (Sticker) it.next();
                String stickerPanel = sticker.getStickerPanel();
                String str = "";
                if (stickerPanel == null) {
                    stickerPanel = "";
                }
                Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("panel", stickerPanel));
                String effectId = sticker.getEffectId();
                int iOrdinal = InteractionPluginType.INTERACTION_PLUGIN_TYPE_LOKI.ordinal();
                String strLIZIZ = C916080Zpz.LIZIZ(mapMapOf);
                if (strLIZIZ != null) {
                    str = strLIZIZ;
                }
                arrayList.add(new RunPlugin(effectId, iOrdinal, str));
            }
            IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iBroadcastService != null && (runningInteractPluginIds = iBroadcastService.getRunningInteractPluginIds()) != null) {
                for (String str2 : runningInteractPluginIds) {
                    Intrinsics.checkNotNull(str2);
                    arrayList.add(new RunPlugin(str2, InteractionPluginType.INTERACTION_PLUGIN_TYPE_OPENPLATFORMDEV.ordinal(), ""));
                }
            }
            IBroadcastService iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iBroadcastService2 != null && (runningInteractPlugins = iBroadcastService2.getRunningInteractPlugins()) != null) {
                for (String str3 : runningInteractPlugins) {
                    Intrinsics.checkNotNull(str3);
                    arrayList.add(new RunPlugin(str3, InteractionPluginType.INTERACTION_PLUGIN_TYPE_GAMEPLUS.ordinal(), ""));
                }
            }
            this.b = System.currentTimeMillis();
            long jCurrentTimeMillis = System.currentTimeMillis();
            InteractToolsRetrofitApi interactToolsRetrofitApi = (InteractToolsRetrofitApi) LiveBroadcastBaseClient.LIZ(InteractToolsRetrofitApi.class);
            String strLIZIZ2 = C916080Zpz.LIZIZ(arrayList);
            if (strLIZIZ2 == null) {
                strLIZIZ2 = "[]";
            }
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            RxUtilKt.LIZIZ(interactToolsRetrofitApi.reportRunApp(strLIZIZ2, DataCenterExtensionsKt.room(dataCenter).getRoomId(), jCurrentTimeMillis).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).retryWhen(new AFunctionS439S0100000_3((Function1) new ALambdaS32S0100100_3(jCurrentTimeMillis, this, 2), 3)).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(84), 177), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(38), 177)), this.c);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.InteractToolsServiceWidget", "reportRunningPluginInfo", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        BroadcastPauseEvent broadcastPauseEvent;
        IBroadcastService iBroadcastService;
        KVData kVData = (KVData) obj;
        if (kVData != null && kVData.getKey() != null && kVData.getData() != null) {
            String key = kVData.getKey();
            if (key.hashCode() == -1900110224 && key.equals("data_broadcast_active_pause") && (broadcastPauseEvent = (BroadcastPauseEvent) kVData.getData()) != null) {
                int i = broadcastPauseEvent.LIZ;
                if (i == 1) {
                    IBroadcastService iBroadcastService2 = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
                    if (iBroadcastService2 != null) {
                        Iterator<String> it = iBroadcastService2.getRunningInteractPluginIds().iterator();
                        while (it.hasNext()) {
                            iBroadcastService2.hideInteractPluginCard(it.next());
                        }
                        return;
                    }
                    return;
                }
                if (i == 3 && (iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)) != null) {
                    Iterator<String> it2 = iBroadcastService.getRunningInteractPluginIds().iterator();
                    while (it2.hasNext()) {
                        iBroadcastService.showInteractPluginCard(it2.next());
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.c = new CompositeDisposable();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().LLZLI(this.d);
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1425120n51.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 337), 177)), this.c);
        if (!((Boolean) this.dataCenter.get("data_live_anchor_is_restart", (String) Boolean.FALSE)).booleanValue() && C1447710nfS.LIZ == null) {
            Jg();
        } else if (C068J.LIZ.getValue().LIZ) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                InteractToolsRetrofitApi interactToolsRetrofitApi = (InteractToolsRetrofitApi) LiveBroadcastBaseClient.LIZ(InteractToolsRetrofitApi.class);
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                interactToolsRetrofitApi.reportRunApp("[]", DataCenterExtensionsKt.room(dataCenter).getRoomId(), jCurrentTimeMillis).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 338), 177), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(37), 177));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.InteractToolsServiceWidget", "reportNoneRunningPlugin", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        IInteractPluginService iInteractPluginService = (IInteractPluginService) ServiceManager.getService(IInteractPluginService.class);
        if (iInteractPluginService != null) {
            iInteractPluginService.registPluginStateListener(this.e);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observe("data_broadcast_active_pause", this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005e A[PHI: r12
      0x005e: PHI (r12v3 java.lang.String) = (r12v0 java.lang.String), (r12v4 java.lang.String) binds: [B:28:0x005c, B:26:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0062 A[PHI: r12
      0x0062: PHI (r12v2 java.lang.String) = (r12v0 java.lang.String), (r12v3 java.lang.String) binds: [B:28:0x005c, B:30:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ig(java.lang.String r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.InteractToolsServiceWidget.Ig(java.lang.String, boolean):void");
    }
}
